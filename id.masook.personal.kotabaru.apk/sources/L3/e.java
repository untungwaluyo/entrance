package l3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

public final class e extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f20421a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f20422b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f20423c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f20424d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f20425e;

    public e(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i6, boolean z9) {
        this.f20425e = bottomAppBar;
        this.f20422b = actionMenuView;
        this.f20423c = i6;
        this.f20424d = z9;
    }

    public final void onAnimationCancel(Animator animator) {
        this.f20421a = true;
    }

    public final void onAnimationEnd(Animator animator) {
        if (!this.f20421a) {
            BottomAppBar bottomAppBar = this.f20425e;
            bottomAppBar.getClass();
            bottomAppBar.L(this.f20422b, this.f20423c, this.f20424d, false);
        }
    }
}
