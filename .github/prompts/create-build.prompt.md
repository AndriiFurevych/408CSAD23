---
mode: agent
description: Виклик skill build-and-test і запуск збірки.
---
# /create-build

**Перед запуском:** успішно виконана попередня команда сценарію.

**Кроки:**
1. Застосувати skill `build-and-test`.
2. Запустити `ci.sh` (Windows: `ci.bat`).

**Результат:** `src/main/java/ua/lpnu/ki408/hello/Calculator.java`, `src/test/java/ua/lpnu/ki408/hello/CalculatorTest.java`, `ci.sh`, `ci.bat`.

**Контроль:** скрипт збірки – код 0, BasicAddition passed.

**Повідомлення про помилку:** показати вивід компілятора/тестів і зупинитися.

Можна запускати повторно – результат не зміниться.
