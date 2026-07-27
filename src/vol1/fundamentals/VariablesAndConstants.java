package vol1.fundamentals;

/**
 * Section 3.4 — Variables and Constants
 * Thực hành: khai báo biến, final, var, enum.
 */
public class VariablesAndConstants
{
    // static final = class constant — dùng được ở mọi method
    public static final double CM_PER_INCH = 2.54;

    // enum — tập giá trị cố định, type-safe
    enum Size { SMALL, MEDIUM, LARGE, EXTRA_LARGE }

    public static void main(String[] args)
    {
        // --- 3.4.1 Khai báo biến: kiểu TRƯỚC, tên SAU ---
        double salary;
        int vacationDays;

        // ⚠️ Phải gán giá trị trước khi dùng (khác JS: undefined)
        // System.out.println(salary);    // ❌ compile error: not initialized
        salary = 65_000.0;
        vacationDays = 12;
        System.out.println("salary: " + salary);
        System.out.println("vacation: " + vacationDays);

        // Khai báo + gán cùng lúc (khuyên dùng)
        int age = 25;
        System.out.println("age: " + age);

        // --- 3.4.2 var — suy luận kiểu (Java 10+) ---
        var greeting = "Hello";            // compiler biết đây là String
        var count = 42;                    // compiler biết đây là int
        var pi = 3.14;                     // compiler biết đây là double
        System.out.println("\nvar greeting: " + greeting + " (type: String)");
        System.out.println("var count: " + count + " (type: int)");
        System.out.println("var pi: " + pi + " (type: double)");

        // ⚠️ var KHÁC var JS!
        // JS var: function-scoped, hoisted, gán lại + đổi kiểu thoải mái
        // Java var: chỉ là bỏ viết kiểu, compiler TỰ SUY LUẬN — vẫn static typed!
        // count = "hello";               // ❌ compile error — count đã là int

        // --- 3.4.3 Constants: final ---
        final double CM_PER_FOOT = 30.48; // gán 1 lần, không đổi được
        // CM_PER_FOOT = 31.0;            // ❌ compile error: cannot assign to final

        // Class constant — dùng tên class truy cập
        double paperWidth = 8.5;
        System.out.println("\nPaper width in cm: " + paperWidth * CM_PER_INCH);

        // --- 3.4.4 Enum ---
        Size shirtSize = Size.MEDIUM;
        System.out.println("\nShirt size: " + shirtSize);

        // ⚠️ Type-safe — không gán bậy được:
        // shirtSize = 2;                 // ❌ compile error — int không phải Size
        // shirtSize = "LARGE";           // ❌ compile error — String không phải Size
        shirtSize = Size.LARGE;           // ✅ chỉ nhận giá trị trong enum
        System.out.println("Changed to: " + shirtSize);
    }
}
