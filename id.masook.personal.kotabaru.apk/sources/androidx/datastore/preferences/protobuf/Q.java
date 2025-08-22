package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import z.e;

public final class Q {

    /* renamed from: c  reason: collision with root package name */
    public static final Q f7380c = new Q();

    /* renamed from: a  reason: collision with root package name */
    public final D f7381a = new D();

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f7382b = new ConcurrentHashMap();

    public final U a(Class cls) {
        U u9;
        C0290n nVar;
        C0290n nVar2;
        M m4;
        Class cls2;
        C0298w.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f7382b;
        U u10 = (U) concurrentHashMap.get(cls);
        if (u10 != null) {
            return u10;
        }
        D d9 = this.f7381a;
        d9.getClass();
        Class cls3 = V.f7390a;
        Class<C0296u> cls4 = C0296u.class;
        if (cls4.isAssignableFrom(cls) || (cls2 = V.f7390a) == null || cls2.isAssignableFrom(cls)) {
            T a3 = ((C) d9.f7351a).a(cls);
            if ((a3.f7389d & 2) == 2) {
                boolean isAssignableFrom = cls4.isAssignableFrom(cls);
                C0296u uVar = a3.f7386a;
                if (isAssignableFrom) {
                    m4 = new M(V.f7392c, C0291o.f7466a, uVar);
                } else {
                    c0 c0Var = V.f7391b;
                    C0290n nVar3 = C0291o.f7467b;
                    if (nVar3 != null) {
                        m4 = new M(c0Var, nVar3, uVar);
                    } else {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                }
                u9 = m4;
            } else if (cls4.isAssignableFrom(cls)) {
                N n5 = O.f7379b;
                A a7 = B.f7348b;
                c0 c0Var2 = V.f7392c;
                if (e.d(a3.d()) != 1) {
                    nVar2 = C0291o.f7466a;
                } else {
                    nVar2 = null;
                }
                H h5 = I.f7359b;
                int[] iArr = L.f7361n;
                if (a3 instanceof T) {
                    u9 = L.w(a3, n5, a7, c0Var2, nVar2, h5);
                } else {
                    a3.getClass();
                    throw new ClassCastException();
                }
            } else {
                N n9 = O.f7378a;
                A a9 = B.f7347a;
                c0 c0Var3 = V.f7391b;
                if (e.d(a3.d()) != 1) {
                    nVar = C0291o.f7467b;
                    if (nVar == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                } else {
                    nVar = null;
                }
                H h9 = I.f7358a;
                int[] iArr2 = L.f7361n;
                if (a3 instanceof T) {
                    u9 = L.w(a3, n9, a9, c0Var3, nVar, h9);
                } else {
                    a3.getClass();
                    throw new ClassCastException();
                }
            }
            U u11 = (U) concurrentHashMap.putIfAbsent(cls, u9);
            if (u11 != null) {
                return u11;
            }
            return u9;
        }
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }
}
