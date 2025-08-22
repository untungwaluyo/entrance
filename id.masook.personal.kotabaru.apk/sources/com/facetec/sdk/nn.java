package com.facetec.sdk;

import java.util.concurrent.TimeUnit;

public final class nn {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12005a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f12006b;

    /* renamed from: c  reason: collision with root package name */
    private final int f12007c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f12008d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f12009e;

    /* renamed from: f  reason: collision with root package name */
    private final int f12010f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f12011g;

    /* renamed from: h  reason: collision with root package name */
    private final int f12012h;

    /* renamed from: i  reason: collision with root package name */
    private final int f12013i;
    private final boolean j;

    /* renamed from: k  reason: collision with root package name */
    private String f12014k;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f12015m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f12016n;

    public static final class c {

        /* renamed from: f  reason: collision with root package name */
        public static int f12017f;

        /* renamed from: g  reason: collision with root package name */
        public static int f12018g;

        /* renamed from: a  reason: collision with root package name */
        boolean f12019a;

        /* renamed from: b  reason: collision with root package name */
        int f12020b = -1;

        /* renamed from: c  reason: collision with root package name */
        int f12021c = -1;

        /* renamed from: d  reason: collision with root package name */
        boolean f12022d;

        /* renamed from: e  reason: collision with root package name */
        int f12023e = -1;

        /* renamed from: h  reason: collision with root package name */
        boolean f12024h;

        /* renamed from: i  reason: collision with root package name */
        boolean f12025i;
        boolean j;

        public static int d() {
            int i6 = f12018g;
            int i9 = i6 % 7234750;
            f12018g = i6 + 1;
            if (i9 != 0) {
                return f12017f;
            }
            int maxMemory = (int) Runtime.getRuntime().maxMemory();
            f12017f = maxMemory;
            return maxMemory;
        }

        public final nn e() {
            return new nn(this);
        }
    }

    static {
        int i6;
        c cVar = new c();
        cVar.f12019a = true;
        cVar.e();
        c cVar2 = new c();
        cVar2.j = true;
        long seconds = TimeUnit.SECONDS.toSeconds(2147483647L);
        if (seconds > 2147483647L) {
            i6 = Integer.MAX_VALUE;
        } else {
            i6 = (int) seconds;
        }
        cVar2.f12023e = i6;
        cVar2.e();
    }

    private nn(boolean z9, boolean z10, int i6, int i9, boolean z11, boolean z12, boolean z13, int i10, int i11, boolean z14, boolean z15, boolean z16, String str) {
        this.f12008d = z9;
        this.f12009e = z10;
        this.f12007c = i6;
        this.f12010f = i9;
        this.j = z11;
        this.f12011g = z12;
        this.f12005a = z13;
        this.f12013i = i10;
        this.f12012h = i11;
        this.f12006b = z14;
        this.f12015m = z15;
        this.f12016n = z16;
        this.f12014k = str;
    }

    public final boolean a() {
        return this.f12009e;
    }

    public final boolean b() {
        return this.f12011g;
    }

    public final int c() {
        return this.f12007c;
    }

    public final boolean d() {
        return this.f12008d;
    }

    public final boolean e() {
        return this.j;
    }

    public final int g() {
        return this.f12013i;
    }

    public final int i() {
        return this.f12012h;
    }

