package p;

import A3.w;
import F5.i;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AppCompatSpinner;
import id.masook.personal.kotabaru.R;

public final class G extends C1555v0 implements I {

    /* renamed from: D  reason: collision with root package name */
    public CharSequence f21678D;

    /* renamed from: E  reason: collision with root package name */
    public E f21679E;

    /* renamed from: F  reason: collision with root package name */
    public final Rect f21680F = new Rect();

    /* renamed from: G  reason: collision with root package name */
    public int f21681G;

    /* renamed from: H  reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f21682H;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public G(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.f21682H = appCompatSpinner;
        this.f21924o = appCompatSpinner;
        this.f21933y = true;
        this.f21934z.setFocusable(true);
        this.f21925p = new i(this, 2);
    }

    public final void g(CharSequence charSequence) {
        this.f21678D = charSequence;
    }

    public final void j(int i6) {
        this.f21681G = i6;
    }

    public final void l(int i6, int i9) {
        ViewTreeObserver viewTreeObserver;
        C1552u uVar = this.f21934z;
        boolean isShowing = uVar.isShowing();
        s();
        this.f21934z.setInputMethodMode(2);
        c();
        C1536l0 l0Var = this.f21913c;
        l0Var.setChoiceMode(1);
        l0Var.setTextDirection(i6);
        l0Var.setTextAlignment(i9);
        AppCompatSpinner appCompatSpinner = this.f21682H;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        C1536l0 l0Var2 = this.f21913c;
        if (uVar.isShowing() && l0Var2 != null) {
            l0Var2.setListSelectionHidden(false);
            l0Var2.setSelection(selectedItemPosition);
            if (l0Var2.getChoiceMode() != 0) {
                l0Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) != null) {
            w wVar = new w(this, 4);
            viewTreeObserver.addOnGlobalLayoutListener(wVar);
            this.f21934z.setOnDismissListener(new F(this, wVar));
        }
    }

    public final CharSequence n() {
        return this.f21678D;
    }

    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.f21679E = (E) listAdapter;
    }

    public final void s() {
        int i6;
        int i9;
        C1552u uVar = this.f21934z;
        Drawable background = uVar.getBackground();
        AppCompatSpinner appCompatSpinner = this.f21682H;
        Rect rect = appCompatSpinner.f6974h;
        if (background != null) {
            background.getPadding(rect);
            boolean z9 = l1.f21858a;
            if (appCompatSpinner.getLayoutDirection() == 1) {
                i6 = rect.right;
            } else {
                i6 = -rect.left;
            }
        } else {
            i6 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i10 = appCompatSpinner.f6973g;
        if (i10 == -2) {
            int a3 = appCompatSpinner.a(this.f21679E, uVar.getBackground());
            int i11 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a3 > i11) {
                a3 = i11;
            }
            r(Math.max(a3, (width - paddingLeft) - paddingRight));
        } else if (i10 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i10);
        }
        boolean z10 = l1.f21858a;
        if (appCompatSpinner.getLayoutDirection() == 1) {
            i9 = (((width - paddingRight) - this.f21915e) - this.f21681G) + i6;
        } else {
            i9 = paddingLeft + this.f21681G + i6;
        }
        this.f21916f = i9;
    }
}
