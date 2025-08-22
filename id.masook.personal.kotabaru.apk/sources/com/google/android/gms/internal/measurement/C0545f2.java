package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f2  reason: case insensitive filesystem */
public final class C0545f2 implements C0644z2 {

    /* renamed from: b  reason: collision with root package name */
    public static final C0545f2 f13536b = new C0545f2(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13537a;

    public /* synthetic */ C0545f2(int i6) {
        this.f13537a = i6;
    }

    public static final C0634x2 c(Object obj, Object obj2) {
        C0634x2 x2Var = (C0634x2) obj;
        C0634x2 x2Var2 = (C0634x2) obj2;
        if (!x2Var2.isEmpty()) {
            if (!x2Var.f13723a) {
                x2Var = x2Var.b();
            }
            x2Var.f();
            if (!x2Var2.isEmpty()) {
                x2Var.putAll(x2Var2);
            }
        }
        return x2Var;
    }

    public static /* bridge */ M2 d(Object obj) {
        C0555h2 h2Var = (C0555h2) obj;
        M2 m22 = h2Var.zzc;
        if (m22 != M2.f13286f) {
            return m22;
        }
        M2 a3 = M2.a();
        h2Var.zzc = a3;
        return a3;
    }

    public static void e(Object obj) {
        M2 m22 = ((C0555h2) obj).zzc;
        if (m22.f13291e) {
            m22.f13291e = false;
        }
    }

    public boolean a(Class cls) {
        switch (this.f13537a) {
            case 0:
                return C0555h2.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    public H2 b(Class cls) {
        switch (this.f13537a) {
            case 0:
                Class<C0555h2> cls2 = C0555h2.class;
                if (cls2.isAssignableFrom(cls)) {
                    try {
                        return (H2) C0555h2.l(cls.asSubclass(cls2)).o(3);
                    } catch (Exception e9) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
                    }
                } else {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
