package b3;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.Q;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

public final class Q1 implements G0 {

    /* renamed from: a  reason: collision with root package name */
    public final Q f8326a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f8327b;

    public Q1(AppMeasurementDynamiteService appMeasurementDynamiteService, Q q5) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f8327b = appMeasurementDynamiteService;
        this.f8326a = q5;
    }

    public final void a(long j, Bundle bundle, String str, String str2) {
        try {
            this.f8326a.u(j, bundle, str, str2);
        } catch (RemoteException e9) {
            C0389s0 s0Var = this.f8327b.f13758g;
            if (s0Var != null) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.j.b(e9, "Event listener threw exception");
            }
        }
    }
}
