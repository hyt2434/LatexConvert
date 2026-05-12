import { Link } from "react-router-dom";
import { AppRoutes } from "./routes/AppRoutes";

export default function App() {
  return (
    <div>
      <header className="container">
        <h1>LatexConverter SaaS</h1>
        <nav className="row">
          <Link to="/login">Login</Link>
          <Link to="/register">Register</Link>
          <Link to="/dashboard">Dashboard</Link>
          <Link to="/projects">Projects</Link>
          <Link to="/jobs">Jobs</Link>
          <Link to="/editor">Editor</Link>
          <Link to="/billing">Billing</Link>
          <Link to="/templates">Templates</Link>
          <Link to="/admin">Admin</Link>
        </nav>
      </header>
      <main className="container">
        <AppRoutes />
      </main>
    </div>
  );
}
