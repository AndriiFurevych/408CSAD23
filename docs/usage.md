# Використання

1. Відкрити репозиторій у VS Code, Copilot Chat у режимі Agent.
2. Запустити `.github/prompts/init.prompt.md` або окремі команди.
3. Локально: `./ci.sh` (Linux/macOS) чи `ci.bat` (Windows), далі `java scripts/Check.java`.
4. CI: `.github/workflows/ci.yml` запускається на push і pull request до `develop` та `master`
   на ubuntu-latest, windows-latest і macos-latest (JDK 17 Temurin, кеш Maven).
