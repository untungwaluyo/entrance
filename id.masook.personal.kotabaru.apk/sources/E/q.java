package E;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

public final class q extends View {

    /* renamed from: a  reason: collision with root package name */
    public boolean f887a = true;

    public q(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public final void onMeasure(int i6, int i9) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z9) {
        this.f887a = z9;
    }

    public void setGuidelineBegin(int i6) {
        e eVar = (e) getLayoutParams();
        if (!this.f887a || eVar.f721a != i6) {
            eVar.f721a = i6;
            setLayoutParams(eVar);
        }
    }

    public void setGuidelineEnd(int i6) {
        e eVar = (e) getLayoutParams();
        if (!this.f887a || eVar.f723b != i6) {
            eVar.f723b = i6;
            setLayoutParams(eVar);
        }
    }

    public void setGuidelinePercent(float f9) {
        e eVar = (e) getLayoutParams();
        if (!this.f887a || eVar.f725c != f9) {
            eVar.f725c = f9;
            setLayoutParams(eVar);
        }
    }

    public final void draw(Canvas canvas) {
    }

    public void setVisibility(int i6) {
    }
}
