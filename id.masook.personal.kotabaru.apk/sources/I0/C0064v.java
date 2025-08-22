package I0;

import android.content.Context;
import android.os.RemoteException;
import f8.C0964u;
import i8.C1123B;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

/* renamed from: I0.v  reason: case insensitive filesystem */
public final class C0064v {

    /* renamed from: a  reason: collision with root package name */
    public final String f2403a;

    /* renamed from: b  reason: collision with root package name */
    public final C0057n f2404b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f2405c;

    /* renamed from: d  reason: collision with root package name */
    public final C0964u f2406d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f2407e = new AtomicBoolean(true);

    /* renamed from: f  reason: collision with root package name */
    public int f2408f;

    /* renamed from: g  reason: collision with root package name */
    public C0049f f2409g;

    /* renamed from: h  reason: collision with root package name */
    public final C1123B f2410h = new C1123B(0);

    /* renamed from: i  reason: collision with root package name */
    public final C0062t f2411i;
    public final C0061s j;

    /* renamed from: k  reason: collision with root package name */
    public final C0063u f2412k;

    public C0064v(Context context, String str, C0057n nVar) {
        k.f(context, "context");
        k.f(str, "name");
        this.f2403a = str;
        this.f2404b = nVar;
        this.f2405c = context.getApplicationContext();
        this.f2406d = nVar.f2346a.i();
        this.f2411i = new C0062t(this, nVar.f2347b);
        this.j = new C0061s(this);
        this.f2412k = new C0063u(this, 0);
    }

    public final void a() {
        if (this.f2407e.compareAndSet(false, true)) {
            this.f2404b.d(this.f2411i);
            try {
                C0049f fVar = this.f2409g;
                if (fVar != null) {
                    fVar.r(this.j, this.f2408f);
                }
            } catch (RemoteException unused) {
            }
            this.f2405c.unbindService(this.f2412k);
        }
    }
}
