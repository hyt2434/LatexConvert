from pathlib import Path


def is_supported_file(file_path: str) -> bool:
    return Path(file_path).suffix.lower() in {".pdf", ".docx", ".png", ".jpg", ".jpeg"}
