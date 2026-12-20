---
name: github-actions
description: Створення ci.yml з матрицею ОС; workflow запускає лише скрипти збірки.
---

# Призначення
Після того як `ci.sh` і `ci.bat` працюють локально.

# Параметри
Робочі скрипти збірки.

# Створювані файли
`.github/workflows/ci.yml`:
- `on`: push і pull_request у `develop`, `master`;
- одна job `build-test`, `strategy.matrix.os: [ubuntu-latest, windows-latest, macos-latest]`, `fail-fast: false`;
- кроки: `actions/checkout@v4`; середовище – actions/setup-java@v4 (distribution temurin, java-version 17, cache maven); запуск `bash ./ci.sh` (Linux/macOS) або `.\ci.bat` (Windows) за умовою `runner.os`;
- `actions/upload-artifact@v4` з виконуваним файлом hello; `permissions: contents: read`; без секретів.

# Контроль результату
1. YAML коректний
2. є всі три ОС
3. немає власних команд складання – лише виклик скриптів
4. у GitHub Actions усі job зелені

# Приклад
Після /create-actions файл ci.yml з'являється і проходить check.

# Сценарій помилки
Workflow не запускається – неправильні назви гілок у `on:`.
