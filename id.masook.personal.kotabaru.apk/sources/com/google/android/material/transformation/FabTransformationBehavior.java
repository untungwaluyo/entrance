package com.google.android.material.transformation;

import K5.h;
import N3.b;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import b3.C0334A;
import com.bumptech.glide.c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import h3.C1041a;
import h3.C1042b;
import h3.C1044d;
import h3.e;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;

@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c  reason: collision with root package name */
    public final Rect f14299c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public final RectF f14300d = new RectF();

    /* renamed from: e  reason: collision with root package name */
    public final RectF f14301e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    public final int[] f14302f = new int[2];

    /* renamed from: g  reason: collision with root package name */
    public float f14303g;

    /* renamed from: h  reason: collision with root package name */
    public float f14304h;

    public FabTransformationBehavior() {
    }

    public static float A(h hVar, e eVar, float f9) {
        long j = eVar.f16926a;
        e d9 = ((C1044d) hVar.f3555b).d("expansion");
        return C1041a.a(f9, 0.0f, eVar.b().getInterpolation(((float) (((d9.f16926a + d9.f16927b) + 17) - j)) / ((float) eVar.f16927b)));
    }

    public static Pair x(float f9, float f10, boolean z9, h hVar) {
        e eVar;
        e eVar2;
        int i6;
        if (f9 == 0.0f || f10 == 0.0f) {
            eVar2 = ((C1044d) hVar.f3555b).d("translationXLinear");
            eVar = ((C1044d) hVar.f3555b).d("translationYLinear");
        } else if ((!z9 || f10 >= 0.0f) && (z9 || i6 <= 0)) {
            eVar2 = ((C1044d) hVar.f3555b).d("translationXCurveDownwards");
            eVar = ((C1044d) hVar.f3555b).d("translationYCurveDownwards");
        } else {
            eVar2 = ((C1044d) hVar.f3555b).d("translationXCurveUpwards");
            eVar = ((C1044d) hVar.f3555b).d("translationYCurveUpwards");
        }
        return new Pair(eVar2, eVar);
    }

    public final void B(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
        int[] iArr = this.f14302f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo((float) iArr[0], (float) iArr[1]);
        rectF.offset((float) ((int) (-view.getTranslationX())), (float) ((int) (-view.getTranslationY())));
    }

    public abstract h C(Context context, boolean z9);

    public final boolean f(View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            if (expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId()) {
                return true;
            }
            return false;
        }
    }

    public final void g(G.e eVar) {
        if (eVar.f1367h == 0) {
            eVar.f1367h = 80;
        }
    }

    public final AnimatorSet w(View view, View view2, boolean z9, boolean z10) {
        ObjectAnimator objectAnimator;
        ArrayList arrayList;
        ObjectAnimator objectAnimator2;
        ObjectAnimator objectAnimator3;
        ViewGroup viewGroup;
        ObjectAnimator objectAnimator4;
        View view3 = view;
        View view4 = view2;
        boolean z11 = z9;
        h C2 = C(view2.getContext(), z11);
        if (z11) {
            this.f14303g = view.getTranslationX();
            this.f14304h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        float n5 = ViewCompat.n(view2) - ViewCompat.n(view);
        if (z11) {
            if (!z10) {
                view4.setTranslationZ(-n5);
            }
            objectAnimator = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Z, new float[]{0.0f});
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Z, new float[]{-n5});
        }
        ((C1044d) C2.f3555b).d("elevation").a(objectAnimator);
        arrayList2.add(objectAnimator);
        RectF rectF = this.f14300d;
        float y8 = y(view3, view4, (C0334A) C2.f3556c);
        float z12 = z(view3, view4, (C0334A) C2.f3556c);
        Pair x = x(y8, z12, z11, C2);
        e eVar = (e) x.first;
        e eVar2 = (e) x.second;
        if (z11) {
            if (!z10) {
                view4.setTranslationX(-y8);
                view4.setTranslationY(-z12);
            }
            arrayList = arrayList3;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view4, View.TRANSLATION_X, new float[]{0.0f});
            ObjectAnimator objectAnimator5 = ofFloat;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Y, new float[]{0.0f});
            float A9 = A(C2, eVar, -y8);
            float A10 = A(C2, eVar2, -z12);
            Rect rect = this.f14299c;
            view4.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            RectF rectF2 = this.f14301e;
            B(view4, rectF2);
            rectF2.offset(A9, A10);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimator2 = ofFloat2;
            objectAnimator3 = objectAnimator5;
        } else {
            arrayList = arrayList3;
            objectAnimator3 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_X, new float[]{-y8});
            objectAnimator2 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Y, new float[]{-z12});
        }
        eVar.a(objectAnimator3);
        eVar2.a(objectAnimator2);
        arrayList2.add(objectAnimator3);
        arrayList2.add(objectAnimator2);
        rectF.width();
        rectF.height();
        float y9 = y(view3, view4, (C0334A) C2.f3556c);
        float z13 = z(view3, view4, (C0334A) C2.f3556c);
        Pair x9 = x(y9, z13, z11, C2);
        e eVar3 = (e) x9.first;
        e eVar4 = (e) x9.second;
        Property property = View.TRANSLATION_X;
        if (!z11) {
            y9 = this.f14303g;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view3, property, new float[]{y9});
        Property property2 = View.TRANSLATION_Y;
        if (!z11) {
            z13 = this.f14304h;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view3, property2, new float[]{z13});
        eVar3.a(ofFloat3);
        eVar4.a(ofFloat4);
        arrayList2.add(ofFloat3);
        arrayList2.add(ofFloat4);
        if (view4 instanceof ViewGroup) {
            View findViewById = view4.findViewById(R.id.mtrl_child_content_container);
            if (findViewById == null) {
                viewGroup = (ViewGroup) view4;
            } else if (findViewById instanceof ViewGroup) {
                viewGroup = (ViewGroup) findViewById;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                if (z11) {
                    if (!z10) {
                        C1042b.f16922a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    objectAnimator4 = ObjectAnimator.ofFloat(viewGroup, C1042b.f16922a, new float[]{1.0f});
                } else {
                    objectAnimator4 = ObjectAnimator.ofFloat(viewGroup, C1042b.f16922a, new float[]{0.0f});
                }
                ((C1044d) C2.f3555b).d("contentFade").a(objectAnimator4);
                arrayList2.add(objectAnimator4);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        c.k(animatorSet, arrayList2);
        animatorSet.addListener(new b(z11, view4, view3));
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList.get(i6));
        }
        return animatorSet;
    }

    public final float y(View view, View view2, C0334A a3) {
        RectF rectF = this.f14300d;
        RectF rectF2 = this.f14301e;
        B(view, rectF);
        rectF.offset(this.f14303g, this.f14304h);
        B(view2, rectF2);
        a3.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float z(View view, View view2, C0334A a3) {
        RectF rectF = this.f14300d;
        RectF rectF2 = this.f14301e;
        B(view, rectF);
        rectF.offset(this.f14303g, this.f14304h);
        B(view2, rectF2);
        a3.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
