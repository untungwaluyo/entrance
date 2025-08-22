package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.C0515z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

final class ab {

    /* renamed from: a  reason: collision with root package name */
    private C0515z f9565a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f9566b = 50;

    /* renamed from: c  reason: collision with root package name */
    private ai f9567c = new ai();

    /* renamed from: d  reason: collision with root package name */
    private Context f9568d;

    /* renamed from: e  reason: collision with root package name */
    private int f9569e = 3;

    /* renamed from: f  reason: collision with root package name */
    private aa f9570f = aa.INITIALIZED;

    /* renamed from: g  reason: collision with root package name */
    private C0499r f9571g = new C0499r();

    /* renamed from: h  reason: collision with root package name */
    private List<C0499r> f9572h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private int f9573i = -1;
    private List<C0499r> j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private boolean f9574k = false;

    /* renamed from: l  reason: collision with root package name */
    private boolean f9575l = false;

    /* renamed from: m  reason: collision with root package name */
    private int f9576m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f9577n = 0;

    /* renamed from: o  reason: collision with root package name */
    private boolean f9578o = false;

    public ab(Context context) {
        this.f9568d = context;
    }

    /* access modifiers changed from: private */
    /* renamed from: c */
    public synchronized void b(Runnable runnable) {
        try {
            c(0);
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            int i9 = -1;
            while (i6 < this.f9571g.f12958e.size()) {
                ad adVar = this.f9571g.f12958e.get(i6);
                if (i9 != -1) {
                    if (i9 == adVar.f9582b) {
                        i6++;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int i10 = adVar.f9582b;
                int i11 = i6;
                while (i6 < this.f9571g.f12958e.size() && this.f9571g.f12958e.get(i6).f9582b == i10) {
                    arrayList2.add(Integer.valueOf(this.f9571g.f12958e.get(i6).f9583c));
                    i11 = i6;
                    i6++;
                }
                arrayList.add(arrayList2);
                i9 = i10;
                i6 = i11;
                i6++;
            }
            this.f9571g.f12956c = arrayList;
            C0513y yVar = new C0513y();
            C0499r rVar = this.f9571g;
            List<C0499r> list = this.j;
            List<C0499r> list2 = this.f9572h;
            yVar.f13120d = rVar;
            C0505u uVar = yVar.f13121e;
            uVar.f13069b = new ArrayList(list2);
            ArrayList arrayList3 = new ArrayList(list);
            uVar.f13070c = arrayList3;
            arrayList3.add(rVar);
            uVar.f13072e = ac.b(uVar.f13070c);
            uVar.f13071d = new ArrayList(rVar.f12956c);
            uVar.f13068a = ac.b(list).size();
            ArrayList arrayList4 = new ArrayList();
            uVar.f13074h = arrayList4;
            arrayList4.add(uVar.f13072e);
            for (int i12 = 0; i12 < list2.size(); i12++) {
                uVar.f13074h.add(list2.get(i12).f12956c);
            }
            uVar.f13073f = new ArrayList();
            for (int i13 = 0; i13 < uVar.f13074h.size(); i13++) {
                uVar.f13073f.addAll(uVar.f13074h.get(i13));
            }
            yVar.f13118b = yVar.d(yVar.f13121e.f13071d, 0, C0511x.INTRA_SESSION);
            C0505u uVar2 = yVar.f13121e;
            yVar.f13119c = yVar.d(uVar2.f13072e, uVar2.f13068a, C0511x.INTRA_FACETEC_SESSION);
            C0505u uVar3 = yVar.f13121e;
            boolean d9 = yVar.d(uVar3.f13073f, uVar3.f13072e.size(), C0511x.INTER_FACETEC_SESSION);
            yVar.f13117a = d9;
            C0499r rVar2 = yVar.f13120d;
            rVar2.f12959f = yVar.f13118b ? C0509w.DETECTED : C0509w.NOT_DETECTED;
            rVar2.f12961h = yVar.f13119c ? C0509w.DETECTED : C0509w.NOT_DETECTED;
            rVar2.f12960g = d9 ? C0509w.DETECTED : C0509w.NOT_DETECTED;
            yVar.f13121e = new C0505u();
            this.f9571g = yVar.f13120d;
            if (runnable != null) {
                runnable.run();
            }
            this.f9567c.b(true);
            db.d(new C(this, 0));
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public synchronized void j() {
        if (this.f9578o) {
            C0497q.d(this.f9568d, C0469c.F2F_ERROR, "Error 4472", (Throwable) null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.j.size() > 0) {
            List<C0499r> list = this.j;
            arrayList = new ArrayList(Arrays.asList(new C0499r[]{list.get(list.size() - 1)}));
        }
        arrayList.add(this.f9571g);
        ArrayList arrayList2 = new ArrayList(Arrays.asList(new C0499r[]{ac.d(arrayList)}));
        arrayList2.addAll(this.f9572h);
        C0515z zVar = new C0515z(this.f9568d);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C0499r rVar = (C0499r) it.next();
            C0507v vVar = new C0507v();
            List<List<Integer>> list2 = rVar.f12956c;
            vVar.f13079b = list2;
            vVar.f13080c = list2.size();
            vVar.f13081d = rVar.f12959f;
            vVar.f13082e = rVar.f12961h;
            vVar.f13083h = rVar.f12960g;
            vVar.f13078a = ac.b(vVar.a().toString());
            arrayList3.add(vVar);
        }
        zVar.f13124b = arrayList3;
        zVar.f13125c = arrayList2.size();
        zVar.f13127e = ac.b(zVar.d().toString());
        int b9 = ac.b(zVar.d().toString());
        zVar.f13127e = b9;
        if (b9 > 4500) {
            List<C0507v> list3 = zVar.f13124b;
            list3.remove(list3.size() - 1);
            zVar.f13127e = ac.b(zVar.d().toString());
            List<C0515z.c> c9 = zVar.c();
            for (int size = c9.size() - 1; size >= 0 && zVar.f13127e > 4500; size--) {
                zVar.f13124b.remove(c9.get(size).f13149b);
                zVar.f13127e = ac.b(zVar.d().toString());
            }
        }
        this.f9565a = zVar;
        C0473e.a(this.f9568d, zVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0038, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void d(boolean r3, java.lang.Runnable r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.facetec.sdk.aa r0 = r2.f9570f     // Catch:{ all -> 0x0027 }
            com.facetec.sdk.aa r1 = com.facetec.sdk.aa.ENDED     // Catch:{ all -> 0x0027 }
            if (r0 == r1) goto L_0x0037
            boolean r0 = r2.f9578o     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x000c
            goto L_0x0037
        L_0x000c:
            r2.f9570f = r1     // Catch:{ all -> 0x0027 }
            if (r3 != 0) goto L_0x0029
            int r3 = r2.f9577n     // Catch:{ all -> 0x0027 }
            r0 = 1
            int r3 = r3 + r0
            r2.f9577n = r3     // Catch:{ all -> 0x0027 }
            r1 = 3
            if (r3 <= r1) goto L_0x002c
            com.facetec.sdk.r r3 = new com.facetec.sdk.r     // Catch:{ all -> 0x0027 }
            r3.<init>()     // Catch:{ all -> 0x0027 }
            r2.f9571g = r3     // Catch:{ all -> 0x0027 }
            com.facetec.sdk.ai r3 = r2.f9567c     // Catch:{ all -> 0x0027 }
            r3.b(r0)     // Catch:{ all -> 0x0027 }
            monitor-exit(r2)
            return
        L_0x0027:
            r3 = move-exception
            goto L_0x0039
        L_0x0029:
            r3 = 0
            r2.f9577n = r3     // Catch:{ all -> 0x0027 }
        L_0x002c:
            com.facetec.sdk.D r3 = new com.facetec.sdk.D     // Catch:{ all -> 0x0027 }
            r0 = 0
            r3.<init>(r2, r4, r0)     // Catch:{ all -> 0x0027 }
            com.facetec.sdk.db.d(r3)     // Catch:{ all -> 0x0027 }
            monitor-exit(r2)
            return
        L_0x0037:
            monitor-exit(r2)
            return
        L_0x0039:
            monitor-exit(r2)     // Catch:{ all -> 0x0027 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ab.d(boolean, java.lang.Runnable):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0011, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean e() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.facetec.sdk.aa r0 = r2.f9570f     // Catch:{ all -> 0x000e }
            com.facetec.sdk.aa r1 = com.facetec.sdk.aa.STARTED     // Catch:{ all -> 0x000e }
            if (r0 != r1) goto L_0x0010
            boolean r0 = r2.f9578o     // Catch:{ all -> 0x000e }
            if (r0 != 0) goto L_0x0010
            monitor-exit(r2)
            r0 = 1
            return r0
        L_0x000e:
            r0 = move-exception
            goto L_0x0013
        L_0x0010:
            monitor-exit(r2)
            r0 = 0
            return r0
        L_0x0013:
            monitor-exit(r2)     // Catch:{ all -> 0x000e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ab.e():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r6 = this;
            boolean r0 = r6.a()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            com.facetec.sdk.ai r0 = r6.f9567c
            java.lang.Object r1 = r0.f9671b
            monitor-enter(r1)
            boolean r2 = r0.f9672d     // Catch:{ all -> 0x0013 }
            r3 = 1
            if (r2 != r3) goto L_0x0015
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            return
        L_0x0013:
            r0 = move-exception
            goto L_0x002f
        L_0x0015:
            java.lang.Object r2 = r0.f9671b     // Catch:{ InterruptedException -> 0x002d }
            r4 = 5000(0x1388, double:2.4703E-320)
            r2.wait(r4)     // Catch:{ InterruptedException -> 0x002d }
            boolean r2 = com.facetec.sdk.ai.f9670c     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x002b
            boolean r0 = r0.f9672d     // Catch:{ all -> 0x0013 }
            if (r0 != r3) goto L_0x0025
            goto L_0x002b
        L_0x0025:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch:{ all -> 0x0013 }
            r0.<init>()     // Catch:{ all -> 0x0013 }
            throw r0     // Catch:{ all -> 0x0013 }
        L_0x002b:
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            return
        L_0x002d:
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            return
        L_0x002f:
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ab.f():void");
    }

    public final synchronized boolean a() {
        return this.f9570f == aa.ENDED;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00fa, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00fc, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b(boolean r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            com.facetec.sdk.aa r0 = r9.f9570f     // Catch:{ all -> 0x0030 }
            com.facetec.sdk.aa r1 = com.facetec.sdk.aa.STARTED     // Catch:{ all -> 0x0030 }
            if (r0 == r1) goto L_0x00fb
            boolean r0 = r9.f9578o     // Catch:{ all -> 0x0030 }
            if (r0 == 0) goto L_0x000d
            goto L_0x00fb
        L_0x000d:
            r9.f9570f = r1     // Catch:{ all -> 0x0030 }
            r0 = 0
            r9.f9574k = r0     // Catch:{ all -> 0x0030 }
            r9.f9575l = r0     // Catch:{ all -> 0x0030 }
            int r1 = r9.f9573i     // Catch:{ all -> 0x0030 }
            int r1 = r1 + 1
            r9.f9573i = r1     // Catch:{ all -> 0x0030 }
            com.facetec.sdk.ai r1 = r9.f9567c     // Catch:{ all -> 0x0030 }
            r1.b(r0)     // Catch:{ all -> 0x0030 }
            int r1 = r9.f9573i     // Catch:{ all -> 0x0030 }
            if (r1 != 0) goto L_0x00c3
            com.facetec.sdk.z r10 = r9.f9565a     // Catch:{ all -> 0x0030 }
            if (r10 != 0) goto L_0x0033
            android.content.Context r10 = r9.f9568d     // Catch:{ all -> 0x0030 }
            com.facetec.sdk.z r10 = com.facetec.sdk.C0473e.d(r10)     // Catch:{ all -> 0x0030 }
            r9.f9565a = r10     // Catch:{ all -> 0x0030 }
            goto L_0x0033
        L_0x0030:
            r10 = move-exception
            goto L_0x00fd
        L_0x0033:
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x0030 }
            r10.<init>()     // Catch:{ all -> 0x0030 }
            com.facetec.sdk.z r1 = r9.f9565a     // Catch:{ all -> 0x0030 }
            java.util.List<com.facetec.sdk.v> r1 = r1.f13124b     // Catch:{ all -> 0x0030 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0030 }
        L_0x0040:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x005a
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x0030 }
            com.facetec.sdk.v r2 = (com.facetec.sdk.C0507v) r2     // Catch:{ all -> 0x0030 }
            java.util.List<java.util.List<java.lang.Integer>> r3 = r2.f13079b     // Catch:{ all -> 0x0030 }
            int r3 = r3.size()     // Catch:{ all -> 0x0030 }
            if (r3 <= 0) goto L_0x0040
            java.util.List<java.util.List<java.lang.Integer>> r2 = r2.f13079b     // Catch:{ all -> 0x0030 }
            r10.add(r2)     // Catch:{ all -> 0x0030 }
            goto L_0x0040
        L_0x005a:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0030 }
            r1.<init>()     // Catch:{ all -> 0x0030 }
            r2 = 0
        L_0x0060:
            int r3 = r10.size()     // Catch:{ all -> 0x0030 }
            if (r2 >= r3) goto L_0x00bc
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0030 }
            r3.<init>()     // Catch:{ all -> 0x0030 }
            com.facetec.sdk.r r4 = new com.facetec.sdk.r     // Catch:{ all -> 0x0030 }
            r4.<init>()     // Catch:{ all -> 0x0030 }
            java.lang.Object r5 = r10.get(r2)     // Catch:{ all -> 0x0030 }
            java.util.List r5 = (java.util.List) r5     // Catch:{ all -> 0x0030 }
            r4.f12956c = r5     // Catch:{ all -> 0x0030 }
            r5 = 0
        L_0x0079:
            java.util.List<java.util.List<java.lang.Integer>> r6 = r4.f12956c     // Catch:{ all -> 0x0030 }
            int r6 = r6.size()     // Catch:{ all -> 0x0030 }
            if (r5 >= r6) goto L_0x00b4
            r6 = 0
        L_0x0082:
            java.util.List<java.util.List<java.lang.Integer>> r7 = r4.f12956c     // Catch:{ all -> 0x0030 }
            java.lang.Object r7 = r7.get(r5)     // Catch:{ all -> 0x0030 }
            java.util.List r7 = (java.util.List) r7     // Catch:{ all -> 0x0030 }
            int r7 = r7.size()     // Catch:{ all -> 0x0030 }
            if (r6 >= r7) goto L_0x00b1
            com.facetec.sdk.ad r7 = new com.facetec.sdk.ad     // Catch:{ all -> 0x0030 }
            r7.<init>()     // Catch:{ all -> 0x0030 }
            r7.f9582b = r5     // Catch:{ all -> 0x0030 }
            java.util.List<java.util.List<java.lang.Integer>> r8 = r4.f12956c     // Catch:{ all -> 0x0030 }
            java.lang.Object r8 = r8.get(r5)     // Catch:{ all -> 0x0030 }
            java.util.List r8 = (java.util.List) r8     // Catch:{ all -> 0x0030 }
            java.lang.Object r8 = r8.get(r6)     // Catch:{ all -> 0x0030 }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x0030 }
            int r8 = r8.intValue()     // Catch:{ all -> 0x0030 }
            r7.f9583c = r8     // Catch:{ all -> 0x0030 }
            r3.add(r7)     // Catch:{ all -> 0x0030 }
            int r6 = r6 + 1
            goto L_0x0082
        L_0x00b1:
            int r5 = r5 + 1
            goto L_0x0079
        L_0x00b4:
            r4.f12958e = r3     // Catch:{ all -> 0x0030 }
            r1.add(r4)     // Catch:{ all -> 0x0030 }
            int r2 = r2 + 1
            goto L_0x0060
        L_0x00bc:
            java.util.List<com.facetec.sdk.r> r10 = r9.f9572h     // Catch:{ all -> 0x0030 }
            r10.addAll(r1)     // Catch:{ all -> 0x0030 }
            monitor-exit(r9)
            return
        L_0x00c3:
            if (r10 != 0) goto L_0x00f9
            if (r1 <= 0) goto L_0x00f9
            com.facetec.sdk.r r10 = r9.f9571g     // Catch:{ all -> 0x0030 }
            java.util.List<java.util.List<java.lang.Integer>> r10 = r10.f12956c     // Catch:{ all -> 0x0030 }
            int r10 = r10.size()     // Catch:{ all -> 0x0030 }
            if (r10 <= 0) goto L_0x00f9
            r9.f9576m = r0     // Catch:{ all -> 0x0030 }
            java.util.List<com.facetec.sdk.r> r10 = r9.j     // Catch:{ all -> 0x0030 }
            int r10 = r10.size()     // Catch:{ all -> 0x0030 }
            r1 = 50
            if (r10 != r1) goto L_0x00e2
            java.util.List<com.facetec.sdk.r> r10 = r9.j     // Catch:{ all -> 0x0030 }
            r10.remove(r0)     // Catch:{ all -> 0x0030 }
        L_0x00e2:
            com.facetec.sdk.r r10 = r9.f9571g     // Catch:{ all -> 0x0030 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0030 }
            r0.<init>()     // Catch:{ all -> 0x0030 }
            r10.f12954a = r0     // Catch:{ all -> 0x0030 }
            java.util.List<com.facetec.sdk.r> r10 = r9.j     // Catch:{ all -> 0x0030 }
            com.facetec.sdk.r r0 = r9.f9571g     // Catch:{ all -> 0x0030 }
            r10.add(r0)     // Catch:{ all -> 0x0030 }
            com.facetec.sdk.r r10 = new com.facetec.sdk.r     // Catch:{ all -> 0x0030 }
            r10.<init>()     // Catch:{ all -> 0x0030 }
            r9.f9571g = r10     // Catch:{ all -> 0x0030 }
        L_0x00f9:
            monitor-exit(r9)
            return
        L_0x00fb:
            monitor-exit(r9)
            return
        L_0x00fd:
            monitor-exit(r9)     // Catch:{ all -> 0x0030 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ab.b(boolean):void");
    }

    public final synchronized boolean d() {
        return this.f9570f == aa.STARTED;
    }

    public final synchronized C0499r b() {
        return this.f9571g;
    }

    public final synchronized void c() {
        this.j = null;
        this.f9572h = null;
        this.f9565a = null;
        this.f9578o = true;
        this.f9567c.b(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0047, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0049, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c(byte[] r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.e()     // Catch:{ all -> 0x0037 }
            if (r0 == 0) goto L_0x0048
            int r0 = r2.length     // Catch:{ all -> 0x0037 }
            if (r0 != 0) goto L_0x000b
            goto L_0x0048
        L_0x000b:
            com.facetec.sdk.ad r0 = new com.facetec.sdk.ad     // Catch:{ all -> 0x0037 }
            r0.<init>()     // Catch:{ all -> 0x0037 }
            r0.f9584d = r2     // Catch:{ all -> 0x0037 }
            com.facetec.sdk.r r2 = r1.f9571g     // Catch:{ all -> 0x0037 }
            java.util.List<com.facetec.sdk.ad> r2 = r2.f12958e     // Catch:{ all -> 0x0037 }
            int r2 = r2.size()     // Catch:{ all -> 0x0037 }
            r0.f9585e = r2     // Catch:{ all -> 0x0037 }
            int r2 = r1.f9573i     // Catch:{ all -> 0x0037 }
            r0.f9582b = r2     // Catch:{ all -> 0x0037 }
            com.facetec.sdk.r r2 = r1.f9571g     // Catch:{ all -> 0x0037 }
            java.util.List<com.facetec.sdk.ad> r2 = r2.f12958e     // Catch:{ all -> 0x0037 }
            r2.add(r0)     // Catch:{ all -> 0x0037 }
            com.facetec.sdk.r r2 = r1.f9571g     // Catch:{ all -> 0x0037 }
            java.util.List<com.facetec.sdk.ad> r2 = r2.f12958e     // Catch:{ all -> 0x0037 }
            int r2 = r2.size()     // Catch:{ all -> 0x0037 }
            int r2 = r2 % 20
            if (r2 != 0) goto L_0x0039
            r2 = 1
            r1.f9575l = r2     // Catch:{ all -> 0x0037 }
            goto L_0x0039
        L_0x0037:
            r2 = move-exception
            goto L_0x004a
        L_0x0039:
            boolean r2 = r1.f9575l     // Catch:{ all -> 0x0037 }
            if (r2 == 0) goto L_0x0046
            boolean r2 = r1.f9574k     // Catch:{ all -> 0x0037 }
            if (r2 != 0) goto L_0x0046
            int r2 = r1.f9576m     // Catch:{ all -> 0x0037 }
            r1.c((int) r2)     // Catch:{ all -> 0x0037 }
        L_0x0046:
            monitor-exit(r1)
            return
        L_0x0048:
            monitor-exit(r1)
            return
        L_0x004a:
            monitor-exit(r1)     // Catch:{ all -> 0x0037 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ab.c(byte[]):void");
    }

    private void c(int i6) {
        if (i6 == 0 || (!this.f9574k && this.f9575l)) {
            this.f9574k = true;
            this.f9575l = false;
            while (i6 < this.f9571g.f12958e.size()) {
                if (this.f9571g.f12958e.get(i6).f9584d.length != 0) {
                    this.f9571g.f12958e.get(i6).f9583c = Arrays.hashCode(this.f9571g.f12958e.get(i6).f9584d);
                    this.f9571g.f12958e.get(i6).f9584d = new byte[0];
                    this.f9576m = i6 + 1;
                }
                i6++;
            }
            this.f9574k = false;
        }
    }
}
