type HealthResponse = {
  status: string;
  service: string;
};

async function getHealth(): Promise<HealthResponse> {
  const apiBaseUrl =
    process.env.API_BASE_URL ?? "http://localhost:8080";

  const response = await fetch(`${apiBaseUrl}/api/health`, {
    cache: "no-store",
  });

  if (!response.ok) {
    throw new Error(`Health API 호출 실패: ${response.status}`);
  }

  return response.json();
}

export default async function Home() {
  const health = await getHealth();

  return (
    <main className="flex min-h-screen items-center justify-center bg-slate-950 text-white">
      <section className="w-full max-w-md rounded-2xl border border-slate-800 bg-slate-900 p-8 shadow-xl">
        <p className="text-sm font-medium text-emerald-400">
          Chat App
        </p>

        <h1 className="mt-2 text-3xl font-bold">
          개발 환경 연결 완료
        </h1>

        <dl className="mt-8 space-y-4">
          <div className="flex justify-between">
            <dt className="text-slate-400">서비스</dt>
            <dd>{health.service}</dd>
          </div>

          <div className="flex justify-between">
            <dt className="text-slate-400">상태</dt>
            <dd className="font-semibold text-emerald-400">
              {health.status}
            </dd>
          </div>
        </dl>
      </section>
    </main>
  );
}