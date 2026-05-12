from pydantic import BaseModel


class ConvertRequest(BaseModel):
    job_id: str
    input_file: str


class ConvertResponse(BaseModel):
    success: bool
    message: str
    latex: str
