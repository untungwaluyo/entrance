package J1;

import B1.j;
import C.c;
import F2.h;
import M1.d;
import Q1.r;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.e;
import com.bumptech.glide.g;
import e2.C0864b;
import e2.C0867e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

public final class k implements g, Runnable, Comparable, C0864b {

    /* renamed from: A  reason: collision with root package name */
    public boolean f3002A;

    /* renamed from: B  reason: collision with root package name */
    public int f3003B;

    /* renamed from: C  reason: collision with root package name */
    public int f3004C;

    /* renamed from: D  reason: collision with root package name */
    public int f3005D;

    /* renamed from: a  reason: collision with root package name */
    public final i f3006a = new i();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3007b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final C0867e f3008c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final h f3009d;

    /* renamed from: e  reason: collision with root package name */
    public final c f3010e;

    /* renamed from: f  reason: collision with root package name */
    public final c f3011f = new c(6, false);

    /* renamed from: g  reason: collision with root package name */
    public final j f3012g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public e f3013h;

    /* renamed from: i  reason: collision with root package name */
    public H1.e f3014i;
    public g j;

    /* renamed from: k  reason: collision with root package name */
    public s f3015k;

    /* renamed from: l  reason: collision with root package name */
    public int f3016l;

    /* renamed from: m  reason: collision with root package name */
    public int f3017m;

    /* renamed from: n  reason: collision with root package name */
    public m f3018n;

    /* renamed from: o  reason: collision with root package name */
    public H1.h f3019o;

    /* renamed from: p  reason: collision with root package name */
    public r f3020p;

    /* renamed from: q  reason: collision with root package name */
    public int f3021q;

    /* renamed from: r  reason: collision with root package name */
    public Object f3022r;

    /* renamed from: s  reason: collision with root package name */
    public Thread f3023s;

    /* renamed from: t  reason: collision with root package name */
    public H1.e f3024t;

    /* renamed from: u  reason: collision with root package name */
    public H1.e f3025u;

    /* renamed from: v  reason: collision with root package name */
    public Object f3026v;

    /* renamed from: w  reason: collision with root package name */
    public com.bumptech.glide.load.data.e f3027w;
    public volatile h x;

    /* renamed from: y  reason: collision with root package name */
    public volatile boolean f3028y;

