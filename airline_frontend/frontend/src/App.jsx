import React, { useEffect, useState } from "react";
import axios from "axios";
import MapView from "./views/MapView";
import GraphView from "./views/GraphView";
import CanvasView from "./views/CanvasView";

const API_FLIGHTS = import.meta.env.VITE_API_FLIGHTS || "http://localhost:8080/api/flights";
const API_SHORTEST = import.meta.env.VITE_API_SHORTEST || "http://localhost:8080/api/routes/shortest";

export default function App() {
  const [flights, setFlights] = useState([]);
  const [nodes, setNodes] = useState([]); // airport codes
  const [edges, setEdges] = useState([]); // [from,to,distance]
  const [view, setView] = useState("map"); // map | graph | canvas
  const [source, setSource] = useState("");
  const [destination, setDestination] = useState("");
  const [routeResult, setRouteResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  useEffect(() => {
    axios.get(API_FLIGHTS)
      .then(res => {
        const arr = res.data || [];
        setFlights(arr);
        const nodeSet = new Set();
        const e = [];
        arr.forEach(f => {
          const a = (f.departureAirport || "").toUpperCase();
          const b = (f.arrivalAirport || "").toUpperCase();
          nodeSet.add(a);
          nodeSet.add(b);
          // use distance if present or duration fallback -> use 1
          const d = (f.distance !== undefined && f.distance !== null) ? Number(f.distance) : 1;
          e.push([a, b, d]);
        });
        setNodes(Array.from(nodeSet));
        setEdges(e);
      })
      .catch(() => {
        setError("Failed to load flights from backend. Make sure backend is running.");
      });
  }, []);

  const findShortest = async () => {
    setLoading(true);
    setError(null);
    setRouteResult(null);
    try {
      const resp = await axios.get(API_SHORTEST, { params: { source, destination } });
      setRouteResult(resp.data);
    } catch (e) {
      setError(e.response?.data?.message || e.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="app">
      <header className="header">
        <div className="brand">
          <img src="/public/vite.svg" alt="logo" className="logo" />
          <div>
            <h1>Airline Traffic — Visualizer</h1>
            <div className="subtitle">Map · Interactive Graph · Canvas</div>
          </div>
        </div>

        <div className="controls">
          <input placeholder="Source (e.g. DEL)" value={source} onChange={e => setSource(e.target.value.toUpperCase())} />
          <input placeholder="Destination (e.g. BOM)" value={destination} onChange={e => setDestination(e.target.value.toUpperCase())} />
          <button onClick={findShortest} disabled={loading}>{loading ? "Searching..." : "Find Shortest"}</button>
          <div className="view-tabs">
            <button className={view==="map" ? "active":""} onClick={() => setView("map")}>Map</button>
            <button className={view==="graph" ? "active":""} onClick={() => setView("graph")}>Interactive Graph</button>
            <button className={view==="canvas" ? "active":""} onClick={() => setView("canvas")}>Full Canvas</button>
          </div>
        </div>
      </header>

      <main className="main">
        {error && <div className="error">{error}</div>}

        {view === "map" && (
          <MapView nodes={nodes} edges={edges} route={routeResult?.path || []} />
        )}

        {view === "graph" && (
          <GraphView nodes={nodes} edges={edges} route={routeResult?.path || []} onSelectAirport={(code) => { setSource(code); }} />
        )}

        {view === "canvas" && (
          <CanvasView nodes={nodes} edges={edges} route={routeResult?.path || []} />
        )}
      </main>

      <footer className="footer">
        Backend: <code>{API_FLIGHTS}</code> · Shortest: <code>{API_SHORTEST}</code>
      </footer>
    </div>
  );
}
