package r3;

import F3.a;
import F3.g;
import F3.j;
import N.e;
import N.f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import h3.C1044d;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import y3.C1872A;
import y3.D;
import y3.z;

public final class d extends g implements Drawable.Callback, z {

    /* renamed from: U0  reason: collision with root package name */
    public static final int[] f22801U0 = {16842910};

    /* renamed from: V0  reason: collision with root package name */
    public static final ShapeDrawable f22802V0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A  reason: collision with root package name */
    public float f22803A = -1.0f;

    /* renamed from: A0  reason: collision with root package name */
    public int f22804A0;

    /* renamed from: B  reason: collision with root package name */
    public ColorStateList f22805B;

    /* renamed from: B0  reason: collision with root package name */
    public int f22806B0;

    /* renamed from: C  reason: collision with root package name */
    public float f22807C;

    /* renamed from: C0  reason: collision with root package name */
    public int f22808C0;

    /* renamed from: D  reason: collision with root package name */
    public ColorStateList f22809D;

    /* renamed from: D0  reason: collision with root package name */
    public int f22810D0;

    /* renamed from: E  reason: collision with root package name */
    public CharSequence f22811E;

    /* renamed from: E0  reason: collision with root package name */
    public int f22812E0;

    /* renamed from: F  reason: collision with root package name */
    public boolean f22813F;

    /* renamed from: F0  reason: collision with root package name */
    public int f22814F0;

    /* renamed from: G  reason: collision with root package name */
    public Drawable f22815G;

    /* renamed from: G0  reason: collision with root package name */
    public boolean f22816G0;

    /* renamed from: H  reason: collision with root package name */
    public ColorStateList f22817H;

    /* renamed from: H0  reason: collision with root package name */
    public int f22818H0;

    /* renamed from: I  reason: collision with root package name */
    public float f22819I;

    /* renamed from: I0  reason: collision with root package name */
    public int f22820I0 = 255;

    /* renamed from: J  reason: collision with root package name */
    public boolean f22821J;

    /* renamed from: J0  reason: collision with root package name */
    public ColorFilter f22822J0;

    /* renamed from: K  reason: collision with root package name */
    public boolean f22823K;

    /* renamed from: K0  reason: collision with root package name */
    public PorterDuffColorFilter f22824K0;

    /* renamed from: L  reason: collision with root package name */
    public Drawable f22825L;

    /* renamed from: L0  reason: collision with root package name */
    public ColorStateList f22826L0;

    /* renamed from: M  reason: collision with root package name */
    public RippleDrawable f22827M;

    /* renamed from: M0  reason: collision with root package name */
    public PorterDuff.Mode f22828M0 = PorterDuff.Mode.SRC_IN;

    /* renamed from: N  reason: collision with root package name */
    public ColorStateList f22829N;

    /* renamed from: N0  reason: collision with root package name */
    public int[] f22830N0;

    /* renamed from: O  reason: collision with root package name */
    public float f22831O;

    /* renamed from: O0  reason: collision with root package name */
    public ColorStateList f22832O0;

    /* renamed from: P  reason: collision with root package name */
    public SpannableStringBuilder f22833P;

    /* renamed from: P0  reason: collision with root package name */
    public WeakReference f22834P0 = new WeakReference((Object) null);
    public boolean Q;

    /* renamed from: Q0  reason: collision with root package name */
    public TextUtils.TruncateAt f22835Q0;

    /* renamed from: R  reason: collision with root package name */
    public boolean f22836R;

    /* renamed from: R0  reason: collision with root package name */
    public boolean f22837R0;

    /* renamed from: S  reason: collision with root package name */
    public Drawable f22838S;

    /* renamed from: S0  reason: collision with root package name */
    public int f22839S0;

    /* renamed from: T  reason: collision with root package name */
    public ColorStateList f22840T;

    /* renamed from: T0  reason: collision with root package name */
    public boolean f22841T0;

    /* renamed from: U  reason: collision with root package name */
    public C1044d f22842U;

    /* renamed from: V  reason: collision with root package name */
    public C1044d f22843V;

    /* renamed from: W  reason: collision with root package name */
    public float f22844W;

    /* renamed from: X  reason: collision with root package name */
    public float f22845X;

    /* renamed from: Y  reason: collision with root package name */
    public float f22846Y;

    /* renamed from: Z  reason: collision with root package name */
    public float f22847Z;

