package f1;

import D8.a;
import H2.m;
import I.C0032a;
import I0.Y;
import I4.w;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import c1.G;
import d1.i;
import f8.C0969z;
import f8.r;
import g6.C0994j;
import h1.C1026a;
import h1.C1028c;
import h1.C1034i;
import h1.n;
import h1.p;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import l1.j;
import m1.q;
import m1.s;
import z.e;

public final class f implements C1034i, q {

    /* renamed from: a  reason: collision with root package name */
    public final Context f16123a;

    /* renamed from: b  reason: collision with root package name */
    public final int f16124b;

    /* renamed from: c  reason: collision with root package name */
    public final j f16125c;

    /* renamed from: d  reason: collision with root package name */
    public final h f16126d;

    /* renamed from: e  reason: collision with root package name */
    public final n f16127e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f16128f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public int f16129g = 0;

    /* renamed from: h  reason: collision with root package name */
    public final Y f16130h;

    /* renamed from: i  reason: collision with root package name */
    public final m f16131i;
    public PowerManager.WakeLock j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f16132k = false;

    /* renamed from: l  reason: collision with root package name */
    public final i f16133l;

    /* renamed from: m  reason: collision with root package name */
    public final r f16134m;

    /* renamed from: n  reason: collision with root package name */
    public volatile C0969z f16135n;

    static {
        G.c("DelayMetCommandHandler");
    }

    public f(Context context, int i6, h hVar, i iVar) {
        this.f16123a = context;
        this.f16124b = i6;
        this.f16126d = hVar;
        this.f16125c = iVar.f15610a;
        this.f16133l = iVar;
        a aVar = hVar.f16143e.f15641l;
        w wVar = hVar.f16140b;
        this.f16130h = (Y) wVar.f2683b;
        this.f16131i = (m) wVar.f2686e;
        this.f16134m = (r) wVar.f2684c;
        this.f16127e = new n(aVar);
    }

    public static void a(f fVar) {
        j jVar = fVar.f16125c;
        String str = jVar.f20361a;
        if (fVar.f16129g < 2) {
            fVar.f16129g = 2;
            G.b().getClass();
            Context context = fVar.f16123a;
            Class<SystemAlarmService> cls = SystemAlarmService.class;
            Intent intent = new Intent(context, cls);
            intent.setAction("ACTION_STOP_WORK");
            C0920b.e(intent, jVar);
            h hVar = fVar.f16126d;
            int i6 = fVar.f16124b;
            C0032a aVar = new C0032a(i6, 1, hVar, intent);
            m mVar = fVar.f16131i;
            mVar.execute(aVar);
            if (hVar.f16142d.f(jVar.f20361a)) {
                G.b().getClass();
                Intent intent2 = new Intent(context, cls);
                intent2.setAction("ACTION_SCHEDULE_WORK");
                C0920b.e(intent2, jVar);
                mVar.execute(new C0032a(i6, 1, hVar, intent2));
                return;
            }
            G.b().getClass();
            return;
        }
        G.b().getClass();
    }

    public static void b(f fVar) {
        if (fVar.f16129g == 0) {
            fVar.f16129g = 1;
            G b9 = G.b();
            Objects.toString(fVar.f16125c);
            b9.getClass();
            if (fVar.f16126d.f16142d.h(fVar.f16133l, (V2.n) null)) {
                s sVar = fVar.f16126d.f16141c;
                j jVar = fVar.f16125c;
                synchronized (sVar.f20544d) {
                    G b10 = G.b();
                    Objects.toString(jVar);
                    b10.getClass();
                    sVar.a(jVar);
                    m1.r rVar = new m1.r(sVar, jVar);
                    sVar.f20542b.put(jVar, rVar);
                    sVar.f20543c.put(jVar, fVar);
                    ((Handler) sVar.f20541a.f3545b).postDelayed(rVar, 600000);
                }
                return;
            }
            fVar.c();
            return;
        }
        G b11 = G.b();
        Objects.toString(fVar.f16125c);
        b11.getClass();
    }

    public final void c() {
        synchronized (this.f16128f) {
            try {
                if (this.f16135n != null) {
                    this.f16135n.a((CancellationException) null);
                }
                this.f16126d.f16141c.a(this.f16125c);
                PowerManager.WakeLock wakeLock = this.j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    G b9 = G.b();
                    Objects.toString(this.j);
                    Objects.toString(this.f16125c);
                    b9.getClass();
                    this.j.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(l1.q qVar, C1028c cVar) {
        boolean z9 = cVar instanceof C1026a;
        Y y8 = this.f16130h;
        if (z9) {
            y8.execute(new e(this, 1));
        } else {
            y8.execute(new e(this, 0));
        }
    }

    public final void e() {
        String str = this.f16125c.f20361a;
        Context context = this.f16123a;
        StringBuilder c9 = e.c(str, " (");
        c9.append(this.f16124b);
        c9.append(")");
        this.j = m1.j.a(context, c9.toString());
        G b9 = G.b();
        Objects.toString(this.j);
        b9.getClass();
        this.j.acquire();
        l1.q workSpec = ((C0994j) this.f16126d.f16143e.f15635e.A()).getWorkSpec(str);
        if (workSpec == null) {
            this.f16130h.execute(new e(this, 0));
            return;
        }
        boolean c10 = workSpec.c();
        this.f16132k = c10;
        if (!c10) {
            G.b().getClass();
            this.f16130h.execute(new e(this, 1));
            return;
        }
        this.f16135n = p.a(this.f16127e, workSpec, this.f16134m, this);
    }

    public final void f(boolean z9) {
        G b9 = G.b();
        j jVar = this.f16125c;
        Objects.toString(jVar);
        b9.getClass();
        c();
        Class<SystemAlarmService> cls = SystemAlarmService.class;
        int i6 = this.f16124b;
        h hVar = this.f16126d;
        m mVar = this.f16131i;
        Context context = this.f16123a;
        if (z9) {
            Intent intent = new Intent(context, cls);
            intent.setAction("ACTION_SCHEDULE_WORK");
            C0920b.e(intent, jVar);
            mVar.execute(new C0032a(i6, 1, hVar, intent));
        }
        if (this.f16132k) {
            Intent intent2 = new Intent(context, cls);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            mVar.execute(new C0032a(i6, 1, hVar, intent2));
        }
    }
}
