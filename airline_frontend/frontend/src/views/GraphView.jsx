import React, { useEffect, useRef } from "react";
import * as d3 from "d3";

export default function GraphView({ nodes = [], edges = [], route = [], onSelectAirport }) {
  const svgRef = useRef(null);

  useEffect(() => {
    const svg = d3.select(svgRef.current);
    svg.selectAll("*").remove();

    const width = svgRef.current.clientWidth || 900;
    const height = 640;

    // build nodes and links
    const nodeObjs = nodes.map(n => ({ id: n }));
    const linkObjs = edges.map(e => ({ source: e[0], target: e[1], weight: e[2] || 1 }));

    const simulation = d3.forceSimulation(nodeObjs)
      .force("link", d3.forceLink(linkObjs).id(d => d.id).distance(120).strength(0.6))
      .force("charge", d3.forceManyBody().strength(-400))
      .force("center", d3.forceCenter(width / 2, height / 2))
      .alphaDecay(0.02);

    const link = svg.append("g")
      .attr("stroke", "#bbb")
      .selectAll("line")
      .data(linkObjs)
      .enter().append("line")
      .attr("stroke-width", d => Math.log(1 + (d.weight || 1)));

    const node = svg.append("g")
      .selectAll("g")
      .data(nodeObjs)
      .enter().append("g")
      .call(drag(simulation));

    node.append("circle")
      .attr("r", 12)
      .attr("fill", d => route.includes(d.id) ? "#81559B" : "#80A1D4")
      .on("click", (event, d) => {
        // highlight outgoing
        const outgoing = linkObjs.filter(l => l.source.id === d.id || l.source === d.id).map(l => l.target.id || l.target);
        // you can pass selected airport back
        onSelectAirport && onSelectAirport(d.id);
        // visually highlight outgoing edges
        link.attr("stroke", l => (l.source.id === d.id || l.source === d.id) ? "#FF6A6A" : "#ddd")
            .attr("stroke-width", l => (l.source.id === d.id || l.source === d.id) ? 3 : Math.log(1 + (l.weight || 1)));
      });

    node.append("text")
      .text(d => d.id)
      .attr("x", 16)
      .attr("y", 5)
      .style("font-size", 12);

    simulation.on("tick", () => {
      link.attr("x1", d => d.source.x)
        .attr("y1", d => d.source.y)
        .attr("x2", d => d.target.x)
        .attr("y2", d => d.target.y);

      node.attr("transform", d => `translate(${d.x},${d.y})`);
    });

    // stop simulation after some ticks
    setTimeout(() => simulation.stop(), 4000);

    function drag(sim) {
      function dragstarted(event) {
        if (!event.active) sim.alphaTarget(0.3).restart();
        event.subject.fx = event.subject.x;
        event.subject.fy = event.subject.y;
      }
      function dragged(event) {
        event.subject.fx = event.x;
        event.subject.fy = event.y;
      }
      function dragended(event) {
        if (!event.active) sim.alphaTarget(0);
        event.subject.fx = null;
        event.subject.fy = null;
      }
      return d3.drag().on("start", dragstarted).on("drag", dragged).on("end", dragended);
    }

    return () => simulation.stop();
  }, [nodes, edges, route, onSelectAirport]);

  return (
    <div style={{ borderRadius: 12, background: "white", boxShadow: "var(--card-shadow)" }}>
      <svg ref={svgRef} width="100%" height="640" />
    </div>
  );
}
