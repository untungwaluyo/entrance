package b3;

import E2.j;
import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* renamed from: b3.q0  reason: case insensitive filesystem */
public final class C0384q0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8711a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L f8712b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f8713c;

    public C0384q0(AppMeasurementDynamiteService appMeasurementDynamiteService, L l5, int i6) {
        this.f8711a = i6;
        switch (i6) {
            case 1:
                this.f8712b = l5;
                Objects.requireNonNull(appMeasurementDynamiteService);
                this.f8713c = appMeasurementDynamiteService;
                return;
            default:
                this.f8712b = l5;
                Objects.requireNonNull(appMeasurementDynamiteService);
                this.f8713c = appMeasurementDynamiteService;
                return;
        }
    }

    public final void run() {
        boolean z9;
        switch (this.f8711a) {
            case 0:
                C0376n1 o5 = this.f8713c.f13758g.o();
                o5.m();
                o5.n();
                o5.A(new j(o5, o5.C(false), this.f8712b, 8, false));
                return;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.f8713c;
                P1 p12 = appMeasurementDynamiteService.f13758g.f8740i;
                C0389s0.j(p12);
                C0389s0 s0Var = appMeasurementDynamiteService.f13758g;
                if (s0Var.f8754y == null || !s0Var.f8754y.booleanValue()) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                p12.Z(this.f8712b, z9);
                return;
        }
    }
}
