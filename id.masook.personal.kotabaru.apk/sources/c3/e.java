package C3;

import L.b;
import L.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.TypedValue;
import com.bumptech.glide.d;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.J1;
import g3.C0975a;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f547a;

    /* renamed from: b  reason: collision with root package name */
    public final String f548b;

    /* renamed from: c  reason: collision with root package name */
    public final int f549c;

    /* renamed from: d  reason: collision with root package name */
    public final int f550d;

    /* renamed from: e  reason: collision with root package name */
    public final float f551e;

    /* renamed from: f  reason: collision with root package name */
    public final float f552f;

    /* renamed from: g  reason: collision with root package name */
    public final float f553g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f554h;

    /* renamed from: i  reason: collision with root package name */
    public final float f555i;
    public ColorStateList j;

    /* renamed from: k  reason: collision with root package name */
    public float f556k;

    /* renamed from: l  reason: collision with root package name */
    public final int f557l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f558m = false;

    /* renamed from: n  reason: collision with root package name */
    public Typeface f559n;

    public e(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, C0975a.f16315K);
        this.f556k = obtainStyledAttributes.getDimension(0, 0.0f);
        this.j = d.j(context, obtainStyledAttributes, 3);
        d.j(context, obtainStyledAttributes, 4);
        d.j(context, obtainStyledAttributes, 5);
        this.f549c = obtainStyledAttributes.getInt(2, 0);
        this.f550d = obtainStyledAttributes.getInt(1, 1);
        int i9 = !obtainStyledAttributes.hasValue(12) ? 10 : 12;
        this.f557l = obtainStyledAttributes.getResourceId(i9, 0);
        this.f548b = obtainStyledAttributes.getString(i9);
        obtainStyledAttributes.getBoolean(14, false);
        this.f547a = d.j(context, obtainStyledAttributes, 6);
        this.f551e = obtainStyledAttributes.getFloat(7, 0.0f);
        this.f552f = obtainStyledAttributes.getFloat(8, 0.0f);
        this.f553g = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i6, C0975a.x);
        this.f554h = obtainStyledAttributes2.hasValue(0);
        this.f555i = obtainStyledAttributes2.getFloat(0, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f559n;
        int i6 = this.f549c;
        if (typeface == null && (str = this.f548b) != null) {
            this.f559n = Typeface.create(str, i6);
        }
        if (this.f559n == null) {
            int i9 = this.f550d;
            if (i9 == 1) {
                this.f559n = Typeface.SANS_SERIF;
            } else if (i9 == 2) {
                this.f559n = Typeface.SERIF;
            } else if (i9 != 3) {
                this.f559n = Typeface.DEFAULT;
            } else {
                this.f559n = Typeface.MONOSPACE;
            }
            this.f559n = Typeface.create(this.f559n, i6);
        }
    }

    public final Typeface b(Context context) {
        if (this.f558m) {
            return this.f559n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface b9 = l.b(context, this.f557l);
                this.f559n = b9;
                if (b9 != null) {
                    this.f559n = Typeface.create(b9, this.f549c);
                }
            } catch (Resources.NotFoundException | Exception | UnsupportedOperationException unused) {
            }
        }
        a();
        this.f558m = true;
        return this.f559n;
    }

    public final void c(Context context, A1 a12) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i6 = this.f557l;
        if (i6 == 0) {
            this.f558m = true;
        }
        if (this.f558m) {
            a12.x(this.f559n, true);
            return;
        }
        try {
            c cVar = new c(this, a12);
            ThreadLocal threadLocal = l.f3655a;
            if (context.isRestricted()) {
                cVar.a(-4);
                return;
            }
            l.c(context, i6, new TypedValue(), 0, cVar, false, false);
        } catch (Resources.NotFoundException unused) {
            this.f558m = true;
            a12.w(1);
        } catch (Exception unused2) {
            this.f558m = true;
            a12.w(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typeface = null;
        int i6 = this.f557l;
        if (i6 != 0) {
            ThreadLocal threadLocal = l.f3655a;
            if (!context.isRestricted()) {
                typeface = l.c(context, i6, new TypedValue(), 0, (b) null, false, true);
            }
        }
        if (typeface != null) {
            return true;
        }
        return false;
    }

    public final void e(Context context, TextPaint textPaint, A1 a12) {
        int i6;
        int i9;
        f(context, textPaint, a12);
        ColorStateList colorStateList = this.j;
        if (colorStateList != null) {
            i6 = colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor());
        } else {
            i6 = -16777216;
        }
        textPaint.setColor(i6);
        ColorStateList colorStateList2 = this.f547a;
        if (colorStateList2 != null) {
            i9 = colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor());
        } else {
            i9 = 0;
        }
        textPaint.setShadowLayer(this.f553g, this.f551e, this.f552f, i9);
    }

    public final void f(Context context, TextPaint textPaint, A1 a12) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f559n);
        c(context, new d(this, context, textPaint, a12));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        boolean z9;
        float f9;
        Typeface m4 = J1.m(context.getResources().getConfiguration(), typeface);
        if (m4 != null) {
            typeface = m4;
        }
        textPaint.setTypeface(typeface);
        int i6 = (~typeface.getStyle()) & this.f549c;
        if ((i6 & 1) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        textPaint.setFakeBoldText(z9);
        if ((i6 & 2) != 0) {
            f9 = -0.25f;
        } else {
            f9 = 0.0f;
        }
        textPaint.setTextSkewX(f9);
        textPaint.setTextSize(this.f556k);
        if (this.f554h) {
            textPaint.setLetterSpacing(this.f555i);
        }
    }
}
