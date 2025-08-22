package r;

import java.util.HashMap;

/* renamed from: r.a  reason: case insensitive filesystem */
public final class C1661a extends C1666f {

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f22640e = new HashMap();

    public final C1663c a(Object obj) {
        return (C1663c) this.f22640e.get(obj);
    }

    public final Object b(Object obj) {
        Object b9 = super.b(obj);
        this.f22640e.remove(obj);
        return b9;
    }
}
