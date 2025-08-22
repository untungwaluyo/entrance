package id.masook.masookpersonal.data.local.db;

import H0.J;
import I0.C0057n;
import I4.w;
import J5.e;
import K5.a;
import K5.f;
import K5.g;
import K5.h;
import K5.i;
import K5.n;
import K5.p;
import K5.r;
import K5.t;
import K5.u;
import K5.x;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class MasookDB_Impl extends MasookDB {

    /* renamed from: A  reason: collision with root package name */
    public volatile h f17622A;

    /* renamed from: B  reason: collision with root package name */
    public volatile h f17623B;

    /* renamed from: C  reason: collision with root package name */
    public volatile h f17624C;

    /* renamed from: t  reason: collision with root package name */
    public volatile c f17625t;

    /* renamed from: u  reason: collision with root package name */
    public volatile c f17626u;

    /* renamed from: v  reason: collision with root package name */
    public volatile h f17627v;

    /* renamed from: w  reason: collision with root package name */
    public volatile w f17628w;
    public volatile h x;

    /* renamed from: y  reason: collision with root package name */
    public volatile w f17629y;

    /* renamed from: z  reason: collision with root package name */
    public volatile h f17630z;

    public final p A() {
        w wVar;
        if (this.f17629y != null) {
            return this.f17629y;
        }
        synchronized (this) {
            try {
                if (this.f17629y == null) {
                    this.f17629y = new w(this, 5);
                }
                wVar = this.f17629y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wVar;
    }

    public final r B() {
        h hVar;
        if (this.f17630z != null) {
            return this.f17630z;
        }
        synchronized (this) {
            try {
                if (this.f17630z == null) {
                    this.f17630z = new h(this, 2);
                }
                hVar = this.f17630z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public final t C() {
        h hVar;
        if (this.f17622A != null) {
            return this.f17622A;
        }
        synchronized (this) {
            try {
                if (this.f17622A == null) {
                    this.f17622A = new h(this, 3);
                }
                hVar = this.f17622A;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public final u D() {
        h hVar;
        if (this.f17623B != null) {
            return this.f17623B;
        }
        synchronized (this) {
            try {
                if (this.f17623B == null) {
                    this.f17623B = new h(this, 4);
                }
                hVar = this.f17623B;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public final x E() {
        h hVar;
        if (this.f17624C != null) {
            return this.f17624C;
        }
        synchronized (this) {
            try {
                if (this.f17624C == null) {
                    this.f17624C = new h(this, 5);
                }
                hVar = this.f17624C;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public final C0057n d() {
        return new C0057n(this, new HashMap(0), new HashMap(0), "aktivitas_manual", "daftar_cuti", "history_presensi", "jadwal", "kuesioner", "lokasi", "presensi_manual", "presensi_non_biometrik", "saldo_cuti", "stat_presensi_today");
    }

    public final J e() {
        return new e(this);
    }

    public final List h(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    public final Set l() {
        return new HashSet();
    }

    public final Map m() {
        HashMap hashMap = new HashMap();
        hashMap.put(a.class, Collections.emptyList());
        hashMap.put(f.class, Collections.emptyList());
        hashMap.put(g.class, Collections.emptyList());
        hashMap.put(i.class, Collections.emptyList());
        hashMap.put(n.class, Collections.emptyList());
        hashMap.put(p.class, Collections.emptyList());
        hashMap.put(r.class, Collections.emptyList());
        hashMap.put(t.class, Collections.emptyList());
        hashMap.put(u.class, Collections.emptyList());
        hashMap.put(x.class, Collections.emptyList());
        return hashMap;
    }

    public final a v() {
        c cVar;
        if (this.f17625t != null) {
            return this.f17625t;
        }
        synchronized (this) {
            try {
                if (this.f17625t == null) {
                    this.f17625t = new c(this, 28);
                }
                cVar = this.f17625t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public final f w() {
        c cVar;
        if (this.f17626u != null) {
            return this.f17626u;
        }
        synchronized (this) {
            try {
                if (this.f17626u == null) {
                    this.f17626u = new c(this, 29);
                }
                cVar = this.f17626u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public final g x() {
        h hVar;
        if (this.f17627v != null) {
            return this.f17627v;
        }
        synchronized (this) {
            try {
                if (this.f17627v == null) {
                    this.f17627v = new h(this, 0);
                }
                hVar = this.f17627v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public final i y() {
        w wVar;
        if (this.f17628w != null) {
            return this.f17628w;
        }
        synchronized (this) {
            try {
                if (this.f17628w == null) {
                    this.f17628w = new w(this, 4);
                }
                wVar = this.f17628w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wVar;
    }

    public final n z() {
        h hVar;
        if (this.x != null) {
            return this.x;
        }
        synchronized (this) {
            try {
                if (this.x == null) {
                    this.x = new h(this, 1);
                }
                hVar = this.x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }
}
