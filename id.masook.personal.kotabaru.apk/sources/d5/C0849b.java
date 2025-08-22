package d5;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.kizitonwose.calendarview.CalendarView;
import kotlin.jvm.internal.k;

/* renamed from: d5.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0849b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0850c f15700a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f15701b;

    public /* synthetic */ C0849b(C0850c cVar, i iVar) {
        this.f15700a = cVar;
        this.f15701b = iVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C0850c cVar = this.f15700a;
        k.f(cVar, "this$0");
        i iVar = this.f15701b;
        k.f(iVar, "$visibleVH");
        CalendarView calendarView = cVar.f15702d;
        ViewGroup.LayoutParams layoutParams = calendarView.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            k.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            calendarView.setLayoutParams(layoutParams);
            iVar.f1737a.requestLayout();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
