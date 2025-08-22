package J1;

import C.c;
import E4.b;
import F2.h;
import G5.d;
import I4.w;
import L1.e;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.g;
import io.sentry.hints.i;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.Executor;
import n4.C1444b;
import y1.C1867d;

public final class n {

    /* renamed from: h  reason: collision with root package name */
    public static final boolean f3039h = Log.isLoggable("Engine", 2);

    /* renamed from: a  reason: collision with root package name */
    public final d f3040a;

    /* renamed from: b  reason: collision with root package name */
    public final i f3041b;

    /* renamed from: c  reason: collision with root package name */
    public final e f3042c;

    /* renamed from: d  reason: collision with root package name */
    public final C1444b f3043d;

    /* renamed from: e  reason: collision with root package name */
    public final C f3044e;

    /* renamed from: f  reason: collision with root package name */
    public final b f3045f;

    /* renamed from: g  reason: collision with root package name */
    public final w f3046g;

    /* JADX WARNING: type inference failed for: r11v3, types: [G5.d, java.lang.Object] */
    public n(e eVar, C1867d dVar, M1.d dVar2, M1.d dVar3, M1.d dVar4, M1.d dVar5) {
        this.f3042c = eVar;
        h hVar = new h((Object) dVar);
        w wVar = new w(3);
        this.f3046g = wVar;
        synchronized (this) {
            synchronized (wVar) {
                wVar.f2686e = this;
            }
        }
        this.f3041b = new i(6);
        ? obj = new Object();
        obj.f1452a = new HashMap();
        new HashMap();
        this.f3040a = obj;
        this.f3043d = new C1444b(dVar2, dVar3, dVar4, dVar5, this, this);
        this.f3045f = new b(hVar);
        this.f3044e = new C();
        eVar.f3694d = this;
    }

