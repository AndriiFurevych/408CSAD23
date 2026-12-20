---
mode: agent
description: Запуск усіх кроків з перевіркою
---
# /init

1. `/git-init`
2. `/create-project`
3. `/create-build`
4. `/create-actions`
5. `/check`

Повторний запуск /init безпечний: кожен крок перевіряє наявні файли і лише доповнює їх. Помилка будь-якого кроку перериває сценарій. Результати – у docs/ai-log.md.
