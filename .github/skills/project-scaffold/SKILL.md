---
name: project-scaffold
description: Початкова структура проєкту (Java) з README і .gitignore.
---

# Призначення
Перший крок створення проєкту після git-init.

# Параметри
- мова: Java; назва: `hello`
- README: Фуревич Андрій Миколайович, КІ-408, варіант 23

# Створювані файли
- `pom.xml`
- `src/main/java/ua/lpnu/ki408/hello/App.java`
- `README.md`
- `.gitignore`
- `.gitignore` з рядками: `target/`, `*.class`, `.idea/`, `*.iml`, `.vscode/settings.json`

# Контроль результату
1. усі файли з переліку існують
2. `java -jar target/hello.jar` друкує `Hello, World!` (якщо потрібне складання – перевірка в build-and-test)
3. повторне застосування не змінює наявні файли

# Приклад
Користувач запускає /init; на кроці 2 з'являються файли каркаса.

# Сценарій помилки
Програма друкує інший текст (наприклад, `Hello world`) – перевірка не пройде; рядок має бути точно `Hello, World!`.
