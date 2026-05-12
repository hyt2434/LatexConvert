export function formatDate(value: string | Date): string {
  return new Date(value).toLocaleString();
}
