# Lynx font scale resets after loading a template again into the same LynxView

A host passes the system text scale with `LynxView.updateFontScale()`. After a template is loaded again into the same `LynxView`, `sp` text is rendered at font scale 1.0.

- `android/`: a minimal Android host on Lynx 4.2.0 (Maven Central). It calls `updateFontScale(0.88)` before the first load and does not set `LynxViewBuilder.setFontScale()` unless asked.
- `page/`: the ReactLynx page it loads, built with `fontScaleEffectiveOnlyOnSp: true` and `enableCSSRule: true` for engine 4.1. It shows one `16px` and one `16sp` text and the ratio of their widths. The built bundle is already in `android/app/src/main/assets/main.lynx.bundle`.

The Android project started from the Kotlin sample in lynx-family/integrating-lynx-demo-projects (Apache-2.0).

## Run

```sh
cd android
./gradlew installDebug
```

Rebuilding the page is optional:

```sh
cd page
pnpm install
pnpm build
cp dist/main.lynx.bundle ../android/app/src/main/assets/
```

## Steps and results

Android 17 emulator, system font scale 1.0, Lynx 4.2.0.

| Step | builder `setFontScale` | `16sp` / `16px` width |
| --- | --- | --- |
| App starts (first load) | not set | 0.862 |
| 1. Load the template again into the same LynxView | not set | **1.000** |
| 2. Call `updateFontScale(0.88)` again | not set | 0.862 |
| 3. Recreate the view with `setFontScale(0.88)` (first load) | 0.88 | 0.862 |
| 1. Load the template again into the same LynxView | 0.88 | 0.862 |
| 4. Call `updateFontScale(1.2)`, like a later text size change | 0.88 | 1.187 |
| 1. Load the template again into the same LynxView | 0.88 | **0.862** |

Setting the builder's font scale keeps the first value across loads, but a scale passed later with `updateFontScale()` is still lost on the next load.

The same happens on iOS in our app (Lynx 4.1.0). LynxExplorer does not reproduce it because it never calls `updateFontScale()`, so text is always at scale 1.0 there.

## updateColorScheme() has the same problem

The page also shows which `@media (prefers-color-scheme)` branch applies. Media queries need engine 4.0 or later and the `enableCSSRule` page config, so the page is built for engine 4.1 (which needs `@lynx-js/tasm` 0.0.53, pinned in `page/pnpm-workspace.yaml`).

| Step | `prefers-color-scheme` |
| --- | --- |
| App starts (first load) | light |
| 5. Call `updateColorScheme(DARK)` | dark |
| 1. Load the template again into the same LynxView | **light** |
