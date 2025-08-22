package com.facetec.sdk;

import java.util.Collections;
import java.util.List;

public final class ff implements ex, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public static final ff f11276a = new ff();

    /* renamed from: b  reason: collision with root package name */
    public double f11277b = -1.0d;

    /* renamed from: c  reason: collision with root package name */
    public boolean f11278c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f11279d;

    /* renamed from: e  reason: collision with root package name */
    public int f11280e = 136;

    /* renamed from: f  reason: collision with root package name */
    public List<dw> f11281f = Collections.emptyList();
    public List<dw> j = Collections.emptyList();

    /* access modifiers changed from: private */
    /* renamed from: b */
    public ff clone() {
        try {
            return (ff) super.clone();
        } catch (CloneNotSupportedException e9) {
            throw new AssertionError(e9);
        }
    }

    public static boolean c(Class<?> cls) {
        if (Enum.class.isAssignableFrom(cls) || d(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    private static boolean d(Class<?> cls) {
        if ((cls.getModifiers() & 8) != 0) {
            return true;
        }
        return false;
    }

    public static boolean e(Class<?> cls) {
        if (!cls.isMemberClass() || d(cls)) {
            return false;
        }
        return true;
    }

    public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
        boolean b9 = b((Class<?>) gjVar.d());
        final boolean z9 = b9 || a(true);
        final boolean z10 = b9 || a(false);
        if (!z9 && !z10) {
            return null;
        }
        final ea eaVar2 = eaVar;
        final gj<T> gjVar2 = gjVar;
        return new ey<T>() {

            /* renamed from: a  reason: collision with root package name */
            public static int f11282a;

            /* renamed from: c  reason: collision with root package name */
            public static int f11283c;

            /* renamed from: e  reason: collision with root package name */
            private ey<T> f11286e;

            public static int d() {
                int i6 = f11282a;
                int i9 = i6 % 7354831;
                f11282a = i6 + 1;
                if (i9 != 0) {
                    return f11283c;
                }
                int id2 = (int) Thread.currentThread().getId();
                f11283c = id2;
                return id2;
            }

            public final T b(gm gmVar) {
                if (!z10) {
                    return b().b(gmVar);
                }
                gmVar.n();
                return null;
            }

            public final void b(gr grVar, T t2) {
                if (z9) {
                    grVar.f();
                } else {
                    b().b(grVar, t2);
                }
            }

            private ey<T> b() {
                ey<T> eyVar = this.f11286e;
                if (eyVar != null) {
                    return eyVar;
                }
                ey<T> c9 = eaVar2.c((ex) ff.this, gjVar2);
                this.f11286e = c9;
                return c9;
            }
        };
    }

    private boolean c(ez ezVar) {
        if (ezVar == null) {
            return true;
        }
        if (this.f11277b < ezVar.b()) {
            return true;
        }
        return false;
    }

    public final boolean b(Class<?> cls) {
        if (this.f11277b != -1.0d && !b((fb) cls.getAnnotation(fb.class), (ez) cls.getAnnotation(ez.class))) {
            return true;
        }
        if ((this.f11278c || !e(cls)) && !c(cls)) {
            return false;
        }
        return true;
    }

    public final boolean a(boolean z9) {
        for (dw b9 : z9 ? this.j : this.f11281f) {
            if (b9.b()) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(fb fbVar, ez ezVar) {
        return b(fbVar) && c(ezVar);
    }

    private boolean b(fb fbVar) {
        if (fbVar == null) {
            return true;
        }
        if (this.f11277b >= fbVar.d()) {
            return true;
        }
        return false;
    }
}