    /* renamed from: z  reason: collision with root package name */
    public volatile boolean f3029z;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, e2.e] */
    /* JADX WARNING: type inference failed for: r0v4, types: [J1.j, java.lang.Object] */
    public k(h hVar, c cVar) {
        this.f3009d = hVar;
        this.f3010e = cVar;
    }

    public final void a(H1.e eVar, Object obj, com.bumptech.glide.load.data.e eVar2, int i6, H1.e eVar3) {
        this.f3024t = eVar;
        this.f3026v = obj;
        this.f3027w = eVar2;
        this.f3005D = i6;
        this.f3025u = eVar3;
        boolean z9 = false;
        if (eVar != this.f3006a.a().get(0)) {
            z9 = true;
        }
        this.f3002A = z9;
        if (Thread.currentThread() != this.f3023s) {
            n(3);
        } else {
            f();
        }
    }

    public final C0867e b() {
        return this.f3008c;
    }

    public final void c(H1.e eVar, Exception exc, com.bumptech.glide.load.data.e eVar2, int i6) {
        eVar2.b();
        v vVar = new v("Fetching data failed", Collections.singletonList(exc));
        Class a3 = eVar2.a();
        vVar.f3094b = eVar;
        vVar.f3095c = i6;
        vVar.f3096d = a3;
        this.f3007b.add(vVar);
        if (Thread.currentThread() != this.f3023s) {
            n(2);
        } else {
            o();
        }
    }

    public final int compareTo(Object obj) {
        k kVar = (k) obj;
        int ordinal = this.j.ordinal() - kVar.j.ordinal();
        if (ordinal == 0) {
            return this.f3021q - kVar.f3021q;
        }
        return ordinal;
    }

    public final z d(com.bumptech.glide.load.data.e eVar, Object obj, int i6) {
        if (obj == null) {
            eVar.b();
            return null;
        }
        try {
            int i9 = d2.h.f15662a;
            SystemClock.elapsedRealtimeNanos();
            z e9 = e(i6, obj);
            if (Log.isLoggable("DecodeJob", 2)) {
                e9.toString();
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(this.f3015k);
                Thread.currentThread().getName();
            }
            return e9;
        } finally {
            eVar.b();
        }
    }

    public final z e(int i6, Object obj) {
        boolean z9;
        Class<?> cls = obj.getClass();
        i iVar = this.f3006a;
        x c9 = iVar.c(cls);
        H1.h hVar = this.f3019o;
        if (Build.VERSION.SDK_INT >= 26) {
            if (i6 == 4 || iVar.f2998r) {
                z9 = true;
            } else {
                z9 = false;
            }
            H1.g gVar = r.f4722i;
            Boolean bool = (Boolean) hVar.c(gVar);
            if (bool == null || (bool.booleanValue() && !z9)) {
                hVar = new H1.h();
                H1.h hVar2 = this.f3019o;
                d2.c cVar = hVar.f1880b;
                cVar.g(hVar2.f1880b);
                cVar.put(gVar, Boolean.valueOf(z9));
            }
        }
        H1.h hVar3 = hVar;
        com.bumptech.glide.load.data.g h5 = this.f3013h.b().h(obj);
        try {
            return c9.a(this.f3016l, this.f3017m, new j((Object) this, i6), hVar3, h5);
        } finally {
            h5.b();
        }
    }

    public final void f() {
        z zVar;
        c cVar;
        if (Log.isLoggable("DecodeJob", 2)) {
            String str = "data: " + this.f3026v + ", cache key: " + this.f3024t + ", fetcher: " + this.f3027w;
            int i6 = d2.h.f15662a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(this.f3015k);
            if (str != null) {
                ", ".concat(str);
            }
            Thread.currentThread().getName();
        }
        y yVar = null;
        try {
            zVar = d(this.f3027w, this.f3026v, this.f3005D);
        } catch (v e9) {
            H1.e eVar = this.f3025u;
            int i9 = this.f3005D;
            e9.f3094b = eVar;
            e9.f3095c = i9;
            e9.f3096d = null;
            this.f3007b.add(e9);
            zVar = null;
        }
        if (zVar != null) {
            int i10 = this.f3005D;
            boolean z9 = this.f3002A;
            if (zVar instanceof w) {
                ((w) zVar).a();
            }
            boolean z10 = true;
            if (((y) this.f3011f.f465d) != null) {
                yVar = (y) y.f3101e.j();
                yVar.f3105d = false;
                yVar.f3104c = true;
                yVar.f3103b = zVar;
                zVar = yVar;
            }
            q();
            r rVar = this.f3020p;
            synchronized (rVar) {
                rVar.f3066n = zVar;
                rVar.f3067o = i10;
                rVar.f3074v = z9;
            }
            rVar.h();
            this.f3003B = 5;
            try {
                cVar = this.f3011f;
                if (((y) cVar.f465d) == null) {
                    z10 = false;
                }
                if (z10) {
                    h hVar = this.f3009d;
                    H1.h hVar2 = this.f3019o;
                    cVar.getClass();
                    hVar.a().n((H1.e) cVar.f463b, new c((H1.k) cVar.f464c, (y) cVar.f465d, hVar2, 5));
                    ((y) cVar.f465d).a();
                }
                if (yVar != null) {
                    yVar.a();
                }
                j();
            } catch (Throwable th) {
                if (yVar != null) {
                    yVar.a();
                }
                throw th;
            }
        } else {
            o();
        }
    }

    public final h g() {
        int d9 = z.e.d(this.f3003B);
        i iVar = this.f3006a;
        if (d9 == 1) {
            return new A(iVar, this);
        }
        if (d9 == 2) {
            return new e(iVar.a(), iVar, this);
        }
        if (d9 == 3) {
            return new D(iVar, this);
        }
        if (d9 == 5) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: ".concat(A1.c.s(this.f3003B)));
    }

    public final int h(int i6) {
        boolean z9;
        boolean z10;
        int d9 = z.e.d(i6);
        if (d9 == 0) {
            switch (this.f3018n.f3038a) {
                case 0:
                case 1:
                    z9 = false;
                    break;
                default:
                    z9 = true;
                    break;
            }
            if (z9) {
                return 2;
            }
            return h(2);
        } else if (d9 == 1) {
            switch (this.f3018n.f3038a) {
                case 0:
                    z10 = false;
                    break;
                default:
                    z10 = true;
                    break;
            }
            if (z10) {
                return 3;
            }
            return h(3);
        } else if (d9 == 2) {
            return 4;
        } else {
            if (d9 == 3 || d9 == 5) {
                return 6;
            }
            throw new IllegalArgumentException("Unrecognized stage: ".concat(A1.c.s(i6)));
        }
    }

    public final void i() {
        q();
        v vVar = new v("Failed to load resource", new ArrayList(this.f3007b));
        r rVar = this.f3020p;
        synchronized (rVar) {
            rVar.f3069q = vVar;
        }
        rVar.g();
        k();
    }

    public final void j() {
        boolean a3;
        j jVar = this.f3012g;
        synchronized (jVar) {
            jVar.f3000b = true;
            a3 = jVar.a();
        }
        if (a3) {
            m();
        }
    }

    public final void k() {
        boolean a3;
        j jVar = this.f3012g;
        synchronized (jVar) {
            jVar.f3001c = true;
            a3 = jVar.a();
        }
        if (a3) {
            m();
        }
    }

    public final void l() {
        boolean a3;
        j jVar = this.f3012g;
        synchronized (jVar) {
            jVar.f2999a = true;
            a3 = jVar.a();
        }
        if (a3) {
            m();
        }
    }

    public final void m() {
        j jVar = this.f3012g;
        synchronized (jVar) {
            jVar.f3000b = false;
            jVar.f2999a = false;
            jVar.f3001c = false;
        }
        c cVar = this.f3011f;
        cVar.f463b = null;
        cVar.f464c = null;
        cVar.f465d = null;
        i iVar = this.f3006a;
        iVar.f2984c = null;
        iVar.f2985d = null;
        iVar.f2994n = null;
        iVar.f2988g = null;
        iVar.f2991k = null;
        iVar.f2990i = null;
        iVar.f2995o = null;
        iVar.j = null;
        iVar.f2996p = null;
        iVar.f2982a.clear();
        iVar.f2992l = false;
        iVar.f2983b.clear();
        iVar.f2993m = false;
        this.f3028y = false;
        this.f3013h = null;
        this.f3014i = null;
        this.f3019o = null;
        this.j = null;
        this.f3015k = null;
        this.f3020p = null;
        this.f3003B = 0;
        this.x = null;
        this.f3023s = null;
        this.f3024t = null;
        this.f3026v = null;
        this.f3005D = 0;
        this.f3027w = null;
        this.f3029z = false;
        this.f3007b.clear();
        this.f3010e.A(this);
    }

    public final void n(int i6) {
        d dVar;
        this.f3004C = i6;
        r rVar = this.f3020p;
        if (rVar.f3065m) {
            dVar = rVar.f3062i;
        } else {
            dVar = rVar.f3061h;
        }
        dVar.execute(this);
    }

    public final void o() {
        this.f3023s = Thread.currentThread();
        int i6 = d2.h.f15662a;
        SystemClock.elapsedRealtimeNanos();
        boolean z9 = false;
        while (!this.f3029z && this.x != null && !(z9 = this.x.b())) {
            this.f3003B = h(this.f3003B);
            this.x = g();
            if (this.f3003B == 4) {
                n(2);
                return;
            }
        }
        if ((this.f3003B == 6 || this.f3029z) && !z9) {
            i();
        }
    }

    public final void p() {
        String str;
        int d9 = z.e.d(this.f3004C);
        if (d9 == 0) {
            this.f3003B = h(1);
            this.x = g();
            o();
        } else if (d9 == 1) {
            o();
        } else if (d9 == 2) {
            f();
        } else {
            int i6 = this.f3004C;
            if (i6 == 1) {
                str = "INITIALIZE";
            } else if (i6 == 2) {
                str = "SWITCH_TO_SOURCE_SERVICE";
            } else if (i6 != 3) {
                str = "null";
            } else {
                str = "DECODE_DATA";
            }
            throw new IllegalStateException("Unrecognized run reason: ".concat(str));
        }
    }

    public final void q() {
        Throwable th;
        this.f3008c.a();
        if (this.f3028y) {
            if (this.f3007b.isEmpty()) {
                th = null;
            } else {
                ArrayList arrayList = this.f3007b;
                th = (Throwable) arrayList.get(arrayList.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.f3028y = true;
    }

    public final void run() {
        com.bumptech.glide.load.data.e eVar = this.f3027w;
        try {
            if (this.f3029z) {
                i();
                if (eVar != null) {
                    eVar.b();
                    return;
                }
                return;
            }
            p();
            if (eVar != null) {
                eVar.b();
            }
        } catch (C0114d e9) {
            throw e9;
        } catch (Throwable th) {
            if (eVar != null) {
                eVar.b();
            }
            throw th;
        }
    }
}
