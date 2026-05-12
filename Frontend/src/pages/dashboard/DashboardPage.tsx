import FileUploadBox from "../../components/upload/FileUploadBox";

export default function DashboardPage() {
  return (
    <div>
      <h2>Dashboard</h2>
      <p>Overview of credits, jobs and uploads.</p>
      <FileUploadBox />
    </div>
  );
}
