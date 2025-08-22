package androidx.lifecycle;

import A3.u;
import L8.h;
import android.os.Handler;
import kotlin.jvm.internal.k;

public final class ProcessLifecycleOwner implements C0322v {

    /* renamed from: i  reason: collision with root package name */
    public static final ProcessLifecycleOwner f7580i = new ProcessLifecycleOwner();

    /* renamed from: a  reason: collision with root package name */
    public int f7581a;

    /* renamed from: b  reason: collision with root package name */
    public int f7582b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7583c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7584d = true;

    /* renamed from: e  reason: collision with root package name */
    public Handler f7585e;

    /* renamed from: f  reason: collision with root package name */
    public final C0324x f7586f = new C0324x(this);

    /* renamed from: g  reason: collision with root package name */
    public final u f7587g = new u((Object) this, 15);

    /* renamed from: h  reason: collision with root package name */
    public final h f7588h = new h((Object) this, 21);

    private ProcessLifecycleOwner() {
    }

    public final void b() {
        int i6 = this.f7582b + 1;
        this.f7582b = i6;
        if (i6 != 1) {
            return;
        }
        if (this.f7583c) {
            this.f7586f.d(C0315n.ON_RESUME);
            this.f7583c = false;
            return;
        }
        Handler handler = this.f7585e;
        k.c(handler);
        handler.removeCallbacks(this.f7587g);
    }

    public final C0324x h() {
        return this.f7586f;
    }
}
