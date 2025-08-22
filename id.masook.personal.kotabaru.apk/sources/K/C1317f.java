package k;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.d;
import io.sentry.android.replay.capture.c;

/* renamed from: k.f  reason: case insensitive filesystem */
public abstract class C1317f extends Drawable implements Drawable.Callback {

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ int f19841m = 0;

    /* renamed from: a  reason: collision with root package name */
    public C1313b f19842a;

    /* renamed from: b  reason: collision with root package name */
    public Rect f19843b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f19844c;

    /* renamed from: d  reason: collision with root package name */
    public Drawable f19845d;

    /* renamed from: e  reason: collision with root package name */
    public int f19846e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f19847f;

    /* renamed from: g  reason: collision with root package name */
    public int f19848g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f19849h;

    /* renamed from: i  reason: collision with root package name */
    public c f19850i;
    public long j;

    /* renamed from: k  reason: collision with root package name */
    public long f19851k;

    /* renamed from: l  reason: collision with root package name */
    public androidx.vectordrawable.graphics.drawable.c f19852l;

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f19847f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f19844c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L_0x0038
            long r9 = r13.j
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L_0x003a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0022
            int r9 = r13.f19846e
            r3.setAlpha(r9)
            r13.j = r6
            goto L_0x003a
        L_0x0022:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            k.b r9 = r13.f19842a
            int r9 = r9.f19827y
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f19846e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L_0x003b
        L_0x0038:
            r13.j = r6
        L_0x003a:
            r3 = 0
        L_0x003b:
            android.graphics.drawable.Drawable r9 = r13.f19845d
            if (r9 == 0) goto L_0x0065
            long r10 = r13.f19851k
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L_0x0067
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x0052
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f19845d = r0
            r13.f19851k = r6
            goto L_0x0067
        L_0x0052:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            k.b r4 = r13.f19842a
            int r4 = r4.f19828z
            int r3 = r3 / r4
            int r4 = r13.f19846e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L_0x0068
        L_0x0065:
            r13.f19851k = r6
        L_0x0067:
            r0 = r3
        L_0x0068:
            if (r14 == 0) goto L_0x0074
            if (r0 == 0) goto L_0x0074
            io.sentry.android.replay.capture.c r14 = r13.f19850i
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k.C1317f.a(boolean):void");
    }

    public void applyTheme(Resources.Theme theme) {
        C1313b bVar = this.f19842a;
        if (theme != null) {
            bVar.c();
            int i6 = bVar.f19812h;
            Drawable[] drawableArr = bVar.f19811g;
            for (int i9 = 0; i9 < i6; i9++) {
                Drawable drawable = drawableArr[i9];
                if (drawable != null && drawable.canApplyTheme()) {
                    drawableArr[i9].applyTheme(theme);
                    bVar.f19809e |= drawableArr[i9].getChangingConfigurations();
                }
            }
            Resources resources = theme.getResources();
            if (resources != null) {
                bVar.f19806b = resources;
                int i10 = resources.getDisplayMetrics().densityDpi;
                if (i10 == 0) {
                    i10 = 160;
                }
                int i11 = bVar.f19807c;
                bVar.f19807c = i10;
                if (i11 != i10) {
                    bVar.f19816m = false;
                    bVar.j = false;
                    return;
                }
                return;
            }
            return;
        }
        bVar.getClass();
    }

    public final void b(Drawable drawable) {
        if (this.f19852l == null) {
            this.f19852l = new androidx.vectordrawable.graphics.drawable.c();
        }
        androidx.vectordrawable.graphics.drawable.c cVar = this.f19852l;
        cVar.f7831b = drawable.getCallback();
        drawable.setCallback(cVar);
        try {
            if (this.f19842a.f19827y <= 0 && this.f19847f) {
                drawable.setAlpha(this.f19846e);
            }
            C1313b bVar = this.f19842a;
            if (bVar.f19797C) {
                drawable.setColorFilter(bVar.f19796B);
            } else {
                if (bVar.f19800F) {
                    drawable.setTintList(bVar.f19798D);
                }
                C1313b bVar2 = this.f19842a;
                if (bVar2.f19801G) {
                    drawable.setTintMode(bVar2.f19799E);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f19842a.f19826w);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                d.A(drawable, d.p(this));
            }
            drawable.setAutoMirrored(this.f19842a.f19795A);
            Rect rect = this.f19843b;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
            androidx.vectordrawable.graphics.drawable.c cVar2 = this.f19852l;
            cVar2.f7831b = null;
            drawable.setCallback((Drawable.Callback) cVar2.f7831b);
        } catch (Throwable th) {
            androidx.vectordrawable.graphics.drawable.c cVar3 = this.f19852l;
            cVar3.f7831b = null;
            drawable.setCallback((Drawable.Callback) cVar3.f7831b);
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0077  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(int r10) {
        /*
            r9 = this;
            int r0 = r9.f19848g
            r1 = 0
            if (r10 != r0) goto L_0x0006
            return r1
        L_0x0006:
            long r2 = android.os.SystemClock.uptimeMillis()
            k.b r0 = r9.f19842a
            int r0 = r0.f19828z
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L_0x002e
            android.graphics.drawable.Drawable r0 = r9.f19845d
            if (r0 == 0) goto L_0x001a
            r0.setVisible(r1, r1)
        L_0x001a:
            android.graphics.drawable.Drawable r0 = r9.f19844c
            if (r0 == 0) goto L_0x0029
            r9.f19845d = r0
            k.b r0 = r9.f19842a
            int r0 = r0.f19828z
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f19851k = r0
            goto L_0x0035
        L_0x0029:
            r9.f19845d = r4
            r9.f19851k = r5
            goto L_0x0035
        L_0x002e:
            android.graphics.drawable.Drawable r0 = r9.f19844c
            if (r0 == 0) goto L_0x0035
            r0.setVisible(r1, r1)
        L_0x0035:
            if (r10 < 0) goto L_0x0055
            k.b r0 = r9.f19842a
            int r1 = r0.f19812h
            if (r10 >= r1) goto L_0x0055
            android.graphics.drawable.Drawable r0 = r0.d(r10)
            r9.f19844c = r0
            r9.f19848g = r10
            if (r0 == 0) goto L_0x005a
            k.b r10 = r9.f19842a
            int r10 = r10.f19827y
            if (r10 <= 0) goto L_0x0051
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.j = r2
        L_0x0051:
            r9.b(r0)
            goto L_0x005a
        L_0x0055:
            r9.f19844c = r4
            r10 = -1
            r9.f19848g = r10
        L_0x005a:
            long r0 = r9.j
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0067
            long r0 = r9.f19851k
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x007d
        L_0x0067:
            io.sentry.android.replay.capture.c r0 = r9.f19850i
            if (r0 != 0) goto L_0x0077
            io.sentry.android.replay.capture.c r0 = new io.sentry.android.replay.capture.c
            r1 = r9
            k.e r1 = (k.C1316e) r1
            r2 = 3
            r0.<init>(r1, r2)
            r9.f19850i = r0
            goto L_0x007a
        L_0x0077:
            r9.unscheduleSelf(r0)
        L_0x007a:
            r9.a(r10)
        L_0x007d:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: k.C1317f.c(int):boolean");
    }

    public final boolean canApplyTheme() {
        return this.f19842a.canApplyTheme();
    }

    public abstract void d(C1313b bVar);

    public final void draw(Canvas canvas) {
        Drawable drawable = this.f19844c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f19845d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public final int getAlpha() {
        return this.f19846e;
    }

    public final int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f19842a.getChangingConfigurations();
    }

    public final Drawable.ConstantState getConstantState() {
        boolean z9;
        C1313b bVar = this.f19842a;
        if (!bVar.f19824u) {
            bVar.c();
            bVar.f19824u = true;
            int i6 = bVar.f19812h;
            Drawable[] drawableArr = bVar.f19811g;
            int i9 = 0;
            while (true) {
                if (i9 >= i6) {
                    bVar.f19825v = true;
                    z9 = true;
                    break;
                } else if (drawableArr[i9].getConstantState() == null) {
                    bVar.f19825v = false;
                    z9 = false;
                    break;
                } else {
                    i9++;
                }
            }
        } else {
            z9 = bVar.f19825v;
        }
        if (!z9) {
            return null;
        }
        this.f19842a.f19808d = getChangingConfigurations();
        return this.f19842a;
    }

    public final Drawable getCurrent() {
        return this.f19844c;
    }

    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f19843b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    public final int getIntrinsicHeight() {
        C1313b bVar = this.f19842a;
        if (bVar.f19815l) {
            if (!bVar.f19816m) {
                bVar.b();
            }
            return bVar.f19818o;
        }
        Drawable drawable = this.f19844c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    public final int getIntrinsicWidth() {
        C1313b bVar = this.f19842a;
        if (bVar.f19815l) {
            if (!bVar.f19816m) {
                bVar.b();
            }
            return bVar.f19817n;
        }
        Drawable drawable = this.f19844c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    public final int getMinimumHeight() {
        C1313b bVar = this.f19842a;
        if (bVar.f19815l) {
            if (!bVar.f19816m) {
                bVar.b();
            }
            return bVar.f19820q;
        }
        Drawable drawable = this.f19844c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    public final int getMinimumWidth() {
        C1313b bVar = this.f19842a;
        if (bVar.f19815l) {
            if (!bVar.f19816m) {
                bVar.b();
            }
            return bVar.f19819p;
        }
        Drawable drawable = this.f19844c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    public final int getOpacity() {
        Drawable drawable = this.f19844c;
        int i6 = -2;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        C1313b bVar = this.f19842a;
        if (bVar.f19821r) {
            return bVar.f19822s;
        }
        bVar.c();
        int i9 = bVar.f19812h;
        Drawable[] drawableArr = bVar.f19811g;
        if (i9 > 0) {
            i6 = drawableArr[0].getOpacity();
        }
        for (int i10 = 1; i10 < i9; i10++) {
            i6 = Drawable.resolveOpacity(i6, drawableArr[i10].getOpacity());
        }
        bVar.f19822s = i6;
        bVar.f19821r = true;
        return i6;
    }

    public final void getOutline(Outline outline) {
        Drawable drawable = this.f19844c;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    public final boolean getPadding(Rect rect) {
        C1313b bVar = this.f19842a;
        boolean z9 = false;
        Rect rect2 = null;
        if (!bVar.f19813i) {
            Rect rect3 = bVar.f19814k;
            if (rect3 != null || bVar.j) {
                rect2 = rect3;
            } else {
                bVar.c();
                Rect rect4 = new Rect();
                int i6 = bVar.f19812h;
                Drawable[] drawableArr = bVar.f19811g;
                for (int i9 = 0; i9 < i6; i9++) {
                    if (drawableArr[i9].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i10 = rect4.left;
                        if (i10 > rect2.left) {
                            rect2.left = i10;
                        }
                        int i11 = rect4.top;
                        if (i11 > rect2.top) {
                            rect2.top = i11;
                        }
                        int i12 = rect4.right;
                        if (i12 > rect2.right) {
                            rect2.right = i12;
                        }
                        int i13 = rect4.bottom;
                        if (i13 > rect2.bottom) {
                            rect2.bottom = i13;
                        }
                    }
                }
                bVar.j = true;
                bVar.f19814k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            if ((rect2.left | rect2.top | rect2.bottom | rect2.right) != 0) {
                z9 = true;
            }
        } else {
            Drawable drawable = this.f19844c;
            if (drawable != null) {
                z9 = drawable.getPadding(rect);
            } else {
                z9 = super.getPadding(rect);
            }
        }
        if (this.f19842a.f19795A && d.p(this) == 1) {
            int i14 = rect.left;
            rect.left = rect.right;
            rect.right = i14;
        }
        return z9;
    }

    public final void invalidateDrawable(Drawable drawable) {
        C1313b bVar = this.f19842a;
        if (bVar != null) {
            bVar.f19821r = false;
            bVar.f19823t = false;
        }
        if (drawable == this.f19844c && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public final boolean isAutoMirrored() {
        return this.f19842a.f19795A;
    }

    public void jumpToCurrentState() {
        boolean z9;
        Drawable drawable = this.f19845d;
        boolean z10 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f19845d = null;
            z9 = true;
        } else {
            z9 = false;
        }
        Drawable drawable2 = this.f19844c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f19847f) {
                this.f19844c.setAlpha(this.f19846e);
            }
        }
        if (this.f19851k != 0) {
            this.f19851k = 0;
            z9 = true;
        }
        if (this.j != 0) {
            this.j = 0;
        } else {
            z10 = z9;
        }
        if (z10) {
            invalidateSelf();
        }
    }

    public Drawable mutate() {
        if (!this.f19849h && super.mutate() == this) {
            C1316e eVar = (C1316e) this;
            C1313b bVar = new C1313b(eVar.f19836p, eVar, (Resources) null);
            bVar.f19803I = bVar.f19803I.clone();
            bVar.f19804J = bVar.f19804J.clone();
            d(bVar);
            this.f19849h = true;
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f19845d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f19844c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    public final boolean onLayoutDirectionChanged(int i6) {
        boolean z9;
        C1313b bVar = this.f19842a;
        int i9 = this.f19848g;
        int i10 = bVar.f19812h;
        Drawable[] drawableArr = bVar.f19811g;
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            Drawable drawable = drawableArr[i11];
            if (drawable != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    z9 = d.A(drawable, i6);
                } else {
                    z9 = false;
                }
                if (i11 == i9) {
                    z10 = z9;
                }
            }
        }
        bVar.x = i6;
        return z10;
    }

    public final boolean onLevelChange(int i6) {
        Drawable drawable = this.f19845d;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        Drawable drawable2 = this.f19844c;
        if (drawable2 != null) {
            return drawable2.setLevel(i6);
        }
        return false;
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        if (drawable == this.f19844c && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j5);
        }
    }

    public final void setAlpha(int i6) {
        if (!this.f19847f || this.f19846e != i6) {
            this.f19847f = true;
            this.f19846e = i6;
            Drawable drawable = this.f19844c;
            if (drawable == null) {
                return;
            }
            if (this.j == 0) {
                drawable.setAlpha(i6);
            } else {
                a(false);
            }
        }
    }

    public final void setAutoMirrored(boolean z9) {
        C1313b bVar = this.f19842a;
        if (bVar.f19795A != z9) {
            bVar.f19795A = z9;
            Drawable drawable = this.f19844c;
            if (drawable != null) {
                drawable.setAutoMirrored(z9);
            }
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        C1313b bVar = this.f19842a;
        bVar.f19797C = true;
        if (bVar.f19796B != colorFilter) {
            bVar.f19796B = colorFilter;
            Drawable drawable = this.f19844c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    public final void setDither(boolean z9) {
        C1313b bVar = this.f19842a;
        if (bVar.f19826w != z9) {
            bVar.f19826w = z9;
            Drawable drawable = this.f19844c;
            if (drawable != null) {
                drawable.setDither(z9);
            }
        }
    }

    public final void setHotspot(float f9, float f10) {
        Drawable drawable = this.f19844c;
        if (drawable != null) {
            drawable.setHotspot(f9, f10);
        }
    }

    public final void setHotspotBounds(int i6, int i9, int i10, int i11) {
        Rect rect = this.f19843b;
        if (rect == null) {
            this.f19843b = new Rect(i6, i9, i10, i11);
        } else {
            rect.set(i6, i9, i10, i11);
        }
        Drawable drawable = this.f19844c;
        if (drawable != null) {
            drawable.setHotspotBounds(i6, i9, i10, i11);
        }
    }

    public final void setTint(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    public final void setTintList(ColorStateList colorStateList) {
        C1313b bVar = this.f19842a;
        bVar.f19800F = true;
        if (bVar.f19798D != colorStateList) {
            bVar.f19798D = colorStateList;
            this.f19844c.setTintList(colorStateList);
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        C1313b bVar = this.f19842a;
        bVar.f19801G = true;
        if (bVar.f19799E != mode) {
            bVar.f19799E = mode;
            this.f19844c.setTintMode(mode);
        }
    }

    public boolean setVisible(boolean z9, boolean z10) {
        boolean visible = super.setVisible(z9, z10);
        Drawable drawable = this.f19845d;
        if (drawable != null) {
            drawable.setVisible(z9, z10);
        }
        Drawable drawable2 = this.f19844c;
        if (drawable2 != null) {
            drawable2.setVisible(z9, z10);
        }
        return visible;
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.f19844c && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }
}
