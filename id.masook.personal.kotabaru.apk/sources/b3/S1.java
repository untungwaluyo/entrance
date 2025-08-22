package b3;

import com.google.android.gms.internal.measurement.C0519a1;
import com.google.android.gms.internal.measurement.C0579m1;
import com.google.android.gms.internal.measurement.C0584n1;
import com.google.android.gms.internal.measurement.C0589o1;
import com.google.android.gms.internal.measurement.C0593p0;
import com.google.android.gms.internal.measurement.C0594p1;
import com.google.android.gms.internal.measurement.C0605r3;
import com.google.android.gms.internal.measurement.C0627w0;
import com.google.android.gms.internal.measurement.T0;
import com.google.android.gms.internal.measurement.U0;
import com.google.android.gms.internal.measurement.Z0;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import u.C1747b;
import u.e;
import u.i;

public final class S1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f8379a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f8380b;

    /* renamed from: c  reason: collision with root package name */
    public final C0584n1 f8381c;

    /* renamed from: d  reason: collision with root package name */
    public final BitSet f8382d;

    /* renamed from: e  reason: collision with root package name */
    public final BitSet f8383e;

    /* renamed from: f  reason: collision with root package name */
    public final e f8384f;

    /* renamed from: g  reason: collision with root package name */
    public final e f8385g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0341c f8386h;

    /* JADX WARNING: type inference failed for: r1v1, types: [u.i, u.e] */
    public S1(C0341c cVar, String str, C0584n1 n1Var, BitSet bitSet, BitSet bitSet2, e eVar, e eVar2) {
        Objects.requireNonNull(cVar);
        this.f8386h = cVar;
        this.f8379a = str;
        this.f8382d = bitSet;
        this.f8383e = bitSet2;
        this.f8384f = eVar;
        this.f8385g = new i(0);
        Iterator it = ((C1747b) eVar2.keySet()).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) eVar2.get(num));
            this.f8385g.put(num, arrayList);
        }
        this.f8380b = false;
        this.f8381c = n1Var;
    }

    public final void a(C0338b bVar) {
        int i6;
        boolean z9;
        boolean z10;
        switch (bVar.f8457g) {
            case 0:
                i6 = ((C0593p0) bVar.f8459i).q();
                break;
            default:
                i6 = ((C0627w0) bVar.f8459i).q();
                break;
        }
        if (bVar.f8453c != null) {
            this.f8383e.set(i6, true);
        }
        Boolean bool = bVar.f8454d;
        if (bool != null) {
            this.f8382d.set(i6, bool.booleanValue());
        }
        if (bVar.f8455e != null) {
            Integer valueOf = Integer.valueOf(i6);
            e eVar = this.f8384f;
            Long l5 = (Long) eVar.get(valueOf);
            long longValue = bVar.f8455e.longValue() / 1000;
            if (l5 == null || longValue > l5.longValue()) {
                eVar.put(valueOf, Long.valueOf(longValue));
            }
        }
        if (bVar.f8456f != null) {
            e eVar2 = this.f8385g;
            Integer valueOf2 = Integer.valueOf(i6);
            List list = (List) eVar2.get(valueOf2);
            if (list == null) {
                list = new ArrayList();
                eVar2.put(valueOf2, list);
            }
            switch (bVar.f8457g) {
                case 0:
                    z9 = false;
                    break;
                default:
                    z9 = true;
                    break;
            }
            if (z9) {
                list.clear();
            }
            C0605r3.a();
            C0389s0 s0Var = (C0389s0) this.f8386h.f2148b;
            C0353g gVar = s0Var.f8735d;
            G g5 = H.f8111G0;
            String str = this.f8379a;
            if (gVar.w(str, g5)) {
                switch (bVar.f8457g) {
                    case 0:
                        z10 = ((C0593p0) bVar.f8459i).v();
                        break;
                    default:
                        z10 = false;
                        break;
                }
                if (z10) {
                    list.clear();
                }
            }
            C0605r3.a();
            if (s0Var.f8735d.w(str, g5)) {
                Long valueOf3 = Long.valueOf(bVar.f8456f.longValue() / 1000);
                if (!list.contains(valueOf3)) {
                    list.add(valueOf3);
                    return;
                }
                return;
            }
            list.add(Long.valueOf(bVar.f8456f.longValue() / 1000));
        }
    }

    public final U0 b(int i6) {
        ArrayList arrayList;
        List list;
        T0 w7 = U0.w();
        w7.b();
        ((U0) w7.f13543b).x(i6);
        w7.b();
        ((U0) w7.f13543b).A(this.f8380b);
        C0584n1 n1Var = this.f8381c;
        if (n1Var != null) {
            w7.b();
            ((U0) w7.f13543b).z(n1Var);
        }
        C0579m1 x = C0584n1.x();
        ArrayList U9 = C0342c0.U(this.f8382d);
        x.b();
        ((C0584n1) x.f13543b).B(U9);
        ArrayList U10 = C0342c0.U(this.f8383e);
        x.b();
        ((C0584n1) x.f13543b).z(U10);
        e eVar = this.f8384f;
        if (eVar == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(eVar.f23408c);
            Iterator it = ((C1747b) eVar.keySet()).iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                Long l5 = (Long) eVar.get(num);
                if (l5 != null) {
                    Z0 t2 = C0519a1.t();
                    t2.b();
                    ((C0519a1) t2.f13543b).u(intValue);
                    long longValue = l5.longValue();
                    t2.b();
                    ((C0519a1) t2.f13543b).v(longValue);
                    arrayList2.add((C0519a1) t2.e());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            x.b();
            ((C0584n1) x.f13543b).D(arrayList);
        }
        e eVar2 = this.f8385g;
        if (eVar2 == null) {
            list = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(eVar2.f23408c);
            Iterator it2 = ((C1747b) eVar2.keySet()).iterator();
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                C0589o1 u9 = C0594p1.u();
                int intValue2 = num2.intValue();
                u9.b();
                ((C0594p1) u9.f13543b).v(intValue2);
                List list2 = (List) eVar2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    u9.b();
                    ((C0594p1) u9.f13543b).w(list2);
                }
                arrayList3.add((C0594p1) u9.e());
            }
            list = arrayList3;
        }
        x.b();
        ((C0584n1) x.f13543b).F(list);
        w7.b();
        ((U0) w7.f13543b).y((C0584n1) x.e());
        return (U0) w7.e();
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r1v5, types: [u.i, u.e] */
    public S1(C0341c cVar, String str) {
        Objects.requireNonNull(cVar);
        this.f8386h = cVar;
        this.f8379a = str;
        this.f8380b = true;
        this.f8382d = new BitSet();
        this.f8383e = new BitSet();
        this.f8384f = new i(0);
        this.f8385g = new i(0);
    }
}
