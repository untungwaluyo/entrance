package y3;

import C3.a;
import J1.C;
import T.f;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import com.google.android.gms.internal.measurement.J1;
import com.google.android.material.textfield.TextInputLayout;
import h3.C1041a;
import u0.C1750a;

/* renamed from: y3.b  reason: case insensitive filesystem */
public final class C1875b {

    /* renamed from: A  reason: collision with root package name */
    public CharSequence f24401A;

    /* renamed from: B  reason: collision with root package name */
    public CharSequence f24402B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f24403C;

    /* renamed from: D  reason: collision with root package name */
    public final boolean f24404D = true;

    /* renamed from: E  reason: collision with root package name */
    public Bitmap f24405E;

    /* renamed from: F  reason: collision with root package name */
    public float f24406F;

    /* renamed from: G  reason: collision with root package name */
    public float f24407G;

    /* renamed from: H  reason: collision with root package name */
    public float f24408H;

    /* renamed from: I  reason: collision with root package name */
    public float f24409I;

    /* renamed from: J  reason: collision with root package name */
    public float f24410J;

    /* renamed from: K  reason: collision with root package name */
    public int f24411K;

    /* renamed from: L  reason: collision with root package name */
    public int[] f24412L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f24413M;

    /* renamed from: N  reason: collision with root package name */
    public final TextPaint f24414N;

    /* renamed from: O  reason: collision with root package name */
    public final TextPaint f24415O;

    /* renamed from: P  reason: collision with root package name */
    public LinearInterpolator f24416P;
    public LinearInterpolator Q;

    /* renamed from: R  reason: collision with root package name */
    public float f24417R;

    /* renamed from: S  reason: collision with root package name */
    public float f24418S;

    /* renamed from: T  reason: collision with root package name */
    public float f24419T;

    /* renamed from: U  reason: collision with root package name */
    public ColorStateList f24420U;

    /* renamed from: V  reason: collision with root package name */
    public float f24421V;

    /* renamed from: W  reason: collision with root package name */
    public float f24422W;

    /* renamed from: X  reason: collision with root package name */
    public float f24423X;

    /* renamed from: Y  reason: collision with root package name */
    public StaticLayout f24424Y;

    /* renamed from: Z  reason: collision with root package name */
    public float f24425Z;

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f24426a;

    /* renamed from: a0  reason: collision with root package name */
    public float f24427a0;

    /* renamed from: b  reason: collision with root package name */
    public float f24428b;

    /* renamed from: b0  reason: collision with root package name */
    public float f24429b0;

    /* renamed from: c  reason: collision with root package name */
    public final Rect f24430c;

    /* renamed from: c0  reason: collision with root package name */
    public CharSequence f24431c0;

    /* renamed from: d  reason: collision with root package name */
    public final Rect f24432d;

    /* renamed from: d0  reason: collision with root package name */
    public final int f24433d0 = 1;

    /* renamed from: e  reason: collision with root package name */
    public final RectF f24434e;
    public final float e0 = 1.0f;

    /* renamed from: f  reason: collision with root package name */
    public int f24435f = 16;

    /* renamed from: f0  reason: collision with root package name */
    public final int f24436f0 = y.f24514l;

    /* renamed from: g  reason: collision with root package name */
    public int f24437g = 16;

    /* renamed from: h  reason: collision with root package name */
    public float f24438h = 15.0f;

    /* renamed from: i  reason: collision with root package name */
    public float f24439i = 15.0f;
    public ColorStateList j;

    /* renamed from: k  reason: collision with root package name */
    public ColorStateList f24440k;

    /* renamed from: l  reason: collision with root package name */
    public float f24441l;

    /* renamed from: m  reason: collision with root package name */
    public float f24442m;

    /* renamed from: n  reason: collision with root package name */
    public float f24443n;

    /* renamed from: o  reason: collision with root package name */
    public float f24444o;

    /* renamed from: p  reason: collision with root package name */
    public float f24445p;

    /* renamed from: q  reason: collision with root package name */
    public float f24446q;

    /* renamed from: r  reason: collision with root package name */
    public Typeface f24447r;

    /* renamed from: s  reason: collision with root package name */
    public Typeface f24448s;

    /* renamed from: t  reason: collision with root package name */
    public Typeface f24449t;

    /* renamed from: u  reason: collision with root package name */
    public Typeface f24450u;

    /* renamed from: v  reason: collision with root package name */
    public Typeface f24451v;

    /* renamed from: w  reason: collision with root package name */
    public Typeface f24452w;
    public Typeface x;

    /* renamed from: y  reason: collision with root package name */
    public a f24453y;

    /* renamed from: z  reason: collision with root package name */
    public final TextUtils.TruncateAt f24454z = TextUtils.TruncateAt.END;

