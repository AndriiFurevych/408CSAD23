# Журнал взаємодії з AI

| № | Запит / дія | Результат, помилка | Рішення |
|---|---|---|---|
| 1 | Створити manifest, три skills і шість commands для Java/Maven/JUnit | Файли створено; `/init` викликає команди в порядку git-init → create-project → create-build → create-actions → check | Прийняти |
| 2 | `/git-init`, `/create-project`, `/create-build`: pom.xml, App, Calculator, CalculatorTest, ci.sh / ci.bat | Файли створено; `git check-ignore target/` повертає `target/` | Прийняти |
| 3 | Запустити `./ci.sh` у середовищі агента | `mvn verify` не завантажив плагіни й junit-jupiter з Maven Central (HTTP 403 у мережі середовища) | Не змінювати pom.xml: у середовищі перевірено лише компіляцію `javac` і логіку тестів; повне складання — на робочій машині та в GitHub Actions |
| 4 | `/check` (`java scripts/Check.java`) | Кирилиця у виводі замінена на `?` (кодування консолі за замовчуванням) | Вивід Check.java примусово в UTF-8; інструкцію додано в skill build-and-test |
| 5 | Повторно `/check` без складання | Структура PASS; FAIL: немає `target/hello.jar` і звіту surefire — складання ще не виконано | Очікувано; після `ci.sh` перевірка має пройти повністю |
| 6 | Матриця з трьох ОС і `upload-artifact@v4` з однаковою назвою `hello` | У v4 назва артефакту має бути унікальною в межах запуску — друга job не змогла б завантажити файл | Назва `hello-${{ runner.os }}` |
| 7 | Підготувати коміти для Windows-машини | Git у Windows не зберігає біт виконання — на ubuntu/macOS `./ci.sh` не запустився б; крім того, `.bat` із кирилицею cmd.exe читає в кодовій сторінці OEM | `git update-index --chmod=+x ci.sh`, `.gitattributes` (eol для .sh/.bat), коментар у ci.bat латиницею |
