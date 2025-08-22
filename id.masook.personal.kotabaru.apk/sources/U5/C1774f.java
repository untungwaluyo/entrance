package u5;

import V3.b;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;
import kotlin.jvm.internal.k;

/* renamed from: u5.f  reason: case insensitive filesystem */
public final class C1774f extends b {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ WormDotsIndicator f23483e;

    public C1774f(WormDotsIndicator wormDotsIndicator) {
        this.f23483e = wormDotsIndicator;
    }

    public final void J(ViewGroup viewGroup, float f9) {
        k.f(viewGroup, "object");
        WormDotsIndicator wormDotsIndicator = this.f23483e;
        ImageView imageView = wormDotsIndicator.f15461h;
        k.c(imageView);
        imageView.getLayoutParams().width = (int) f9;
        ImageView imageView2 = wormDotsIndicator.f15461h;
        k.c(imageView2);
        imageView2.requestLayout();
    }

    public final float y(ViewGroup viewGroup) {
        k.f(viewGroup, "object");
        ImageView imageView = this.f23483e.f15461h;
        k.c(imageView);
        return (float) imageView.getLayoutParams().width;
    }
}
