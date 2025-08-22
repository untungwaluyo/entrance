package j3;

import C3.e;
import F3.a;
import F3.g;
import F3.j;
import F3.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import y3.C1872A;
import y3.D;
import y3.z;

/* renamed from: j3.a  reason: case insensitive filesystem */
public final class C1288a extends Drawable implements z {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f19616a;

    /* renamed from: b  reason: collision with root package name */
    public final g f19617b;

    /* renamed from: c  reason: collision with root package name */
    public final C1872A f19618c;

    /* renamed from: d  reason: collision with root package name */
    public final Rect f19619d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    public final C1290c f19620e;

    /* renamed from: f  reason: collision with root package name */
    public float f19621f;

    /* renamed from: g  reason: collision with root package name */
    public float f19622g;

    /* renamed from: h  reason: collision with root package name */
    public final int f19623h;

    /* renamed from: i  reason: collision with root package name */
    public float f19624i;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    public float f19625k;

    /* renamed from: l  reason: collision with root package name */
    public WeakReference f19626l;

    /* renamed from: m  reason: collision with root package name */
    public WeakReference f19627m;

    public C1288a(Context context, C1289b bVar) {
        int i6;
        int i9;
        FrameLayout frameLayout;
        e eVar;
        WeakReference weakReference = new WeakReference(context);
        this.f19616a = weakReference;
        D.c(context, D.f24388b, "Theme.MaterialComponents");
        C1872A a3 = new C1872A(this);
        this.f19618c = a3;
        TextPaint textPaint = a3.f24380a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        C1290c cVar = new C1290c(context, bVar);
        this.f19620e = cVar;
        boolean f9 = f();
        C1289b bVar2 = cVar.f19657b;
        if (f9) {
            i6 = bVar2.f19638g.intValue();
        } else {
            i6 = bVar2.f19636e.intValue();
        }
        if (f()) {
            i9 = bVar2.f19639h.intValue();
        } else {
            i9 = bVar2.f19637f.intValue();
        }
        g gVar = new g(k.a(context, i6, i9).a());
        this.f19617b = gVar;
        h();
        Context context2 = (Context) weakReference.get();
        if (!(context2 == null || a3.f24386g == (eVar = new e(context2, bVar2.f19635d.intValue())))) {
            a3.b(eVar, context2);
            textPaint.setColor(bVar2.f19634c.intValue());
            invalidateSelf();
            j();
            invalidateSelf();
        }
        int i10 = bVar2.f19642l;
        if (i10 != -2) {
            this.f19623h = ((int) Math.pow(10.0d, ((double) i10) - 1.0d)) - 1;
        } else {
            this.f19623h = bVar2.f19643m;
        }
        a3.f24384e = true;
        j();
        invalidateSelf();
        a3.f24384e = true;
        h();
        j();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(bVar2.f19633b.intValue());
        if (gVar.f1209a.f1193c != valueOf) {
            gVar.l(valueOf);
            invalidateSelf();
        }
        textPaint.setColor(bVar2.f19634c.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.f19626l;
        if (!(weakReference2 == null || weakReference2.get() == null)) {
            View view = (View) this.f19626l.get();
            WeakReference weakReference3 = this.f19627m;
            if (weakReference3 != null) {
                frameLayout = (FrameLayout) weakReference3.get();
            } else {
                frameLayout = null;
            }
            i(view, frameLayout);
        }
        j();
        setVisible(bVar2.f19650t.booleanValue(), false);
    }

    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        boolean z9;
        int i6 = this.f19623h;
        C1290c cVar = this.f19620e;
        C1289b bVar = cVar.f19657b;
        String str = bVar.j;
        if (str != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        WeakReference weakReference = this.f19616a;
        if (z9) {
            int i9 = bVar.f19642l;
            if (i9 == -2 || str == null || str.length() <= i9) {
                return str;
            }
            Context context = (Context) weakReference.get();
            if (context == null) {
                return "";
            }
            String substring = str.substring(0, i9 - 1);
            return String.format(context.getString(R.string.m3_exceed_max_badge_text_suffix), new Object[]{substring, "…"});
        } else if (!g()) {
            return null;
        } else {
            C1289b bVar2 = cVar.f19657b;
            if (i6 == -2 || e() <= i6) {
                return NumberFormat.getInstance(bVar2.f19644n).format((long) e());
            }
            Context context2 = (Context) weakReference.get();
            if (context2 == null) {
                return "";
            }
            return String.format(bVar2.f19644n, context2.getString(R.string.mtrl_exceed_max_badge_number_suffix), new Object[]{Integer.valueOf(i6), "+"});
        }
    }

    public final CharSequence c() {
        Context context;
        int i6 = this.f19623h;
        if (!isVisible()) {
            return null;
        }
        C1290c cVar = this.f19620e;
        C1289b bVar = cVar.f19657b;
        String str = bVar.j;
        if (str != null) {
            String str2 = bVar.f19645o;
            if (str2 != null) {
                return str2;
            }
            return str;
        }
        boolean g5 = g();
        C1289b bVar2 = cVar.f19657b;
        if (!g5) {
            return bVar2.f19646p;
        }
        if (bVar2.f19647q == 0 || (context = (Context) this.f19616a.get()) == null) {
            return null;
        }
        if (i6 == -2 || e() <= i6) {
            return context.getResources().getQuantityString(bVar2.f19647q, e(), new Object[]{Integer.valueOf(e())});
        }
        return context.getString(bVar2.f19648r, new Object[]{Integer.valueOf(i6)});
    }

    public final FrameLayout d() {
        WeakReference weakReference = this.f19627m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public final void draw(Canvas canvas) {
        String b9;
        int round;
        if (!getBounds().isEmpty() && getAlpha() != 0 && isVisible()) {
            this.f19617b.draw(canvas);
            if (f() && (b9 = b()) != null) {
                Rect rect = new Rect();
                C1872A a3 = this.f19618c;
                a3.f24380a.getTextBounds(b9, 0, b9.length(), rect);
                float exactCenterY = this.f19622g - rect.exactCenterY();
                float f9 = this.f19621f;
                if (rect.bottom <= 0) {
                    round = (int) exactCenterY;
                } else {
                    round = Math.round(exactCenterY);
                }
                canvas.drawText(b9, f9, (float) round, a3.f24380a);
            }
        }
    }

    public final int e() {
        int i6 = this.f19620e.f19657b.f19641k;
        if (i6 != -1) {
            return i6;
        }
        return 0;
    }

    public final boolean f() {
        if (this.f19620e.f19657b.j == null && !g()) {
            return false;
        }
        return true;
    }

    public final boolean g() {
        C1289b bVar = this.f19620e.f19657b;
        if (bVar.j == null && bVar.f19641k != -1) {
            return true;
        }
        return false;
    }

    public final int getAlpha() {
        return this.f19620e.f19657b.f19640i;
    }

    public final int getIntrinsicHeight() {
        return this.f19619d.height();
    }

    public final int getIntrinsicWidth() {
        return this.f19619d.width();
    }

    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        int i6;
        int i9;
        Context context = (Context) this.f19616a.get();
        if (context != null) {
            boolean f9 = f();
            C1290c cVar = this.f19620e;
            if (f9) {
                i6 = cVar.f19657b.f19638g.intValue();
            } else {
                i6 = cVar.f19657b.f19636e.intValue();
            }
            if (f()) {
                i9 = cVar.f19657b.f19639h.intValue();
            } else {
                i9 = cVar.f19657b.f19637f.intValue();
            }
            this.f19617b.setShapeAppearanceModel(k.a(context, i6, i9).a());
            invalidateSelf();
        }
    }

    public final void i(View view, FrameLayout frameLayout) {
        this.f19626l = new WeakReference(view);
        this.f19627m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        j();
        invalidateSelf();
    }

    public final boolean isStateful() {
        return false;
    }

    public final void j() {
        View view;
        float f9;
        int i6;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        int i9;
        float f16;
        float f17;
        float f18;
        float f19;
        WeakReference weakReference = this.f19616a;
        Context context = (Context) weakReference.get();
        WeakReference weakReference2 = this.f19626l;
        ViewGroup viewGroup = null;
        if (weakReference2 != null) {
            view = (View) weakReference2.get();
        } else {
            view = null;
        }
        if (context != null && view != null) {
            Rect rect = new Rect();
            Rect rect2 = this.f19619d;
            rect.set(rect2);
            Rect rect3 = new Rect();
            view.getDrawingRect(rect3);
            WeakReference weakReference3 = this.f19627m;
            if (weakReference3 != null) {
                viewGroup = (ViewGroup) weakReference3.get();
            }
            if (viewGroup != null) {
                viewGroup.offsetDescendantRectToMyCoords(view, rect3);
            }
            boolean f20 = f();
            C1290c cVar = this.f19620e;
            if (f20) {
                f9 = cVar.f19659d;
            } else {
                f9 = cVar.f19658c;
            }
            this.f19624i = f9;
            if (f9 != -1.0f) {
                this.j = f9;
                this.f19625k = f9;
            } else {
                if (f()) {
                    f18 = cVar.f19662g;
                } else {
                    f18 = cVar.f19660e;
                }
                this.j = (float) Math.round(f18 / 2.0f);
                if (f()) {
                    f19 = cVar.f19663h;
                } else {
                    f19 = cVar.f19661f;
                }
                this.f19625k = (float) Math.round(f19 / 2.0f);
            }
            if (f()) {
                String b9 = b();
                float f21 = this.j;
                C1872A a3 = this.f19618c;
                if (!a3.f24384e) {
                    f16 = a3.f24382c;
                } else {
                    a3.a(b9);
                    f16 = a3.f24382c;
                }
                this.j = Math.max(f21, (f16 / 2.0f) + ((float) cVar.f19657b.f19651u.intValue()));
                float f22 = this.f19625k;
                if (!a3.f24384e) {
                    f17 = a3.f24383d;
                } else {
                    a3.a(b9);
                    f17 = a3.f24383d;
                }
                float max = Math.max(f22, (f17 / 2.0f) + ((float) cVar.f19657b.f19652v.intValue()));
                this.f19625k = max;
                this.j = Math.max(this.j, max);
            }
            int intValue = cVar.f19657b.x.intValue();
            boolean f23 = f();
            C1289b bVar = cVar.f19657b;
            if (f23) {
                intValue = bVar.f19655z.intValue();
                Context context2 = (Context) weakReference.get();
                if (context2 != null) {
                    intValue = C1041a.c(C1041a.b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), intValue, intValue - bVar.f19630C.intValue());
                }
            }
            int i10 = cVar.f19665k;
            if (i10 == 0) {
                intValue -= Math.round(this.f19625k);
            }
            int intValue2 = bVar.f19629B.intValue() + intValue;
            int intValue3 = bVar.f19649s.intValue();
            if (intValue3 == 8388691 || intValue3 == 8388693) {
                this.f19622g = (float) (rect3.bottom - intValue2);
            } else {
                this.f19622g = (float) (rect3.top + intValue2);
            }
            if (f()) {
                i6 = bVar.f19654y.intValue();
            } else {
                i6 = bVar.f19653w.intValue();
            }
            if (i10 == 1) {
                if (f()) {
                    i9 = cVar.j;
                } else {
                    i9 = cVar.f19664i;
                }
                i6 += i9;
            }
            int intValue4 = bVar.f19628A.intValue() + i6;
            int intValue5 = bVar.f19649s.intValue();
            if (intValue5 == 8388659 || intValue5 == 8388691) {
                if (ViewCompat.s(view) == 0) {
                    f14 = (((float) rect3.left) - this.j) + ((float) intValue4);
                } else {
                    f14 = (((float) rect3.right) + this.j) - ((float) intValue4);
                }
                this.f19621f = f14;
            } else {
                if (ViewCompat.s(view) == 0) {
                    f15 = (((float) rect3.right) + this.j) - ((float) intValue4);
                } else {
                    f15 = (((float) rect3.left) - this.j) + ((float) intValue4);
                }
                this.f19621f = f15;
            }
            if (bVar.f19631D.booleanValue()) {
                View d9 = d();
                if (d9 != null) {
                    FrameLayout d10 = d();
                    if (d10 == null || d10.getId() != R.id.mtrl_anchor_parent) {
                        f11 = 0.0f;
                        f10 = 0.0f;
                    } else if (d9.getParent() instanceof View) {
                        f11 = d9.getY();
                        f10 = d9.getX();
                        d9 = (View) d9.getParent();
                    }
                } else if (view.getParent() instanceof View) {
                    float y8 = view.getY();
                    f10 = view.getX();
                    View view2 = (View) view.getParent();
                    f11 = y8;
                    d9 = view2;
                }
                float y9 = d9.getY() + (this.f19622g - this.f19625k) + f11;
                float x = d9.getX() + (this.f19621f - this.j) + f10;
                if (d9.getParent() instanceof View) {
                    f12 = ((this.f19622g + this.f19625k) - (((float) ((View) d9.getParent()).getHeight()) - d9.getY())) + f11;
                } else {
                    f12 = 0.0f;
                }
                if (d9.getParent() instanceof View) {
                    f13 = ((this.f19621f + this.j) - (((float) ((View) d9.getParent()).getWidth()) - d9.getX())) + f10;
                } else {
                    f13 = 0.0f;
                }
                if (y9 < 0.0f) {
                    this.f19622g = Math.abs(y9) + this.f19622g;
                }
                if (x < 0.0f) {
                    this.f19621f = Math.abs(x) + this.f19621f;
                }
                if (f12 > 0.0f) {
                    this.f19622g -= Math.abs(f12);
                }
                if (f13 > 0.0f) {
                    this.f19621f -= Math.abs(f13);
                }
            }
            float f24 = this.f19621f;
            float f25 = this.f19622g;
            float f26 = this.j;
            float f27 = this.f19625k;
            rect2.set((int) (f24 - f26), (int) (f25 - f27), (int) (f24 + f26), (int) (f25 + f27));
            float f28 = this.f19624i;
            g gVar = this.f19617b;
            if (f28 != -1.0f) {
                j f29 = gVar.f1209a.f1191a.f();
                f29.f1235e = new a(f28);
                f29.f1236f = new a(f28);
                f29.f1237g = new a(f28);
                f29.f1238h = new a(f28);
                gVar.setShapeAppearanceModel(f29.a());
            }
            if (!rect.equals(rect2)) {
                gVar.setBounds(rect2);
            }
        }
    }

    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public final void setAlpha(int i6) {
        C1290c cVar = this.f19620e;
        cVar.f19656a.f19640i = i6;
        cVar.f19657b.f19640i = i6;
        this.f19618c.f24380a.setAlpha(getAlpha());
        invalidateSelf();
    }

    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
