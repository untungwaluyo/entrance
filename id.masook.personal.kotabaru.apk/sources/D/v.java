package d;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.internal.k;

public final class v implements OnBackAnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f15517a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f15518b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f15519c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ t f15520d;

    public v(s sVar, s sVar2, t tVar, t tVar2) {
        this.f15517a = sVar;
        this.f15518b = sVar2;
        this.f15519c = tVar;
        this.f15520d = tVar2;
    }

    public final void onBackCancelled() {
        this.f15520d.invoke();
    }

    public final void onBackInvoked() {
        this.f15519c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        k.f(backEvent, "backEvent");
        this.f15518b.invoke(new C0826a(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        k.f(backEvent, "backEvent");
        this.f15517a.invoke(new C0826a(backEvent));
    }
}
