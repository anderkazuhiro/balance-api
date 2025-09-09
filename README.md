# balance-api
API de consulta de saldo com ingestão via SQS (Localstack) e persistência em Postgres.

## Como rodar
1) Suba as dependências:
```bash
docker compose up -d
export AWS_DEFAULT_REGION=sa-east-1
export AWS_ACCESS_KEY_ID=test
export AWS_SECRET_ACCESS_KEY=test
```

2) Rode a aplicação (Maven instalado):
```bash
mvn spring-boot:run
```

3) Teste o endpoint:
```bash
curl -s http://localhost:8080/balances/{accountId} | jq
```

## 🔄 Próximos Passos

1. Adicionar mais use cases
2. Implementar testes unitários
3. Adicionar validações de domínio
4. Implementar cache
5. Adicionar monitoramento
