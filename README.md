# reveal-cljs

![Clojure CI](https://github.com/n2o/reveal-cljs/workflows/Clojure%20CI/badge.svg)
[![https://github.com/n2o/reveal-cljs/releases](https://img.shields.io/github/release/n2o/reveal-cljs.svg)](https://github.com/n2o/reveal-cljs/releases)
[![https://github.com/n2o/reveal-cljs/blob/main/LICENSE](https://img.shields.io/github/license/n2o/reveal-cljs.svg)](https://github.com/n2o/reveal-cljs/blob/main/LICENSE)

Inspired by the great work on [reveal.js](https://github.com/hakimel/reveal.js/)
and the dislike towards JavaScript, this small project was created to provide a
simple wrapper in ClojureScript to create awesome presentations. All features
from reveal.js can be used. Check the
[official documentation of reveal.js](https://revealjs.com/) for more
information about it.

🌅 Find a demo of reveal-cljs on this page: https://n2o.github.io/reveal-cljs/

It uses Hiccup-syntax for templates, which makes it very easy to create slides.

Start the project with `yarn dev` and see your live
slides. Start _speaker-mode_ by pressing <kbd>s</kbd> in the slides in your
browser.

[![sample.png](img/sample.png)](https://n2o.github.io/reveal-cljs/)

## Requirements

Tested with Temurin JDK 21 and the Node version from `.nvmrc`, see the
[CI workflow](.github/workflows/clojure.yml) for details.

A JDK, [Clojure's CLI Tools](https://clojure.org/guides/getting_started) and
[Yarn classic (1.x)](https://classic.yarnpkg.com/) are necessary to build and
run the project. Yarn 2+ ignores `.yarnrc`, so the packages would not end up in
`resources/public/node_modules`; if your global `yarn` is newer, use
`npx yarn@1 install`.

## Usage

Set your desired options in
[core.cljs](https://github.com/n2o/reveal-cljs/blob/main/src/reveal/core.cljs#L10).
More options can be found
[here](https://revealjs.com/config/).

Create your slides in
[slides.cljs](https://github.com/n2o/reveal-cljs/blob/main/src/reveal/slides.cljs)
and add them to the list in the function `all`.

Then start the development server as seen in the Setup section.

## Installation & Setup

Everything in one command:

    yarn install

To get an interactive development environment, run:

    yarn dev

Figwheel opens your browser at [localhost:9500](http://localhost:9500/). This
will auto compile and send all changes to the browser without the need to
reload.

Open Speaker Notes by pressing <kbd>s</kbd>.

## Compile and Prepare for Deployment

You can compile the cljs-Code and put the assets together to make your
presentation ready to be deployed on a webserver (e.g. on GitHub Pages).
By following these steps, you can publish the presentation on a regular
server, which only needs to serve HTML, CSS and JavaScript Files. This
is all put into one task:

    yarn build

The finished presentation is in `resources/public`.

## Run Tests

    yarn test    # unit tests
    yarn e2e     # build, then browser tests (Playwright, Chromium)

The browser tests live in a separate npm project `e2e/`, to keep their dependencies out of the deployment.


## Software

This project uses external packages, which can be removed by you, since most
of them are not essential:

- [reveal.js](https://github.com/hakimel/reveal.js) ([MIT License](https://github.com/hakimel/reveal.js/blob/main/LICENSE))
- [Font-Awesome](https://github.com/FortAwesome/Font-Awesome/tree/master/js-packages/%40fortawesome/fontawesome-free) ([License](https://github.com/FortAwesome/Font-Awesome/blob/master/js-packages/%40fortawesome/fontawesome-free/LICENSE.txt))
- Fonts in `resources/public/fonts`: Bricolage Grotesque, JetBrains Mono ([SIL Open Font License](https://openfontlicense.org), via [Fontsource](https://fontsource.org))
- [Clojure](https://clojure.org/) ([EPL-1.0 License](https://opensource.org/licenses/eclipse-1.0.php))

## License

Copyright © 2016 – today Christian Meter and Contributors

Distributed under the [MIT](LICENSE) License.
