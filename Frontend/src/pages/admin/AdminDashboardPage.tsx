import AdminStatsCard from "../../components/admin/AdminStatsCard";

export default function AdminDashboardPage() {
  return (
    <div>
      <h2>Admin Dashboard</h2>
      <div className="row">
        <AdminStatsCard label="Total Users" value={0} />
        <AdminStatsCard label="Total Jobs" value={0} />
      </div>
    </div>
  );
}