    /* renamed from: p0  reason: collision with root package name */
    public float f22848p0;

    /* renamed from: q0  reason: collision with root package name */
    public float f22849q0;

    /* renamed from: r0  reason: collision with root package name */
    public float f22850r0;

    /* renamed from: s0  reason: collision with root package name */
    public float f22851s0;

    /* renamed from: t0  reason: collision with root package name */
    public final Context f22852t0;

    /* renamed from: u0  reason: collision with root package name */
    public final Paint f22853u0 = new Paint(1);
    public final Paint.FontMetrics v0 = new Paint.FontMetrics();

    /* renamed from: w0  reason: collision with root package name */
    public final RectF f22854w0 = new RectF();
    public ColorStateList x;

    /* renamed from: x0  reason: collision with root package name */
    public final PointF f22855x0 = new PointF();

    /* renamed from: y  reason: collision with root package name */
    public ColorStateList f22856y;

    /* renamed from: y0  reason: collision with root package name */
    public final Path f22857y0 = new Path();

    /* renamed from: z  reason: collision with root package name */
    public float f22858z;
    public final C1872A z0;

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.chipStyle, 2131887146);
        j(context);
        this.f22852t0 = context;
        C1872A a3 = new C1872A(this);
        this.z0 = a3;
        this.f22811E = "";
        a3.f24380a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f22801U0;
        setState(iArr);
        if (!Arrays.equals(this.f22830N0, iArr)) {
            this.f22830N0 = iArr;
            if (X()) {
                A(getState(), iArr);
            }
        }
        this.f22837R0 = true;
        f22802V0.setTint(-1);
    }

    public static void Y(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
    }

    public static boolean x(ColorStateList colorStateList) {
        if (colorStateList == null || !colorStateList.isStateful()) {
            return false;
        }
        return true;
    }

    public static boolean y(Drawable drawable) {
        if (drawable == null || !drawable.isStateful()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0151  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean A(int[] r9, int[] r10) {
        /*
            r8 = this;
            boolean r0 = super.onStateChange(r9)
            android.content.res.ColorStateList r1 = r8.x
            r2 = 0
            if (r1 == 0) goto L_0x0010
            int r3 = r8.f22804A0
            int r1 = r1.getColorForState(r9, r3)
            goto L_0x0011
        L_0x0010:
            r1 = 0
        L_0x0011:
            int r1 = r8.c(r1)
            int r3 = r8.f22804A0
            r4 = 1
            if (r3 == r1) goto L_0x001d
            r8.f22804A0 = r1
            r0 = 1
        L_0x001d:
            android.content.res.ColorStateList r3 = r8.f22856y
            if (r3 == 0) goto L_0x0028
            int r5 = r8.f22806B0
            int r3 = r3.getColorForState(r9, r5)
            goto L_0x0029
        L_0x0028:
            r3 = 0
        L_0x0029:
            int r3 = r8.c(r3)
            int r5 = r8.f22806B0
            if (r5 == r3) goto L_0x0034
            r8.f22806B0 = r3
            r0 = 1
        L_0x0034:
            int r1 = M.b.b(r3, r1)
            int r3 = r8.f22808C0
            if (r3 == r1) goto L_0x003e
            r3 = 1
            goto L_0x003f
        L_0x003e:
            r3 = 0
        L_0x003f:
            F3.f r5 = r8.f1209a
            android.content.res.ColorStateList r5 = r5.f1193c
            if (r5 != 0) goto L_0x0047
            r5 = 1
            goto L_0x0048
        L_0x0047:
            r5 = 0
        L_0x0048:
            r3 = r3 | r5
            if (r3 == 0) goto L_0x0055
            r8.f22808C0 = r1
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r1)
            r8.l(r0)
            r0 = 1
        L_0x0055:
            android.content.res.ColorStateList r1 = r8.f22805B
            if (r1 == 0) goto L_0x0060
            int r3 = r8.f22810D0
            int r1 = r1.getColorForState(r9, r3)
            goto L_0x0061
        L_0x0060:
            r1 = 0
        L_0x0061:
            int r3 = r8.f22810D0
            if (r3 == r1) goto L_0x0068
            r8.f22810D0 = r1
            r0 = 1
        L_0x0068:
            android.content.res.ColorStateList r1 = r8.f22832O0
            if (r1 == 0) goto L_0x007b
            boolean r1 = D3.d.d(r9)
            if (r1 == 0) goto L_0x007b
            android.content.res.ColorStateList r1 = r8.f22832O0
            int r3 = r8.f22812E0
            int r1 = r1.getColorForState(r9, r3)
            goto L_0x007c
        L_0x007b:
            r1 = 0
        L_0x007c:
            int r3 = r8.f22812E0
            if (r3 == r1) goto L_0x0082
            r8.f22812E0 = r1
        L_0x0082:
            y3.A r1 = r8.z0
            C3.e r1 = r1.f24386g
            if (r1 == 0) goto L_0x0093
            android.content.res.ColorStateList r1 = r1.j
            if (r1 == 0) goto L_0x0093
            int r3 = r8.f22814F0
            int r1 = r1.getColorForState(r9, r3)
            goto L_0x0094
        L_0x0093:
            r1 = 0
        L_0x0094:
            int r3 = r8.f22814F0
            if (r3 == r1) goto L_0x009b
            r8.f22814F0 = r1
            r0 = 1
        L_0x009b:
            int[] r1 = r8.getState()
            if (r1 != 0) goto L_0x00a2
            goto L_0x00b6
        L_0x00a2:
            int r3 = r1.length
            r5 = 0
        L_0x00a4:
            if (r5 >= r3) goto L_0x00b6
            r6 = r1[r5]
            r7 = 16842912(0x10100a0, float:2.3694006E-38)
            if (r6 != r7) goto L_0x00b3
            boolean r1 = r8.Q
            if (r1 == 0) goto L_0x00b6
            r1 = 1
            goto L_0x00b7
        L_0x00b3:
            int r5 = r5 + 1
            goto L_0x00a4
        L_0x00b6:
            r1 = 0
        L_0x00b7:
            boolean r3 = r8.f22816G0
            if (r3 == r1) goto L_0x00d1
            android.graphics.drawable.Drawable r3 = r8.f22838S
            if (r3 == 0) goto L_0x00d1
            float r0 = r8.u()
            r8.f22816G0 = r1
            float r1 = r8.u()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L_0x00d0
            r0 = 1
            r1 = 1
            goto L_0x00d2
        L_0x00d0:
            r0 = 1
        L_0x00d1:
            r1 = 0
        L_0x00d2:
            android.content.res.ColorStateList r3 = r8.f22826L0
            if (r3 == 0) goto L_0x00dd
            int r5 = r8.f22818H0
            int r3 = r3.getColorForState(r9, r5)
            goto L_0x00de
        L_0x00dd:
            r3 = 0
        L_0x00de:
            int r5 = r8.f22818H0
            if (r5 == r3) goto L_0x00ff
            r8.f22818H0 = r3
            android.content.res.ColorStateList r0 = r8.f22826L0
            android.graphics.PorterDuff$Mode r3 = r8.f22828M0
            if (r0 == 0) goto L_0x00fb
            if (r3 != 0) goto L_0x00ed
            goto L_0x00fb
        L_0x00ed:
            int[] r5 = r8.getState()
            int r0 = r0.getColorForState(r5, r2)
            android.graphics.PorterDuffColorFilter r5 = new android.graphics.PorterDuffColorFilter
            r5.<init>(r0, r3)
            goto L_0x00fc
        L_0x00fb:
            r5 = 0
        L_0x00fc:
            r8.f22824K0 = r5
            goto L_0x0100
        L_0x00ff:
            r4 = r0
        L_0x0100:
            android.graphics.drawable.Drawable r0 = r8.f22815G
            boolean r0 = y(r0)
            if (r0 == 0) goto L_0x010f
            android.graphics.drawable.Drawable r0 = r8.f22815G
            boolean r0 = r0.setState(r9)
            r4 = r4 | r0
        L_0x010f:
            android.graphics.drawable.Drawable r0 = r8.f22838S
            boolean r0 = y(r0)
            if (r0 == 0) goto L_0x011e
            android.graphics.drawable.Drawable r0 = r8.f22838S
            boolean r0 = r0.setState(r9)
            r4 = r4 | r0
        L_0x011e:
            android.graphics.drawable.Drawable r0 = r8.f22825L
            boolean r0 = y(r0)
            if (r0 == 0) goto L_0x013b
            int r0 = r9.length
            int r3 = r10.length
            int r0 = r0 + r3
            int[] r0 = new int[r0]
            int r3 = r9.length
            java.lang.System.arraycopy(r9, r2, r0, r2, r3)
            int r9 = r9.length
            int r3 = r10.length
            java.lang.System.arraycopy(r10, r2, r0, r9, r3)
            android.graphics.drawable.Drawable r9 = r8.f22825L
            boolean r9 = r9.setState(r0)
            r4 = r4 | r9
        L_0x013b:
            android.graphics.drawable.RippleDrawable r9 = r8.f22827M
            boolean r9 = y(r9)
            if (r9 == 0) goto L_0x014a
            android.graphics.drawable.RippleDrawable r9 = r8.f22827M
            boolean r9 = r9.setState(r10)
            r4 = r4 | r9
        L_0x014a:
            if (r4 == 0) goto L_0x014f
            r8.invalidateSelf()
        L_0x014f:
            if (r1 == 0) goto L_0x0154
            r8.z()
        L_0x0154:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.d.A(int[], int[]):boolean");
    }

    public final void B(boolean z9) {
        if (this.Q != z9) {
            this.Q = z9;
            float u9 = u();
            if (!z9 && this.f22816G0) {
                this.f22816G0 = false;
            }
            float u10 = u();
            invalidateSelf();
            if (u9 != u10) {
                z();
            }
        }
    }

    public final void C(Drawable drawable) {
        if (this.f22838S != drawable) {
            float u9 = u();
            this.f22838S = drawable;
            float u10 = u();
            Y(this.f22838S);
            s(this.f22838S);
            invalidateSelf();
            if (u9 != u10) {
                z();
            }
        }
    }

    public final void D(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f22840T != colorStateList) {
            this.f22840T = colorStateList;
            if (this.f22836R && (drawable = this.f22838S) != null && this.Q) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void E(boolean z9) {
        if (this.f22836R != z9) {
            boolean V8 = V();
            this.f22836R = z9;
            boolean V9 = V();
            if (V8 != V9) {
                if (V9) {
                    s(this.f22838S);
                } else {
                    Y(this.f22838S);
                }
                invalidateSelf();
                z();
            }
        }
    }

    public final void F(float f9) {
        if (this.f22803A != f9) {
            this.f22803A = f9;
            j f10 = this.f1209a.f1191a.f();
            f10.f1235e = new a(f9);
            f10.f1236f = new a(f9);
            f10.f1237g = new a(f9);
            f10.f1238h = new a(f9);
            setShapeAppearanceModel(f10.a());
        }
    }

    public final void G(Drawable drawable) {
        Drawable drawable2 = this.f22815G;
        Drawable drawable3 = null;
        if (drawable2 == null) {
            drawable2 = null;
        } else if (drawable2 instanceof e) {
            drawable2 = ((f) ((e) drawable2)).f4158f;
        }
        if (drawable2 != drawable) {
            float u9 = u();
            if (drawable != null) {
                drawable3 = com.bumptech.glide.d.H(drawable).mutate();
            }
            this.f22815G = drawable3;
            float u10 = u();
            Y(drawable2);
            if (W()) {
                s(this.f22815G);
            }
            invalidateSelf();
            if (u9 != u10) {
                z();
            }
        }
    }

    public final void H(float f9) {
        if (this.f22819I != f9) {
            float u9 = u();
            this.f22819I = f9;
            float u10 = u();
            invalidateSelf();
            if (u9 != u10) {
                z();
            }
        }
    }

    public final void I(ColorStateList colorStateList) {
        this.f22821J = true;
        if (this.f22817H != colorStateList) {
            this.f22817H = colorStateList;
            if (W()) {
                this.f22815G.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void J(boolean z9) {
        if (this.f22813F != z9) {
            boolean W8 = W();
            this.f22813F = z9;
            boolean W9 = W();
            if (W8 != W9) {
                if (W9) {
                    s(this.f22815G);
                } else {
                    Y(this.f22815G);
                }
                invalidateSelf();
                z();
            }
        }
    }

    public final void K(ColorStateList colorStateList) {
        if (this.f22805B != colorStateList) {
            this.f22805B = colorStateList;
            if (this.f22841T0) {
                F3.f fVar = this.f1209a;
                if (fVar.f1194d != colorStateList) {
                    fVar.f1194d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void L(float f9) {
        if (this.f22807C != f9) {
            this.f22807C = f9;
            this.f22853u0.setStrokeWidth(f9);
            if (this.f22841T0) {
                this.f1209a.j = f9;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public final void M(Drawable drawable) {
        Drawable drawable2 = this.f22825L;
        Drawable drawable3 = null;
        if (drawable2 == null) {
            drawable2 = null;
        } else if (drawable2 instanceof e) {
            drawable2 = ((f) ((e) drawable2)).f4158f;
        }
        if (drawable2 != drawable) {
            float v9 = v();
            if (drawable != null) {
                drawable3 = com.bumptech.glide.d.H(drawable).mutate();
            }
            this.f22825L = drawable3;
            this.f22827M = new RippleDrawable(D3.d.c(this.f22809D), this.f22825L, f22802V0);
            float v10 = v();
            Y(drawable2);
            if (X()) {
                s(this.f22825L);
            }
            invalidateSelf();
            if (v9 != v10) {
                z();
            }
        }
    }

    public final void N(float f9) {
        if (this.f22850r0 != f9) {
            this.f22850r0 = f9;
            invalidateSelf();
            if (X()) {
                z();
            }
        }
    }

    public final void O(float f9) {
        if (this.f22831O != f9) {
            this.f22831O = f9;
            invalidateSelf();
            if (X()) {
                z();
            }
        }
    }

    public final void P(float f9) {
        if (this.f22849q0 != f9) {
            this.f22849q0 = f9;
            invalidateSelf();
            if (X()) {
                z();
            }
        }
    }

    public final void Q(ColorStateList colorStateList) {
        if (this.f22829N != colorStateList) {
            this.f22829N = colorStateList;
            if (X()) {
                this.f22825L.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void R(boolean z9) {
        if (this.f22823K != z9) {
            boolean X2 = X();
            this.f22823K = z9;
            boolean X7 = X();
            if (X2 != X7) {
                if (X7) {
                    s(this.f22825L);
                } else {
                    Y(this.f22825L);
                }
                invalidateSelf();
                z();
            }
        }
    }

    public final void S(float f9) {
        if (this.f22846Y != f9) {
            float u9 = u();
            this.f22846Y = f9;
            float u10 = u();
            invalidateSelf();
            if (u9 != u10) {
                z();
            }
        }
    }

    public final void T(float f9) {
        if (this.f22845X != f9) {
            float u9 = u();
            this.f22845X = f9;
            float u10 = u();
            invalidateSelf();
            if (u9 != u10) {
                z();
            }
        }
    }

    public final void U(ColorStateList colorStateList) {
        if (this.f22809D != colorStateList) {
            this.f22809D = colorStateList;
            this.f22832O0 = null;
            onStateChange(getState());
        }
    }

    public final boolean V() {
        if (!this.f22836R || this.f22838S == null || !this.f22816G0) {
            return false;
        }
        return true;
    }

    public final boolean W() {
        if (!this.f22813F || this.f22815G == null) {
            return false;
        }
        return true;
    }

    public final boolean X() {
        if (!this.f22823K || this.f22825L == null) {
            return false;
        }
        return true;
    }

    public final void a() {
        z();
        invalidateSelf();
    }

    public final void draw(Canvas canvas) {
        int i6;
        int i9;
        int i10;
        RectF rectF;
        int i11;
        int i12;
        float f9;
        boolean z9;
        int i13;
        int i14;
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && (i6 = this.f22820I0) != 0) {
            if (i6 < 255) {
                float f10 = (float) bounds.left;
                float f11 = (float) bounds.top;
                float f12 = (float) bounds.right;
                float f13 = (float) bounds.bottom;
                if (Build.VERSION.SDK_INT > 21) {
                    i14 = canvas.saveLayerAlpha(f10, f11, f12, f13, i6);
                } else {
                    i14 = canvas.saveLayerAlpha(f10, f11, f12, f13, i6, 31);
                }
                i9 = i14;
            } else {
                i9 = 0;
            }
            boolean z10 = this.f22841T0;
            Paint paint = this.f22853u0;
            RectF rectF2 = this.f22854w0;
            if (!z10) {
                paint.setColor(this.f22804A0);
                paint.setStyle(Paint.Style.FILL);
                rectF2.set(bounds);
                canvas2.drawRoundRect(rectF2, w(), w(), paint);
            }
            if (!this.f22841T0) {
                paint.setColor(this.f22806B0);
                paint.setStyle(Paint.Style.FILL);
                ColorFilter colorFilter = this.f22822J0;
                if (colorFilter == null) {
                    colorFilter = this.f22824K0;
                }
                paint.setColorFilter(colorFilter);
                rectF2.set(bounds);
                canvas2.drawRoundRect(rectF2, w(), w(), paint);
            }
            if (this.f22841T0) {
                super.draw(canvas);
            }
            if (this.f22807C > 0.0f && !this.f22841T0) {
                paint.setColor(this.f22810D0);
                paint.setStyle(Paint.Style.STROKE);
                if (!this.f22841T0) {
                    ColorFilter colorFilter2 = this.f22822J0;
                    if (colorFilter2 == null) {
                        colorFilter2 = this.f22824K0;
                    }
                    paint.setColorFilter(colorFilter2);
                }
                float f14 = this.f22807C / 2.0f;
                rectF2.set(((float) bounds.left) + f14, ((float) bounds.top) + f14, ((float) bounds.right) - f14, ((float) bounds.bottom) - f14);
                float f15 = this.f22803A - (this.f22807C / 2.0f);
                canvas2.drawRoundRect(rectF2, f15, f15, paint);
            }
            paint.setColor(this.f22812E0);
            paint.setStyle(Paint.Style.FILL);
            rectF2.set(bounds);
            if (!this.f22841T0) {
                canvas2.drawRoundRect(rectF2, w(), w(), paint);
                i10 = 0;
            } else {
                RectF rectF3 = new RectF(bounds);
                Path path = this.f22857y0;
                F3.f fVar = this.f1209a;
                this.f1225r.a(fVar.f1191a, fVar.f1199i, rectF3, this.f1224q, path);
                RectF g5 = g();
                i10 = 0;
                e(canvas, paint, path, this.f1209a.f1191a, g5);
            }
            if (W()) {
                t(bounds, rectF2);
                float f16 = rectF2.left;
                float f17 = rectF2.top;
                canvas2.translate(f16, f17);
                this.f22815G.setBounds(i10, i10, (int) rectF2.width(), (int) rectF2.height());
                this.f22815G.draw(canvas2);
                canvas2.translate(-f16, -f17);
            }
            if (V()) {
                t(bounds, rectF2);
                float f18 = rectF2.left;
                float f19 = rectF2.top;
                canvas2.translate(f18, f19);
                this.f22838S.setBounds(i10, i10, (int) rectF2.width(), (int) rectF2.height());
                this.f22838S.draw(canvas2);
                canvas2.translate(-f18, -f19);
            }
            if (!this.f22837R0 || this.f22811E == null) {
                rectF = rectF2;
                i12 = i9;
                i11 = 255;
            } else {
                PointF pointF = this.f22855x0;
                pointF.set(0.0f, 0.0f);
                Paint.Align align = Paint.Align.LEFT;
                CharSequence charSequence = this.f22811E;
                C1872A a3 = this.z0;
                if (charSequence != null) {
                    float u9 = u() + this.f22844W + this.f22847Z;
                    if (com.bumptech.glide.d.p(this) == 0) {
                        pointF.x = ((float) bounds.left) + u9;
                    } else {
                        pointF.x = ((float) bounds.right) - u9;
                        align = Paint.Align.RIGHT;
                    }
                    TextPaint textPaint = a3.f24380a;
                    Paint.FontMetrics fontMetrics = this.v0;
                    textPaint.getFontMetrics(fontMetrics);
                    pointF.y = ((float) bounds.centerY()) - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
                }
                rectF2.setEmpty();
                if (this.f22811E != null) {
                    float u10 = u() + this.f22844W + this.f22847Z;
                    float v9 = v() + this.f22851s0 + this.f22848p0;
                    if (com.bumptech.glide.d.p(this) == 0) {
                        rectF2.left = ((float) bounds.left) + u10;
                        rectF2.right = ((float) bounds.right) - v9;
                    } else {
                        rectF2.left = ((float) bounds.left) + v9;
                        rectF2.right = ((float) bounds.right) - u10;
                    }
                    rectF2.top = (float) bounds.top;
                    rectF2.bottom = (float) bounds.bottom;
                }
                C3.e eVar = a3.f24386g;
                TextPaint textPaint2 = a3.f24380a;
                if (eVar != null) {
                    textPaint2.drawableState = getState();
                    a3.f24386g.e(this.f22852t0, textPaint2, a3.f24381b);
                }
                textPaint2.setTextAlign(align);
                String charSequence2 = this.f22811E.toString();
                if (!a3.f24384e) {
                    f9 = a3.f24382c;
                } else {
                    a3.a(charSequence2);
                    f9 = a3.f24382c;
                }
                if (Math.round(f9) > Math.round(rectF2.width())) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i13 = canvas.save();
                    canvas2.clipRect(rectF2);
                } else {
                    i13 = 0;
                }
                CharSequence charSequence3 = this.f22811E;
                if (z9 && this.f22835Q0 != null) {
                    charSequence3 = TextUtils.ellipsize(charSequence3, textPaint2, rectF2.width(), this.f22835Q0);
                }
                CharSequence charSequence4 = charSequence3;
                int length = charSequence4.length();
                int i15 = length;
                i11 = 255;
                float f20 = pointF.x;
                rectF = rectF2;
                float f21 = pointF.y;
                i12 = i9;
                canvas.drawText(charSequence4, 0, i15, f20, f21, textPaint2);
                if (z9) {
                    canvas2.restoreToCount(i13);
                }
            }
            if (X()) {
                rectF.setEmpty();
                if (X()) {
                    float f22 = this.f22851s0 + this.f22850r0;
                    if (com.bumptech.glide.d.p(this) == 0) {
                        float f23 = ((float) bounds.right) - f22;
                        rectF.right = f23;
                        rectF.left = f23 - this.f22831O;
                    } else {
                        float f24 = ((float) bounds.left) + f22;
                        rectF.left = f24;
                        rectF.right = f24 + this.f22831O;
                    }
                    float exactCenterY = bounds.exactCenterY();
                    float f25 = this.f22831O;
                    float f26 = exactCenterY - (f25 / 2.0f);
                    rectF.top = f26;
                    rectF.bottom = f26 + f25;
                }
                float f27 = rectF.left;
                float f28 = rectF.top;
                canvas2.translate(f27, f28);
                this.f22825L.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
                this.f22827M.setBounds(this.f22825L.getBounds());
                this.f22827M.jumpToCurrentState();
                this.f22827M.draw(canvas2);
                canvas2.translate(-f27, -f28);
            }
            if (this.f22820I0 < i11) {
                canvas2.restoreToCount(i12);
            }
        }
    }

    public final int getAlpha() {
        return this.f22820I0;
    }

    public final ColorFilter getColorFilter() {
        return this.f22822J0;
    }

    public final int getIntrinsicHeight() {
        return (int) this.f22858z;
    }

    public final int getIntrinsicWidth() {
        float f9;
        float u9 = u() + this.f22844W + this.f22847Z;
        String charSequence = this.f22811E.toString();
        C1872A a3 = this.z0;
        if (!a3.f24384e) {
            f9 = a3.f24382c;
        } else {
            a3.a(charSequence);
            f9 = a3.f24382c;
        }
        return Math.min(Math.round(v() + f9 + u9 + this.f22848p0 + this.f22851s0), this.f22839S0);
    }

    public final int getOpacity() {
        return -3;
    }

    public final void getOutline(Outline outline) {
        if (this.f22841T0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f22803A);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f22858z, this.f22803A);
        }
        outline.setAlpha(((float) this.f22820I0) / 255.0f);
    }

    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public final boolean isStateful() {
        C3.e eVar;
        ColorStateList colorStateList;
        if (x(this.x) || x(this.f22856y) || x(this.f22805B) || (((eVar = this.z0.f24386g) != null && (colorStateList = eVar.j) != null && colorStateList.isStateful()) || ((this.f22836R && this.f22838S != null && this.Q) || y(this.f22815G) || y(this.f22838S) || x(this.f22826L0)))) {
            return true;
        }
        return false;
    }

    public final boolean onLayoutDirectionChanged(int i6) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i6);
        if (W()) {
            onLayoutDirectionChanged |= com.bumptech.glide.d.A(this.f22815G, i6);
        }
        if (V()) {
            onLayoutDirectionChanged |= com.bumptech.glide.d.A(this.f22838S, i6);
        }
        if (X()) {
            onLayoutDirectionChanged |= com.bumptech.glide.d.A(this.f22825L, i6);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    public final boolean onLevelChange(int i6) {
        boolean onLevelChange = super.onLevelChange(i6);
        if (W()) {
            onLevelChange |= this.f22815G.setLevel(i6);
        }
        if (V()) {
            onLevelChange |= this.f22838S.setLevel(i6);
        }
        if (X()) {
            onLevelChange |= this.f22825L.setLevel(i6);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    public final boolean onStateChange(int[] iArr) {
        if (this.f22841T0) {
            super.onStateChange(iArr);
        }
        return A(iArr, this.f22830N0);
    }

    public final void s(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            com.bumptech.glide.d.A(drawable, com.bumptech.glide.d.p(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.f22825L) {
                if (drawable.isStateful()) {
                    drawable.setState(this.f22830N0);
                }
                drawable.setTintList(this.f22829N);
                return;
            }
            Drawable drawable2 = this.f22815G;
            if (drawable == drawable2 && this.f22821J) {
                drawable2.setTintList(this.f22817H);
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    public final void setAlpha(int i6) {
        if (this.f22820I0 != i6) {
            this.f22820I0 = i6;
            invalidateSelf();
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f22822J0 != colorFilter) {
            this.f22822J0 = colorFilter;
            invalidateSelf();
        }
    }

    public final void setTintList(ColorStateList colorStateList) {
        if (this.f22826L0 != colorStateList) {
            this.f22826L0 = colorStateList;
            onStateChange(getState());
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.f22828M0 != mode) {
            this.f22828M0 = mode;
            ColorStateList colorStateList = this.f22826L0;
            if (colorStateList == null || mode == null) {
                porterDuffColorFilter = null;
            } else {
                porterDuffColorFilter = new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            }
            this.f22824K0 = porterDuffColorFilter;
            invalidateSelf();
        }
    }

    public final boolean setVisible(boolean z9, boolean z10) {
        boolean visible = super.setVisible(z9, z10);
        if (W()) {
            visible |= this.f22815G.setVisible(z9, z10);
        }
        if (V()) {
            visible |= this.f22838S.setVisible(z9, z10);
        }
        if (X()) {
            visible |= this.f22825L.setVisible(z9, z10);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void t(Rect rect, RectF rectF) {
        Drawable drawable;
        Drawable drawable2;
        rectF.setEmpty();
        if (W() || V()) {
            float f9 = this.f22844W + this.f22845X;
            if (this.f22816G0) {
                drawable = this.f22838S;
            } else {
                drawable = this.f22815G;
            }
            float f10 = this.f22819I;
            if (f10 <= 0.0f && drawable != null) {
                f10 = (float) drawable.getIntrinsicWidth();
            }
            if (com.bumptech.glide.d.p(this) == 0) {
                float f11 = ((float) rect.left) + f9;
                rectF.left = f11;
                rectF.right = f11 + f10;
            } else {
                float f12 = ((float) rect.right) - f9;
                rectF.right = f12;
                rectF.left = f12 - f10;
            }
            if (this.f22816G0) {
                drawable2 = this.f22838S;
            } else {
                drawable2 = this.f22815G;
            }
            float f13 = this.f22819I;
            if (f13 <= 0.0f && drawable2 != null) {
                f13 = (float) Math.ceil((double) D.e(this.f22852t0, 24));
                if (((float) drawable2.getIntrinsicHeight()) <= f13) {
                    f13 = (float) drawable2.getIntrinsicHeight();
                }
            }
            float exactCenterY = rect.exactCenterY() - (f13 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + f13;
        }
    }

    public final float u() {
        Drawable drawable;
        if (!W() && !V()) {
            return 0.0f;
        }
        float f9 = this.f22845X;
        if (this.f22816G0) {
            drawable = this.f22838S;
        } else {
            drawable = this.f22815G;
        }
        float f10 = this.f22819I;
        if (f10 <= 0.0f && drawable != null) {
            f10 = (float) drawable.getIntrinsicWidth();
        }
        return f10 + f9 + this.f22846Y;
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final float v() {
        if (X()) {
            return this.f22849q0 + this.f22831O + this.f22850r0;
        }
        return 0.0f;
    }

    public final float w() {
        if (this.f22841T0) {
            return this.f1209a.f1191a.f1247e.a(g());
        }
        return this.f22803A;
    }

    public final void z() {
        c cVar = (c) this.f22834P0.get();
        if (cVar != null) {
            Chip chip = (Chip) cVar;
            chip.b(chip.f13910q);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }
}
