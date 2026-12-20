import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Команда /check: перевіряє структуру агента, проєкту, workflow і результати збірки.
 * Нічого не змінює. Код виходу 0 лише тоді, коли пройдено всі перевірки.
 * Запуск з кореня репозиторію: java scripts/Check.java
 */
public class Check {
    static final Path ROOT = Path.of("").toAbsolutePath();
    static final List<String> failed = new ArrayList<>();

    static void report(boolean ok, String text) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + text);
        if (!ok) failed.add(text);
    }

    static String read(String rel) {
        try {
            Path p = ROOT.resolve(rel);
            return Files.exists(p) ? Files.readString(p, StandardCharsets.UTF_8) : "";
        } catch (IOException e) {
            return "";
        }
    }

    static boolean exists(String rel) {
        return Files.exists(ROOT.resolve(rel));
    }

    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        // 1. агент: manifest, skills, commands
        report(exists(".github/agents/build-engineer.agent.md"), "manifest build-engineer.agent.md існує");
        for (String s : new String[] {"project-scaffold", "build-and-test", "github-actions"})
            report(exists(".github/skills/" + s + "/SKILL.md"), "skill " + s + " існує");
        for (String c : new String[] {"git-init", "create-project", "create-build", "create-actions", "check", "init"})
            report(exists(".github/prompts/" + c + ".prompt.md"), "command " + c + " існує");
        String init = read(".github/prompts/init.prompt.md");
        int prev = -1; boolean ordered = true;
        for (String c : new String[] {"/git-init", "/create-project", "/create-build", "/create-actions", "/check"}) {
            int i = init.indexOf(c);
            if (i <= prev) ordered = false;
            prev = i;
        }
        report(ordered, "init викликає commands у правильному порядку");

        // 2. файли проєкту
        String[] files = {"pom.xml", "src/main/java/ua/lpnu/ki408/hello/App.java",
            "src/main/java/ua/lpnu/ki408/hello/Calculator.java",
            "src/test/java/ua/lpnu/ki408/hello/CalculatorTest.java", "ci.sh", "ci.bat", "README.md",
            ".gitignore", "docs/architecture.md", "docs/usage.md", "docs/ai-log.md"};
        for (String f : files) report(exists(f), f + " існує");
        String pom = read("pom.xml");
        report(pom.contains("<finalName>hello</finalName>"), "pom.xml: finalName hello");
        report(pom.contains("<mainClass>ua.lpnu.ki408.hello.App</mainClass>"), "pom.xml: mainClass App");
        report(pom.contains("junit-jupiter"), "pom.xml: залежність junit-jupiter");
        report(read("src/test/java/ua/lpnu/ki408/hello/CalculatorTest.java").contains("void BasicAddition()"),
            "тест BasicAddition знайдено");
        String app = read("src/main/java/ua/lpnu/ki408/hello/App.java");
        report(app.contains("\"Hello, World!\""), "App друкує рядок Hello, World!");
        report(read("README.md").contains("Фуревич Андрій Миколайович, КІ-408, варіант 23"),
            "README: ПІБ, група, варіант");

        // 3. .gitignore
        List<String> gi = List.of(read(".gitignore").split("\\R"));
        report(gi.contains("target/"), ".gitignore містить target/");
        report(gi.contains("*.class"), ".gitignore містить *.class");

        // 4. workflow
        String wf = read(".github/workflows/ci.yml");
        report(!wf.isEmpty(), "ci.yml існує");
        for (String os : new String[] {"ubuntu-latest", "windows-latest", "macos-latest"})
            report(wf.contains(os), "ci.yml містить " + os);
        report(wf.contains("ci.sh") && wf.contains("ci.bat"), "ci.yml запускає ci.sh та ci.bat");
        boolean ownBuild = false;
        for (String line : wf.split("\\R")) {
            String t = line.trim();
            if (t.startsWith("run:") && (t.contains("mvn") || t.contains("javac") || t.contains("gradle")))
                ownBuild = true;
        }
        report(!ownBuild, "ci.yml не містить власних команд складання");
        report(!wf.toLowerCase().contains("secrets."), "ci.yml без secrets");

        // 5. результати збірки (після ci.sh / ci.bat)
        report(exists("target/hello.jar"), "target/hello.jar створено");
        String rep = read("target/surefire-reports/TEST-ua.lpnu.ki408.hello.CalculatorTest.xml");
        boolean basic = rep.contains("name=\"BasicAddition\"");
        boolean clean = rep.contains("failures=\"0\"") && rep.contains("errors=\"0\"");
        report(basic && clean, "звіт surefire: BasicAddition passed, 0 failures, 0 errors");

        // 6. git ігнорує target/
        boolean ignored;
        try {
            Process p = new ProcessBuilder("git", "check-ignore", "-q", "target/").directory(ROOT.toFile())
                .redirectErrorStream(true).start();
            ignored = p.waitFor() == 0;
        } catch (IOException e) {
            ignored = false;
        }
        report(ignored, "git check-ignore: target/ ігнорується");

        System.out.println();
        if (failed.isEmpty()) {
            System.out.println("ALL CHECKS PASSED");
        } else {
            System.out.println(failed.size() + " CHECK(S) FAILED");
            System.exit(1);
        }
    }
}
