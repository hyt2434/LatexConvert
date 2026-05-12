import { useState } from "react";

export function useUpload() {
  const [isUploading, setIsUploading] = useState(false);

  const upload = async () => {
    setIsUploading(true);
    await new Promise((resolve) => setTimeout(resolve, 500));
    setIsUploading(false);
  };

  return { isUploading, upload };
}
