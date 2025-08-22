package j0;

import I7.n;
import I7.s;
import I7.w;
import I8.A;
import I8.B;
import I8.C0107g;
import I8.C0108h;
import I8.o;
import K4.c;
import V3.b;
import V7.a;
import androidx.datastore.preferences.protobuf.C0283g;
import androidx.datastore.preferences.protobuf.C0287k;
import androidx.datastore.preferences.protobuf.C0296u;
import androidx.datastore.preferences.protobuf.C0297v;
import androidx.datastore.preferences.protobuf.C0298w;
import androidx.datastore.preferences.protobuf.C0300y;
import androidx.datastore.preferences.protobuf.U;
import f0.C0897d;
import f0.M;
import f8.C0966w;
import f8.F;
import f8.l0;
import h0.C1020f;
import h1.C1029d;
import i0.C1100a;
import i0.C1102c;
import i0.C1103d;
import i0.C1104e;
import i0.C1105f;
import i0.C1106g;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.jvm.internal.k;
import m8.d;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f19584a = new Object();

    public static d a(c cVar, a aVar) {
        s sVar = s.f2836a;
        m8.e eVar = F.f16199a;
        d dVar = d.f20640c;
        l0 d9 = C0966w.d();
        dVar.getClass();
        return new d(new d(new M(new C1020f(o.f2904a, new C1029d(1, aVar)), b.F(new C0897d(sVar, (L7.d) null)), cVar, C0966w.b(Q2.e.w(dVar, d9)))));
    }

    public b b(B b9) {
        int i6;
        byte[] bArr;
        try {
            C1102c q5 = C1102c.q(new C0107g(b9, 1));
            b bVar = new b(false);
            g[] gVarArr = (g[]) Arrays.copyOf(new g[0], 0);
            k.f(gVarArr, "pairs");
            bVar.b();
            if (gVarArr.length <= 0) {
                Map o5 = q5.o();
                k.e(o5, "preferencesProto.preferencesMap");
                for (Map.Entry entry : o5.entrySet()) {
                    String str = (String) entry.getKey();
                    C1106g gVar = (C1106g) entry.getValue();
                    k.e(str, "name");
                    k.e(gVar, "value");
                    int E9 = gVar.E();
                    if (E9 == 0) {
                        i6 = -1;
                    } else {
                        i6 = i.f19589a[z.e.d(E9)];
                    }
                    switch (i6) {
                        case -1:
                            throw new IOException("Value case is null.", (Throwable) null);
                        case 1:
                            bVar.d(new f(str), Boolean.valueOf(gVar.v()));
                            break;
                        case 2:
                            bVar.d(new f(str), Float.valueOf(gVar.z()));
                            break;
                        case 3:
                            bVar.d(new f(str), Double.valueOf(gVar.y()));
                            break;
                        case 4:
                            bVar.d(new f(str), Integer.valueOf(gVar.A()));
                            break;
                        case 5:
                            bVar.d(new f(str), Long.valueOf(gVar.B()));
                            break;
                        case 6:
                            f fVar = new f(str);
                            String C2 = gVar.C();
                            k.e(C2, "value.string");
                            bVar.d(fVar, C2);
                            break;
                        case 7:
                            f fVar2 = new f(str);
                            C0297v p5 = gVar.D().p();
                            k.e(p5, "value.stringSet.stringsList");
                            bVar.d(fVar2, n.s0(p5));
                            break;
                        case 8:
                            f fVar3 = new f(str);
                            C0283g w7 = gVar.w();
                            int size = w7.size();
                            if (size == 0) {
                                bArr = C0298w.f7496b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                w7.f(bArr2, size);
                                bArr = bArr2;
                            }
                            k.e(bArr, "value.bytes.toByteArray()");
                            bVar.d(fVar3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", (Throwable) null);
                        default:
                            throw new RuntimeException();
                    }
                }
                return new b(w.N(bVar.a()), true);
            }
            g gVar2 = gVarArr[0];
            throw null;
        } catch (C0300y e9) {
            throw new IOException("Unable to parse preferences proto.", e9);
        }
    }

    public void c(Object obj, A a3) {
        C0296u uVar;
        Map a7 = ((b) obj).a();
        C1100a p5 = C1102c.p();
        for (Map.Entry entry : a7.entrySet()) {
            Object value = entry.getValue();
            String str = ((f) entry.getKey()).f19585a;
            if (value instanceof Boolean) {
                C1105f F4 = C1106g.F();
                boolean booleanValue = ((Boolean) value).booleanValue();
                F4.c();
                C1106g.s((C1106g) F4.f7494b, booleanValue);
                uVar = F4.a();
            } else if (value instanceof Float) {
                C1105f F9 = C1106g.F();
                float floatValue = ((Number) value).floatValue();
                F9.c();
                C1106g.t((C1106g) F9.f7494b, floatValue);
                uVar = F9.a();
            } else if (value instanceof Double) {
                C1105f F10 = C1106g.F();
                double doubleValue = ((Number) value).doubleValue();
                F10.c();
                C1106g.q((C1106g) F10.f7494b, doubleValue);
                uVar = F10.a();
            } else if (value instanceof Integer) {
                C1105f F11 = C1106g.F();
                int intValue = ((Number) value).intValue();
                F11.c();
                C1106g.u((C1106g) F11.f7494b, intValue);
                uVar = F11.a();
            } else if (value instanceof Long) {
                C1105f F12 = C1106g.F();
                long longValue = ((Number) value).longValue();
                F12.c();
                C1106g.n((C1106g) F12.f7494b, longValue);
                uVar = F12.a();
            } else if (value instanceof String) {
                C1105f F13 = C1106g.F();
                F13.c();
                C1106g.o((C1106g) F13.f7494b, (String) value);
                uVar = F13.a();
            } else if (value instanceof Set) {
                C1105f F14 = C1106g.F();
                C1103d q5 = C1104e.q();
                k.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                q5.c();
                C1104e.n((C1104e) q5.f7494b, (Set) value);
                F14.c();
                C1106g.p((C1106g) F14.f7494b, (C1104e) q5.a());
                uVar = F14.a();
            } else if (value instanceof byte[]) {
                C1105f F15 = C1106g.F();
                byte[] bArr = (byte[]) value;
                C0283g gVar = C0283g.f7426c;
                C0283g c9 = C0283g.c(bArr, 0, bArr.length);
                F15.c();
                C1106g.r((C1106g) F15.f7494b, c9);
                uVar = F15.a();
            } else {
                throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
            }
            p5.getClass();
            p5.c();
            C1102c.n((C1102c) p5.f7494b).put(str, (C1106g) uVar);
        }
        C1102c cVar = (C1102c) p5.a();
        C0108h hVar = new C0108h(a3, 1);
        int a9 = cVar.a((U) null);
        Logger logger = C0287k.f7455f;
        if (a9 > 4096) {
            a9 = 4096;
        }
        C0287k kVar = new C0287k(hVar, a9);
        cVar.b(kVar);
        if (kVar.f7460d > 0) {
            kVar.Q();
        }
    }
}
