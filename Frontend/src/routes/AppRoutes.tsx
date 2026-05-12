import { Navigate, Route, Routes } from "react-router-dom";
import LoginPage from "../pages/auth/LoginPage";
import RegisterPage from "../pages/auth/RegisterPage";
import DashboardPage from "../pages/dashboard/DashboardPage";
import ProjectListPage from "../pages/projects/ProjectListPage";
import JobListPage from "../pages/jobs/JobListPage";
import EditorPage from "../pages/editor/EditorPage";
import BillingPage from "../pages/billing/BillingPage";
import TemplateListPage from "../pages/templates/TemplateListPage";
import AdminDashboardPage from "../pages/admin/AdminDashboardPage";

export function AppRoutes() {
  return (
    <Routes>
      <Route path="/" element={<Navigate to="/dashboard" replace />} />
      <Route path="/login" element={<LoginPage />} />
      <Route path="/register" element={<RegisterPage />} />
      <Route path="/dashboard" element={<DashboardPage />} />
      <Route path="/projects" element={<ProjectListPage />} />
      <Route path="/jobs" element={<JobListPage />} />
      <Route path="/editor" element={<EditorPage />} />
      <Route path="/billing" element={<BillingPage />} />
      <Route path="/templates" element={<TemplateListPage />} />
      <Route path="/admin" element={<AdminDashboardPage />} />
      <Route path="*" element={<Navigate to="/dashboard" replace />} />
    </Routes>
  );
}
