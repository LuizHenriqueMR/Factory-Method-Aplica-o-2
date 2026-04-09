# Aplicação 2 - Factory Method com OCP

Projeto em Java que reaproveita a estrutura da Aplicação 1 e adiciona um novo canal de notificação: **WhatsApp**.

## O que foi demonstrado
O novo canal foi incluído por meio das classes:
- `WhatsAppNotificacao`
- `WhatsAppNotificacaoFactory`

Sem alterar as classes já existentes, o projeto respeita o **Princípio do Aberto/Fechado (OCP)**.

## Canais implementados
- E-mail
- SMS
- Push Notification
- WhatsApp

## Como executar
```bash
mvn compile
mvn exec:java -Dexec.mainClass="app.Main"
```

Ou compile manualmente:
```bash
javac -d out src/main/java/notificacoes/*.java src/main/java/app/Main.java
java -cp out app.Main
```

## Link do repositório
Preencher após publicar no GitHub: **COLE_AQUI_O_LINK_DO_REPOSITORIO_DA_APLICACAO_2**
