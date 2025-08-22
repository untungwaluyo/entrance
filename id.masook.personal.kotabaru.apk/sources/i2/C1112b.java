package i2;

import A3.b;
import I0.C0055l;
import V7.a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.datastore.preferences.protobuf.i0;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import h2.C1039b;
import j2.C1286a;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: i2.b  reason: case insensitive filesystem */
public final class C1112b extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f17426h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ CircularProgressButton f17427i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1112b(CircularProgressButton circularProgressButton, int i6) {
        super(0);
        this.f17426h = i6;
        this.f17427i = circularProgressButton;
    }

    public final Object invoke() {
        CircularProgressButton circularProgressButton = this.f17427i;
        switch (this.f17426h) {
            case 0:
                return Integer.valueOf(circularProgressButton.getHeight());
            case 1:
                Rect rect = new Rect();
                circularProgressButton.getDrawableBackground().getPadding(rect);
                return Integer.valueOf(circularProgressButton.getFinalHeight() - (Math.abs(rect.top - rect.left) * 2));
            case 2:
                return Integer.valueOf(circularProgressButton.getHeight());
            case 3:
                AnimatorSet animatorSet = new AnimatorSet();
                Drawable drawableBackground = circularProgressButton.getDrawableBackground();
                float initialCorner = circularProgressButton.getInitialCorner();
                float finalCorner = circularProgressButton.getFinalCorner();
                k.f(drawableBackground, "drawable");
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i0.q(drawableBackground), "cornerRadius", new float[]{initialCorner, finalCorner});
                C1111a aVar = circularProgressButton.f13164w;
                if (aVar != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{aVar.f17423a, circularProgressButton.getFinalWidth()});
                    ofInt.addUpdateListener(new C1115e(circularProgressButton, 1));
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(new int[]{circularProgressButton.getInitialHeight(), circularProgressButton.getFinalHeight()});
                    ofInt2.addUpdateListener(new C1115e(circularProgressButton, 0));
                    animatorSet.playTogether(new Animator[]{ofFloat, ofInt, ofInt2});
                    animatorSet.addListener(new b((a) new C0055l(0, circularProgressButton.f13155C, C1286a.class, "morphEnd", "morphEnd()V", 0, 5), (a) new C0055l(0, circularProgressButton.f13155C, C1286a.class, "morphStart", "morphStart()V", 0, 4)));
                    return animatorSet;
                }
                k.m("initialState");
                throw null;
            case 4:
                AnimatorSet animatorSet2 = new AnimatorSet();
                Drawable drawableBackground2 = circularProgressButton.getDrawableBackground();
                float finalCorner2 = circularProgressButton.getFinalCorner();
                float initialCorner2 = circularProgressButton.getInitialCorner();
                k.f(drawableBackground2, "drawable");
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(i0.q(drawableBackground2), "cornerRadius", new float[]{finalCorner2, initialCorner2});
                int finalWidth = circularProgressButton.getFinalWidth();
                C1111a aVar2 = circularProgressButton.f13164w;
                if (aVar2 != null) {
                    ValueAnimator ofInt3 = ValueAnimator.ofInt(new int[]{finalWidth, aVar2.f17423a});
                    ofInt3.addUpdateListener(new C1115e(circularProgressButton, 1));
                    ValueAnimator ofInt4 = ValueAnimator.ofInt(new int[]{circularProgressButton.getFinalHeight(), circularProgressButton.getInitialHeight()});
                    ofInt4.addUpdateListener(new C1115e(circularProgressButton, 0));
                    animatorSet2.playTogether(new Animator[]{ofFloat2, ofInt3, ofInt4});
                    animatorSet2.addListener(new b((a) new C0055l(0, circularProgressButton.f13155C, C1286a.class, "morphRevertEnd", "morphRevertEnd()V", 0, 7), (a) new C0055l(0, circularProgressButton.f13155C, C1286a.class, "morphRevertStart", "morphRevertStart()V", 0, 6)));
                    return animatorSet2;
                }
                k.m("initialState");
                throw null;
            default:
                C1039b bVar = new C1039b(circularProgressButton, circularProgressButton.getSpinningBarWidth(), circularProgressButton.getSpinningBarColor());
                int finalWidth2 = (circularProgressButton.getFinalWidth() - circularProgressButton.getFinalHeight()) / 2;
                Rect rect2 = new Rect();
                circularProgressButton.getDrawableBackground().getPadding(rect2);
                bVar.setBounds(((int) circularProgressButton.getPaddingProgress()) + finalWidth2 + rect2.bottom, ((int) circularProgressButton.getPaddingProgress()) + rect2.top, ((circularProgressButton.getFinalWidth() - finalWidth2) - ((int) circularProgressButton.getPaddingProgress())) - rect2.bottom, (circularProgressButton.getFinalHeight() - ((int) circularProgressButton.getPaddingProgress())) - rect2.bottom);
                bVar.setCallback(circularProgressButton);
                return bVar;
        }
    }
}
