package androidx.appcompat.widget;

import E2.q;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import id.masook.personal.kotabaru.R;
import p.S0;
import p.T0;
import p.U0;

public class AppCompatImageButton extends ImageButton {

    /* renamed from: a  reason: collision with root package name */
    public final AppCompatBackgroundHelper f6960a;

    /* renamed from: b  reason: collision with root package name */
    public final q f6961b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6962c;

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6960a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.a();
        }
        q qVar = this.f6961b;
        if (qVar != null) {
            qVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6960a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6960a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        U0 u02;
        q qVar = this.f6961b;
        if (qVar == null || (u02 = (U0) qVar.f987c) == null) {
            return null;
        }
        return (ColorStateList) u02.f21732c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        U0 u02;
        q qVar = this.f6961b;
        if (qVar == null || (u02 = (U0) qVar.f987c) == null) {
            return null;
        }
        return (PorterDuff.Mode) u02.f21733d;
    }

    public final boolean hasOverlappingRendering() {
        if ((((ImageView) this.f6961b.f986b).getBackground() instanceof RippleDrawable) || !super.hasOverlappingRendering()) {
            return false;
        }
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6960a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.e();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6960a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(i6);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        q qVar = this.f6961b;
        if (qVar != null) {
            qVar.a();
        }
    }

    public void setImageDrawable(Drawable drawable) {
        q qVar = this.f6961b;
        if (!(qVar == null || drawable == null || this.f6962c)) {
            qVar.f985a = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (qVar != null) {
            qVar.a();
            if (!this.f6962c) {
                ImageView imageView = (ImageView) qVar.f986b;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(qVar.f985a);
                }
            }
        }
    }

    public void setImageLevel(int i6) {
        super.setImageLevel(i6);
        this.f6962c = true;
    }

    public void setImageResource(int i6) {
        this.f6961b.c(i6);
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        q qVar = this.f6961b;
        if (qVar != null) {
            qVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6960a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6960a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        q qVar = this.f6961b;
        if (qVar != null) {
            if (((U0) qVar.f987c) == null) {
                qVar.f987c = new Object();
            }
            U0 u02 = (U0) qVar.f987c;
            u02.f21732c = colorStateList;
            u02.f21731b = true;
            qVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        q qVar = this.f6961b;
        if (qVar != null) {
            if (((U0) qVar.f987c) == null) {
                qVar.f987c = new Object();
            }
            U0 u02 = (U0) qVar.f987c;
            u02.f21733d = mode;
            u02.f21730a = true;
            qVar.a();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        T0.a(context);
        this.f6962c = false;
        S0.a(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f6960a = appCompatBackgroundHelper;
        appCompatBackgroundHelper.d(attributeSet, i6);
        q qVar = new q(this);
        this.f6961b = qVar;
        qVar.b(attributeSet, i6);
    }
}
