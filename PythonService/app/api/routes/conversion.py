from fastapi import APIRouter
from app.schemas.conversion_schema import ConvertRequest
from app.services.latex_renderer import render_latex

router = APIRouter()


@router.post("/convert")
def convert(request: ConvertRequest) -> dict:
    latex = render_latex({"title": request.job_id})
    return {
        "success": True,
        "message": "Conversion skeleton completed",
        "job_id": request.job_id,
        "latex": latex
    }
