# 408CSAD23 — Hello World (Java 17, Maven, JUnit 5)

Лабораторна робота №1 з дисципліни «Автоматизоване проєктування комп'ютерних систем».

Фуревич Андрій Миколайович, КІ-408, варіант 23

Проєкт створено AI-агентом `build-engineer` (`.github/agents/build-engineer.agent.md`).

## Запуск агента

У VS Code (Copilot Chat, режим Agent) виконати orchestrator-команду `/init`
(`.github/prompts/init.prompt.md`): `git-init → create-project → create-build → create-actions → check`.

## Складання та запуск

```bash
./ci.sh                    # Linux / macOS
ci.bat                     # Windows
java scripts/Check.java    # перевірка, код 0 = ALL CHECKS PASSED
java -jar target/hello.jar # Hello, World!
```

Потрібно: JDK 17+, Maven 3.9+.
