package com.bumptech.glide;

import J1.m;
import Q1.p;
import W1.u;
import Z1.a;
import Z1.b;
import Z1.c;
import Z1.d;
import Z1.f;
import Z1.g;
import Z1.h;
import a2.C0259a;
import a2.C0261c;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import androidx.datastore.preferences.protobuf.Z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import u.e;

public final class k extends a {

    /* renamed from: A  reason: collision with root package name */
    public final boolean f9259A = true;

    /* renamed from: B  reason: collision with root package name */
    public boolean f9260B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f9261C;

    /* renamed from: r  reason: collision with root package name */
    public final Context f9262r;

    /* renamed from: s  reason: collision with root package name */
    public final m f9263s;

    /* renamed from: t  reason: collision with root package name */
    public final Class f9264t;

    /* renamed from: u  reason: collision with root package name */
    public final e f9265u;

    /* renamed from: v  reason: collision with root package name */
    public a f9266v;

    /* renamed from: w  reason: collision with root package name */
    public Object f9267w;
    public ArrayList x;

    /* renamed from: y  reason: collision with root package name */
    public k f9268y;

    /* renamed from: z  reason: collision with root package name */
    public k f9269z;

    static {
        f fVar = (f) ((f) ((f) new a().e(m.f3036c)).m()).q(true);
    }

