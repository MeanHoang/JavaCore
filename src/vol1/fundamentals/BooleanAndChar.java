package vol1.fundamentals;

/**
 * Section 3.3.3-3.3.5 — char, Unicode, boolean
 * Thực hành: char vs String, emoji cần 2 char, boolean không có truthy/falsy.
 */
public class BooleanAndChar
{
    public static void main(String[] args)
    {
        // char — 1 ký tự, dùng nháy đơn (khác String dùng nháy kép)
        char letter = 'A';
        char digit = '9';
        char unicode = '\u00E9';            // é
        System.out.println("char: " + letter + ", " + digit + ", " + unicode);

        // char có giá trị số (Unicode code point)
        System.out.println("'A' as int: " + (int) letter);    // 65

        // ⚠️ Emoji cần 2 char — giống JS "🍺".length === 2
        String beer = "🍺";
        System.out.println("beer length: " + beer.length());          // 2 (code units)
        System.out.println("beer codePointCount: "
            + beer.codePointCount(0, beer.length()));                 // 1 (ký tự thật)

        // Sách khuyên: luôn dùng String, đừng xử lý char đơn lẻ

        // boolean — CHỈ true/false, KHÔNG có truthy/falsy
        boolean done = false;
        boolean isVip = true;
        System.out.println("\ndone: " + done);
        System.out.println("isVip: " + isVip);

        // ⚠️ Những thứ JS cho phép nhưng Java KHÔNG:
        // if (0) { }           // ❌ compile error — int không phải boolean
        // if ("") { }          // ❌ compile error — String không phải boolean
        // if (null) { }        // ❌ compile error

        // Java bắt buộc biểu thức boolean rõ ràng:
        int x = 0;
        if (x == 0)                         // ✅ phải viết == rõ ràng
        {
            System.out.println("x is zero (phải viết x == 0, không phải if (x))");
        }
    }
}
