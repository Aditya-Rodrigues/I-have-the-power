package org.example;

public final class Main {
    private Main() {}

    public static long naivePower(long base, int exp) {
        if (base == 0) return 0;
        if (exp == 0) return 1;
        return base * naivePower(base, exp - 1);
    }

    public static long unoptimizedDCPower(long base, int exp) {
        if (base == 0) return 0;
        if (exp == 0) return 1;
        if ((exp & 1) == 0) {
            return unoptimizedDCPower(base, exp / 2) * unoptimizedDCPower(base, exp / 2);
        } else {
            return base * unoptimizedDCPower(base, exp / 2) * unoptimizedDCPower(base, exp / 2);
        }
    }

    public static long optimizedDCPower(long base, int exp) {
        if (base == 0) return 0;
        if (exp == 0) return 1;
        long half = optimizedDCPower(base, exp / 2);
        if ((exp & 1) == 0) {
            return half * half;
        } else {
            return base * half * half;
        }
    }
}