    public final String toString() {
        String str;
        String str2 = this.f12014k;
        if (str2 != null) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f12008d) {
            sb.append("no-cache, ");
        }
        if (this.f12009e) {
            sb.append("no-store, ");
        }
        if (this.f12007c != -1) {
            sb.append("max-age=");
            sb.append(this.f12007c);
            sb.append(", ");
        }
        if (this.f12010f != -1) {
            sb.append("s-maxage=");
            sb.append(this.f12010f);
            sb.append(", ");
        }
        if (this.j) {
            sb.append("private, ");
        }
        if (this.f12011g) {
            sb.append("public, ");
        }
        if (this.f12005a) {
            sb.append("must-revalidate, ");
        }
        if (this.f12013i != -1) {
            sb.append("max-stale=");
            sb.append(this.f12013i);
            sb.append(", ");
        }
        if (this.f12012h != -1) {
            sb.append("min-fresh=");
            sb.append(this.f12012h);
            sb.append(", ");
        }
        if (this.f12006b) {
            sb.append("only-if-cached, ");
        }
        if (this.f12015m) {
            sb.append("no-transform, ");
        }
        if (this.f12016n) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            str = "";
        } else {
            sb.delete(sb.length() - 2, sb.length());
            str = sb.toString();
        }
        this.f12014k = str;
        return str;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0042  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.facetec.sdk.nn d(com.facetec.sdk.od r22) {
        /*
            r0 = r22
            int r1 = r22.a()
            r6 = 0
            r7 = 1
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = -1
            r12 = -1
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = -1
            r17 = -1
            r18 = 0
            r19 = 0
            r20 = 0
        L_0x001a:
            if (r6 >= r1) goto L_0x0137
            java.lang.String r2 = r0.d(r6)
            java.lang.String r5 = r0.c(r6)
            java.lang.String r3 = "Cache-Control"
            boolean r3 = r2.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0032
            if (r8 == 0) goto L_0x0030
        L_0x002e:
            r7 = 0
            goto L_0x003b
        L_0x0030:
            r8 = r5
            goto L_0x003b
        L_0x0032:
            java.lang.String r3 = "Pragma"
            boolean r2 = r2.equalsIgnoreCase(r3)
            if (r2 == 0) goto L_0x0130
            goto L_0x002e
        L_0x003b:
            r2 = 0
        L_0x003c:
            int r3 = r5.length()
            if (r2 >= r3) goto L_0x0130
            java.lang.String r3 = "=,;"
            int r3 = com.facetec.sdk.pm.a(r5, r2, r3)
            java.lang.String r2 = r5.substring(r2, r3)
            java.lang.String r2 = r2.trim()
            int r4 = r5.length()
            if (r3 == r4) goto L_0x0066
            char r4 = r5.charAt(r3)
            r0 = 44
            if (r4 == r0) goto L_0x0066
            char r0 = r5.charAt(r3)
            r4 = 59
            if (r0 != r4) goto L_0x0068
        L_0x0066:
            r4 = 1
            goto L_0x009b
        L_0x0068:
            int r3 = r3 + 1
            int r0 = com.facetec.sdk.pm.e(r5, r3)
            int r3 = r5.length()
            if (r0 >= r3) goto L_0x008b
            char r3 = r5.charAt(r0)
            r4 = 34
            if (r3 != r4) goto L_0x008b
            int r0 = r0 + 1
            java.lang.String r3 = "\""
            int r3 = com.facetec.sdk.pm.a(r5, r0, r3)
            java.lang.String r0 = r5.substring(r0, r3)
            r4 = 1
            int r3 = r3 + r4
            goto L_0x009e
        L_0x008b:
            r4 = 1
            java.lang.String r3 = ",;"
            int r3 = com.facetec.sdk.pm.a(r5, r0, r3)
            java.lang.String r0 = r5.substring(r0, r3)
            java.lang.String r0 = r0.trim()
            goto L_0x009e
        L_0x009b:
            int r3 = r3 + 1
            r0 = 0
        L_0x009e:
            java.lang.String r4 = "no-cache"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00ab
            r9 = 1
        L_0x00a7:
            r0 = r22
            r2 = r3
            goto L_0x003c
        L_0x00ab:
            java.lang.String r4 = "no-store"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00b5
            r10 = 1
            goto L_0x00a7
        L_0x00b5:
            java.lang.String r4 = "max-age"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00c3
            r4 = -1
            int r11 = com.facetec.sdk.pm.c(r0, r4)
            goto L_0x00a7
        L_0x00c3:
            java.lang.String r4 = "s-maxage"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00d1
            r4 = -1
            int r12 = com.facetec.sdk.pm.c(r0, r4)
            goto L_0x00a7
        L_0x00d1:
            java.lang.String r4 = "private"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00db
            r13 = 1
            goto L_0x00a7
        L_0x00db:
            java.lang.String r4 = "public"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00e5
            r14 = 1
            goto L_0x00a7
        L_0x00e5:
            java.lang.String r4 = "must-revalidate"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00ef
            r15 = 1
            goto L_0x00a7
        L_0x00ef:
            java.lang.String r4 = "max-stale"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00ff
            r2 = 2147483647(0x7fffffff, float:NaN)
            int r16 = com.facetec.sdk.pm.c(r0, r2)
            goto L_0x00a7
        L_0x00ff:
            java.lang.String r4 = "min-fresh"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x010d
            r4 = -1
            int r17 = com.facetec.sdk.pm.c(r0, r4)
            goto L_0x00a7
        L_0x010d:
            r4 = -1
            java.lang.String r0 = "only-if-cached"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x0119
            r18 = 1
            goto L_0x00a7
        L_0x0119:
            java.lang.String r0 = "no-transform"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x0124
            r19 = 1
            goto L_0x00a7
        L_0x0124:
            java.lang.String r0 = "immutable"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x00a7
            r20 = 1
            goto L_0x00a7
        L_0x0130:
            r4 = -1
            int r6 = r6 + 1
            r0 = r22
            goto L_0x001a
        L_0x0137:
            if (r7 != 0) goto L_0x013c
            r21 = 0
            goto L_0x013e
        L_0x013c:
            r21 = r8
        L_0x013e:
            com.facetec.sdk.nn r0 = new com.facetec.sdk.nn
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nn.d(com.facetec.sdk.od):com.facetec.sdk.nn");
    }

    public nn(c cVar) {
        this.f12008d = cVar.f12019a;
        this.f12009e = cVar.f12022d;
        this.f12007c = cVar.f12021c;
        this.f12010f = -1;
        this.j = false;
        this.f12011g = false;
        this.f12005a = false;
        this.f12013i = cVar.f12023e;
        this.f12012h = cVar.f12020b;
        this.f12006b = cVar.j;
        this.f12015m = cVar.f12024h;
        this.f12016n = cVar.f12025i;
    }
}
