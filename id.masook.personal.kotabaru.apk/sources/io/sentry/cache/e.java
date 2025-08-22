package io.sentry.cache;

import C0.a;
import I4.C0094h;
import com.facebook.stetho.common.Utf8Charset;
import io.sentry.B2;
import io.sentry.C1198e;
import io.sentry.C1231n1;
import io.sentry.C1247q1;
import io.sentry.S1;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.Z;
import io.sentry.android.replay.capture.f;
import io.sentry.m2;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.E;
import io.sentry.protocol.t;
import io.sentry.util.d;
import io.sentry.x2;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public final class e extends C1247q1 {

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f18862c = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final SentryAndroidOptions f18863a;

    /* renamed from: b  reason: collision with root package name */
    public final d f18864b = new d(new a(this, 26));

    public e(SentryAndroidOptions sentryAndroidOptions) {
        this.f18863a = sentryAndroidOptions;
    }

    public final void a(E e9) {
        j(new f(this, e9, 3));
    }

    public final void b(String str) {
        j(new f(this, str, 5));
    }

    public final void c(C1198e eVar) {
        j(new f(this, eVar, 4));
    }

    public final void d(x2 x2Var, C1231n1 n1Var) {
        j(new C0094h(this, x2Var, n1Var, 11));
    }

    public final void e(C1240c cVar) {
        j(new f(this, cVar, 8));
    }

    public final void f(B2 b22) {
        if (b22.isEmpty()) {
            j(new Z(this, 5));
        }
    }

    public final void g(t tVar) {
        j(new f(this, tVar, 7));
    }

    public final void h(String str) {
        a.a(this.f18863a, ".scope-cache", str);
    }

    public final Object i(m2 m2Var, String str, Class cls) {
        if (!str.equals("breadcrumbs.json")) {
            return a.c(m2Var, ".scope-cache", str, cls);
        }
        try {
            io.sentry.cache.tape.f fVar = (io.sentry.cache.tape.f) this.f18864b.a();
            int min = Math.min(fVar.size(), fVar.size());
            ArrayList arrayList = new ArrayList(min);
            Iterator it = fVar.iterator();
            for (int i6 = 0; i6 < min; i6++) {
                arrayList.add(it.next());
            }
            return cls.cast(Collections.unmodifiableList(arrayList));
        } catch (IOException unused) {
            m2Var.getLogger().h(S1.ERROR, "Unable to read serialized breadcrumbs from QueueFile", new Object[0]);
            return null;
        }
    }

    public final void j(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f18863a;
        if (sentryAndroidOptions.isEnableScopePersistence()) {
            if (Thread.currentThread().getName().contains("SentryExecutor")) {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().q(S1.ERROR, "Serialization task failed", th);
                }
            } else {
                try {
                    sentryAndroidOptions.getExecutorService().submit(new f(this, runnable, 6));
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().q(S1.ERROR, "Serialization task could not be scheduled", th2);
                }
            }
        }
    }

    public final void k(Object obj, String str) {
        a.d(this.f18863a, obj, ".scope-cache", str);
    }
}
