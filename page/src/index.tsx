import { root, useState } from "@lynx-js/react";

import "./index.css";

type LayoutEvent = { detail: { width: number; height: number } };

function MeasuredText({ unit, onWidth }: { unit: "px" | "sp"; onWidth: (width: number) => void }) {
  return (
    <view style={{ flexDirection: "row", alignItems: "center", marginBottom: "12px" }}>
      <text style={{ fontSize: "12px", width: "32px" }}>{unit}</text>
      <view style={{ backgroundColor: "#ffe08a" }}>
        <text
          style={{ fontSize: `16${unit}`, lineHeight: `22${unit}`, fontWeight: "bold" }}
          bindlayoutchange={(e: LayoutEvent) => onWidth(e.detail.width)}
        >
          Font scale WWWWWW
        </text>
      </view>
    </view>
  );
}

function App() {
  const [loadedAt] = useState(() => new Date().toISOString().slice(11, 23));
  const [px, setPx] = useState(0);
  const [sp, setSp] = useState(0);
  const ratio = px > 0 && sp > 0 ? (sp / px).toFixed(3) : "-";
  return (
    <view style={{ padding: "16px" }}>
      <text style={{ fontSize: "12px", marginBottom: "12px" }}>{`rendered at ${loadedAt}`}</text>
      <MeasuredText unit="px" onWidth={setPx} />
      <MeasuredText unit="sp" onWidth={setSp} />
      <text style={{ fontSize: "16px", fontWeight: "bold" }}>{`16sp width / 16px width = ${ratio}`}</text>
      <text style={{ fontSize: "12px" }}>{`px ${px.toFixed(2)}, sp ${sp.toFixed(2)}`}</text>
      <view className="scheme-box" style={{ marginTop: "16px", padding: "8px" }}>
        <text className="scheme-light" style={{ fontSize: "14px", color: "#000000" }}>prefers-color-scheme: light</text>
        <text className="scheme-dark" style={{ fontSize: "14px", color: "#ffffff" }}>prefers-color-scheme: dark</text>
      </view>
    </view>
  );
}

root.render(<App />);
