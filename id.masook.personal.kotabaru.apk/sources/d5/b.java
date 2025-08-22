package D5;

import android.animation.Animator;
import id.jagr.mod.hanggar.expandableLayout.ExpandableLayout;

public final class b implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final int f643a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f644b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ExpandableLayout f645c;

    public b(ExpandableLayout expandableLayout, int i6) {
        this.f645c = expandableLayout;
        this.f643a = i6;
    }

    public final void onAnimationCancel(Animator animator) {
        this.f644b = true;
    }

    public final void onAnimationEnd(Animator animator) {
        int i6;
        if (!this.f644b) {
            int i9 = this.f643a;
            if (i9 == 0) {
                i6 = 0;
            } else {
                i6 = 3;
            }
            ExpandableLayout expandableLayout = this.f645c;
            expandableLayout.f17592e = i6;
            expandableLayout.setExpansion((float) i9);
        }
    }

    public final void onAnimationStart(Animator animator) {
        int i6;
        if (this.f643a == 0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        this.f645c.f17592e = i6;
    }

    public final void onAnimationRepeat(Animator animator) {
    }
}
