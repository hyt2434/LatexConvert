import PricingCard from "../../components/billing/PricingCard";

export default function BillingPage() {
  return (
    <div>
      <h2>Billing</h2>
      <div className="row">
        <PricingCard title="Free" price="0 VND/month" credits="10 pages/month" />
        <PricingCard title="Basic" price="99,000 VND/month" credits="300 credits" />
      </div>
    </div>
  );
}
