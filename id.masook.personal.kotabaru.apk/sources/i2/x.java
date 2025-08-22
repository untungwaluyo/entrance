package I2;

import F2.b;
import android.os.Bundle;

public abstract class x {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2566a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2567b = false;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0073e f2568c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2569d;

    /* renamed from: e  reason: collision with root package name */
    public final Bundle f2570e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0073e f2571f;

    public x(C0073e eVar, int i6, Bundle bundle) {
        this.f2571f = eVar;
        Boolean bool = Boolean.TRUE;
        this.f2568c = eVar;
        this.f2566a = bool;
        this.f2569d = i6;
        this.f2570e = bundle;
    }

    public abstract void a(b bVar);

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
            this.f2566a = null;
        }
    }

    public final void d() {
        c();
        synchronized (this.f2568c.f2485l) {
            this.f2568c.f2485l.remove(this);
        }
    }
}
