package s0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
import kotlin.jvm.internal.j;

/* renamed from: s0.d  reason: case insensitive filesystem */
public final class C1696d extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f23021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f23022b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f23023c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ P f23024d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C1698f f23025e;

    public C1696d(ViewGroup viewGroup, View view, boolean z9, P p5, C1698f fVar) {
        this.f23021a = viewGroup;
        this.f23022b = view;
        this.f23023c = z9;
        this.f23024d = p5;
        this.f23025e = fVar;
    }

    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f23021a;
        View view = this.f23022b;
        viewGroup.endViewTransition(view);
        P p5 = this.f23024d;
        if (this.f23023c) {
            j.a(view, p5.f22981a);
        }
        this.f23025e.d();
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(p5);
        }
    }
}
