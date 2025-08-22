package j1;

import H2.m;
import I4.w;
import I7.n;
import android.content.Context;
import io.sentry.android.replay.capture.f;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.k;

/* renamed from: j1.f  reason: case insensitive filesystem */
public abstract class C1280f {

    /* renamed from: a  reason: collision with root package name */
    public final w f19595a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f19596b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f19597c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashSet f19598d = new LinkedHashSet();

    /* renamed from: e  reason: collision with root package name */
    public Object f19599e;

    public C1280f(Context context, w wVar) {
        this.f19595a = wVar;
        Context applicationContext = context.getApplicationContext();
        k.e(applicationContext, "context.applicationContext");
        this.f19596b = applicationContext;
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.f19597c) {
            Object obj2 = this.f19599e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.f19599e = obj;
                ((m) this.f19595a.f2686e).execute(new f(n.p0(this.f19598d), this, 9));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
