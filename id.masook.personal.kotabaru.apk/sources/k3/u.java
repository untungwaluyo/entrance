package K3;

import M.b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;

public final class u extends ArrayAdapter {

    /* renamed from: a  reason: collision with root package name */
    public ColorStateList f3512a;

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f3513b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v f3514c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u(v vVar, Context context, int i6, String[] strArr) {
        super(context, i6, strArr);
        this.f3514c = vVar;
        a();
    }

    public final void a() {
        boolean z9;
        ColorStateList colorStateList;
        v vVar = this.f3514c;
        ColorStateList colorStateList2 = vVar.f3521l;
        if (colorStateList2 != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        ColorStateList colorStateList3 = null;
        if (!z9) {
            colorStateList = null;
        } else {
            int[] iArr = {16842919};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        }
        this.f3513b = colorStateList;
        if (!(vVar.f3520k == 0 || vVar.f3521l == null)) {
            int[] iArr2 = {16843623, -16842919};
            int[] iArr3 = {16842913, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{b.b(vVar.f3521l.getColorForState(iArr3, 0), vVar.f3520k), b.b(vVar.f3521l.getColorForState(iArr2, 0), vVar.f3520k), vVar.f3520k});
        }
        this.f3512a = colorStateList3;
    }

    public final View getView(int i6, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i6, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            v vVar = this.f3514c;
            RippleDrawable rippleDrawable = null;
            if (vVar.getText().toString().contentEquals(textView.getText()) && vVar.f3520k != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(vVar.f3520k);
                if (this.f3513b != null) {
                    colorDrawable.setTintList(this.f3512a);
                    rippleDrawable = new RippleDrawable(this.f3513b, colorDrawable, (Drawable) null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            ViewCompat.f0(textView, rippleDrawable);
        }
        return view2;
    }
}
