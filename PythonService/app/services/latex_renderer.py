def render_latex(document_json: dict) -> str:
    section_title = document_json.get("title", "Generated Document")
    return (
        "\\documentclass{article}\n"
        "\\begin{document}\n"
        f"\\section*{{{section_title}}}\n"
        "Starter LaTeX output.\n"
        "\\end{document}\n"
    )
