export default function LatexEditor() {
  return (
    <div className="card">
      <h3>LaTeX Editor</h3>
      <textarea style={{ width: "100%", minHeight: 240 }} defaultValue="% Latex content" />
    </div>
  );
}
