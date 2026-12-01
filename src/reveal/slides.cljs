(ns reveal.slides
  (:require [cljs.pprint :refer [pprint]]
            [hiccups.runtime :refer [escape-html]]))

;; -----------------------------------------------------------------------------
;; Helpers: plain functions that return Hiccup. Use them, change them, or
;; delete them, they are just data.

(defn- eyebrow
  "Small line above a heading. In this deck it names the Hiccup that makes
  the slide work."
  [text]
  [:p.eyebrow text])

(defn- code
  "A code block for the highlight plugin."
  [lang src]
  [:pre [:code {:class lang :data-trim true} (escape-html src)]])

(defn- parens
  "The title, wrapped in parentheses that auto-animate open and closed."
  [& content]
  [:div.parens
   [:span.paren {:data-id "open-paren"} "("]
   (into [:div.paren-body] content)
   [:span.paren.close {:data-id "close-paren"} ")"]])

(def ^:private title
  [:h1 "reveal-cljs"])


;; -----------------------------------------------------------------------------
;; Opening

(def slide-title
  [:section {:data-auto-animate true}
   (parens)
   [:aside.notes "Press the right arrow: the parentheses open."]])

(def slide-title-open
  [:section {:data-auto-animate true}
   (parens title)
   [:p.lead "Presentations written as ClojureScript data, shown by "
    [:a {:href "https://revealjs.com"} "reveal.js 6"]]
   [:aside.notes
    [:ul
     [:li "Speaker notes live in an [:aside.notes] on the slide."]
     [:li "Press S to open this view."]]]])


;; -----------------------------------------------------------------------------
;; Slides are data

(def ^:private example
  [:section
   [:h3 "Hello"]
   [:p "I am a vector."]
   [:p {:style "color: #91dc47"} "So is this."]])

(def slide-data
  [:section
   (eyebrow "(def example [:section …])")
   [:h2 "Slides are data"]
   [:div.split
    ;; the code block is the pretty-printed `example`, the box next to it is
    ;; `example` rendered: both come from the same value
    (code "clojure" (with-out-str (pprint example)))
    (into [:div.mini] (rest example))]
   [:aside.notes "Both sides are generated from the same var. Change it, save, and both update."]])

(def ^:private features
  [["fa-code" "Hiccup" "Vectors and maps, no templates"]
   ["fa-bolt" "Hot reload" "Save a file, stay on your slide"]
   ["fa-wand-magic-sparkles" "reveal.js 6" "Auto-animate, fragments, scroll view"]
   ["fa-person-chalkboard" "Speaker view" "Notes and a timer on a second screen"]])

(defn- card [[icon title text]]
  [:div.card
   [:i {:class (str "fa-solid " icon)}]
   [:h4 title]
   [:p text]])

