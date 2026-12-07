import { pluginLynxConfig } from "@lynx-js/config-rsbuild-plugin";
import { pluginReactLynx } from "@lynx-js/react-rsbuild-plugin";
import { defineConfig } from "@lynx-js/rspeedy";

export default defineConfig({
  source: { entry: { main: "./src/index.tsx" } },
  plugins: [
    pluginReactLynx({ engineVersion: "4.1" }),
    pluginLynxConfig({ fontScaleEffectiveOnlyOnSp: true, enableCSSRule: true }),
  ],
});
