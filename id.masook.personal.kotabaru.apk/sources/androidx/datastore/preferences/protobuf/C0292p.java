package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.p  reason: case insensitive filesystem */
public final class C0292p {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f7468c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final W f7469a = W.f();

    /* renamed from: b  reason: collision with root package name */
    public boolean f7470b;

    static {
        new C0292p(0);
    }

    public C0292p() {
    }

    public static void b(C0287k kVar, p0 p0Var, int i6, Object obj) {
        if (p0Var == p0.GROUP) {
            kVar.f0(i6, 3);
            ((C0277a) obj).b(kVar);
            kVar.f0(i6, 4);
            return;
        }
        kVar.f0(i6, p0Var.f7476b);
        switch (p0Var.ordinal()) {
            case 0:
                kVar.a0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                kVar.Y(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                kVar.j0(((Long) obj).longValue());
                return;
            case 3:
                kVar.j0(((Long) obj).longValue());
                return;
            case 4:
                kVar.c0(((Integer) obj).intValue());
                return;
            case 5:
                kVar.a0(((Long) obj).longValue());
                return;
            case 6:
                kVar.Y(((Integer) obj).intValue());
                return;
            case 7:
                kVar.S(((Boolean) obj).booleanValue() ? (byte) 1 : 0);
                return;
            case 8:
                if (obj instanceof C0283g) {
                    kVar.W((C0283g) obj);
                    return;
                } else {
                    kVar.e0((String) obj);
                    return;
                }
            case 9:
                ((C0277a) obj).b(kVar);
                return;
            case 10:
                C0277a aVar = (C0277a) obj;
                kVar.getClass();
                kVar.h0(((C0296u) aVar).a((U) null));
                aVar.b(kVar);
                return;
            case 11:
                if (obj instanceof C0283g) {
                    kVar.W((C0283g) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                kVar.h0(length);
                kVar.T(bArr, 0, length);
                return;
            case 12:
                kVar.h0(((Integer) obj).intValue());
                return;
            case 13:
                kVar.c0(((Integer) obj).intValue());
                return;
            case 14:
                kVar.Y(((Integer) obj).intValue());
                return;
            case 15:
                kVar.a0(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                kVar.h0((intValue >> 31) ^ (intValue << 1));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                kVar.j0((longValue >> 63) ^ (longValue << 1));
                return;
            default:
                return;
        }
    }

    public final void a() {
        Map map;
        Map map2;
        if (!this.f7470b) {
            W w7 = this.f7469a;
            int size = w7.f7394a.size();
            for (int i6 = 0; i6 < size; i6++) {
                Map.Entry c9 = w7.c(i6);
                if (c9.getValue() instanceof C0296u) {
                    C0296u uVar = (C0296u) c9.getValue();
                    uVar.getClass();
                    Q q5 = Q.f7380c;
                    q5.getClass();
                    q5.a(uVar.getClass()).b(uVar);
                    uVar.j();
                }
            }
            if (!w7.f7396c) {
                if (w7.f7394a.size() <= 0) {
                    Iterator it = w7.d().iterator();
                    if (it.hasNext()) {
                        ((Map.Entry) it.next()).getKey().getClass();
                        throw new ClassCastException();
                    }
                } else {
                    w7.c(0).getKey().getClass();
                    throw new ClassCastException();
                }
            }
            if (!w7.f7396c) {
                if (w7.f7395b.isEmpty()) {
                    map = Collections.emptyMap();
                } else {
                    map = Collections.unmodifiableMap(w7.f7395b);
                }
                w7.f7395b = map;
                if (w7.f7398e.isEmpty()) {
                    map2 = Collections.emptyMap();
                } else {
                    map2 = Collections.unmodifiableMap(w7.f7398e);
                }
                w7.f7398e = map2;
                w7.f7396c = true;
            }
            this.f7470b = true;
        }
    }

    public final Object clone() {
        C0292p pVar = new C0292p();
        W w7 = this.f7469a;
        if (w7.f7394a.size() <= 0) {
            Iterator it = w7.d().iterator();
            if (!it.hasNext()) {
                return pVar;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() == null) {
                entry.getValue();
                throw null;
            }
            throw new ClassCastException();
        }
        Map.Entry c9 = w7.c(0);
        if (c9.getKey() == null) {
            c9.getValue();
            throw null;
        }
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0292p)) {
            return false;
        }
        return this.f7469a.equals(((C0292p) obj).f7469a);
    }

    public final int hashCode() {
        return this.f7469a.hashCode();
    }

    public C0292p(int i6) {
        a();
        a();
    }
}
