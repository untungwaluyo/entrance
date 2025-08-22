package d1;

import B8.g;
import H7.r;
import W0.a;
import android.os.Build;
import android.os.Trace;
import c1.C0433b;
import c1.w;
import kotlin.jvm.internal.l;

/* renamed from: d1.C  reason: case insensitive filesystem */
public final class C0833C extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ w f15558h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ boolean f15559i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ E f15560k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0833C(w wVar, boolean z9, String str, E e9) {
        super(1);
        this.f15558h = wVar;
        this.f15559i = z9;
        this.j = str;
        this.f15560k = e9;
    }

    public final Object invoke(Object obj) {
        String str;
        Throwable th = (Throwable) obj;
        if (th instanceof t) {
            this.f15558h.f9055c.compareAndSet(-256, ((t) th).f15643a);
        }
        if (this.f15559i && (str = this.j) != null) {
            E e9 = this.f15560k;
            C0433b bVar = e9.f15569e;
            int hashCode = e9.f15565a.hashCode();
            bVar.f9013l.getClass();
            if (Build.VERSION.SDK_INT >= 29) {
                a.b(hashCode, g.y(str));
            } else {
                String y8 = g.y(str);
                try {
                    if (g.f445d == null) {
                        g.f445d = Trace.class.getMethod("asyncTraceEnd", new Class[]{Long.TYPE, String.class, Integer.TYPE});
                    }
                    g.f445d.invoke((Object) null, new Object[]{Long.valueOf(g.f442a), y8, Integer.valueOf(hashCode)});
                } catch (Exception e10) {
                    g.j(e10);
                }
            }
        }
        return r.f2055a;
    }
}
