from fastapi import FastAPI
from app.api.routes.health import router as health_router
from app.api.routes.ocr import router as ocr_router
from app.api.routes.conversion import router as conversion_router
from app.core.logging import setup_logging

setup_logging()

app = FastAPI(title="LatexConverter SaaS PythonService", version="0.1.0")

app.include_router(health_router)
app.include_router(ocr_router)
app.include_router(conversion_router)
