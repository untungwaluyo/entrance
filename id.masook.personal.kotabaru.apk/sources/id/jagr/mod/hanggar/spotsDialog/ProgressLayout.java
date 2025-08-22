package id.jagr.mod.hanggar.spotsDialog;

import A5.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;

public class ProgressLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final int f17611a;

    public ProgressLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, a.f129b, 0, 0);
        this.f17611a = obtainStyledAttributes.getInt(1, 5);
        obtainStyledAttributes.recycle();
    }

    public int getSpotsCount() {
        return this.f17611a;
    }
}
