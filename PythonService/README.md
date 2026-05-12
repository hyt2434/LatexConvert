# PythonService

FastAPI service for OCR/document parsing skeleton.

## Run locally

```bash
pip install -r requirements.txt
uvicorn app.main:app --reload --port 8000
```

## Health endpoint

- `GET http://localhost:8000/health`
