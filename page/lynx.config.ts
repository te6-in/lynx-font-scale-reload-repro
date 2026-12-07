import { pluginLynxConfig } from "@lynx-js/config-rsbuild-plugin";
import { pluginReactLynx } from "@lynx-js/react-rsbuild-plugin";
import { defineConfig } from "@lynx-js/rspeedy";

export default defineConfig({
  source: { entry: { main: "./src/index.tsx" } },
  plugins: [
    pluginReactLynx({ targetSdkVersion: "3.9" }),
    pluginLynxConfig({ fontScaleEffectiveOnlyOnSp: true }),
  ],
});
