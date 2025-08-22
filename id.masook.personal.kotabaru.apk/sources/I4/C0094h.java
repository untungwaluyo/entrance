package I4;

import K5.h;
import O3.b;
import O3.f;
import R8.C0171g;
import R8.C0176l;
import R8.P;
import V7.a;
import a.C0252a;
import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import androidx.work.impl.WorkDatabase;
import c1.G;
import com.google.firebase.messaging.EnhancedIntentService;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.g.V;
import com.microsoft.clarity.k.C0767f;
import d1.C0834a;
import d1.C0836c;
import d1.E;
import d1.i;
import d1.r;
import f3.C0933j;
import g6.C0994j;
import io.sentry.C1231n1;
import io.sentry.S1;
import io.sentry.android.replay.u;
import io.sentry.cache.e;
import io.sentry.m2;
import io.sentry.protocol.t;
import io.sentry.x2;
import io.sentry.z2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import l1.j;
import m1.g;
import m1.n;
import n0.C1437g;
import n0.o;
import y.C1857i;
import y.C1860l;

/* renamed from: I4.h  reason: case insensitive filesystem */
public final /* synthetic */ class C0094h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2642a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2643b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2644c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2645d;

    public /* synthetic */ C0094h(Object obj, Object obj2, Object obj3, int i6) {
        this.f2642a = i6;
        this.f2643b = obj;
        this.f2644c = obj2;
        this.f2645d = obj3;
    }

    private final void a() {
        boolean z9;
        C0836c cVar = (C0836c) this.f2643b;
        C1860l lVar = (C1860l) this.f2644c;
        E e9 = (E) this.f2645d;
        cVar.getClass();
        try {
            z9 = ((Boolean) lVar.f24363b.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            z9 = true;
        }
        synchronized (cVar.f15597k) {
            try {
                j l5 = b.l(e9.f15565a);
                String str = l5.f20361a;
                if (cVar.d(str) == e9) {
                    cVar.b(str);
                }
                G.b().getClass();
                Iterator it = cVar.j.iterator();
                while (it.hasNext()) {
                    ((C0834a) it.next()).a(l5, z9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v14, types: [V7.a, kotlin.jvm.internal.l] */
    public final void run() {
        switch (this.f2642a) {
            case 0:
                Intent intent = (Intent) this.f2644c;
                C0933j jVar = (C0933j) this.f2645d;
                int i6 = EnhancedIntentService.f14319f;
                EnhancedIntentService enhancedIntentService = (EnhancedIntentService) this.f2643b;
                enhancedIntentService.getClass();
                try {
                    enhancedIntentService.c(intent);
                    return;
                } finally {
                    jVar.a((Object) null);
                }
            case 1:
                C0176l lVar = (C0176l) ((h) this.f2643b).f3556c;
                boolean u9 = lVar.f5189b.u();
                C0171g gVar = (C0171g) this.f2644c;
                if (u9) {
                    gVar.t(lVar, new IOException("Canceled"));
                    return;
                } else {
                    gVar.l(lVar, (P) this.f2645d);
                    return;
                }
            case 2:
                ((C0171g) this.f2644c).t((C0176l) ((h) this.f2643b).f3556c, (Throwable) this.f2645d);
                return;
            case 3:
                C1857i iVar = (C1857i) this.f2644c;
                n nVar = (n) this.f2645d;
                if (!((AtomicBoolean) this.f2643b).get()) {
                    try {
                        nVar.invoke();
                        iVar.a((Object) null);
                        return;
                    } catch (Throwable th) {
                        iVar.b(th);
                        return;
                    }
                } else {
                    return;
                }
            case 4:
                C1857i iVar2 = (C1857i) this.f2644c;
                ? r12 = (l) this.f2645d;
                if (!((AtomicBoolean) this.f2643b).get()) {
                    try {
                        iVar2.a(r12.invoke());
                        return;
                    } catch (Throwable th2) {
                        iVar2.b(th2);
                        return;
                    }
                } else {
                    return;
                }
            case 5:
                a();
                return;
            case 6:
                ((C0836c) ((V2.n) this.f2643b).f5930b).h((i) this.f2644c, (V2.n) this.f2645d);
                return;
            case 7:
                com.microsoft.clarity.a.G.a((Application) this.f2643b, (ClarityConfig) this.f2644c, (C0767f) this.f2645d);
                return;
            case 8:
                V.b((a) this.f2643b, (V7.l) this.f2644c, (a) this.f2645d);
                return;
            case 9:
                Window window = (Window) this.f2644c;
                View view = (View) this.f2645d;
                u uVar = (u) this.f2643b;
                k.f(uVar, "this$0");
                try {
                    uVar.f18780l.set(false);
                    PixelCopy.request(window, uVar.f18778i, new io.sentry.android.core.internal.util.j(uVar, view, 1), (Handler) uVar.f18772c.f17359b);
                    return;
                } catch (Throwable th3) {
                    uVar.f18771b.getLogger().q(S1.WARNING, "Failed to capture replay recording", th3);
                    uVar.f18782n.set(false);
                    return;
                }
            case 10:
                Runnable runnable = (Runnable) this.f2643b;
                m2 m2Var = (m2) this.f2644c;
                k.f(m2Var, "$options");
                String str = (String) this.f2645d;
                k.f(str, "$taskName");
                try {
                    runnable.run();
                    return;
                } catch (Throwable th4) {
                    m2Var.getLogger().q(S1.ERROR, "Failed to execute task ".concat(str), th4);
                    return;
                }
            case 11:
                e eVar = (e) this.f2643b;
                x2 x2Var = (x2) this.f2644c;
                if (x2Var == null) {
                    eVar.getClass();
                    g6.V v9 = ((C1231n1) this.f2645d).f19050r;
                    x2 x2Var2 = new x2((t) v9.f16482b, (z2) v9.f16483c, "default", (z2) null);
                    x2Var2.f19550i = "auto";
                    eVar.k(x2Var2, "trace.json");
                    return;
                }
                eVar.k(x2Var, "trace.json");
                return;
            case 12:
                Iterator it = ((ArrayList) ((C0994j) ((WorkDatabase) this.f2643b).A()).getUnfinishedWorkWithName((String) this.f2644c)).iterator();
                while (it.hasNext()) {
                    g.b((r) this.f2645d, (String) it.next());
                }
                return;
            default:
                f fVar = (f) this.f2643b;
                android.support.v4.media.session.i iVar3 = (android.support.v4.media.session.i) this.f2644c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f2645d;
                fVar.getClass();
                try {
                    o i9 = C0252a.i(fVar.f4490a);
                    if (i9 != null) {
                        n0.n nVar2 = (n0.n) ((C1437g) i9.f1571b);
                        synchronized (nVar2.f20763d) {
                            nVar2.f20765f = threadPoolExecutor;
                        }
                        ((C1437g) i9.f1571b).a(new n0.j(iVar3, threadPoolExecutor));
                        return;
                    }
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                } catch (Throwable th5) {
                    iVar3.w(th5);
                    threadPoolExecutor.shutdown();
                    return;
                }
        }
    }

    public /* synthetic */ C0094h(AtomicBoolean atomicBoolean, C1857i iVar, a aVar) {
        this.f2642a = 4;
        this.f2643b = atomicBoolean;
        this.f2644c = iVar;
        this.f2645d = (l) aVar;
    }
}
