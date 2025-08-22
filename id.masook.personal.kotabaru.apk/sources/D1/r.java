package d1;

import A6.f;
import B8.g;
import D8.a;
import I0.C0060q;
import I0.Y;
import I4.w;
import K0.l;
import L7.d;
import N7.j;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import android.os.Trace;
import androidx.lifecycle.C;
import androidx.lifecycle.E;
import androidx.work.impl.WorkDatabase;
import c1.C0433b;
import c1.F;
import c1.G;
import c1.K;
import f8.C0965v;
import f8.C0966w;
import g6.C0994j;
import i.C1096w;
import i8.C1124C;
import i8.C1139j;
import java.util.Collections;
import java.util.List;
import k8.C1377d;
import kotlin.jvm.internal.k;
import l1.q;
import m1.C1404c;
import m1.e;
import m1.i;

public final class r extends K {

    /* renamed from: m  reason: collision with root package name */
    public static r f15630m = null;

    /* renamed from: n  reason: collision with root package name */
    public static r f15631n = null;

    /* renamed from: o  reason: collision with root package name */
    public static final Object f15632o = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final Context f15633c;

    /* renamed from: d  reason: collision with root package name */
    public final C0433b f15634d;

    /* renamed from: e  reason: collision with root package name */
    public final WorkDatabase f15635e;

    /* renamed from: f  reason: collision with root package name */
    public final w f15636f;

    /* renamed from: g  reason: collision with root package name */
    public final List f15637g;

    /* renamed from: h  reason: collision with root package name */
    public final C0836c f15638h;

    /* renamed from: i  reason: collision with root package name */
    public final C1096w f15639i;
    public boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    public BroadcastReceiver.PendingResult f15640k;

    /* renamed from: l  reason: collision with root package name */
    public final a f15641l;

    static {
        G.c("WorkManagerImpl");
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, c1.G] */
    public r(Context context, C0433b bVar, w wVar, WorkDatabase workDatabase, List list, C0836c cVar, a aVar) {
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT < 24 || !applicationContext.isDeviceProtectedStorage()) {
            ? obj = new Object();
            synchronized (G.f8967b) {
                try {
                    if (G.f8968c == null) {
                        G.f8968c = obj;
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            this.f15633c = applicationContext;
            this.f15636f = wVar;
            this.f15635e = workDatabase;
            this.f15638h = cVar;
            this.f15641l = aVar;
            this.f15634d = bVar;
            this.f15637g = list;
            f8.r rVar = (f8.r) wVar.f2684c;
            k.e(rVar, "taskExecutor.taskCoroutineDispatcher");
            C1377d b9 = C0966w.b(rVar);
            this.f15639i = new C1096w(workDatabase, 5);
            int i6 = h.f15609a;
            cVar.a(new C0839f((Y) wVar.f2683b, list, bVar, workDatabase));
            wVar.i(new C1404c(applicationContext, this));
            int i9 = m.f15619b;
            if (i.a(applicationContext, bVar)) {
                C0966w.q(b9, (L7.i) null, (C0965v) null, new C1139j(new C0060q(C1124C.e(C1124C.d(new C0060q((l) ((C0994j) workDatabase.A()).hasUnfinishedWorkFlow(), new j(4, (d) null), 4))), new l(applicationContext, (d) null)), (d) null), 3);
                return;
            }
            return;
        }
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    public static r E() {
        synchronized (f15632o) {
            try {
                r rVar = f15630m;
                if (rVar != null) {
                    return rVar;
                }
                r rVar2 = f15631n;
                return rVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static r F(Context context) {
        r E9;
        synchronized (f15632o) {
            try {
                E9 = E();
                if (E9 == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return E9;
    }

    public final G D(String str, F f9) {
        return new n(this, str, 2, Collections.singletonList(f9)).L();
    }

    public final E G(String str) {
        C workStatusPojoLiveDataForTag = ((C0994j) this.f15635e.A()).getWorkStatusPojoLiveDataForTag(str);
        X0.l lVar = q.f20383y;
        Object obj = new Object();
        E e9 = new E();
        e9.l(workStatusPojoLiveDataForTag, new e(this.f15636f, obj, lVar, e9));
        return e9;
    }

    public final void H() {
        synchronized (f15632o) {
            try {
                this.j = true;
                BroadcastReceiver.PendingResult pendingResult = this.f15640k;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f15640k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void I() {
        G g5 = this.f15634d.f9013l;
        f fVar = new f(this, 18);
        k.f(g5, "<this>");
        boolean k2 = g.k();
        if (k2) {
            try {
                Trace.beginSection(g.y("ReschedulingWork"));
            } catch (Throwable th) {
                if (k2) {
                    Trace.endSection();
                }
                throw th;
            }
        }
        fVar.invoke();
        if (k2) {
            Trace.endSection();
        }
    }
}
