package vol1.fundamentals;

/**
 * Section 3.3.1 — Integer Types
 * Thực hành: 4 kiểu số nguyên, hậu tố L, underscore, tràn số.
 */
public class IntegerTypes
{
    public static void main(String[] args)
    {
        // 4 kiểu nguyên — kích thước cố định (Portable)
        byte  b = 127;                      // 1 byte: -128 → 127
        short s = 32_767;                   // 2 bytes: -32768 → 32767
        int   i = 2_147_483_647;            // 4 bytes: ~±2.1 tỷ (mặc định)
        long  l = 8_000_000_000L;           // 8 bytes: cần hậu tố L khi > 2.1 tỷ

        System.out.println("byte:  " + b);
        System.out.println("short: " + s);
        System.out.println("int:   " + i);
        System.out.println("long:  " + l);

        // Underscore — chỉ cho người đọc, compiler bỏ đi
        int million = 1_000_000;
        System.out.println("million: " + million);

        // Hex, binary
        int hex = 0xCAFE;
        int bin = 0b1001;                   // = 9
        System.out.println("hex 0xCAFE = " + hex);
        System.out.println("bin 0b1001 = " + bin);

        // ⚠️ Bẫy octal — 0 đứng đầu = hệ 8
        int octal = 010;                    // KHÔNG phải 10! = 8
        System.out.println("octal 010 = " + octal + " (không phải 10!)");

        // ⚠️ Tràn số — quay vòng âm thầm, không lỗi!
        int max = Integer.MAX_VALUE;
        int overflow = max + 1;
        System.out.println("MAX_VALUE:     " + max);
        System.out.println("MAX_VALUE + 1: " + overflow + " ← quay vòng!");

        // Constants có sẵn
        System.out.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("Long.MAX_VALUE:    " + Long.MAX_VALUE);
    }
}