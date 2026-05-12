type Props = {
  label: string;
  value: string | number;
};

export default function AdminStatsCard({ label, value }: Props) {
  return (
    <div className="card">
      <p>{label}</p>
      <h3>{value}</h3>
    </div>
  );
}
