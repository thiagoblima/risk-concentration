#!/bin/bash

# Script para limpar e reiniciar completamente o ambiente

echo "🧹 Limpando ambiente..."

# Parar e remover containers
echo "🛑 Parando containers..."
docker-compose down -v

# Remover volumes órfãos
echo "🗑️  Removendo volumes..."
docker volume prune -f

# Aguardar um pouco
sleep 2

# Subir containers novamente
echo "🚀 Subindo containers novamente..."
docker-compose up -d

# Aguardar containers iniciarem
echo "⏳ Aguardando containers iniciarem (15s)..."
sleep 15

# Verificar se Postgres está pronto
echo "🔍 Verificando Postgres..."
docker exec risk-postgres pg_isready -U risk_user

# Verificar banco de dados
echo "📊 Verificando banco de dados..."
docker exec risk-postgres psql -U risk_user -d risk_db -c "\dt"

echo ""
echo "✅ Ambiente limpo e pronto!"
echo ""
echo "Agora você pode rodar a aplicação:"
echo "  ./run-init.sh"
echo ""
