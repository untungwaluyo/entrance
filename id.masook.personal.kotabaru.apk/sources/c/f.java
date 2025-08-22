package C;

import B.c;
import B.d;
import B.e;
import B.h;
import B.i;
import I7.n;
import I7.t;
import I7.w;
import I8.y;
import V7.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f468a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f469b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f470c;

    /* renamed from: d  reason: collision with root package name */
    public Object f471d;

    /* renamed from: e  reason: collision with root package name */
    public Object f472e;

    /* renamed from: f  reason: collision with root package name */
    public Serializable f473f;

    /* renamed from: g  reason: collision with root package name */
    public Serializable f474g;

    /* renamed from: h  reason: collision with root package name */
    public Object f475h;

    /* renamed from: i  reason: collision with root package name */
    public Object f476i;

    public /* synthetic */ f() {
    }

    /* JADX WARNING: type inference failed for: r10v2, types: [C.m, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(C.g r7, int r8, java.util.ArrayList r9, C.m r10) {
        /*
            r6 = this;
            C.p r7 = r7.f480d
            C.m r0 = r7.f503c
            if (r0 != 0) goto L_0x00e3
            java.lang.Object r0 = r6.f471d
            B.e r0 = (B.e) r0
            C.l r1 = r0.f221d
            if (r7 == r1) goto L_0x00e3
            C.n r0 = r0.f223e
            if (r7 != r0) goto L_0x0014
            goto L_0x00e3
        L_0x0014:
            if (r10 != 0) goto L_0x002a
            C.m r10 = new C.m
            r10.<init>()
            r0 = 0
            r10.f491a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.f492b = r0
            r10.f491a = r7
            r9.add(r10)
        L_0x002a:
            r7.f503c = r10
            java.util.ArrayList r0 = r10.f492b
            r0.add(r7)
            C.g r0 = r7.f508h
            java.util.ArrayList r1 = r0.f486k
            java.util.Iterator r1 = r1.iterator()
        L_0x0039:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x004f
            java.lang.Object r2 = r1.next()
            C.e r2 = (C.e) r2
            boolean r3 = r2 instanceof C.g
            if (r3 == 0) goto L_0x0039
            C.g r2 = (C.g) r2
            r6.a(r2, r8, r9, r10)
            goto L_0x0039
        L_0x004f:
            C.g r1 = r7.f509i
            java.util.ArrayList r2 = r1.f486k
            java.util.Iterator r2 = r2.iterator()
        L_0x0057:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x006d
            java.lang.Object r3 = r2.next()
            C.e r3 = (C.e) r3
            boolean r4 = r3 instanceof C.g
            if (r4 == 0) goto L_0x0057
            C.g r3 = (C.g) r3
            r6.a(r3, r8, r9, r10)
            goto L_0x0057
        L_0x006d:
            r2 = 1
            if (r8 != r2) goto L_0x0095
            boolean r3 = r7 instanceof C.n
            if (r3 == 0) goto L_0x0095
            r3 = r7
            C.n r3 = (C.n) r3
            C.g r3 = r3.f493k
            java.util.ArrayList r3 = r3.f486k
            java.util.Iterator r3 = r3.iterator()
        L_0x007f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0095
            java.lang.Object r4 = r3.next()
            C.e r4 = (C.e) r4
            boolean r5 = r4 instanceof C.g
            if (r5 == 0) goto L_0x007f
            C.g r4 = (C.g) r4
            r6.a(r4, r8, r9, r10)
            goto L_0x007f
        L_0x0095:
            java.util.ArrayList r0 = r0.f487l
            java.util.Iterator r0 = r0.iterator()
        L_0x009b:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00ab
            java.lang.Object r3 = r0.next()
            C.g r3 = (C.g) r3
            r6.a(r3, r8, r9, r10)
            goto L_0x009b
        L_0x00ab:
            java.util.ArrayList r0 = r1.f487l
            java.util.Iterator r0 = r0.iterator()
        L_0x00b1:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00c1
            java.lang.Object r1 = r0.next()
            C.g r1 = (C.g) r1
            r6.a(r1, r8, r9, r10)
            goto L_0x00b1
        L_0x00c1:
            if (r8 != r2) goto L_0x00e3
            boolean r0 = r7 instanceof C.n
            if (r0 == 0) goto L_0x00e3
            C.n r7 = (C.n) r7
            C.g r7 = r7.f493k
            java.util.ArrayList r7 = r7.f487l
            java.util.Iterator r7 = r7.iterator()
        L_0x00d1:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x00e3
            java.lang.Object r0 = r7.next()
            C.g r0 = (C.g) r0
            r6.a(r0, r8, r9, r10)     // Catch:{ all -> 0x00e1 }
            goto L_0x00d1
        L_0x00e1:
            r7 = move-exception
            throw r7
        L_0x00e3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.f.a(C.g, int, java.util.ArrayList, C.m):void");
    }

    public void b(e eVar) {
        int i6;
        int i9;
        int i10;
        int i11;
        e eVar2 = eVar;
        Iterator it = eVar2.f265q0.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int[] iArr = dVar.f243p0;
            int i12 = iArr[0];
            int i13 = iArr[1];
            if (dVar.g0 == 8) {
                dVar.f215a = true;
            } else {
                float f9 = dVar.f250w;
                if (f9 < 1.0f && i12 == 3) {
                    dVar.f245r = 2;
                }
                float f10 = dVar.f252z;
                if (f10 < 1.0f && i13 == 3) {
                    dVar.f246s = 2;
                }
                if (dVar.f211W > 0.0f) {
                    if (i12 == 3 && (i13 == 2 || i13 == 1)) {
                        dVar.f245r = 3;
                    } else if (i13 == 3 && (i12 == 2 || i12 == 1)) {
                        dVar.f246s = 3;
                    } else if (i12 == 3 && i13 == 3) {
                        if (dVar.f245r == 0) {
                            dVar.f245r = 3;
                        }
                        if (dVar.f246s == 0) {
                            dVar.f246s = 3;
                        }
                    }
                }
                c cVar = dVar.f200K;
                c cVar2 = dVar.f198I;
                if (i12 == 3 && dVar.f245r == 1 && (cVar2.f186f == null || cVar.f186f == null)) {
                    i12 = 2;
                }
                c cVar3 = dVar.f201L;
                c cVar4 = dVar.f199J;
                if (i13 == 3 && dVar.f246s == 1 && (cVar4.f186f == null || cVar3.f186f == null)) {
                    i6 = 2;
                } else {
                    i6 = i13;
                }
                l lVar = dVar.f221d;
                lVar.f504d = i12;
                int i14 = dVar.f245r;
                lVar.f501a = i14;
                n nVar = dVar.f223e;
                nVar.f504d = i6;
                int i15 = dVar.f246s;
                nVar.f501a = i15;
                if ((i12 == 4 || i12 == 1 || i12 == 2) && (i6 == 4 || i6 == 1 || i6 == 2)) {
                    int q5 = dVar.q();
                    if (i12 == 4) {
                        i9 = (eVar.q() - cVar2.f187g) - cVar.f187g;
                        i12 = 1;
                    } else {
                        i9 = q5;
                    }
                    int k2 = dVar.k();
                    if (i6 == 4) {
                        i10 = (eVar.k() - cVar4.f187g) - cVar3.f187g;
                        i11 = 1;
                    } else {
                        i11 = i6;
                        i10 = k2;
                    }
                    f(i12, i9, i11, i10, dVar);
                    dVar.f221d.f505e.d(dVar.q());
                    dVar.f223e.f505e.d(dVar.k());
                    dVar.f215a = true;
                } else {
                    int[] iArr2 = eVar2.f243p0;
                    c[] cVarArr = dVar.Q;
                    if (i12 == 3 && (i6 == 2 || i6 == 1)) {
                        if (i14 == 3) {
                            if (i6 == 2) {
                                f(2, 0, 2, 0, dVar);
                            }
                            int k5 = dVar.k();
                            f(1, (int) ((((float) k5) * dVar.f211W) + 0.5f), 1, k5, dVar);
                            dVar.f221d.f505e.d(dVar.q());
                            dVar.f223e.f505e.d(dVar.k());
                            dVar.f215a = true;
                        } else if (i14 == 1) {
                            f(2, 0, i6, 0, dVar);
                            dVar.f221d.f505e.f488m = dVar.q();
                        } else if (i14 == 2) {
                            int i16 = iArr2[0];
                            if (i16 == 1 || i16 == 4) {
                                f(1, (int) ((f9 * ((float) eVar.q())) + 0.5f), i6, dVar.k(), dVar);
                                dVar.f221d.f505e.d(dVar.q());
                                dVar.f223e.f505e.d(dVar.k());
                                dVar.f215a = true;
                            }
                        } else if (cVarArr[0].f186f == null || cVarArr[1].f186f == null) {
                            f(2, 0, i6, 0, dVar);
                            dVar.f221d.f505e.d(dVar.q());
                            dVar.f223e.f505e.d(dVar.k());
                            dVar.f215a = true;
                        }
                    }
                    if (i6 == 3 && (i12 == 2 || i12 == 1)) {
                        if (i15 == 3) {
                            if (i12 == 2) {
                                f(2, 0, 2, 0, dVar);
                            }
                            int q9 = dVar.q();
                            float f11 = dVar.f211W;
                            if (dVar.f212X == -1) {
                                f11 = 1.0f / f11;
                            }
                            f(1, q9, 1, (int) ((((float) q9) * f11) + 0.5f), dVar);
                            dVar.f221d.f505e.d(dVar.q());
                            dVar.f223e.f505e.d(dVar.k());
                            dVar.f215a = true;
                        } else if (i15 == 1) {
                            f(i12, 0, 2, 0, dVar);
                            dVar.f223e.f505e.f488m = dVar.k();
                        } else if (i15 == 2) {
                            int i17 = iArr2[1];
                            if (i17 == 1 || i17 == 4) {
                                f(i12, dVar.q(), 1, (int) ((f10 * ((float) eVar.k())) + 0.5f), dVar);
                                dVar.f221d.f505e.d(dVar.q());
                                dVar.f223e.f505e.d(dVar.k());
                                dVar.f215a = true;
                            }
                        } else if (cVarArr[2].f186f == null || cVarArr[3].f186f == null) {
                            f(2, 0, i6, 0, dVar);
                            dVar.f221d.f505e.d(dVar.q());
                            dVar.f223e.f505e.d(dVar.k());
                            dVar.f215a = true;
                        }
                    }
                    if (i12 == 3 && i6 == 3) {
                        if (i14 == 1 || i15 == 1) {
                            f(2, 0, 2, 0, dVar);
                            dVar.f221d.f505e.f488m = dVar.q();
                            dVar.f223e.f505e.f488m = dVar.k();
                        } else if (i15 == 2 && i14 == 2 && iArr2[0] == 1 && iArr2[1] == 1) {
                            f(1, (int) ((f9 * ((float) eVar.q())) + 0.5f), 1, (int) ((f10 * ((float) eVar.k())) + 0.5f), dVar);
                            dVar.f221d.f505e.d(dVar.q());
                            dVar.f223e.f505e.d(dVar.k());
                            dVar.f215a = true;
                        }
                    }
                }
            }
        }
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.f473f;
        arrayList.clear();
        e eVar = (e) this.f472e;
        eVar.f221d.f();
        eVar.f223e.f();
        arrayList.add(eVar.f221d);
        arrayList.add(eVar.f223e);
        Iterator it = eVar.f265q0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar instanceof h) {
                p pVar = new p(dVar);
                dVar.f221d.f();
                dVar.f223e.f();
                pVar.f506f = ((h) dVar).f327u0;
                arrayList.add(pVar);
            } else {
                if (dVar.x()) {
                    if (dVar.f217b == null) {
                        dVar.f217b = new d(dVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f217b);
                } else {
                    arrayList.add(dVar.f221d);
                }
                if (dVar.y()) {
                    if (dVar.f219c == null) {
                        dVar.f219c = new d(dVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f219c);
                } else {
                    arrayList.add(dVar.f223e);
                }
                if (dVar instanceof i) {
                    arrayList.add(new p(dVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((p) it2.next()).f();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p pVar2 = (p) it3.next();
            if (pVar2.f502b != eVar) {
                pVar2.d();
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f474g;
        arrayList2.clear();
        e eVar2 = (e) this.f471d;
        e(eVar2.f221d, 0, arrayList2);
        e(eVar2.f223e, 1, arrayList2);
        this.f469b = false;
    }

    public int d(e eVar, int i6) {
        ArrayList arrayList;
        int i9;
        int i10;
        long j;
        p pVar;
        p pVar2;
        float f9;
        long j5;
        e eVar2 = eVar;
        int i11 = i6;
        ArrayList arrayList2 = (ArrayList) this.f474g;
        int size = arrayList2.size();
        int i12 = 0;
        long j9 = 0;
        while (i12 < size) {
            p pVar3 = ((m) arrayList2.get(i12)).f491a;
            if (!(pVar3 instanceof d) ? i11 != 0 ? (pVar3 instanceof n) : (pVar3 instanceof l) : ((d) pVar3).f506f == i11) {
                if (i11 == 0) {
                    pVar = eVar2.f221d;
                } else {
                    pVar = eVar2.f223e;
                }
                g gVar = pVar.f508h;
                if (i11 == 0) {
                    pVar2 = eVar2.f221d;
                } else {
                    pVar2 = eVar2.f223e;
                }
                g gVar2 = pVar2.f509i;
                boolean contains = pVar3.f508h.f487l.contains(gVar);
                g gVar3 = pVar3.f509i;
                boolean contains2 = gVar3.f487l.contains(gVar2);
                long j10 = pVar3.j();
                g gVar4 = pVar3.f508h;
                if (!contains || !contains2) {
                    arrayList = arrayList2;
                    i10 = size;
                    i9 = i12;
                    if (contains) {
                        j = Math.max(m.b(gVar4, (long) gVar4.f482f), ((long) gVar4.f482f) + j10);
                    } else if (contains2) {
                        j = Math.max(-m.a(gVar3, (long) gVar3.f482f), ((long) (-gVar3.f482f)) + j10);
                    } else {
                        j = (pVar3.j() + ((long) gVar4.f482f)) - ((long) gVar3.f482f);
                    }
                } else {
                    long b9 = m.b(gVar4, 0);
                    ArrayList arrayList3 = arrayList2;
                    i10 = size;
                    long a3 = m.a(gVar3, 0);
                    long j11 = b9 - j10;
                    int i13 = gVar3.f482f;
                    arrayList = arrayList3;
                    i9 = i12;
                    if (j11 >= ((long) (-i13))) {
                        j11 += (long) i13;
                    }
                    long j12 = (long) gVar4.f482f;
                    long j13 = ((-a3) - j10) - j12;
                    if (j13 >= j12) {
                        j13 -= j12;
                    }
                    d dVar = pVar3.f502b;
                    if (i11 == 0) {
                        f9 = dVar.f222d0;
                    } else if (i11 == 1) {
                        f9 = dVar.e0;
                    } else {
                        dVar.getClass();
                        f9 = -1.0f;
                    }
                    if (f9 > 0.0f) {
                        j5 = (long) ((((float) j11) / (1.0f - f9)) + (((float) j13) / f9));
                    } else {
                        j5 = 0;
                    }
                    float f10 = (float) j5;
                    j = (((long) gVar4.f482f) + ((((long) ((f10 * f9) + 0.5f)) + j10) + ((long) android.support.v4.media.session.h.g(1.0f, f9, f10, 0.5f)))) - ((long) gVar3.f482f);
                }
            } else {
                arrayList = arrayList2;
                i10 = size;
                i9 = i12;
                j = 0;
            }
            j9 = Math.max(j9, j);
            i12 = i9 + 1;
            eVar2 = eVar;
            size = i10;
            arrayList2 = arrayList;
        }
        return (int) j9;
    }

    public void e(p pVar, int i6, ArrayList arrayList) {
        g gVar;
        Iterator it = pVar.f508h.f486k.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            gVar = pVar.f509i;
            if (!hasNext) {
                break;
            }
            e eVar = (e) it.next();
            if (eVar instanceof g) {
                a((g) eVar, i6, arrayList, (m) null);
            } else if (eVar instanceof p) {
                a(((p) eVar).f508h, i6, arrayList, (m) null);
            }
        }
        Iterator it2 = gVar.f486k.iterator();
        while (it2.hasNext()) {
            e eVar2 = (e) it2.next();
            if (eVar2 instanceof g) {
                a((g) eVar2, i6, arrayList, (m) null);
            } else if (eVar2 instanceof p) {
                a(((p) eVar2).f509i, i6, arrayList, (m) null);
            }
        }
        if (i6 == 1) {
            Iterator it3 = ((n) pVar).f493k.f486k.iterator();
            while (it3.hasNext()) {
                e eVar3 = (e) it3.next();
                if (eVar3 instanceof g) {
                    a((g) eVar3, i6, arrayList, (m) null);
                }
            }
        }
    }

    public void f(int i6, int i9, int i10, int i11, d dVar) {
        b bVar = (b) this.f476i;
        bVar.f452a = i6;
        bVar.f453b = i10;
        bVar.f454c = i9;
        bVar.f455d = i11;
        ((E.f) this.f475h).b(dVar, bVar);
        dVar.O(bVar.f456e);
        dVar.L(bVar.f457f);
        dVar.f194E = bVar.f459h;
        dVar.I(bVar.f458g);
    }

    public void g() {
        boolean z9;
        a aVar;
        Iterator it = ((e) this.f471d).f265q0.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (!dVar.f215a) {
                int[] iArr = dVar.f243p0;
                boolean z10 = false;
                int i6 = iArr[0];
                int i9 = iArr[1];
                int i10 = dVar.f245r;
                int i11 = dVar.f246s;
                if (i6 == 2 || (i6 == 3 && i10 == 1)) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (i9 == 2 || (i9 == 3 && i11 == 1)) {
                    z10 = true;
                }
                h hVar = dVar.f221d.f505e;
                boolean z11 = hVar.j;
                h hVar2 = dVar.f223e.f505e;
                boolean z12 = hVar2.j;
                if (z11 && z12) {
                    f(1, hVar.f483g, 1, hVar2.f483g, dVar);
                    dVar.f215a = true;
                } else if (z11 && z10) {
                    f(1, hVar.f483g, 2, hVar2.f483g, dVar);
                    if (i9 == 3) {
                        dVar.f223e.f505e.f488m = dVar.k();
                    } else {
                        dVar.f223e.f505e.d(dVar.k());
                        dVar.f215a = true;
                    }
                } else if (z12 && z9) {
                    f(2, hVar.f483g, 1, hVar2.f483g, dVar);
                    if (i6 == 3) {
                        dVar.f221d.f505e.f488m = dVar.q();
                    } else {
                        dVar.f221d.f505e.d(dVar.q());
                        dVar.f215a = true;
                    }
                }
                if (dVar.f215a && (aVar = dVar.f223e.f494l) != null) {
                    aVar.d(dVar.f216a0);
                }
            }
        }
    }

    public String toString() {
        switch (this.f468a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                if (this.f469b) {
                    arrayList.add("isRegularFile");
                }
                if (this.f470c) {
                    arrayList.add("isDirectory");
                }
                Long l5 = (Long) this.f472e;
                if (l5 != null) {
                    arrayList.add("byteCount=" + l5);
                }
                Long l7 = (Long) this.f473f;
                if (l7 != null) {
                    arrayList.add("createdAt=" + l7);
                }
                Long l8 = (Long) this.f474g;
                if (l8 != null) {
                    arrayList.add("lastModifiedAt=" + l8);
                }
                Long l9 = (Long) this.f475h;
                if (l9 != null) {
                    arrayList.add("lastAccessedAt=" + l9);
                }
                Map map = (Map) this.f476i;
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return n.b0(arrayList, ", ", "FileMetadata(", ")", (l) null, 56);
            default:
                return super.toString();
        }
    }

    public f(boolean z9, boolean z10, y yVar, Long l5, Long l7, Long l8, Long l9, Map map) {
        k.f(map, "extras");
        this.f469b = z9;
        this.f470c = z10;
        this.f471d = yVar;
        this.f472e = l5;
        this.f473f = l7;
        this.f474g = l8;
        this.f475h = l9;
        this.f476i = w.M(map);
    }

    public /* synthetic */ f(boolean z9, boolean z10, y yVar, Long l5, Long l7, Long l8, Long l9) {
        this(z9, z10, yVar, l5, l7, l8, l9, t.f2837a);
    }
}
