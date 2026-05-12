from fastapi import APIRouter
from app.schemas.ocr_schema import OcrRequest
from app.services.ocr_service import run_ocr

router = APIRouter()


@router.post("/ocr")
def ocr(request: OcrRequest) -> dict:
    result = run_ocr(request.file_path)
    return {
        "success": True,
        "result": result
    }
