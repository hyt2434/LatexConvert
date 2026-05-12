from pydantic import BaseModel


class OcrRequest(BaseModel):
    file_path: str


class OcrResponse(BaseModel):
    success: bool
    content: str
