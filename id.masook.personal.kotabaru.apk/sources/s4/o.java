package S4;

import U4.d;
import V4.C0224f;
import V4.C0225g;
import V4.C0226h;
import V4.C0242y;
import V4.V;
import V4.f0;
import Y4.e;
import Y4.f;
import Z4.a;
import h6.C1059n;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final d f5309a = d.f5582c;

    /* renamed from: b  reason: collision with root package name */
    public final int f5310b = 1;

    /* renamed from: c  reason: collision with root package name */
    public final h f5311c = h.f5286a;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f5312d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f5313e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f5314f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public final int f5315g;

    /* renamed from: h  reason: collision with root package name */
    public final int f5316h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f5317i;
    public final i j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f5318k;

    /* renamed from: l  reason: collision with root package name */
    public final z f5319l;

    /* renamed from: m  reason: collision with root package name */
    public final z f5320m;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayDeque f5321n;

    public o() {
        i iVar = n.f5296k;
        this.f5315g = 2;
        this.f5316h = 2;
        this.f5317i = true;
        this.j = n.f5296k;
        this.f5318k = true;
        this.f5319l = n.f5298m;
        this.f5320m = n.f5299n;
        this.f5321n = new ArrayDeque();
    }

    public final n a() {
        V v9;
        V v10;
        ArrayList arrayList = this.f5313e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f5314f;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        boolean z9 = f.f6510a;
        C0224f fVar = C0225g.f6041b;
        int i6 = this.f5315g;
        int i9 = this.f5316h;
        if (!(i6 == 2 && i9 == 2)) {
            C0226h hVar = new C0226h(fVar, i6, i9);
            V v11 = f0.f6017a;
            V v12 = new V(Date.class, hVar, 0);
            if (z9) {
                e eVar = f.f6512c;
                eVar.getClass();
                v9 = new V(eVar.f6042a, new C0226h(eVar, i6, i9), 0);
                e eVar2 = f.f6511b;
                eVar2.getClass();
                v10 = new V(eVar2.f6042a, new C0226h(eVar2, i6, i9), 0);
            } else {
                v9 = null;
                v10 = null;
            }
            arrayList3.add(v12);
            if (z9) {
                arrayList3.add(v9);
                arrayList3.add(v10);
            }
        }
        return new n(this.f5309a, this.f5311c, new HashMap(this.f5312d), this.f5317i, this.j, this.f5318k, this.f5310b, new ArrayList(arrayList), new ArrayList(arrayList2), arrayList3, this.f5319l, this.f5320m, new ArrayList(this.f5321n));
    }

    public final void b(C1059n nVar) {
        boolean z9;
        ArrayList arrayList = this.f5313e;
        a aVar = new a(Date.class);
        if (aVar.f6648b == aVar.f6647a) {
            z9 = true;
        } else {
            z9 = false;
        }
        arrayList.add(new C0242y(nVar, aVar, z9));
    }
}
