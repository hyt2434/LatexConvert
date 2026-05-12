import LatexEditor from "../../components/editor/LatexEditor";

export default function EditorPage() {
  return (
    <div>
      <h2>Editor</h2>
      <p>Edit generated LaTeX and preview PDF.</p>
      <LatexEditor />
    </div>
  );
}
