package com.google.android.material.internal;

import a1.C0258e;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.ViewCompat;
import b0.C0330b;
import id.masook.personal.kotabaru.R;
import y3.C1874a;

public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f14080g = {16842912};

    /* renamed from: d  reason: collision with root package name */
    public boolean f14081d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14082e = true;

    /* renamed from: f  reason: collision with root package name */
    public boolean f14083f = true;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.imageButtonStyle);
        ViewCompat.b0(this, new C0258e(this, 3));
    }

    public final boolean isChecked() {
        return this.f14081d;
    }

    public final int[] onCreateDrawableState(int i6) {
        if (this.f14081d) {
            return View.mergeDrawableStates(super.onCreateDrawableState(i6 + 1), f14080g);
        }
        return super.onCreateDrawableState(i6);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1874a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1874a aVar = (C1874a) parcelable;
        super.onRestoreInstanceState(aVar.f7980a);
        setChecked(aVar.f24400c);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, y3.a, b0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0330b(super.onSaveInstanceState());
        bVar.f24400c = this.f14081d;
        return bVar;
    }

    public void setCheckable(boolean z9) {
        if (this.f14082e != z9) {
            this.f14082e = z9;
            sendAccessibilityEvent(0);
        }
    }

    public void setChecked(boolean z9) {
        if (this.f14082e && this.f14081d != z9) {
            this.f14081d = z9;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    public void setPressable(boolean z9) {
        this.f14083f = z9;
    }

    public void setPressed(boolean z9) {
        if (this.f14083f) {
            super.setPressed(z9);
        }
    }

    public final void toggle() {
        setChecked(!this.f14081d);
    }
}
