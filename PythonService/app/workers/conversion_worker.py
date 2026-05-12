from app.services.latex_renderer import render_latex


def process_conversion_job(job_payload: dict) -> dict:
    latex_output = render_latex({"title": job_payload.get("job_id", "Job")})
    return {
        "success": True,
        "job_id": job_payload.get("job_id"),
        "status": "SUCCESS",
        "latex": latex_output
    }
