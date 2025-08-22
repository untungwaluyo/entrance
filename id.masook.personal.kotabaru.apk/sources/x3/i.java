package x3;

import D3.d;
import F3.g;
import F3.k;
import F3.u;
import G.f;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.vectordrawable.graphics.drawable.e;
import c1.K;
import com.bumptech.glide.c;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import g6.V;
import h3.C1041a;
import h3.C1043c;
import h3.C1044d;
import i.C1096w;
import id.masook.personal.kotabaru.R;
import io.sentry.C1261v1;
import java.util.ArrayList;
import java.util.Iterator;
import l1.C1393f;
import u0.C1750a;

public abstract class i {

    /* renamed from: C  reason: collision with root package name */
    public static final C1750a f24107C = C1041a.f16920c;

    /* renamed from: D  reason: collision with root package name */
    public static final int f24108D = R.attr.motionDurationLong2;

    /* renamed from: E  reason: collision with root package name */
    public static final int f24109E = R.attr.motionEasingEmphasizedInterpolator;

    /* renamed from: F  reason: collision with root package name */
    public static final int f24110F = R.attr.motionDurationMedium1;

    /* renamed from: G  reason: collision with root package name */
    public static final int f24111G = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    /* renamed from: H  reason: collision with root package name */
    public static final int[] f24112H = {16842919, 16842910};

    /* renamed from: I  reason: collision with root package name */
    public static final int[] f24113I = {16843623, 16842908, 16842910};

    /* renamed from: J  reason: collision with root package name */
    public static final int[] f24114J = {16842908, 16842910};

    /* renamed from: K  reason: collision with root package name */
    public static final int[] f24115K = {16843623, 16842910};

    /* renamed from: L  reason: collision with root package name */
    public static final int[] f24116L = {16842910};

    /* renamed from: M  reason: collision with root package name */
    public static final int[] f24117M = new int[0];

    /* renamed from: A  reason: collision with root package name */
    public final Matrix f24118A = new Matrix();

    /* renamed from: B  reason: collision with root package name */
    public f f24119B;

    /* renamed from: a  reason: collision with root package name */
    public k f24120a;

    /* renamed from: b  reason: collision with root package name */
    public g f24121b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f24122c;

    /* renamed from: d  reason: collision with root package name */
    public C1837a f24123d;

    /* renamed from: e  reason: collision with root package name */
    public LayerDrawable f24124e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f24125f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f24126g = true;

    /* renamed from: h  reason: collision with root package name */
    public float f24127h;

    /* renamed from: i  reason: collision with root package name */
    public float f24128i;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    public int f24129k;

    /* renamed from: l  reason: collision with root package name */
    public Animator f24130l;

    /* renamed from: m  reason: collision with root package name */
    public C1044d f24131m;

    /* renamed from: n  reason: collision with root package name */
    public C1044d f24132n;

    /* renamed from: o  reason: collision with root package name */
    public float f24133o;

    /* renamed from: p  reason: collision with root package name */
    public float f24134p = 1.0f;

    /* renamed from: q  reason: collision with root package name */
    public int f24135q;

    /* renamed from: r  reason: collision with root package name */
    public int f24136r = 0;

    /* renamed from: s  reason: collision with root package name */
    public ArrayList f24137s;

    /* renamed from: t  reason: collision with root package name */
    public ArrayList f24138t;

    /* renamed from: u  reason: collision with root package name */
    public ArrayList f24139u;

    /* renamed from: v  reason: collision with root package name */
    public final FloatingActionButton f24140v;

    /* renamed from: w  reason: collision with root package name */
    public final C1261v1 f24141w;
    public final Rect x = new Rect();

    /* renamed from: y  reason: collision with root package name */
    public final RectF f24142y = new RectF();

    /* renamed from: z  reason: collision with root package name */
    public final RectF f24143z = new RectF();

    public i(FloatingActionButton floatingActionButton, C1261v1 v1Var) {
        this.f24140v = floatingActionButton;
        this.f24141w = v1Var;
        V v9 = new V(15);
        k kVar = (k) this;
        v9.I(f24112H, d(new g(kVar, 1)));
        v9.I(f24113I, d(new g(kVar, 0)));
        v9.I(f24114J, d(new g(kVar, 0)));
        v9.I(f24115K, d(new g(kVar, 0)));
        v9.I(f24116L, d(new g(kVar, 2)));
        v9.I(f24117M, d(new h(kVar)));
        this.f24133o = floatingActionButton.getRotation();
    }

