---
mode: agent
description: Git: репозиторій, .gitignore, статус.
---
# /git-init

**Перед запуском:** немає.

**Кроки:**
1. Якщо `.git` немає – `git init -b develop`, інакше нічого не змінювати.
2. Доповнити `.gitignore` рядками: `target/`, `*.class`, `.idea/`, `*.iml`, `.vscode/settings.json`.
3. Показати `git status --short --branch`.

**Результат:** `.gitignore`.

**Контроль:** git status без помилок, .gitignore повний.

**Повідомлення про помилку:** репозиторій недоступний – зупинка.

Можна запускати повторно – результат не зміниться.
