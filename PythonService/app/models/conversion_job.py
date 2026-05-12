from pydantic import BaseModel


class ConversionJob(BaseModel):
    job_id: str
    status: str
    input_file: str
    output_file: str | None = None