    public static ValueAnimator d(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f24107C);
        valueAnimator.setDuration(100);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(new float[]{0.0f, 1.0f});
        return valueAnimator;
    }

    public final void a(float f9, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f24140v.getDrawable();
        if (drawable != null && this.f24135q != 0) {
            RectF rectF = this.f24142y;
            RectF rectF2 = this.f24143z;
            rectF.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
            float f10 = (float) this.f24135q;
            rectF2.set(0.0f, 0.0f, f10, f10);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            float f11 = ((float) this.f24135q) / 2.0f;
            matrix.postScale(f9, f9, f11, f11);
        }
    }

    public final AnimatorSet b(C1044d dVar, float f9, float f10, float f11) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f9};
        FloatingActionButton floatingActionButton = this.f24140v;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(floatingActionButton, property, fArr);
        dVar.d("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(floatingActionButton, View.SCALE_X, new float[]{f10});
        dVar.d("scale").a(ofFloat2);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 == 26) {
            e eVar = new e(1);
            eVar.f7837b = new FloatEvaluator();
            ofFloat2.setEvaluator(eVar);
        }
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(floatingActionButton, View.SCALE_Y, new float[]{f10});
        dVar.d("scale").a(ofFloat3);
        if (i6 == 26) {
            e eVar2 = new e(1);
            eVar2.f7837b = new FloatEvaluator();
            ofFloat3.setEvaluator(eVar2);
        }
        arrayList.add(ofFloat3);
        Matrix matrix = this.f24118A;
        a(f11, matrix);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(floatingActionButton, new C1043c(), new d(this), new Matrix[]{new Matrix(matrix)});
        dVar.d("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        c.k(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f9, float f10, float f11, int i6, int i9) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        FloatingActionButton floatingActionButton = this.f24140v;
        ofFloat.addUpdateListener(new e(this, floatingActionButton.getAlpha(), f9, floatingActionButton.getScaleX(), f10, floatingActionButton.getScaleY(), this.f24134p, f11, new Matrix(this.f24118A)));
        arrayList.add(ofFloat);
        c.k(animatorSet, arrayList);
        animatorSet.setDuration((long) C1393f.t(floatingActionButton.getContext(), i6, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(C1393f.u(floatingActionButton.getContext(), i9, C1041a.f16919b));
        return animatorSet;
    }

    public abstract float e();

    public void f(Rect rect) {
        float f9;
        int i6 = 0;
        if (this.f24125f) {
            i6 = Math.max((this.f24129k - this.f24140v.getSizeDimension()) / 2, 0);
        }
        if (this.f24126g) {
            f9 = e() + this.j;
        } else {
            f9 = 0.0f;
        }
        int max = Math.max(i6, (int) Math.ceil((double) f9));
        int max2 = Math.max(i6, (int) Math.ceil((double) (f9 * 1.5f)));
        rect.set(max, max2, max, max2);
    }

    public abstract void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i6);

    public abstract void h();

    public abstract void i();

    public abstract void j(int[] iArr);

    public abstract void k(float f9, float f10, float f11);

    public final void l() {
        float f9;
        ArrayList arrayList = this.f24139u;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1838b bVar = (C1838b) it.next();
                C1096w wVar = bVar.f24082a;
                wVar.getClass();
                BottomAppBar bottomAppBar = (BottomAppBar) wVar.f17359b;
                g gVar = bottomAppBar.f13800V;
                FloatingActionButton floatingActionButton = bVar.f24083b;
                if (floatingActionButton.getVisibility() == 0 && bottomAppBar.f13805s0 == 1) {
                    f9 = floatingActionButton.getScaleY();
                } else {
                    f9 = 0.0f;
                }
                gVar.m(f9);
            }
        }
    }

    public final void m() {
        ArrayList arrayList = this.f24139u;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1838b bVar = (C1838b) it.next();
                C1096w wVar = bVar.f24082a;
                wVar.getClass();
                BottomAppBar bottomAppBar = (BottomAppBar) wVar.f17359b;
                if (bottomAppBar.f13805s0 == 1) {
                    FloatingActionButton floatingActionButton = bVar.f24083b;
                    float translationX = floatingActionButton.getTranslationX();
                    float f9 = bottomAppBar.getTopEdgeTreatment().f20437o;
                    g gVar = bottomAppBar.f13800V;
                    if (f9 != translationX) {
                        bottomAppBar.getTopEdgeTreatment().f20437o = translationX;
                        gVar.invalidateSelf();
                    }
                    float f10 = 0.0f;
                    float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
                    if (bottomAppBar.getTopEdgeTreatment().f20436n != max) {
                        bottomAppBar.getTopEdgeTreatment().t(max);
                        gVar.invalidateSelf();
                    }
                    if (floatingActionButton.getVisibility() == 0) {
                        f10 = floatingActionButton.getScaleY();
                    }
                    gVar.m(f10);
                }
            }
        }
    }

    public void n(ColorStateList colorStateList) {
        Drawable drawable = this.f24122c;
        if (drawable != null) {
            drawable.setTintList(d.c(colorStateList));
        }
    }

    public final void o(k kVar) {
        this.f24120a = kVar;
        g gVar = this.f24121b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Drawable drawable = this.f24122c;
        if (drawable instanceof u) {
            ((u) drawable).setShapeAppearanceModel(kVar);
        }
        C1837a aVar = this.f24123d;
        if (aVar != null) {
            aVar.f24080o = kVar;
            aVar.invalidateSelf();
        }
    }

    public abstract boolean p();

    public abstract void q();

    public final void r() {
        Rect rect = this.x;
        f(rect);
        K.d(this.f24124e, "Didn't initialize content background");
        boolean p5 = p();
        C1261v1 v1Var = this.f24141w;
        if (p5) {
            i.super.setBackgroundDrawable(new InsetDrawable(this.f24124e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f24124e;
            if (layerDrawable != null) {
                i.super.setBackgroundDrawable(layerDrawable);
            } else {
                v1Var.getClass();
            }
        }
        int i6 = rect.left;
        int i9 = rect.top;
        int i10 = rect.right;
        int i11 = rect.bottom;
        FloatingActionButton floatingActionButton = (FloatingActionButton) v1Var.f19476a;
        floatingActionButton.f14073l.set(i6, i9, i10, i11);
        int i12 = floatingActionButton.f14071i;
        floatingActionButton.setPadding(i6 + i12, i9 + i12, i10 + i12, i11 + i12);
    }
}
