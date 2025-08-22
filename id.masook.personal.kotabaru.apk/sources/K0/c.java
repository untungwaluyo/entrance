package K0;

import V7.a;
import com.google.android.gms.internal.measurement.A1;

public final /* synthetic */ class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3276a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ io.sentry.internal.debugmeta.c f3277b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3278c;

    public /* synthetic */ c(io.sentry.internal.debugmeta.c cVar, String str, int i6) {
        this.f3276a = i6;
        this.f3277b = cVar;
        this.f3278c = str;
    }

    public final Object invoke() {
        switch (this.f3276a) {
            case 0:
                R0.a a3 = this.f3277b.a(this.f3278c);
                A1.h(a3, "PRAGMA query_only = 1");
                return a3;
            default:
                return this.f3277b.a(this.f3278c);
        }
    }
}