(def slide-functions
  [:section
   (eyebrow "(map card features)")
   [:h2 "Functions are components"]
   (code "clojure" "(defn- card [[icon title text]]
  [:div.card
   [:i {:class (str \"fa-solid \" icon)}]
   [:h4 title]
   [:p text]])")
   (into [:div.cards] (map card features))])


;; -----------------------------------------------------------------------------
;; reveal.js features

(def ^:private fragment-styles
  ["fade-up" "grow" "highlight-blue" "fade-in-then-semi-out" "strike"])

(def slide-fragments
  [:section
   (eyebrow "(for [style styles] [:li {:class (str \"fragment \" style)} style])")
   [:h2 "Fragments"]
   [:ul.fragment-list
    (for [style fragment-styles]
      [:li {:class (str "fragment " style)} style])]
   [:aside.notes "One `for` generates every fragment on this slide."]])

(def ^:private argument
  [:div.argument
   [:i.mr.statement.fa-solid.fa-circle {:data-id "premise"}]
   [:i.mr.pro.fa-solid.fa-right-long {:data-id "relation"}]
   [:i.statement.fa-solid.fa-circle {:data-id "conclusion"}]])

(def slide-auto-animate
  [:section
   [:section {:data-auto-animate "data-auto-animate"}
    (eyebrow "{:data-auto-animate true}")
    [:h2 "Auto-Animate"]
    [:p "Elements with the same " [:code ":data-id"] " move between slides."]
    [:p [:small "Press " [:code "space"] " for the next step"]]
    (last argument)]
   [:section {:data-auto-animate "data-auto-animate"}
    argument]
   [:section {:data-auto-animate "data-auto-animate"}
    [:i.statement.fa-solid.fa-circle {:data-id "conclusion"}]
    [:div.row
     [:div.offset-4.col-2
      [:i.relation.pro.fa-solid.fa-right-long {:data-id "relation" :data-fa-transform "rotate--40"}]]
     [:div.col-2
      [:i.relation.con.fa-solid.fa-left-long {:data-id "relation-con" :data-fa-transform "rotate-40"}]]]
    [:div.row
     [:div.offset-3.col-2
      [:i.statement.fa-solid.fa-circle {:data-id "premise"}]]
     [:div.offset-2.col-2
      [:i.statement.fa-solid.fa-circle {:data-id "premise-con"}]]]]
   [:section {:data-auto-animate "data-auto-animate"}
    [:div.row
     [:div.col-12
      [:i.issue.fa-solid.fa-circle {:data-id "issue"}]]]
    [:div.row
     [:div.col-12
      [:i.relation.issue.fa-solid.fa-up-long {:data-id "relation-position"}]]]
    [:div.row
     [:div.col-12
      [:i.statement.fa-solid.fa-circle {:data-id "conclusion"}]]]
    [:div.row
     [:div.offset-4.col-2
      [:i.relation.pro.fa-solid.fa-right-long {:data-id "relation" :data-fa-transform "rotate--40"}]]
     [:div.col-2
      [:i.relation.con.fa-solid.fa-left-long {:data-id "relation-con" :data-fa-transform "rotate-40"}]]]
    [:div.row
     [:div.offset-3.col-2
      [:i.statement.fa-solid.fa-circle {:data-id "premise"}]]
     [:div.offset-2.col-2
      [:i.statement.fa-solid.fa-circle {:data-id "premise-con"}]]]]])

(defn- code-step
  "One step of the growing code block; `line-numbers` picks the highlighted
  lines, e.g. \"|3|4-6\" steps through line 3, then lines 4 to 6."
  [line-numbers src]
  ;; own auto-animate id: no animation from or to the neighbouring stacks
  [:section {:data-auto-animate true :data-auto-animate-id "code"}
   (eyebrow "{:data-line-numbers \"|3|4-6\"}")
   [:h2 {:data-id "code-title"} "Code that walks"]
   [:pre {:data-id "code"}
    [:code {:class "clojure" :data-trim true :data-line-numbers line-numbers}
     (escape-html src)]]])

(def slide-code
  [:section
   (code-step true "(defn all []
  [slide-title])")
   (conj (code-step "|3|4-6" "(defn all []
  [slide-title
   slide-data
   [:section
    [:h2 \"A new slide\"]
    [:p \"inline, right here\"]]])")
         [:aside.notes "The code block grows with auto-animate, then steps through the highlighted lines."])])

(def slide-stack
  [:section
   (eyebrow "[:div.r-stack …]")
   [:h2 "Layers"]
   [:div.r-stack
    (map-indexed
     (fn [i color]
       (let [size (- 420 (* i 120))]
         [:div {:class (str "layer" (when (pos? i) " fragment"))
                :style (str "background:" color ";width:" size "px;height:" size "px")}]))
     ["#5881d8" "#91dc47" "#e6ecf5"])]
   [:p [:small "Elements on top of each other, shown one by one."]]])

(def slide-hot-reload
  [:section
   (eyebrow "[:h2.r-fit-text …]")
   [:h2.r-fit-text "Hot reload"]
   [:p "Save " [:code "slides.cljs"] " and figwheel swaps the slides in place. You stay on this slide."]])

(def slide-backgrounds
  [:section
   [:section {:data-background-gradient "linear-gradient(135deg, #2f4f9a, #3f7a1f)"}
    (eyebrow "{:data-background-gradient \"linear-gradient(…)\"}")
    [:h2 "Backgrounds"]
    [:p "Colors, gradients, images, video. Press " [:code "↓"] "."]]
   [:section {:data-background "#91dc47" :data-background-transition "zoom"}
    (eyebrow "{:data-background-transition \"zoom\"}")
    [:h2 "Zoom in"]]
   [:section {:data-background "#5881d8" :data-background-transition "zoom"}
    (eyebrow "{:data-background \"#5881d8\"}")
    [:h2 "and out"]]])

(def ^:private shortcuts
  [["S" "Speaker view with notes and timer"]
   ["Esc" "Overview of all slides"]
   ["Alt + Click" "Zoom into an element (Ctrl on Linux)"]
   ["Ctrl + Shift + F" "Search the slides"]
   ["F" "Fullscreen"]])

(def slide-controls
  [:section
   (eyebrow "(for [[key action] shortcuts] [:tr …])")
   [:h2 "Try it"]
   [:table.shortcuts
    [:tbody
     (for [[k action] shortcuts]
       [:tr [:td [:kbd k]] [:td action]])]]
   [:p.links
    [:a {:href "?view=scroll"} "Read as a scroll page"]
    [:a {:href "?print-pdf"} "Print to PDF"]]])


;; -----------------------------------------------------------------------------
;; Closing

(def slide-end
  [:section {:data-auto-animate true}
   (parens title)
   [:p.lead
    [:a {:href "https://github.com/n2o/reveal-cljs"} "github.com/n2o/reveal-cljs"]]])

(def slide-end-closed
  [:section {:data-auto-animate true}
   (parens)])


;; -----------------------------------------------------------------------------

(defn all
  "Add here all slides you want to see in your presentation."
  []
  [slide-title
   slide-title-open
   slide-data
   slide-functions
   slide-fragments
   slide-auto-animate
   slide-code
   slide-stack
   slide-hot-reload
   slide-backgrounds
   slide-controls
   slide-end
   slide-end-closed])
