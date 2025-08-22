package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

public final class F2 {

    /* renamed from: c  reason: collision with root package name */
    public static final F2 f13236c = new F2();

    /* renamed from: a  reason: collision with root package name */
    public final C0624v2 f13237a = new C0624v2(0);

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f13238b = new ConcurrentHashMap();

    public static F2 a() {
        return f13236c;
    }

    public final I2 b(Class cls) {
        C0545f2 f2Var;
        Charset charset = C0590o2.f13600a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.f13238b;
            I2 i22 = (I2) concurrentHashMap.get(cls);
            if (i22 == null) {
                C0624v2 v2Var = this.f13237a;
                v2Var.getClass();
                C0545f2 f2Var2 = J2.f13263a;
                C0555h2.class.isAssignableFrom(cls);
                H2 b9 = ((C0624v2) v2Var.f13659a).b(cls);
                if ((b9.f13252d & 2) == 2) {
                    C0545f2 f2Var3 = J2.f13263a;
                    C0545f2 f2Var4 = C0525b2.f13424a;
                    i22 = new C2(f2Var3, b9.f13249a);
                } else {
                    int i6 = D2.f13219a;
                    int i9 = C0609s2.f13626a;
                    C0545f2 f2Var5 = J2.f13263a;
                    if (b9.b() - 1 != 1) {
                        f2Var = C0525b2.f13424a;
                    } else {
                        f2Var = null;
                    }
                    int i10 = C0639y2.f13728a;
                    i22 = B2.u(b9, f2Var5, f2Var);
                }
                I2 i23 = (I2) concurrentHashMap.putIfAbsent(cls, i22);
                if (i23 != null) {
                    return i23;
                }
            }
            return i22;
        }
        throw new NullPointerException("messageType");
    }
}
