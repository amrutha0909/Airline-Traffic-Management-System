import React, { useEffect, useState } from "react";
import { MapContainer, TileLayer, Marker, Polyline, Popup } from "react-leaflet";
import "leaflet/dist/leaflet.css";

// small built-in coordinates for common Indian airports (fallback)
const COORDS = {
  DEL: [28.556162, 77.100281],
  BOM: [19.089559, 72.865614],
  BLR: [13.198639, 77.706325],
  HYD: [17.2403, 78.4299],
  COK: [10.152, 76.4019],
  GOI: [15.3808, 73.8315],
  MAA: [12.9941, 80.1709],
  CCU: [22.6537, 88.4467],
};

function coordsFor(code, center) {
  if (!code) return center;
  const c = COORDS[code];
  if (c) return c;
  // fallback: random near center
  return [center[0] + (Math.random()-0.5)*5, center[1] + (Math.random()-0.5)*5];
}

export default function MapView({ nodes = [], edges = [], route = [] }) {
  const center = [20.5937, 78.9629]; // India center
  const zoom = 5;
  const [markers, setMarkers] = useState({});

  useEffect(() => {
    // prepare markers from nodes
    const m = {};
    nodes.forEach(n => m[n] = coordsFor(n, center));
    setMarkers(m);
  }, [nodes]);

  // draw edges on map only if coords exist
  const polylines = edges
    .map(([a,b]) => {
      const A = markers[a] || coordsFor(a, center);
      const B = markers[b] || coordsFor(b, center);
      return [A, B];
    });

  const routeCoords = (route || []).map(code => markers[code] || coordsFor(code, center));

  return (
    <div style={{ height: "640px", borderRadius: 12, overflow: "hidden", boxShadow: "var(--card-shadow)" }}>
      <MapContainer center={center} zoom={zoom} style={{ height: "100%", width: "100%" }}>
        <TileLayer
          attribution='&copy; OpenStreetMap contributors'
          url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"
        />
        {Object.entries(markers).map(([code, c]) => (
          <Marker position={c} key={code}>
            <Popup>
              <b>{code}</b>
            </Popup>
          </Marker>
        ))}

        {polylines.map((p, i) => (
          <Polyline key={i} positions={p} color="rgba(0,0,0,0.2)" />
        ))}

        {routeCoords.length > 1 && (
          <>
            <Polyline positions={routeCoords} color="#81559B" weight={4} />
            {routeCoords.map((c, i) => <Marker key={"r"+i} position={c}><Popup>{route[i]}</Popup></Marker>)}
          </>
        )}
      </MapContainer>
    </div>
  );
}
