import { Navigate } from "react-router-dom";
import { ReactNode } from "react";

type Props = {
  isAllowed: boolean;
  children: ReactNode;
};

export default function ProtectedRoute({ isAllowed, children }: Props) {
  if (!isAllowed) {
    return <Navigate to="/login" replace />;
  }
  return <>{children}</>;
}
