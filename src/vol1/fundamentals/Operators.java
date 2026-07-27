package vol1.fundamentals;

/**
 * Section 3.5 — Operators
 * Thực hành: phép chia nguyên, Math, cast, switch expression.
 */
public class Operators
{
    public static void main(String[] args)
    {
        // --- 3.5.1 Arithmetic ---
        // ⚠️ BẪY LỚN: phép chia nguyên — khác JS hoàn toàn!
        System.out.println("--- Integer vs Float Division ---");
        System.out.println("15 / 2   = " + (15 / 2));       // 7 ← Java cắt phần thập phân!
        System.out.println("15.0 / 2 = " + (15.0 / 2));     // 7.5 ← 1 vế là double → chia thực
        System.out.println("15 % 2   = " + (15 % 2));       // 1 (dư)
        // JS: 15 / 2 = 7.5 (luôn float) — khác nhau!

        // % với số âm — bẫy
        System.out.println("-7 % 2   = " + (-7 % 2));       // -1 ← dấu theo số bị chia
        System.out.println("floorMod = " + Math.floorMod(-7, 2));  // 1 ← luôn >= 0

        // Integer division by 0 vs floating division by 0
        // System.out.println(15 / 0);     // ❌ ArithmeticException!
        System.out.println("15.0 / 0 = " + (15.0 / 0));     // Infinity (không lỗi)

        // --- Safe arithmetic — tránh tràn số âm thầm ---
        System.out.println("\n--- Safe Arithmetic ---");
        System.out.println("1B * 3 (unsafe) = " + (1_000_000_000 * 3));  // -1294967296 ← sai!
        try {
            System.out.println("1B * 3 (safe)   = " + Math.multiplyExact(1_000_000_000, 3));
        } catch (ArithmeticException e) {
            System.out.println("1B * 3 (safe)   = CAUGHT: " + e.getMessage());  // nổ thay vì sai âm thầm
        }

        // --- 3.5.2 Math functions ---
        System.out.println("\n--- Math ---");
        System.out.println("sqrt(16)     = " + Math.sqrt(16));        // 4.0
        System.out.println("pow(2, 10)   = " + Math.pow(2, 10));      // 1024.0
        System.out.println("clamp(-5, 0, 10) = " + Math.clamp(-5, 0, 10));  // 0 (Java 21)
        System.out.println("clamp(7, 0, 10)  = " + Math.clamp(7, 0, 10));   // 7
        System.out.println("PI = " + Math.PI);

        // --- 3.5.3-3.5.4 Conversions & Casts ---
        System.out.println("\n--- Type Conversion & Cast ---");

        // Auto-widening: nhỏ → lớn, tự động
        int i = 42;
        double d = i;          // int → double tự động, không mất gì
        System.out.println("int → double: " + i + " → " + d);

        // ⚠️ Precision loss: int → float
        int big = 123_456_789;
        float f = big;         // mất chính xác!
        System.out.println("int → float:  " + big + " → " + f);  // 1.23456792E8

        // Cast: lớn → nhỏ, phải ép thủ công
        double x = 9.997;
        int nx1 = (int) x;                    // 9 ← cắt phần thập phân (truncate)
        int nx2 = (int) Math.round(x);        // 10 ← làm tròn rồi cast
        System.out.println("(int) 9.997       = " + nx1 + " ← truncate!");
        System.out.println("(int) round(9.997) = " + nx2 + " ← round");

        // ⚠️ Cast tràn — âm thầm sai
        System.out.println("(byte) 300 = " + (byte) 300);  // 44 ← vượt byte, cắt bit

        // ❌ boolean không cast được sang số (khác JS truthy/falsy)
        // int boolToInt = (int) true;    // compile error!
        boolean flag = true;
        int boolToInt = flag ? 1 : 0;     // ✅ cách Java
        System.out.println("boolean → int: " + boolToInt);

        // --- 3.5.5-3.5.6 Assignment & Increment ---
        System.out.println("\n--- Assignment & Increment ---");
        int a = 10;
        a += 3;           // = a + 3 = 13
        System.out.println("a += 3: " + a);

        // ⚠️ Bẫy: compound assignment tự cast
        // a += 3.5;      // = (int)(a + 3.5) = 16, không phải 16.5!

        // prefix vs postfix
        int m = 7, n = 7;
        int r1 = 2 * ++m;     // m tăng TRƯỚC: m=8, r1=16
        int r2 = 2 * n++;     // n tăng SAU:   r2=14 (dùng n=7), rồi n=8
        System.out.println("2 * ++m = " + r1 + " (m=" + m + ")");
        System.out.println("2 * n++ = " + r2 + " (n=" + n + ")");

        // --- 3.5.7 Relational & boolean ---
        System.out.println("\n--- Relational ---");
        System.out.println("3 == 7: " + (3 == 7));    // false
        System.out.println("3 != 7: " + (3 != 7));    // true
        // ⚠️ Java không có === (không cần — vì strongly typed, == đủ cho primitive)
        // Nhưng == với OBJECT là bẫy (so địa chỉ, không so giá trị) → Chapter 3.6 String

        // Short-circuit — giống JS
        int zero = 0;
        if (zero != 0 && 1 / zero > 0) {  // 1/zero KHÔNG chạy vì vế trái false
            System.out.println("won't reach");
        }
        System.out.println("Short-circuit: no division by zero!");

        // --- 3.5.8-3.5.9 Ternary & Switch Expression ---
        System.out.println("\n--- Ternary & Switch ---");
        int score = 85;
        String grade = score >= 90 ? "A" : "B";
        System.out.println("score " + score + " → " + grade);

        // Switch expression (Java 14+) — gọn hơn JS switch
        int seasonCode = 2;
        String season = switch (seasonCode)
        {
            case 0 -> "Spring";
            case 1 -> "Summer";
            case 2 -> "Fall";
            case 3 -> "Winter";
            default -> "???";
        };
        System.out.println("Season " + seasonCode + " = " + season);
        // Khác JS: dùng → (arrow), KHÔNG cần break, và là EXPRESSION (trả về giá trị)
    }
}
