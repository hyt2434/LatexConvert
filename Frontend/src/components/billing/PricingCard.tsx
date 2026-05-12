type Props = {
  title: string;
  price: string;
  credits: string;
};

export default function PricingCard({ title, price, credits }: Props) {
  return (
    <div className="card">
      <h3>{title}</h3>
      <p>{price}</p>
      <p>{credits}</p>
    </div>
  );
}
