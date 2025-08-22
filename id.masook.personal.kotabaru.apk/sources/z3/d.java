package z3;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import d.C0826a;

public final class d implements OnBackAnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f24662a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f24663b;

    public d(e eVar, b bVar) {
        this.f24663b = eVar;
        this.f24662a = bVar;
    }

    public final void onBackCancelled() {
        if (this.f24663b.f24661a != null) {
            this.f24662a.d();
        }
    }

    public final void onBackInvoked() {
        this.f24662a.b();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.f24663b.f24661a != null) {
            this.f24662a.a(new C0826a(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.f24663b.f24661a != null) {
            this.f24662a.c(new C0826a(backEvent));
        }
    }
}
