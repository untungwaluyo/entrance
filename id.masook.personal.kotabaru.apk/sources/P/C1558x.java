package p;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AbsSeekBar;
import android.widget.RatingBar;
import id.masook.personal.kotabaru.R;

/* renamed from: p.x  reason: case insensitive filesystem */
public final class C1558x extends RatingBar {

    /* renamed from: a  reason: collision with root package name */
    public final C1554v f21939a;

    public C1558x(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ratingBarStyle);
        S0.a(this, getContext());
        C1554v vVar = new C1554v((AbsSeekBar) this);
        this.f21939a = vVar;
        vVar.b(attributeSet, R.attr.ratingBarStyle);
    }

    public final synchronized void onMeasure(int i6, int i9) {
        super.onMeasure(i6, i9);
        Bitmap bitmap = (Bitmap) this.f21939a.f21907c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i6, 0), getMeasuredHeight());
        }
    }
}
