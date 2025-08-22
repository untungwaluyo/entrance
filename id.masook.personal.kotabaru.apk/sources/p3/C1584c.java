package p3;

import S0.b;
import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: p3.c  reason: case insensitive filesystem */
public final class C1584c extends b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f22188b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f22189c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1584c(CarouselLayoutManager carouselLayoutManager, int i6) {
        super(1);
        this.f22188b = i6;
        switch (i6) {
            case 1:
                this.f22189c = carouselLayoutManager;
                super(0);
                return;
            default:
                this.f22189c = carouselLayoutManager;
                return;
        }
    }

    public final int b() {
        switch (this.f22188b) {
            case 0:
                return this.f22189c.f1610o;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f22189c;
                return carouselLayoutManager.f1610o - carouselLayoutManager.C();
        }
    }

    public final int c() {
        switch (this.f22188b) {
            case 0:
                return this.f22189c.D();
            default:
                return 0;
        }
    }

    public final int d() {
        switch (this.f22188b) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = this.f22189c;
                return carouselLayoutManager.f1609n - carouselLayoutManager.E();
            default:
                return this.f22189c.f1609n;
        }
    }

    public final int e() {
        switch (this.f22188b) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f22189c;
                if (carouselLayoutManager.C0()) {
                    return carouselLayoutManager.f1609n;
                }
                return 0;
        }
    }

    public final int f() {
        switch (this.f22188b) {
            case 0:
                return 0;
            default:
                return this.f22189c.F();
        }
    }
}
