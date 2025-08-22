package x3;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import h3.C1041a;

public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f24092a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f24093b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f24094c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ float f24095d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ float f24096e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ float f24097f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ float f24098g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Matrix f24099h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ i f24100i;

    public e(i iVar, float f9, float f10, float f11, float f12, float f13, float f14, float f15, Matrix matrix) {
        this.f24100i = iVar;
        this.f24092a = f9;
        this.f24093b = f10;
        this.f24094c = f11;
        this.f24095d = f12;
        this.f24096e = f13;
        this.f24097f = f14;
        this.f24098g = f15;
        this.f24099h = matrix;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        i iVar = this.f24100i;
        iVar.f24140v.setAlpha(C1041a.b(this.f24092a, this.f24093b, 0.0f, 0.2f, floatValue));
        FloatingActionButton floatingActionButton = iVar.f24140v;
        float f9 = this.f24094c;
        float f10 = this.f24095d;
        floatingActionButton.setScaleX(C1041a.a(f9, f10, floatValue));
        iVar.f24140v.setScaleY(C1041a.a(this.f24096e, f10, floatValue));
        float f11 = this.f24097f;
        float f12 = this.f24098g;
        iVar.f24134p = C1041a.a(f11, f12, floatValue);
        float a3 = C1041a.a(f11, f12, floatValue);
        Matrix matrix = this.f24099h;
        iVar.a(a3, matrix);
        iVar.f24140v.setImageMatrix(matrix);
    }
}
