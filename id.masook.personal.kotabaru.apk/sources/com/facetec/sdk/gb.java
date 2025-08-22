package com.facetec.sdk;

import android.os.Process;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class gb extends ey<Object> {

    /* renamed from: b  reason: collision with root package name */
    private static final ex f11502b = c(es.f11160c);

    /* renamed from: a  reason: collision with root package name */
    private final ea f11503a;

    /* renamed from: d  reason: collision with root package name */
    private final er f11504d;

    /* renamed from: com.facetec.sdk.gb$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11508a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.gi[] r0 = com.facetec.sdk.gi.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11508a = r0
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.BEGIN_ARRAY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f11508a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.BEGIN_OBJECT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f11508a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.STRING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f11508a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NUMBER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f11508a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f11508a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NULL     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gb.AnonymousClass5.<clinit>():void");
        }
    }

    public /* synthetic */ gb(ea eaVar, er erVar, byte b9) {
        this(eaVar, erVar);
    }

    public static ex a(er erVar) {
        if (erVar == es.f11160c) {
            return f11502b;
        }
        return c(erVar);
    }

    private Object b(gm gmVar, gi giVar) {
        int i6 = AnonymousClass5.f11508a[giVar.ordinal()];
        if (i6 == 3) {
            return gmVar.f();
        }
        if (i6 == 4) {
            return this.f11504d.c(gmVar);
        }
        if (i6 == 5) {
            return Boolean.valueOf(gmVar.g());
        }
        if (i6 == 6) {
            gmVar.m();
            return null;
        }
        throw new IllegalStateException("Unexpected token: ".concat(String.valueOf(giVar)));
    }

    private static ex c(final er erVar) {
        return new ex() {

            /* renamed from: c  reason: collision with root package name */
            public static int f11505c;

            /* renamed from: d  reason: collision with root package name */
            public static int f11506d;

            public static int c() {
                int i6 = f11505c;
                int i9 = i6 % 7253268;
                f11505c = i6 + 1;
                if (i9 != 0) {
                    return f11506d;
                }
                int myTid = Process.myTid();
                f11506d = myTid;
                return myTid;
            }

            public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
                if (gjVar.d() == Object.class) {
                    return new gb(eaVar, er.this, (byte) 0);
                }
                return null;
            }
        };
    }

    private gb(ea eaVar, er erVar) {
        this.f11503a = eaVar;
        this.f11504d = erVar;
    }

    private static Object a(gm gmVar, gi giVar) {
        int i6 = AnonymousClass5.f11508a[giVar.ordinal()];
        if (i6 == 1) {
            gmVar.a();
            return new ArrayList();
        } else if (i6 != 2) {
            return null;
        } else {
            gmVar.c();
            return new fh();
        }
    }

    public final Object b(gm gmVar) {
        gi h5 = gmVar.h();
        Object a3 = a(gmVar, h5);
        if (a3 == null) {
            return b(gmVar, h5);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (gmVar.d()) {
                String j = a3 instanceof Map ? gmVar.j() : null;
                gi h9 = gmVar.h();
                Object a7 = a(gmVar, h9);
                boolean z9 = a7 != null;
                if (a7 == null) {
                    a7 = b(gmVar, h9);
                }
                if (a3 instanceof List) {
                    ((List) a3).add(a7);
                } else {
                    ((Map) a3).put(j, a7);
                }
                if (z9) {
                    arrayDeque.addLast(a3);
                    a3 = a7;
                }
            } else {
                if (a3 instanceof List) {
                    gmVar.e();
                } else {
                    gmVar.b();
                }
                if (arrayDeque.isEmpty()) {
                    return a3;
                }
                a3 = arrayDeque.removeLast();
            }
        }
    }

    public final void b(gr grVar, Object obj) {
        if (obj == null) {
            grVar.f();
            return;
        }
        ey<?> c9 = this.f11503a.c(obj.getClass());
        if (c9 instanceof gb) {
            grVar.d();
            grVar.b();
            return;
        }
        c9.b(grVar, obj);
    }
}
