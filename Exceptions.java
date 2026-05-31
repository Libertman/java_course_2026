// 1. String methods
public class StringCode {
    public static void main(String[] args) {
        String s = "   Hello, World!   ";

        System.out.println(s.length());

        String trimmed = s.trim();
        System.out.println(trimmed);

        System.out.println(trimmed.toLowerCase());
        System.out.println(trimmed.toUpperCase());

        System.out.println(trimmed.charAt(0));

        System.out.println(trimmed.substring(7));

        System.out.println(trimmed.contains("World"));

        System.out.println(trimmed.replace('o', '0'));

        String[] words = trimmed.split(", ");
        System.out.println(words[0]);

        System.out.println(trimmed.indexOf("or"));

        System.out.println("".isEmpty());
        System.out.println("   ".isBlank());
    }
}

// 2. StringJoiner
import java.util.StringJoiner;

public class StringJoinerDemo {
    public static void main(String[] args) {
        StringJoiner sj1 = new StringJoiner(", ");
        sj1.add("Apple").add("Banana").add("Orange");
        System.out.println(sj1);

        StringJoiner sj2 = new StringJoiner(", ", "[", "]");
        sj2.add("Red").add("Green").add("Blue");
        System.out.println(sj2);

        sj1.merge(sj2);
        System.out.println(sj1);
    }
}

// 3. Text Blocks (многострочные строки)
public class TextBlockDemo {
    public static void main(String[] args) {
        String json = """
        {
            "name": "John",
            "age": 30,
            "city": "New York"
        }
        """;
        System.out.println(json);

        String html = """
        <html>
            <body>
                <h1>Hello</h1>
            </body>
        </html>
        """;
        System.out.println(html);

        String sql = """
        SELECT id, name, email
        FROM users
        WHERE age > 18
        ORDER BY name
        """;
        System.out.println(sql);
    }
}