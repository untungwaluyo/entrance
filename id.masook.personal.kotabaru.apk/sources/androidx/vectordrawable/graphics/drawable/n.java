package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

public final class n extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public int f7878a;

    /* renamed from: b  reason: collision with root package name */
    public m f7879b;

    /* renamed from: c  reason: collision with root package name */
    public ColorStateList f7880c;

    /* renamed from: d  reason: collision with root package name */
    public PorterDuff.Mode f7881d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7882e;

    /* renamed from: f  reason: collision with root package name */
    public Bitmap f7883f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f7884g;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f7885h;

    /* renamed from: i  reason: collision with root package name */
    public int f7886i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f7887k;

    /* renamed from: l  reason: collision with root package name */
    public Paint f7888l;

    public int getChangingConfigurations() {
        return this.f7878a;
    }

    public final Drawable newDrawable() {
        return new p(this);
    }

    public final Drawable newDrawable(Resources resources) {
        return new p(this);
    }
}
