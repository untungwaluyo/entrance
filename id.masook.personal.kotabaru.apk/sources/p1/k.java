package p1;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

public final /* synthetic */ class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WeakReference f22019a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f22020b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f22021c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f22022d;

    public /* synthetic */ k(WeakReference weakReference, Context context, int i6, String str) {
        this.f22019a = weakReference;
        this.f22020b = context;
        this.f22021c = i6;
        this.f22022d = str;
    }

    public final Object call() {
        Context context = (Context) this.f22019a.get();
        if (context == null) {
            context = this.f22020b;
        }
        return l.f(context, this.f22022d, this.f22021c);
    }
}
