package androidx.work.impl;

import I0.C0044a;
import I0.C0057n;
import I0.P;
import I4.w;
import S0.c;
import S0.e;
import android.content.Context;
import d1.C0835b;
import g6.C0994j;
import g6.V;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;
import l1.C1389b;
import l1.C1392e;
import l1.C1393f;
import l1.C1395h;
import l1.l;
import l1.n;
import l1.r;
import l1.v;
import y1.C1867d;

public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: m  reason: collision with root package name */
    public volatile C0994j f7956m;

    /* renamed from: n  reason: collision with root package name */
    public volatile C1219j1 f7957n;

    /* renamed from: o  reason: collision with root package name */
    public volatile V f7958o;

    /* renamed from: p  reason: collision with root package name */
    public volatile w f7959p;

    /* renamed from: q  reason: collision with root package name */
    public volatile C1219j1 f7960q;

    /* renamed from: r  reason: collision with root package name */
    public volatile w f7961r;

    /* renamed from: s  reason: collision with root package name */
    public volatile C1219j1 f7962s;

    public final r A() {
        C0994j jVar;
        if (this.f7956m != null) {
            return this.f7956m;
        }
        synchronized (this) {
            try {
                if (this.f7956m == null) {
                    this.f7956m = new C0994j(this);
                }
                jVar = this.f7956m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    public final v B() {
        V v9;
        if (this.f7958o != null) {
            return this.f7958o;
        }
        synchronized (this) {
            try {
                if (this.f7958o == null) {
                    this.f7958o = new V(this);
                }
                v9 = this.f7958o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v9;
    }

    public final C0057n d() {
        return new C0057n(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    public final e f(C0044a aVar) {
        P p5 = new P(aVar, new C1867d(this, 23));
        Context context = aVar.f2259a;
        k.f(context, "context");
        return aVar.f2261c.j(new c(context, aVar.f2260b, p5, false, false));
    }

    public final List h(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0835b(13, 14, 10));
        arrayList.add(new C0835b(11));
        arrayList.add(new C0835b(16, 17, 12));
        arrayList.add(new C0835b(17, 18, 13));
        arrayList.add(new C0835b(18, 19, 14));
        arrayList.add(new C0835b(15));
        arrayList.add(new C0835b(20, 21, 16));
        arrayList.add(new C0835b(22, 23, 17));
        return arrayList;
    }

    public final Set l() {
        return new HashSet();
    }

    public final Map m() {
        HashMap hashMap = new HashMap();
        hashMap.put(r.class, Collections.emptyList());
        hashMap.put(C1389b.class, Collections.emptyList());
        hashMap.put(v.class, Collections.emptyList());
        hashMap.put(C1395h.class, Collections.emptyList());
        hashMap.put(l.class, Collections.emptyList());
        hashMap.put(n.class, Collections.emptyList());
        hashMap.put(C1392e.class, Collections.emptyList());
        hashMap.put(C1393f.class, Collections.emptyList());
        return hashMap;
    }

    public final C1389b v() {
        C1219j1 j1Var;
        if (this.f7957n != null) {
            return this.f7957n;
        }
        synchronized (this) {
            try {
                if (this.f7957n == null) {
                    this.f7957n = new C1219j1(this, 9);
                }
                j1Var = this.f7957n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j1Var;
    }

    public final C1392e w() {
        C1219j1 j1Var;
        if (this.f7962s != null) {
            return this.f7962s;
        }
        synchronized (this) {
            try {
                if (this.f7962s == null) {
                    this.f7962s = new C1219j1(this, 10);
                }
                j1Var = this.f7962s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j1Var;
    }

    public final C1395h x() {
        w wVar;
        if (this.f7959p != null) {
            return this.f7959p;
        }
        synchronized (this) {
            try {
                if (this.f7959p == null) {
                    this.f7959p = new w(this, 25);
                }
                wVar = this.f7959p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wVar;
    }

    public final l y() {
        C1219j1 j1Var;
        if (this.f7960q != null) {
            return this.f7960q;
        }
        synchronized (this) {
            try {
                if (this.f7960q == null) {
                    this.f7960q = new C1219j1(this, 11);
                }
                j1Var = this.f7960q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j1Var;
    }

    public final n z() {
        w wVar;
        if (this.f7961r != null) {
            return this.f7961r;
        }
        synchronized (this) {
            try {
                if (this.f7961r == null) {
                    this.f7961r = new w(this, 26);
                }
                wVar = this.f7961r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wVar;
    }
}
