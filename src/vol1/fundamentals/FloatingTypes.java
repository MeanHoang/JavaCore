package vol1.fundamentals;

/**
 * Section 3.3.2 — Floating-Point Types
 * Thực hành: float vs double, hậu tố F, IEEE 754, NaN, Infinity, lỗi tiền.
 */
public class FloatingTypes
{
    public static void main(String[] args)
    {
        // double là mặc định — không cần hậu tố
        double pi = 3.141_592_653;
        float  piF = 3.14F;                // float PHẢI có F

        System.out.println("double pi: " + pi);
        System.out.println("float piF: " + piF + " ← chỉ 6-7 chữ số");

        // ⚠️ Lỗi kinh điển: 0.1 + 0.2
        // https://dzone.com/articles/never-use-float-and-double-for-monetary-calculatio
        System.out.println("\n--- IEEE 754 quirks ---");
        System.out.println("2.0 - 1.1 = " + (2.0 - 1.1) + " ← không phải 0.9!");
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2) + " ← không phải 0.3!");

        // Infinity và NaN — chỉ double/float có
        System.out.println("\n--- Special values ---");
        System.out.println("1.0 / 0   = " + (1.0 / 0));      // Infinity
        System.out.println("-1.0 / 0  = " + (-1.0 / 0));     // -Infinity
        System.out.println("0.0 / 0   = " + (0.0 / 0));      // NaN
        System.out.println("sqrt(-1)  = " + Math.sqrt(-1));   // NaN

        // ⚠️ NaN so sánh — bẫy
        double nan = 0.0 / 0;
        System.out.println("\nnan == NaN?    " + (nan == Double.NaN));      // false!
        System.out.println("isNaN(nan)?    " + Double.isNaN(nan));         // true ✅

        // Infinity vẫn tính được
        double inf = 1.0 / 0;
        System.out.println("\nInfinity + 100   = " + (inf + 100));         // Infinity
        System.out.println("Infinity - Infinity = " + (inf - inf));       // NaN
        System.out.println("Infinity / Infinity = " + (inf / inf));       // NaN

        // ⚠️ ĐỪNG dùng double cho tiền!
        System.out.println("\n--- Tiền: double vs int cent ---");
        double price = 2.0 - 1.1;
        System.out.println("double: 2.0 - 1.1 = " + price + " ← sai!");

        int priceCents = 200 - 110;
        System.out.println("int cent: 200 - 110 = " + priceCents + " cent = chính xác!");
    }
}
