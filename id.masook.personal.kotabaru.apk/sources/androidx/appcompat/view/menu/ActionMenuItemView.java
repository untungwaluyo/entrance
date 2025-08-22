package androidx.appcompat.view.menu;

import K5.e;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import h.C1014a;
import o.C1476b;
import o.C1477c;
import o.j;
import o.k;
import o.m;
import o.x;
import p.C1535l;

public class ActionMenuItemView extends AppCompatTextView implements x, View.OnClickListener, C1535l {

    /* renamed from: h  reason: collision with root package name */
    public m f6845h;

    /* renamed from: i  reason: collision with root package name */
    public CharSequence f6846i;
    public Drawable j;

    /* renamed from: k  reason: collision with root package name */
    public j f6847k;

    /* renamed from: l  reason: collision with root package name */
    public C1476b f6848l;

    /* renamed from: m  reason: collision with root package name */
    public C1477c f6849m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6850n = h();

    /* renamed from: o  reason: collision with root package name */
    public boolean f6851o;

    /* renamed from: p  reason: collision with root package name */
    public final int f6852p;

    /* renamed from: q  reason: collision with root package name */
    public int f6853q;

    /* renamed from: r  reason: collision with root package name */
    public final int f6854r;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1014a.f16807c, 0, 0);
        this.f6852p = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f6854r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f6853q = -1;
        setSaveEnabled(false);
    }

    public final void a(m mVar) {
        int i6;
        this.f6845h = mVar;
        setIcon(mVar.getIcon());
        setTitle(mVar.getTitleCondensed());
        setId(mVar.f21086a);
        if (mVar.isVisible()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        setVisibility(i6);
        setEnabled(mVar.isEnabled());
        if (mVar.hasSubMenu() && this.f6848l == null) {
            this.f6848l = new C1476b(this);
        }
    }

    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    public final boolean c() {
        if (TextUtils.isEmpty(getText()) || this.f6845h.getIcon() != null) {
            return false;
        }
        return true;
    }

    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    public m getItemData() {
        return this.f6845h;
    }

    public final boolean h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i9 = configuration.screenHeightDp;
        if (i6 >= 480 || ((i6 >= 640 && i9 >= 480) || configuration.orientation == 2)) {
            return true;
        }
        return false;
    }

    public final void i() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z9 = true;
        boolean z10 = !TextUtils.isEmpty(this.f6846i);
        if (this.j != null && ((this.f6845h.f21108y & 4) != 4 || (!this.f6850n && !this.f6851o))) {
            z9 = false;
        }
        boolean z11 = z10 & z9;
        CharSequence charSequence3 = null;
        if (z11) {
            charSequence = this.f6846i;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence charSequence4 = this.f6845h.f21101q;
        if (TextUtils.isEmpty(charSequence4)) {
            if (z11) {
                charSequence2 = null;
            } else {
                charSequence2 = this.f6845h.f21090e;
            }
            setContentDescription(charSequence2);
        } else {
            setContentDescription(charSequence4);
        }
        CharSequence charSequence5 = this.f6845h.f21102r;
        if (TextUtils.isEmpty(charSequence5)) {
            if (!z11) {
                charSequence3 = this.f6845h.f21090e;
            }
            e.x(this, charSequence3);
            return;
        }
        e.x(this, charSequence5);
    }

    public final void onClick(View view) {
        j jVar = this.f6847k;
        if (jVar != null) {
            jVar.d(this.f6845h);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f6850n = h();
        i();
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        int i11;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i11 = this.f6853q) >= 0) {
            super.setPadding(i11, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i6, i9);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int measuredWidth = getMeasuredWidth();
        int i12 = this.f6852p;
        if (mode == Integer.MIN_VALUE) {
            i10 = Math.min(size, i12);
        } else {
            i10 = i12;
        }
        if (mode != 1073741824 && i12 > 0 && measuredWidth < i10) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), i9);
        }
        if (isEmpty && this.j != null) {
            super.setPadding((getMeasuredWidth() - this.j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState((Parcelable) null);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1476b bVar;
        if (!this.f6845h.hasSubMenu() || (bVar = this.f6848l) == null || !bVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setCheckable(boolean z9) {
    }

    public void setChecked(boolean z9) {
    }

    public void setExpandedFormat(boolean z9) {
        if (this.f6851o != z9) {
            this.f6851o = z9;
            m mVar = this.f6845h;
            if (mVar != null) {
                k kVar = mVar.f21098n;
                kVar.f21067k = true;
                kVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i6 = this.f6854r;
            if (intrinsicWidth > i6) {
                intrinsicHeight = (int) (((float) intrinsicHeight) * (((float) i6) / ((float) intrinsicWidth)));
                intrinsicWidth = i6;
            }
            if (intrinsicHeight > i6) {
                intrinsicWidth = (int) (((float) intrinsicWidth) * (((float) i6) / ((float) intrinsicHeight)));
            } else {
                i6 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i6);
        }
        setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        i();
    }

    public void setItemInvoker(j jVar) {
        this.f6847k = jVar;
    }

    public final void setPadding(int i6, int i9, int i10, int i11) {
        this.f6853q = i6;
        super.setPadding(i6, i9, i10, i11);
    }

    public void setPopupCallback(C1477c cVar) {
        this.f6849m = cVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f6846i = charSequence;
        i();
    }
}
