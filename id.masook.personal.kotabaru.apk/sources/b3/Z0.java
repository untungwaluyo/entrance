package b3;

import android.os.Bundle;
import java.util.Objects;

public final class Z0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Y0 f8440a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Y0 f8441b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f8442c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f8443d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0343c1 f8444e;

    public Z0(C0343c1 c1Var, Y0 y02, Y0 y03, long j, boolean z9) {
        this.f8440a = y02;
        this.f8441b = y03;
        this.f8442c = j;
        this.f8443d = z9;
        Objects.requireNonNull(c1Var);
        this.f8444e = c1Var;
    }

    public final void run() {
        this.f8444e.w(this.f8440a, this.f8441b, this.f8442c, this.f8443d, (Bundle) null);
    }
}
