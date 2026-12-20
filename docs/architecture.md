# Архітектура агента build-engineer

| Рівень | Файли | Призначення |
|---|---|---|
| manifest | `.github/agents/build-engineer.agent.md` | роль, межі роботи, політика змін, Definition of Done |
| skills | `.github/skills/{project-scaffold,build-and-test,github-actions}/SKILL.md` | повторно використовувані інструкції |
| commands | `.github/prompts/*.prompt.md` | іменовані операції користувача |
| orchestrator | `.github/prompts/init.prompt.md` | `git-init → create-project → create-build → create-actions → check` |

Кроки передають результат через файлову систему: кожна command перевіряє файли попереднього кроку.
`/check` (`java scripts/Check.java`) нічого не змінює і повертає 0 лише тоді, коли пройдено всі пункти.