    public C1875b(TextInputLayout textInputLayout) {
        this.f24426a = textInputLayout;
        TextPaint textPaint = new TextPaint(129);
        this.f24414N = textPaint;
        this.f24415O = new TextPaint(textPaint);
        this.f24432d = new Rect();
        this.f24430c = new Rect();
        this.f24434e = new RectF();
        g(textInputLayout.getContext().getResources().getConfiguration());
    }

    public static int a(float f9, int i6, int i9) {
        float f10 = 1.0f - f9;
        return Color.argb(Math.round((((float) Color.alpha(i9)) * f9) + (((float) Color.alpha(i6)) * f10)), Math.round((((float) Color.red(i9)) * f9) + (((float) Color.red(i6)) * f10)), Math.round((((float) Color.green(i9)) * f9) + (((float) Color.green(i6)) * f10)), Math.round((((float) Color.blue(i9)) * f9) + (((float) Color.blue(i6)) * f10)));
    }

    public static float f(float f9, float f10, float f11, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f11 = timeInterpolator.getInterpolation(f11);
        }
        return C1041a.a(f9, f10, f11);
    }

    public final boolean b(CharSequence charSequence) {
        C c9;
        boolean z9 = true;
        if (ViewCompat.s(this.f24426a) != 1) {
            z9 = false;
        }
        if (!this.f24404D) {
            return z9;
        }
        if (z9) {
            c9 = f.f5414d;
        } else {
            c9 = f.f5413c;
        }
        return c9.e(charSequence, charSequence.length());
    }

    public final void c(float f9, boolean z9) {
        boolean z10;
        float f10;
        float f11;
        Typeface typeface;
        boolean z11;
        StaticLayout staticLayout;
        Layout.Alignment alignment;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        if (this.f24401A != null) {
            float width = (float) this.f24432d.width();
            float width2 = (float) this.f24430c.width();
            if (Math.abs(f9 - 1.0f) < 1.0E-5f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                f11 = this.f24439i;
                f10 = this.f24421V;
                this.f24406F = 1.0f;
                typeface = this.f24447r;
            } else {
                float f12 = this.f24438h;
                float f13 = this.f24422W;
                Typeface typeface2 = this.f24450u;
                if (Math.abs(f9 - 0.0f) < 1.0E-5f) {
                    this.f24406F = 1.0f;
                } else {
                    this.f24406F = f(this.f24438h, this.f24439i, f9, this.Q) / this.f24438h;
                }
                float f14 = this.f24439i / this.f24438h;
                float f15 = width2 * f14;
                if (z9 || f15 <= width) {
                    width = width2;
                } else {
                    width = Math.min(width / f14, width2);
                }
                f11 = f12;
                f10 = f13;
                typeface = typeface2;
            }
            TextPaint textPaint = this.f24414N;
            if (width > 0.0f) {
                if (this.f24407G != f11) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (this.f24423X != f10) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (this.x != typeface) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                StaticLayout staticLayout2 = this.f24424Y;
                if (staticLayout2 == null || width == ((float) staticLayout2.getWidth())) {
                    z15 = false;
                } else {
                    z15 = true;
                }
                if (z12 || z13 || z15 || z14 || this.f24413M) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                this.f24407G = f11;
                this.f24423X = f10;
                this.x = typeface;
                this.f24413M = false;
                if (this.f24406F != 1.0f) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                textPaint.setLinearText(z16);
            } else {
                z11 = false;
            }
            if (this.f24402B == null || z11) {
                textPaint.setTextSize(this.f24407G);
                textPaint.setTypeface(this.x);
                textPaint.setLetterSpacing(this.f24423X);
                boolean b9 = b(this.f24401A);
                this.f24403C = b9;
                int i6 = this.f24433d0;
                if (i6 <= 1 || b9) {
                    i6 = 1;
                }
                if (i6 == 1) {
                    try {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    } catch (x e9) {
                        e9.getCause().getMessage();
                        staticLayout = null;
                    }
                } else {
                    int absoluteGravity = Gravity.getAbsoluteGravity(this.f24435f, b9 ? 1 : 0) & 7;
                    if (absoluteGravity == 1) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    } else if (absoluteGravity != 5) {
                        if (this.f24403C) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        }
                    } else if (this.f24403C) {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    }
                }
                y yVar = new y(this.f24401A, textPaint, (int) width);
                yVar.f24527k = this.f24454z;
                yVar.j = b9;
                yVar.f24522e = alignment;
                yVar.f24526i = false;
                yVar.f24523f = i6;
                yVar.f24524g = this.e0;
                yVar.f24525h = this.f24436f0;
                staticLayout = yVar.a();
                staticLayout.getClass();
                this.f24424Y = staticLayout;
                this.f24402B = staticLayout.getText();
            }
        }
    }

    public final float d() {
        TextPaint textPaint = this.f24415O;
        textPaint.setTextSize(this.f24439i);
        textPaint.setTypeface(this.f24447r);
        textPaint.setLetterSpacing(this.f24421V);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f24412L;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    public final void g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f24449t;
            if (typeface != null) {
                this.f24448s = J1.m(configuration, typeface);
            }
            Typeface typeface2 = this.f24452w;
            if (typeface2 != null) {
                this.f24451v = J1.m(configuration, typeface2);
            }
            Typeface typeface3 = this.f24448s;
            if (typeface3 == null) {
                typeface3 = this.f24449t;
            }
            this.f24447r = typeface3;
            Typeface typeface4 = this.f24451v;
            if (typeface4 == null) {
                typeface4 = this.f24452w;
            }
            this.f24450u = typeface4;
            h(true);
        }
    }

    public final void h(boolean z9) {
        float f9;
        float f10;
        StaticLayout staticLayout;
        boolean z10 = z9;
        TextInputLayout textInputLayout = this.f24426a;
        if ((textInputLayout.getHeight() > 0 && textInputLayout.getWidth() > 0) || z10) {
            c(1.0f, z10);
            CharSequence charSequence = this.f24402B;
            TextPaint textPaint = this.f24414N;
            if (!(charSequence == null || (staticLayout = this.f24424Y) == null)) {
                this.f24431c0 = TextUtils.ellipsize(charSequence, textPaint, (float) staticLayout.getWidth(), this.f24454z);
            }
            CharSequence charSequence2 = this.f24431c0;
            if (charSequence2 != null) {
                this.f24425Z = textPaint.measureText(charSequence2, 0, charSequence2.length());
            } else {
                this.f24425Z = 0.0f;
            }
            int absoluteGravity = Gravity.getAbsoluteGravity(this.f24437g, this.f24403C ? 1 : 0);
            int i6 = absoluteGravity & 112;
            Rect rect = this.f24432d;
            if (i6 == 48) {
                this.f24442m = (float) rect.top;
            } else if (i6 != 80) {
                this.f24442m = ((float) rect.centerY()) - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
            } else {
                this.f24442m = textPaint.ascent() + ((float) rect.bottom);
            }
            int i9 = absoluteGravity & 8388615;
            if (i9 == 1) {
                this.f24444o = ((float) rect.centerX()) - (this.f24425Z / 2.0f);
            } else if (i9 != 5) {
                this.f24444o = (float) rect.left;
            } else {
                this.f24444o = ((float) rect.right) - this.f24425Z;
            }
            c(0.0f, z10);
            StaticLayout staticLayout2 = this.f24424Y;
            if (staticLayout2 != null) {
                f9 = (float) staticLayout2.getHeight();
            } else {
                f9 = 0.0f;
            }
            StaticLayout staticLayout3 = this.f24424Y;
            if (staticLayout3 == null || this.f24433d0 <= 1) {
                CharSequence charSequence3 = this.f24402B;
                if (charSequence3 != null) {
                    f10 = textPaint.measureText(charSequence3, 0, charSequence3.length());
                } else {
                    f10 = 0.0f;
                }
            } else {
                f10 = (float) staticLayout3.getWidth();
            }
            StaticLayout staticLayout4 = this.f24424Y;
            if (staticLayout4 != null) {
                staticLayout4.getLineCount();
            }
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f24435f, this.f24403C ? 1 : 0);
            int i10 = absoluteGravity2 & 112;
            Rect rect2 = this.f24430c;
            if (i10 == 48) {
                this.f24441l = (float) rect2.top;
            } else if (i10 != 80) {
                this.f24441l = ((float) rect2.centerY()) - (f9 / 2.0f);
            } else {
                this.f24441l = textPaint.descent() + (((float) rect2.bottom) - f9);
            }
            int i11 = absoluteGravity2 & 8388615;
            if (i11 == 1) {
                this.f24443n = ((float) rect2.centerX()) - (f10 / 2.0f);
            } else if (i11 != 5) {
                this.f24443n = (float) rect2.left;
            } else {
                this.f24443n = ((float) rect2.right) - f10;
            }
            Bitmap bitmap = this.f24405E;
            if (bitmap != null) {
                bitmap.recycle();
                this.f24405E = null;
            }
            l(this.f24428b);
            float f11 = this.f24428b;
            float f12 = f((float) rect2.left, (float) rect.left, f11, this.f24416P);
            RectF rectF = this.f24434e;
            rectF.left = f12;
            rectF.top = f(this.f24441l, this.f24442m, f11, this.f24416P);
            rectF.right = f((float) rect2.right, (float) rect.right, f11, this.f24416P);
            rectF.bottom = f((float) rect2.bottom, (float) rect.bottom, f11, this.f24416P);
            this.f24445p = f(this.f24443n, this.f24444o, f11, this.f24416P);
            this.f24446q = f(this.f24441l, this.f24442m, f11, this.f24416P);
            l(f11);
            C1750a aVar = C1041a.f16919b;
            this.f24427a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f11, aVar);
            ViewCompat.T(textInputLayout);
            this.f24429b0 = f(1.0f, 0.0f, f11, aVar);
            ViewCompat.T(textInputLayout);
            ColorStateList colorStateList = this.f24440k;
            ColorStateList colorStateList2 = this.j;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f11, e(colorStateList2), e(this.f24440k)));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f13 = this.f24421V;
            float f14 = this.f24422W;
            if (f13 != f14) {
                textPaint.setLetterSpacing(f(f14, f13, f11, aVar));
            } else {
                textPaint.setLetterSpacing(f13);
            }
            this.f24408H = C1041a.a(0.0f, this.f24417R, f11);
            this.f24409I = C1041a.a(0.0f, this.f24418S, f11);
            this.f24410J = C1041a.a(0.0f, this.f24419T, f11);
            int a3 = a(f11, 0, e(this.f24420U));
            this.f24411K = a3;
            textPaint.setShadowLayer(this.f24408H, this.f24409I, this.f24410J, a3);
            ViewCompat.T(textInputLayout);
        }
    }

    public final void i(ColorStateList colorStateList) {
        if (this.f24440k != colorStateList || this.j != colorStateList) {
            this.f24440k = colorStateList;
            this.j = colorStateList;
            h(false);
        }
    }

    public final boolean j(Typeface typeface) {
        a aVar = this.f24453y;
        if (aVar != null) {
            aVar.f540d = true;
        }
        if (this.f24449t == typeface) {
            return false;
        }
        this.f24449t = typeface;
        Typeface m4 = J1.m(this.f24426a.getContext().getResources().getConfiguration(), typeface);
        this.f24448s = m4;
        if (m4 == null) {
            m4 = this.f24449t;
        }
        this.f24447r = m4;
        return true;
    }

    public final void k(float f9) {
        if (f9 < 0.0f) {
            f9 = 0.0f;
        } else if (f9 > 1.0f) {
            f9 = 1.0f;
        }
        if (f9 != this.f24428b) {
            this.f24428b = f9;
            Rect rect = this.f24430c;
            Rect rect2 = this.f24432d;
            float f10 = f((float) rect.left, (float) rect2.left, f9, this.f24416P);
            RectF rectF = this.f24434e;
            rectF.left = f10;
            rectF.top = f(this.f24441l, this.f24442m, f9, this.f24416P);
            rectF.right = f((float) rect.right, (float) rect2.right, f9, this.f24416P);
            rectF.bottom = f((float) rect.bottom, (float) rect2.bottom, f9, this.f24416P);
            this.f24445p = f(this.f24443n, this.f24444o, f9, this.f24416P);
            this.f24446q = f(this.f24441l, this.f24442m, f9, this.f24416P);
            l(f9);
            C1750a aVar = C1041a.f16919b;
            this.f24427a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f9, aVar);
            TextInputLayout textInputLayout = this.f24426a;
            ViewCompat.T(textInputLayout);
            this.f24429b0 = f(1.0f, 0.0f, f9, aVar);
            ViewCompat.T(textInputLayout);
            ColorStateList colorStateList = this.f24440k;
            ColorStateList colorStateList2 = this.j;
            TextPaint textPaint = this.f24414N;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f9, e(colorStateList2), e(this.f24440k)));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f11 = this.f24421V;
            float f12 = this.f24422W;
            if (f11 != f12) {
                textPaint.setLetterSpacing(f(f12, f11, f9, aVar));
            } else {
                textPaint.setLetterSpacing(f11);
            }
            this.f24408H = C1041a.a(0.0f, this.f24417R, f9);
            this.f24409I = C1041a.a(0.0f, this.f24418S, f9);
            this.f24410J = C1041a.a(0.0f, this.f24419T, f9);
            int a3 = a(f9, 0, e(this.f24420U));
            this.f24411K = a3;
            textPaint.setShadowLayer(this.f24408H, this.f24409I, this.f24410J, a3);
            ViewCompat.T(textInputLayout);
        }
    }

    public final void l(float f9) {
        c(f9, false);
        ViewCompat.T(this.f24426a);
    }

    public final void m(Typeface typeface) {
        boolean z9;
        boolean j5 = j(typeface);
        if (this.f24452w != typeface) {
            this.f24452w = typeface;
            Typeface m4 = J1.m(this.f24426a.getContext().getResources().getConfiguration(), typeface);
            this.f24451v = m4;
            if (m4 == null) {
                m4 = this.f24452w;
            }
            this.f24450u = m4;
            z9 = true;
        } else {
            z9 = false;
        }
        if (j5 || z9) {
            h(false);
        }
    }
}
