package com.facetec.sdk;

import java.util.Locale;

final class am extends Exception {

    /* renamed from: c  reason: collision with root package name */
    public static int f9708c;

    /* renamed from: e  reason: collision with root package name */
    public static int f9709e;

    public enum c {
        UNKNOWN(0),
        PERMISSION_DENIED(1),
        OPEN_TIMEOUT(2),
        LOCK_OPEN_TIMEOUT(3),
        CLOSE_ERROR(4),
        FRONT_FACING_NOT_FOUND(5),
        NO_OUTPUT_SIZES(6),
        ACCESS_ERROR(7);
        

        /* renamed from: f  reason: collision with root package name */
        final int f9718f;

        private c(int i6) {
            this.f9718f = i6;
        }
    }

    public am(c cVar) {
        this(cVar, "");
    }

    public static int c() {
        int i6 = f9709e;
        int i9 = i6 % 5455925;
        f9709e = i6 + 1;
        if (i9 != 0) {
            return f9708c;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f9708c = freeMemory;
        return freeMemory;
    }

    private static String e(c cVar, String str) {
        Locale locale = Locale.US;
        String g5 = A1.c.g(cVar.f9718f, "Camera error (", ")");
        if (str.isEmpty()) {
            return g5;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(g5);
        sb.append(": ");
        sb.append(str);
        return sb.toString();
    }

    public am(c cVar, String str) {
        super(e(cVar, str));
    }

    public am(Throwable th) {
        super(e(c.UNKNOWN, ""), th);
    }

    public am(c cVar, Throwable th) {
        super(e(cVar, ""), th);
    }
}
