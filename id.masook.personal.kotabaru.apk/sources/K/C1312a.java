package k;

import B8.g;
import android.graphics.drawable.Animatable;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;

/* renamed from: k.a  reason: case insensitive filesystem */
public final class C1312a extends g {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f19793e;

    /* renamed from: f  reason: collision with root package name */
    public final Animatable f19794f;

    public /* synthetic */ C1312a(Animatable animatable, int i6) {
        this.f19793e = i6;
        this.f19794f = animatable;
    }

    public final void v() {
        switch (this.f19793e) {
            case 0:
                this.f19794f.start();
                return;
            default:
                ((AnimatedVectorDrawableCompat) this.f19794f).start();
                return;
        }
    }

    public final void w() {
        switch (this.f19793e) {
            case 0:
                this.f19794f.stop();
                return;
            default:
                ((AnimatedVectorDrawableCompat) this.f19794f).stop();
                return;
        }
    }
}