    public static void f(z zVar) {
        if (zVar instanceof t) {
            ((t) zVar).b();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    public final c a(com.bumptech.glide.e eVar, Object obj, H1.e eVar2, int i6, int i9, Class cls, Class cls2, g gVar, m mVar, d2.c cVar, boolean z9, boolean z10, H1.h hVar, boolean z11, boolean z12, Z1.g gVar2, Executor executor) {
        long j;
        if (f3039h) {
            int i10 = d2.h.f15662a;
            j = SystemClock.elapsedRealtimeNanos();
        } else {
            j = 0;
        }
        long j5 = j;
        this.f3041b.getClass();
        s sVar = new s(obj, eVar2, i6, i9, cVar, cls, cls2, hVar);
        synchronized (this) {
            try {
                t c9 = c(sVar, z11, j5);
                if (c9 == null) {
                    c g5 = g(eVar, obj, eVar2, i6, i9, cls, cls2, gVar, mVar, cVar, z9, z10, hVar, z11, z12, gVar2, executor, sVar, j5);
                    return g5;
                }
                gVar2.i(c9, 5, false);
                return null;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final t b(s sVar) {
        t tVar;
        Object obj;
        e eVar = this.f3042c;
        synchronized (eVar) {
            d2.i iVar = (d2.i) ((LinkedHashMap) eVar.f15667c).remove(sVar);
            tVar = null;
            if (iVar == null) {
                obj = null;
            } else {
                eVar.f15666b -= (long) iVar.f15664b;
                obj = iVar.f15663a;
            }
        }
        z zVar = (z) obj;
        if (zVar != null) {
            if (zVar instanceof t) {
                tVar = (t) zVar;
            } else {
                tVar = new t(zVar, true, true, sVar, this);
            }
        }
        if (tVar != null) {
            tVar.a();
            this.f3046g.b(sVar, tVar);
        }
        return tVar;
    }

    public final t c(s sVar, boolean z9, long j) {
        t tVar;
        if (!z9) {
            return null;
        }
        w wVar = this.f3046g;
        synchronized (wVar) {
            C0113c cVar = (C0113c) ((HashMap) wVar.f2684c).get(sVar);
            if (cVar == null) {
                tVar = null;
            } else {
                tVar = (t) cVar.get();
                if (tVar == null) {
                    wVar.e(cVar);
                }
            }
        }
        if (tVar != null) {
            tVar.a();
        }
        if (tVar != null) {
            if (f3039h) {
                int i6 = d2.h.f15662a;
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(sVar);
            }
            return tVar;
        }
        t b9 = b(sVar);
        if (b9 == null) {
            return null;
        }
        if (f3039h) {
            int i9 = d2.h.f15662a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(sVar);
        }
        return b9;
    }

    public final synchronized void d(r rVar, s sVar, t tVar) {
        if (tVar != null) {
            try {
                if (tVar.f3083a) {
                    this.f3046g.b(sVar, tVar);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        d dVar = this.f3040a;
        dVar.getClass();
        rVar.getClass();
        HashMap hashMap = dVar.f1452a;
        if (rVar.equals(hashMap.get(sVar))) {
            hashMap.remove(sVar);
        }
    }

    public final void e(s sVar, t tVar) {
        w wVar = this.f3046g;
        synchronized (wVar) {
            C0113c cVar = (C0113c) ((HashMap) wVar.f2684c).remove(sVar);
            if (cVar != null) {
                cVar.f2970c = null;
                cVar.clear();
            }
        }
        if (tVar.f3083a) {
            z zVar = (z) this.f3042c.d(sVar, tVar);
        } else {
            this.f3044e.f(tVar, false);
        }
    }

    public final c g(com.bumptech.glide.e eVar, Object obj, H1.e eVar2, int i6, int i9, Class cls, Class cls2, g gVar, m mVar, d2.c cVar, boolean z9, boolean z10, H1.h hVar, boolean z11, boolean z12, Z1.g gVar2, Executor executor, s sVar, long j) {
        com.bumptech.glide.e eVar3 = eVar;
        Object obj2 = obj;
        H1.e eVar4 = eVar2;
        int i10 = i6;
        int i11 = i9;
        g gVar3 = gVar;
        m mVar2 = mVar;
        H1.h hVar2 = hVar;
        Z1.g gVar4 = gVar2;
        Executor executor2 = executor;
        s sVar2 = sVar;
        r rVar = (r) this.f3040a.f1452a.get(sVar2);
        if (rVar != null) {
            rVar.a(gVar4, executor2);
            if (f3039h) {
                int i12 = d2.h.f15662a;
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(sVar);
            }
            return new c(this, gVar4, rVar);
        }
        r rVar2 = (r) ((c) this.f3043d.f20841g).j();
        synchronized (rVar2) {
            rVar2.f3063k = sVar2;
            rVar2.f3064l = z11;
            rVar2.f3065m = z12;
        }
        b bVar = this.f3045f;
        k kVar = (k) ((c) bVar.f1011d).j();
        int i13 = bVar.f1009b;
        bVar.f1009b = i13 + 1;
        i iVar = kVar.f3006a;
        iVar.f2984c = eVar3;
        iVar.f2985d = obj2;
        iVar.f2994n = eVar4;
        iVar.f2986e = i10;
        iVar.f2987f = i11;
        iVar.f2996p = mVar2;
        iVar.f2988g = cls;
        iVar.f2989h = kVar.f3009d;
        iVar.f2991k = cls2;
        iVar.f2995o = gVar3;
        iVar.f2990i = hVar2;
        iVar.j = cVar;
        iVar.f2997q = z9;
        iVar.f2998r = z10;
        kVar.f3013h = eVar3;
        kVar.f3014i = eVar4;
        kVar.j = gVar3;
        kVar.f3015k = sVar2;
        kVar.f3016l = i10;
        kVar.f3017m = i11;
        kVar.f3018n = mVar2;
        kVar.f3019o = hVar2;
        kVar.f3020p = rVar2;
        kVar.f3021q = i13;
        kVar.f3004C = 1;
        kVar.f3022r = obj2;
        d dVar = this.f3040a;
        dVar.getClass();
        dVar.f1452a.put(sVar2, rVar2);
        Z1.g gVar5 = gVar2;
        rVar2.a(gVar5, executor);
        rVar2.k(kVar);
        if (f3039h) {
            int i14 = d2.h.f15662a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(sVar);
        }
        return new c(this, gVar5, rVar2);
    }
}
