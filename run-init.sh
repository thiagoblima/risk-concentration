#!/bin/bash

# Script para inicializar a aplicação Risk Concentration
# Exporta variáveis de ambiente e inicia o Quarkus em modo dev

echo "🚀 Iniciando Risk Concentration..."

# Exportar variáveis de ambiente do .env
if [ -f .env ]; then
    echo "📦 Carregando variáveis de ambiente do .env..."
    export $(cat .env | grep -v '^#' | xargs)
else
    echo "⚠️  Arquivo .env não encontrado, usando valores padrão..."
fi

# Verificar se Docker está rodando
if ! docker info > /dev/null 2>&1; then
    echo "❌ Docker não está rodando. Por favor, inicie o Docker primeiro."
    exit 1
fi

# Verificar se containers estão rodando
echo "🐳 Verificando containers Docker..."
if ! docker ps | grep -q "risk-postgres"; then
    echo "📦 Subindo containers (Postgres, Kafka, Jaeger)..."
    docker-compose up -d
    echo "⏳ Aguardando containers iniciarem (10s)..."
    sleep 10
else
    echo "✅ Containers já estão rodando"
fi

# Rodar aplicação em modo dev
echo "🔥 Iniciando Quarkus em modo dev na porta ${QUARKUS_HTTP_PORT:-8082}..."
echo ""
echo "📍 Endpoints disponíveis:"
echo "   - API: http://localhost:${QUARKUS_HTTP_PORT:-8082}"
echo "   - Dev UI: http://localhost:${QUARKUS_HTTP_PORT:-8082}/q/dev/"
echo "   - Jaeger: http://localhost:16686"
echo "   - Kafka UI: http://localhost:8090"
echo ""

mvn quarkus:dev
