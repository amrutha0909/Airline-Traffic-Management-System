import React, { useEffect, useRef } from "react";

function computePositions(nodes, w, h) {
  const cols = Math.ceil(Math.sqrt(nodes.length));
  const map = {};
  nodes.slice().sort().forEach((n,i) => {
    const row = Math.floor(i/cols);
    const col = i%cols;
    const x = 60 + col * ((w-120)/Math.max(1, cols-1));
    const y = 60 + row * 120;
    map[n] = { x, y };
  });
  return map;
}

export default function CanvasView({ nodes = [], edges = [], route = [] }) {
  const ref = useRef(null);

  useEffect(() => {
    const canvas = ref.current;
    const ctx = canvas.getContext("2d");
    const DPR = window.devicePixelRatio || 1;
    const W = canvas.clientWidth;
    const H = canvas.clientHeight;
    canvas.width = W * DPR;
    canvas.height = H * DPR;
    ctx.setTransform(DPR,0,0,DPR,0,0);
    ctx.clearRect(0,0,W,H);

    const pos = computePositions(nodes, W, H);

    // draw all edges
    ctx.strokeStyle = "#ddd";
    ctx.lineWidth = 1;
    edges.forEach(([a,b]) => {
      const A = pos[a];
      const B = pos[b];
      if (!A||!B) return;
      ctx.beginPath();
      ctx.moveTo(A.x,A.y);
      ctx.lineTo(B.x,B.y);
      ctx.stroke();
    });

    // draw route lines thicker
    if (route && route.length > 1) {
      ctx.strokeStyle = "#81559B";
      ctx.lineWidth = 3;
      for (let i=0;i<route.length-1;i++) {
        const A = pos[route[i]];
        const B = pos[route[i+1]];
        if (!A||!B) continue;
        ctx.beginPath();
        ctx.moveTo(A.x,A.y);
        ctx.lineTo(B.x,B.y);
        ctx.stroke();
      }
    }

    // draw nodes
    nodes.forEach(n => {
      const p = pos[n];
      const onPath = (route||[]).includes(n);
      ctx.beginPath();
      ctx.fillStyle = onPath ? "#81559B" : "#80A1D4";
      ctx.arc(p.x, p.y, onPath ? 10 : 7, 0, Math.PI*2);
      ctx.fill();
      ctx.fillStyle = "#222";
      ctx.font = "12px Arial";
      ctx.fillText(n, p.x + 12, p.y + 4);
    });
  }, [nodes, edges, route]);

  return <canvas ref={ref} style={{ width: "100%", height: 640, borderRadius: 12, boxShadow: "var(--card-shadow)", background:"#fff" }} />;
}
