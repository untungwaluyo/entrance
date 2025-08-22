package p3;

import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;
import io.sentry.android.core.Z;

/* renamed from: p3.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1582a implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f22185a;

    public /* synthetic */ C1582a(CarouselLayoutManager carouselLayoutManager) {
        this.f22185a = carouselLayoutManager;
    }

    public final void onLayoutChange(View view, int i6, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        CarouselLayoutManager carouselLayoutManager = this.f22185a;
        if (i6 != i12 || i9 != i13 || i10 != i14 || i11 != i15) {
            view.post(new Z(carouselLayoutManager, 17));
        }
    }
}
