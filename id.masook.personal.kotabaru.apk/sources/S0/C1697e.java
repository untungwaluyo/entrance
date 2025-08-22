package s0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import io.sentry.android.replay.capture.c;
import java.util.Objects;

/* renamed from: s0.e  reason: case insensitive filesystem */
public final class C1697e implements Animation.AnimationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ P f23026a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f23027b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f23028c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1698f f23029d;

    public C1697e(P p5, ViewGroup viewGroup, View view, C1698f fVar) {
        this.f23026a = p5;
        this.f23027b = viewGroup;
        this.f23028c = view;
        this.f23029d = fVar;
    }

    public final void onAnimationEnd(Animation animation) {
        this.f23027b.post(new c(this, 10));
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(this.f23026a);
        }
    }

    public final void onAnimationStart(Animation animation) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(this.f23026a);
        }
    }

    public final void onAnimationRepeat(Animation animation) {
    }
}
