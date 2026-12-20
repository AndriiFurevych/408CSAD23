---
mode: agent
description: Виклик skill github-actions.
---
# /create-actions

**Перед запуском:** успішно виконана попередня команда сценарію.

**Кроки:**
1. Застосувати skill `github-actions`.

**Результат:** `.github/workflows/ci.yml`.

**Контроль:** перевірки 1–3 skill github-actions.

**Повідомлення про помилку:** вказати рядок YAML з помилкою.

Можна запускати повторно – результат не зміниться.
