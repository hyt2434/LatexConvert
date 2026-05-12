import { ButtonHTMLAttributes } from "react";

type Props = ButtonHTMLAttributes<HTMLButtonElement>;

export default function Button({ children, ...props }: Props) {
  return (
    <button
      style={{
        padding: "10px 16px",
        borderRadius: 8,
        border: "1px solid #334155",
        background: "#0f172a",
        color: "#fff",
        cursor: "pointer"
      }}
      {...props}
    >
      {children}
    </button>
  );
}
