package p;

import K5.e;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import id.masook.personal.kotabaru.R;
import o.C1476b;

/* renamed from: p.i  reason: case insensitive filesystem */
public final class C1529i extends AppCompatImageView implements C1535l {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1533k f21818d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1529i(C1533k kVar, Context context) {
        super(context, (AttributeSet) null, R.attr.actionOverflowButtonStyle);
        this.f21818d = kVar;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        e.x(this, getContentDescription());
        setOnTouchListener(new C1476b(this, this));
    }

    public final boolean b() {
        return false;
    }

    public final boolean c() {
        return false;
    }

    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f21818d.n();
        return true;
    }

    public final boolean setFrame(int i6, int i9, int i10, int i11) {
        boolean frame = super.setFrame(i6, i9, i10, i11);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (!(drawable == null || background == null)) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
