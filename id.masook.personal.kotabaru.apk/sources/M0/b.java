package m0;

import android.view.ViewGroup;

public final class b extends V3.b {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f20478e;

    public /* synthetic */ b(int i6) {
        this.f20478e = i6;
    }

    public final void J(ViewGroup viewGroup, float f9) {
        switch (this.f20478e) {
            case 0:
                viewGroup.setAlpha(f9);
                return;
            case 1:
                viewGroup.setTranslationX(f9);
                return;
            case 2:
                viewGroup.setScaleX(f9);
                return;
            case 3:
                viewGroup.setScaleY(f9);
                return;
            case 4:
                viewGroup.setRotation(f9);
                return;
            case 5:
                viewGroup.setRotationX(f9);
                return;
            default:
                viewGroup.setRotationY(f9);
                return;
        }
    }

    public final float y(ViewGroup viewGroup) {
        switch (this.f20478e) {
            case 0:
                return viewGroup.getAlpha();
            case 1:
                return viewGroup.getTranslationX();
            case 2:
                return viewGroup.getScaleX();
            case 3:
                return viewGroup.getScaleY();
            case 4:
                return viewGroup.getRotation();
            case 5:
                return viewGroup.getRotationX();
            default:
                return viewGroup.getRotationY();
        }
    }
}
