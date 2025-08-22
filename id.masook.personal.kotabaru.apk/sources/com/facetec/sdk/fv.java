package com.facetec.sdk;

public final class fv extends ey<Number> {

    /* renamed from: e  reason: collision with root package name */
    private static final ex f11413e = b((er) es.f11159b);

    /* renamed from: a  reason: collision with root package name */
    private final er f11414a;

    /* renamed from: com.facetec.sdk.fv$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11415a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.facetec.sdk.gi[] r0 = com.facetec.sdk.gi.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11415a = r0
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NULL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f11415a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NUMBER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f11415a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.STRING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fv.AnonymousClass3.<clinit>():void");
        }
    }

    private fv(er erVar) {
        this.f11414a = erVar;
    }

    public static ex a(er erVar) {
        if (erVar == es.f11159b) {
            return f11413e;
        }
        return b(erVar);
    }

    public final /* bridge */ /* synthetic */ void b(gr grVar, Object obj) {
        grVar.b((Number) obj);
    }

    private static ex b(er erVar) {
        return new ex() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11416b;

            /* renamed from: e  reason: collision with root package name */
            public static int f11417e;

            public static int d() {
                int i6 = f11416b;
                int i9 = i6 % 6252626;
                f11416b = i6 + 1;
                if (i9 != 0) {
                    return f11417e;
                }
                int maxMemory = (int) Runtime.getRuntime().maxMemory();
                f11417e = maxMemory;
                return maxMemory;
            }

            public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
                if (gjVar.d() == Number.class) {
                    return fv.this;
                }
                return null;
            }
        };
    }

    public final /* synthetic */ Object b(gm gmVar) {
        gi h5 = gmVar.h();
        int i6 = AnonymousClass3.f11415a[h5.ordinal()];
        if (i6 == 1) {
            gmVar.m();
            return null;
        } else if (i6 == 2 || i6 == 3) {
            return this.f11414a.c(gmVar);
        } else {
            StringBuilder sb = new StringBuilder("Expecting number, got: ");
            sb.append(h5);
            sb.append("; at path ");
            sb.append(gmVar.r());
            throw new ep(sb.toString());
        }
    }
}
