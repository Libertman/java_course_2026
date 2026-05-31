public class BufferBuilderDemo {
    public static void main(String[] args) {
        // StringBuilder
        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" World");
        System.out.println(sb);

        sb.insert(5, ",");
        System.out.println(sb);

        sb.replace(0, 5, "Hi");
        System.out.println(sb);

        sb.delete(2, 3);
        System.out.println(sb);

        sb.deleteCharAt(2);
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        System.out.println(sb.charAt(0));

        sb.setCharAt(0, 'D');
        System.out.println(sb);

        System.out.println(sb.substring(2, 6));

        System.out.println(sb.length());

        sb.setLength(5);
        System.out.println(sb);
    }
}

public class ConversionsDemo {
    public static void main(String[] args) {
        // String -> StringBuilder
        String str = "Hello";
        StringBuilder sb = new StringBuilder(str);

        // String -> StringBuffer
        StringBuffer sbf = new StringBuffer(str);

        // StringBuilder -> String
        String fromBuilder = sb.toString();

        // StringBuffer -> String
        String fromBuffer = sbf.toString();

        // StringBuilder -> StringBuffer
        StringBuffer fromBuilderToBuffer = new StringBuffer(sb.toString());

        // StringBuffer -> StringBuilder
        StringBuilder fromBufferToBuilder = new StringBuilder(sbf.toString());

        System.out.println("All conversions completed");
    }
}