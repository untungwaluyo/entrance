package com.facetec.sdk;

import android.os.Process;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

public final class fx extends gm {

    /* renamed from: d  reason: collision with root package name */
    private static final Object f11426d = new Object();

    /* renamed from: b  reason: collision with root package name */
    private String[] f11427b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f11428c;

    /* renamed from: e  reason: collision with root package name */
    private int f11429e;

    /* renamed from: f  reason: collision with root package name */
    private int[] f11430f;

    /* renamed from: com.facetec.sdk.fx$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f11433e;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.facetec.sdk.gi[] r0 = com.facetec.sdk.gi.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11433e = r0
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NAME     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f11433e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.END_ARRAY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f11433e     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.END_OBJECT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f11433e     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.END_DOCUMENT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fx.AnonymousClass3.<clinit>():void");
        }
    }

    static {
        new Reader() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11431b;

            /* renamed from: d  reason: collision with root package name */
            public static int f11432d;

            public static int a() {
                int i6 = f11431b;
                int i9 = i6 % 7951944;
                f11431b = i6 + 1;
                if (i9 != 0) {
                    return f11432d;
                }
                int myTid = Process.myTid();
                f11432d = myTid;
                return myTid;
            }

            public final void close() {
                throw new AssertionError();
            }

            public final int read(char[] cArr, int i6, int i9) {
                throw new AssertionError();
            }
        };
    }

    private Object u() {
        Object[] objArr = this.f11428c;
        int i6 = this.f11429e - 1;
        this.f11429e = i6;
        Object obj = objArr[i6];
        objArr[i6] = null;
        return obj;
    }

    private String v() {
        StringBuilder sb = new StringBuilder(" at path ");
        sb.append(r());
        return sb.toString();
    }

    public final void a() {
        e(gi.BEGIN_ARRAY);
        e((Object) ((eh) i()).iterator());
        this.f11430f[this.f11429e - 1] = 0;
    }

    public final void b() {
        e(gi.END_OBJECT);
        this.f11427b[this.f11429e - 1] = null;
        u();
        u();
        int i6 = this.f11429e;
        if (i6 > 0) {
            int[] iArr = this.f11430f;
            int i9 = i6 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    public final void c() {
        e(gi.BEGIN_OBJECT);
        e((Object) ((eo) i()).f().iterator());
    }

    public final void close() {
        this.f11428c = new Object[]{f11426d};
        this.f11429e = 1;
    }

    public final boolean d() {
        gi h5 = h();
        if (h5 == gi.END_OBJECT || h5 == gi.END_ARRAY || h5 == gi.END_DOCUMENT) {
            return false;
        }
        return true;
    }

    public final void e() {
        e(gi.END_ARRAY);
        u();
        u();
        int i6 = this.f11429e;
        if (i6 > 0) {
            int[] iArr = this.f11430f;
            int i9 = i6 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    public final String f() {
        gi h5 = h();
        gi giVar = gi.STRING;
        if (h5 == giVar || h5 == gi.NUMBER) {
            String c9 = ((el) u()).c();
            int i6 = this.f11429e;
            if (i6 > 0) {
                int[] iArr = this.f11430f;
                int i9 = i6 - 1;
                iArr[i9] = iArr[i9] + 1;
            }
            return c9;
        }
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(giVar);
        sb.append(" but was ");
        sb.append(h5);
        sb.append(v());
        throw new IllegalStateException(sb.toString());
    }

    public final boolean g() {
        e(gi.BOOLEAN);
        boolean g5 = ((el) u()).g();
        int i6 = this.f11429e;
        if (i6 > 0) {
            int[] iArr = this.f11430f;
            int i9 = i6 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return g5;
    }

    public final gi h() {
        while (this.f11429e != 0) {
            Object i6 = i();
            if (i6 instanceof Iterator) {
                boolean z9 = this.f11428c[this.f11429e - 2] instanceof eo;
                Iterator it = (Iterator) i6;
                if (it.hasNext()) {
                    if (z9) {
                        return gi.NAME;
                    }
                    e(it.next());
                } else if (z9) {
                    return gi.END_OBJECT;
                } else {
                    return gi.END_ARRAY;
                }
            } else if (i6 instanceof eo) {
                return gi.BEGIN_OBJECT;
            } else {
                if (i6 instanceof eh) {
                    return gi.BEGIN_ARRAY;
                }
                if (i6 instanceof el) {
                    el elVar = (el) i6;
                    if (elVar.k()) {
                        return gi.STRING;
                    }
                    if (elVar.f()) {
                        return gi.BOOLEAN;
                    }
                    if (elVar.m()) {
                        return gi.NUMBER;
                    }
                    throw new AssertionError();
                } else if (i6 instanceof ek) {
                    return gi.NULL;
                } else {
                    if (i6 == f11426d) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                    StringBuilder sb = new StringBuilder("Custom JsonElement subclass ");
                    sb.append(i6.getClass().getName());
                    sb.append(" is not supported");
                    throw new gq(sb.toString());
                }
            }
        }
        return gi.END_DOCUMENT;
    }

    public final Object i() {
        return this.f11428c[this.f11429e - 1];
    }

    public final String j() {
        return c(false);
    }

    public final int k() {
        gi h5 = h();
        gi giVar = gi.NUMBER;
        if (h5 == giVar || h5 == gi.STRING) {
            int d9 = ((el) i()).d();
            u();
            int i6 = this.f11429e;
            if (i6 > 0) {
                int[] iArr = this.f11430f;
                int i9 = i6 - 1;
                iArr[i9] = iArr[i9] + 1;
            }
            return d9;
        }
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(giVar);
        sb.append(" but was ");
        sb.append(h5);
        sb.append(v());
        throw new IllegalStateException(sb.toString());
    }

    public final double l() {
        gi h5 = h();
        gi giVar = gi.NUMBER;
        if (h5 == giVar || h5 == gi.STRING) {
            double e9 = ((el) i()).e();
            if (p() || (!Double.isNaN(e9) && !Double.isInfinite(e9))) {
                u();
                int i6 = this.f11429e;
                if (i6 > 0) {
                    int[] iArr = this.f11430f;
                    int i9 = i6 - 1;
                    iArr[i9] = iArr[i9] + 1;
                }
                return e9;
            }
            throw new gq("JSON forbids NaN and infinities: ".concat(String.valueOf(e9)));
        }
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(giVar);
        sb.append(" but was ");
        sb.append(h5);
        sb.append(v());
        throw new IllegalStateException(sb.toString());
    }

    public final void m() {
        e(gi.NULL);
        u();
        int i6 = this.f11429e;
        if (i6 > 0) {
            int[] iArr = this.f11430f;
            int i9 = i6 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    public final void n() {
        int i6 = AnonymousClass3.f11433e[h().ordinal()];
        if (i6 == 1) {
            c(true);
        } else if (i6 == 2) {
            e();
        } else if (i6 == 3) {
            b();
        } else if (i6 != 4) {
            u();
            int i9 = this.f11429e;
            if (i9 > 0) {
                int[] iArr = this.f11430f;
                int i10 = i9 - 1;
                iArr[i10] = iArr[i10] + 1;
            }
        }
    }

    public final long o() {
        gi h5 = h();
        gi giVar = gi.NUMBER;
        if (h5 == giVar || h5 == gi.STRING) {
            long a3 = ((el) i()).a();
            u();
            int i6 = this.f11429e;
            if (i6 > 0) {
                int[] iArr = this.f11430f;
                int i9 = i6 - 1;
                iArr[i9] = iArr[i9] + 1;
            }
            return a3;
        }
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(giVar);
        sb.append(" but was ");
        sb.append(h5);
        sb.append(v());
        throw new IllegalStateException(sb.toString());
    }

    public final String q() {
        return e(true);
    }

    public final String r() {
        return e(false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("fx");
        sb.append(v());
        return sb.toString();
    }

    private String c(boolean z9) {
        e(gi.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) i()).next();
        String str = (String) entry.getKey();
        this.f11427b[this.f11429e - 1] = z9 ? "<skipped>" : str;
        e(entry.getValue());
        return str;
    }

    public final void e(gi giVar) {
        if (h() != giVar) {
            StringBuilder sb = new StringBuilder("Expected ");
            sb.append(giVar);
            sb.append(" but was ");
            sb.append(h());
            sb.append(v());
            throw new IllegalStateException(sb.toString());
        }
    }

    public final void e(Object obj) {
        int i6 = this.f11429e;
        Object[] objArr = this.f11428c;
        if (i6 == objArr.length) {
            int i9 = i6 << 1;
            this.f11428c = Arrays.copyOf(objArr, i9);
            this.f11430f = Arrays.copyOf(this.f11430f, i9);
            this.f11427b = (String[]) Arrays.copyOf(this.f11427b, i9);
        }
        Object[] objArr2 = this.f11428c;
        int i10 = this.f11429e;
        this.f11429e = i10 + 1;
        objArr2[i10] = obj;
    }

    private String e(boolean z9) {
        StringBuilder sb = new StringBuilder("$");
        int i6 = 0;
        while (true) {
            int i9 = this.f11429e;
            if (i6 >= i9) {
                return sb.toString();
            }
            Object[] objArr = this.f11428c;
            Object obj = objArr[i6];
            if (obj instanceof eh) {
                i6++;
                if (i6 < i9 && (objArr[i6] instanceof Iterator)) {
                    int i10 = this.f11430f[i6];
                    if (z9 && i10 > 0 && (i6 == i9 - 1 || i6 == i9 - 2)) {
                        i10--;
                    }
                    sb.append('[');
                    sb.append(i10);
                    sb.append(']');
                }
            } else if ((obj instanceof eo) && (i6 = i6 + 1) < i9 && (objArr[i6] instanceof Iterator)) {
                sb.append('.');
                String str = this.f11427b[i6];
                if (str != null) {
                    sb.append(str);
                }
            }
            i6++;
        }
    }
}
