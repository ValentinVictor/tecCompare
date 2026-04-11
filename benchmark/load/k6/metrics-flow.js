import http from 'k6/http';
import { check } from 'k6';

export const options = {
  vus: 2,
  iterations: 5,
};

export default function () {
  const baseUrl = __ENV.BASE_URL || 'http://localhost:8080';
  const health = http.get(`${baseUrl}/health`);
  check(health, { 'health ok': (r) => r.status === 200 });

  const payload = JSON.stringify({
    metricKey: `demo-${__ITER}`,
    metricName: 'Demo Metric',
    metricType: 'GAUGE',
    unit: 'ms'
  });

  const createRes = http.post(`${baseUrl}/metrics`, payload, {
    headers: { 'Content-Type': 'application/json' },
  });

  check(createRes, { 'metric created': (r) => r.status === 201 || r.status === 200 });
}
