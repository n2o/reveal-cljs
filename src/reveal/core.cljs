(ns ^:figwheel-hooks reveal.core
  (:require-macros [hiccups.core :refer [html]])
  (:require [clojure.string :refer [join]]
            [goog.dom :as gdom]
            [hiccups.runtime]
            [reveal.slides :as slides]))


(defn- init-once
  "Create the plugin and let reveal.js run its init only the first time.
  These plugins add listeners in init that reveal.js' destroy keeps, so every
  hot reload would stack another set."
  [factory]
  (let [^js plugin (factory)
        init (.-init plugin)
        done? (atom false)]
    (set! (.-init plugin) (fn [deck]
                            (when-not @done?
                              (reset! done? true)
                              (.call init plugin deck))))
    plugin))

(defonce ^:private plugins
  ;; highlight has to run again on every render, it colors the new code blocks.
  ;; defonce: after changing this list, reload the page
  [(init-once js/RevealNotes) js/RevealHighlight (init-once js/RevealZoom) (init-once js/RevealSearch)])

(def ^:private reduce-motion?
  (and (.-matchMedia js/window)
       (.-matches (js/matchMedia "(prefers-reduced-motion: reduce)"))))

;; When changing comments, you manually need to refresh your browser
(def options (clj->js {:hash true
                       :controls true
                       :controlsTutorial true
                       :progress false
                       :transition (if reduce-motion? "none" "fade") ; e.g. none/fade/slide/convex/concave/zoom
                       :autoAnimate (not reduce-motion?)
                       :slideNumber "c"
                       :plugins plugins}))


;; -----------------------------------------------------------------------------
;; You do not need to change anything below this comment

(defn convert
  "Get list of all slides and convert them to html strings."
  []
  (let [slides (slides/all)]
    (join (map #(html %) slides))))

(defn- render!
  "Get all slides, set them as innerHTML and (re)initialize Reveal.js"
  [& _]
  (let [slides-html (convert) ; before destroy, so a broken slide leaves the deck running
        state (when (.isReady js/Reveal)
                ;; reveal.js can only be initialized again after a destroy
                (let [state (.getState js/Reveal)]
                  (.destroy js/Reveal)
                  state))]
    (set! (.. (gdom/getElement "slides") -innerHTML) slides-html)
    (-> (.initialize js/Reveal options)
        (.then #(when state (.setState js/Reveal state)))
        (.then #(if (.isSpeakerNotes js/Reveal)
                  ;; disable figwheel connection for speaker notes
                  (when (.hasOwnProperty js/window "figwheel")
                    (set! (.-connect js/figwheel.repl) (constantly "Disabled for speaker notes")))

                  ;; trigger an event which will update the speaker notes
                  (.dispatchEvent js/Reveal (clj->js {:type "resumed"}))))
        (.then (fn [] "call your own init code from here")))))

(defonce ^:private rendering
  ;; Promise of the latest render; reveal.js can't be destroyed mid-init, so
  ;; the next render waits for it.
  (atom (js/Promise.resolve)))

(defn ^:after-load main
  "Render the slides once the previous render is done. Figwheel calls this
  after every hot reload."
  []
  (swap! rendering #(.then % render! (fn [err] (js/console.error err) (render!)))))

(defonce _ (main))
