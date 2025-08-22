package io.sentry.android.core;

import I7.n;
import android.content.res.Configuration;
import b8.C0420h;
import e7.c;
import io.sentry.C1198e;
import io.sentry.F;
import io.sentry.S1;
import io.sentry.android.replay.capture.b;
import io.sentry.android.replay.capture.d;
import io.sentry.android.replay.capture.h;
import io.sentry.android.replay.i;
import io.sentry.android.replay.m;
import io.sentry.m2;
import io.sentry.protocol.C1242e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.k;

/* renamed from: io.sentry.android.core.y  reason: case insensitive filesystem */
public final /* synthetic */ class C1183y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18626a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f18627b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f18628c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f18629d;

    public /* synthetic */ C1183y(AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration, long j, Configuration configuration) {
        this.f18628c = appComponentsBreadcrumbsIntegration;
        this.f18627b = j;
        this.f18629d = configuration;
    }

    /* JADX WARNING: type inference failed for: r8v1, types: [kotlin.jvm.internal.q, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v24, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public final void run() {
        C1242e eVar;
        String str;
        String str2;
        switch (this.f18626a) {
            case 0:
                AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = (AppComponentsBreadcrumbsIntegration) this.f18628c;
                if (appComponentsBreadcrumbsIntegration.f18249b != null) {
                    int i6 = appComponentsBreadcrumbsIntegration.f18248a.getResources().getConfiguration().orientation;
                    if (i6 == 1) {
                        eVar = C1242e.PORTRAIT;
                    } else if (i6 != 2) {
                        eVar = null;
                    } else {
                        eVar = C1242e.LANDSCAPE;
                    }
                    if (eVar != null) {
                        str = eVar.name().toLowerCase(Locale.ROOT);
                    } else {
                        str = "undefined";
                    }
                    C1198e eVar2 = new C1198e(this.f18627b);
                    eVar2.f18932e = "navigation";
                    eVar2.f18934g = "device.orientation";
                    eVar2.b(str, "position");
                    eVar2.f18936i = S1.INFO;
                    F f9 = new F();
                    f9.c((Configuration) this.f18629d, "android:configuration");
                    appComponentsBreadcrumbsIntegration.f18249b.c(eVar2, f9);
                    return;
                }
                return;
            default:
                h hVar = (h) this.f18628c;
                k.f(hVar, "this$0");
                m mVar = (m) this.f18629d;
                i iVar = hVar.f18686h;
                if (iVar != null) {
                    mVar.invoke(iVar, Long.valueOf(this.f18627b));
                }
                hVar.f18708t.getClass();
                long currentTimeMillis = System.currentTimeMillis() - hVar.f18706r.getSessionReplay().f19313g;
                i iVar2 = hVar.f18686h;
                if (iVar2 != null) {
                    ? obj = new Object();
                    n.i0(iVar2.f18751h, new io.sentry.android.replay.h(currentTimeMillis, iVar2, obj, 0));
                    str2 = (String) obj.f20330a;
                } else {
                    str2 = null;
                }
                C0420h hVar2 = d.f18678q[2];
                b bVar = hVar.f18689l;
                bVar.getClass();
                k.f(hVar2, "property");
                Object andSet = bVar.f18673a.getAndSet(str2);
                if (!k.a(andSet, str2)) {
                    c cVar = new c(andSet, str2, bVar.f18675c, 8);
                    d dVar = bVar.f18674b;
                    boolean c9 = dVar.f18679a.getThreadChecker().c();
                    m2 m2Var = dVar.f18679a;
                    if (c9) {
                        O3.b.s(d.h(dVar), m2Var, "CaptureStrategy.runInBackground", new io.sentry.android.replay.capture.c(cVar, 1));
                    } else {
                        try {
                            cVar.invoke();
                        } catch (Throwable th) {
                            m2Var.getLogger().q(S1.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                        }
                    }
                }
                ArrayList arrayList = hVar.f18710v;
                ? obj2 = new Object();
                n.i0(arrayList, new io.sentry.android.replay.h(currentTimeMillis, hVar, obj2, 1));
                if (obj2.f20327a) {
                    Iterator it = arrayList.iterator();
                    int i9 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i10 = i9 + 1;
                        if (i9 >= 0) {
                            io.sentry.android.replay.capture.k kVar = (io.sentry.android.replay.capture.k) next;
                            kVar.f18711a.f19060t = i9;
                            List<io.sentry.rrweb.b> list = kVar.f18712b.f18987b;
                            if (list != null) {
                                for (io.sentry.rrweb.b bVar2 : list) {
                                    if (bVar2 instanceof io.sentry.rrweb.m) {
                                        ((io.sentry.rrweb.m) bVar2).f19364d = i9;
                                    }
                                }
                            }
                            i9 = i10;
                        } else {
                            V3.b.K();
                            throw null;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ C1183y(h hVar, m mVar, long j) {
        this.f18628c = hVar;
        this.f18629d = mVar;
        this.f18627b = j;
    }
}