    public k(b bVar, m mVar, Class cls, Context context) {
        f fVar;
        this.f9263s = mVar;
        this.f9264t = cls;
        this.f9262r = context;
        e eVar = mVar.f9299a.f9219c.f9238f;
        a aVar = (a) eVar.get(cls);
        if (aVar == null) {
            Iterator it = ((Z) eVar.entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    aVar = (a) entry.getValue();
                }
            }
        }
        this.f9266v = aVar == null ? e.f9232k : aVar;
        this.f9265u = bVar.f9219c;
        Iterator it2 = mVar.f9307i.iterator();
        while (it2.hasNext()) {
            y((Z1.e) it2.next());
        }
        synchronized (mVar) {
            fVar = mVar.j;
        }
        a(fVar);
    }

    public final c A(Object obj, C0261c cVar, Z1.e eVar, d dVar, a aVar, g gVar, int i6, int i9, a aVar2, Executor executor) {
        b bVar;
        b bVar2;
        b bVar3;
        h gVar2;
        int i10;
        int i11;
        a aVar3;
        g gVar3;
        int i12;
        int i13;
        Object obj2 = obj;
        a aVar4 = aVar;
        a aVar5 = aVar2;
        if (this.f9269z != null) {
            bVar2 = new b(obj2, dVar);
            bVar = bVar2;
        } else {
            bVar = null;
            bVar2 = dVar;
        }
        k kVar = this.f9268y;
        if (kVar == null) {
            bVar3 = bVar;
            Object obj3 = this.f9267w;
            ArrayList arrayList = this.x;
            e eVar2 = this.f9265u;
            gVar2 = new g(this.f9262r, eVar2, obj, obj3, this.f9264t, aVar2, i6, i9, gVar, cVar, eVar, arrayList, bVar2, eVar2.f9239g, aVar4.f9214a, executor);
        } else if (!this.f9261C) {
            a aVar6 = kVar.f9266v;
            if (kVar.f9259A) {
                aVar3 = aVar4;
            } else {
                aVar3 = aVar6;
            }
            if (a.i(kVar.f6579a, 8)) {
                gVar3 = this.f9268y.f6581c;
            } else {
                int ordinal = gVar.ordinal();
                if (ordinal == 0 || ordinal == 1) {
                    gVar3 = g.f9243a;
                } else if (ordinal == 2) {
                    gVar3 = g.f9244b;
                } else if (ordinal == 3) {
                    gVar3 = g.f9245c;
                } else {
                    throw new IllegalArgumentException("unknown priority: " + this.f6581c);
                }
            }
            g gVar4 = gVar3;
            k kVar2 = this.f9268y;
            int i14 = kVar2.f6586h;
            int i15 = kVar2.f6585g;
            if (d2.m.i(i6, i9)) {
                k kVar3 = this.f9268y;
                if (!d2.m.i(kVar3.f6586h, kVar3.f6585g)) {
                    i13 = aVar5.f6586h;
                    i12 = aVar5.f6585g;
                    h hVar = new h(obj2, bVar2);
                    Object obj4 = this.f9267w;
                    ArrayList arrayList2 = this.x;
                    e eVar3 = this.f9265u;
                    g gVar5 = r1;
                    h hVar2 = hVar;
                    ArrayList arrayList3 = arrayList2;
                    bVar3 = bVar;
                    g gVar6 = new g(this.f9262r, eVar3, obj, obj4, this.f9264t, aVar2, i6, i9, gVar, cVar, eVar, arrayList3, hVar2, eVar3.f9239g, aVar4.f9214a, executor);
                    this.f9261C = true;
                    k kVar4 = this.f9268y;
                    c A9 = kVar4.A(obj, cVar, eVar, hVar2, aVar3, gVar4, i13, i12, kVar4, executor);
                    this.f9261C = false;
                    h hVar3 = hVar2;
                    hVar3.f6637c = gVar5;
                    hVar3.f6638d = A9;
                    gVar2 = hVar3;
                }
            }
            i12 = i15;
            i13 = i14;
            h hVar4 = new h(obj2, bVar2);
            Object obj42 = this.f9267w;
            ArrayList arrayList22 = this.x;
            e eVar32 = this.f9265u;
            g gVar52 = gVar6;
            h hVar22 = hVar4;
            ArrayList arrayList32 = arrayList22;
            bVar3 = bVar;
            g gVar62 = new g(this.f9262r, eVar32, obj, obj42, this.f9264t, aVar2, i6, i9, gVar, cVar, eVar, arrayList32, hVar22, eVar32.f9239g, aVar4.f9214a, executor);
            this.f9261C = true;
            k kVar42 = this.f9268y;
            c A92 = kVar42.A(obj, cVar, eVar, hVar22, aVar3, gVar4, i13, i12, kVar42, executor);
            this.f9261C = false;
            h hVar32 = hVar22;
            hVar32.f6637c = gVar52;
            hVar32.f6638d = A92;
            gVar2 = hVar32;
        } else {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        b bVar4 = bVar3;
        if (bVar4 == null) {
            return gVar2;
        }
        k kVar5 = this.f9269z;
        int i16 = kVar5.f6586h;
        int i17 = kVar5.f6585g;
        if (d2.m.i(i6, i9)) {
            k kVar6 = this.f9269z;
            if (!d2.m.i(kVar6.f6586h, kVar6.f6585g)) {
                a aVar7 = aVar2;
                i11 = aVar7.f6586h;
                i10 = aVar7.f6585g;
                k kVar7 = this.f9269z;
                c A10 = kVar7.A(obj, cVar, eVar, bVar4, kVar7.f9266v, kVar7.f6581c, i11, i10, kVar7, executor);
                bVar4.f6597c = gVar2;
                bVar4.f6598d = A10;
                return bVar4;
            }
        }
        i10 = i17;
        i11 = i16;
        k kVar72 = this.f9269z;
        c A102 = kVar72.A(obj, cVar, eVar, bVar4, kVar72.f9266v, kVar72.f6581c, i11, i10, kVar72, executor);
        bVar4.f6597c = gVar2;
        bVar4.f6598d = A102;
        return bVar4;
    }

    /* renamed from: B */
    public final k clone() {
        k kVar = (k) super.clone();
        kVar.f9266v = kVar.f9266v.clone();
        if (kVar.x != null) {
            kVar.x = new ArrayList(kVar.x);
        }
        k kVar2 = kVar.f9268y;
        if (kVar2 != null) {
            kVar.f9268y = kVar2.clone();
        }
        k kVar3 = kVar.f9269z;
        if (kVar3 != null) {
            kVar.f9269z = kVar3.clone();
        }
        return kVar;
    }

    public final void C(C0261c cVar, Z1.e eVar, a aVar, Executor executor) {
        C0261c cVar2 = cVar;
        a aVar2 = aVar;
        d2.f.b(cVar);
        if (this.f9260B) {
            c A9 = A(new Object(), cVar, eVar, (d) null, this.f9266v, aVar2.f6581c, aVar2.f6586h, aVar2.f6585g, aVar, executor);
            c f9 = cVar.f();
            if (!A9.d(f9) || (!aVar2.f6584f && f9.k())) {
                this.f9263s.b(cVar);
                cVar.i(A9);
                m mVar = this.f9263s;
                synchronized (mVar) {
                    mVar.f9304f.f6194a.add(cVar);
                    u uVar = mVar.f9302d;
                    ((Set) uVar.f6192c).add(A9);
                    if (!uVar.f6191b) {
                        A9.j();
                    } else {
                        A9.clear();
                        Log.isLoggable("RequestTracker", 2);
                        ((HashSet) uVar.f6193d).add(A9);
                    }
                }
                return;
            }
            d2.f.c(f9, "Argument must not be null");
            if (!f9.isRunning()) {
                f9.j();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* JADX WARNING: type inference failed for: r2v4, types: [Q1.e, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v0, types: [Q1.e, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v1, types: [Q1.e, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v2, types: [Q1.e, java.lang.Object] */
    public final void D(ImageView imageView) {
        a aVar;
        C0259a aVar2;
        d2.m.a();
        d2.f.b(imageView);
        if (!a.i(this.f6579a, 2048) && imageView.getScaleType() != null) {
            switch (j.f9257a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVar = clone().j(p.f4713d, new Object());
                    break;
                case 2:
                    aVar = clone().j(p.f4712c, new Object());
                    aVar.f6593p = true;
                    break;
                case 3:
                case 4:
                case 5:
                    aVar = clone().j(p.f4711b, new Object());
                    aVar.f6593p = true;
                    break;
                case 6:
                    aVar = clone().j(p.f4712c, new Object());
                    aVar.f6593p = true;
                    break;
            }
        }
        aVar = this;
        this.f9265u.f9235c.getClass();
        Class cls = this.f9264t;
        if (Bitmap.class.equals(cls)) {
            aVar2 = new C0259a(imageView, 0);
        } else if (Drawable.class.isAssignableFrom(cls)) {
            aVar2 = new C0259a(imageView, 1);
        } else {
            throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
        }
        C(aVar2, (Z1.e) null, aVar, d2.f.f15660a);
    }

    public final k E(Object obj) {
        if (this.f6592o) {
            return clone().E(obj);
        }
        this.f9267w = obj;
        this.f9260B = true;
        n();
        return this;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!super.equals(kVar)) {
            return false;
        }
        if (!Objects.equals(this.f9264t, kVar.f9264t) || !this.f9266v.equals(kVar.f9266v) || !Objects.equals(this.f9267w, kVar.f9267w) || !Objects.equals(this.x, kVar.x) || !Objects.equals(this.f9268y, kVar.f9268y) || !Objects.equals(this.f9269z, kVar.f9269z) || this.f9259A != kVar.f9259A || this.f9260B != kVar.f9260B) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return d2.m.g(this.f9260B ? 1 : 0, d2.m.g(this.f9259A ? 1 : 0, d2.m.h(d2.m.h(d2.m.h(d2.m.h(d2.m.h(d2.m.h(d2.m.h(super.hashCode(), this.f9264t), this.f9266v), this.f9267w), this.x), this.f9268y), this.f9269z), (Object) null)));
    }

    public final k y(Z1.e eVar) {
        if (this.f6592o) {
            return clone().y(eVar);
        }
        if (eVar != null) {
            if (this.x == null) {
                this.x = new ArrayList();
            }
            this.x.add(eVar);
        }
        n();
        return this;
    }

    /* renamed from: z */
    public final k a(a aVar) {
        d2.f.b(aVar);
        return (k) super.a(aVar);
    }
}
