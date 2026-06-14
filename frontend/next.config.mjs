/** @type {import('next').NextConfig} */

// URL do backend Spring Boot. Em dev as chamadas a /api sao redirecionadas
// para ca, evitando CORS e mantendo o cliente usando caminhos relativos.
const BACKEND_URL = process.env.BACKEND_URL || "http://localhost:8080";

const nextConfig = {
  async rewrites() {
    return [
      {
        source: "/api/:path*",
        destination: `${BACKEND_URL}/api/:path*`,
      },
    ];
  },
};

export default nextConfig;
