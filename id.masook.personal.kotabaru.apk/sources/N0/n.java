package n0;

import A1.c;
import S.d;
import S.e;
import S.j;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.support.v4.media.session.i;
import b3.B;
import c1.K;
import io.sentry.android.core.Z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class n implements C1437g {

    /* renamed from: a  reason: collision with root package name */
    public final Context f20760a;

    /* renamed from: b  reason: collision with root package name */
    public final e f20761b;

    /* renamed from: c  reason: collision with root package name */
    public final B f20762c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f20763d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public Handler f20764e;

    /* renamed from: f  reason: collision with root package name */
    public ThreadPoolExecutor f20765f;

    /* renamed from: g  reason: collision with root package name */
    public ThreadPoolExecutor f20766g;

    /* renamed from: h  reason: collision with root package name */
    public i f20767h;

    public n(Context context, e eVar) {
        B b9 = o.f20768d;
        K.d(context, "Context cannot be null");
        this.f20760a = context.getApplicationContext();
        this.f20761b = eVar;
        this.f20762c = b9;
    }

    public final void a(i iVar) {
        synchronized (this.f20763d) {
            this.f20767h = iVar;
        }
        c();
    }

    public final void b() {
        synchronized (this.f20763d) {
            try {
                this.f20767h = null;
                Handler handler = this.f20764e;
                if (handler != null) {
                    handler.removeCallbacks((Runnable) null);
                }
                this.f20764e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f20766g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f20765f = null;
                this.f20766g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f20763d) {
            try {
                if (this.f20767h != null) {
                    if (this.f20765f == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new C1431a("emojiCompat"));
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        this.f20766g = threadPoolExecutor;
                        this.f20765f = threadPoolExecutor;
                    }
                    this.f20765f.execute(new Z(this, 13));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final j d() {
        try {
            B b9 = this.f20762c;
            Context context = this.f20760a;
            e eVar = this.f20761b;
            b9.getClass();
            Object[] objArr = {eVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            B1.j a3 = d.a(context, Collections.unmodifiableList(arrayList));
            int i6 = a3.f359a;
            if (i6 == 0) {
                j[] jVarArr = (j[]) ((List) a3.f360b).get(0);
                if (jVarArr != null && jVarArr.length != 0) {
                    return jVarArr[0];
                }
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            throw new RuntimeException(c.g(i6, "fetchFonts failed (", ")"));
        } catch (PackageManager.NameNotFoundException e9) {
            throw new RuntimeException("provider not found", e9);
        }
    }
}
