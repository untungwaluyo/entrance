package s0;

import V.C0206p;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

public final class t extends AnimationSet implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f23120a;

    /* renamed from: b  reason: collision with root package name */
    public final View f23121b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23122c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f23123d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f23124e = true;

    public t(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f23120a = viewGroup;
        this.f23121b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    public final boolean getTransformation(long j, Transformation transformation) {
        this.f23124e = true;
        if (this.f23122c) {
            return !this.f23123d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f23122c = true;
            C0206p.a(this.f23120a, this);
        }
        return true;
    }

    public final void run() {
        boolean z9 = this.f23122c;
        ViewGroup viewGroup = this.f23120a;
        if (z9 || !this.f23124e) {
            viewGroup.endViewTransition(this.f23121b);
            this.f23123d = true;
            return;
        }
        this.f23124e = false;
        viewGroup.post(this);
    }

    public final boolean getTransformation(long j, Transformation transformation, float f9) {
        this.f23124e = true;
        if (this.f23122c) {
            return !this.f23123d;
        }
        if (!super.getTransformation(j, transformation, f9)) {
            this.f23122c = true;
            C0206p.a(this.f23120a, this);
        }
        return true;
    }
}
