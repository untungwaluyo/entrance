package b3;

import java.util.Objects;

public final class O0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8295a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ E0 f8296b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f8297c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f8298d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ R0 f8299e;

    public O0(R0 r02, E0 e0, long j, boolean z9, int i6) {
        this.f8295a = i6;
        switch (i6) {
            case 1:
                this.f8296b = e0;
                this.f8297c = j;
                this.f8298d = z9;
                Objects.requireNonNull(r02);
                this.f8299e = r02;
                return;
            default:
                this.f8296b = e0;
                this.f8297c = j;
                this.f8298d = z9;
                Objects.requireNonNull(r02);
                this.f8299e = r02;
                return;
        }
    }

    public final void run() {
        switch (this.f8295a) {
            case 0:
                E0 e0 = this.f8296b;
                R0 r02 = this.f8299e;
                r02.q(e0);
                r02.B(e0, this.f8297c, this.f8298d);
                return;
            default:
                E0 e02 = this.f8296b;
                R0 r03 = this.f8299e;
                r03.q(e02);
                r03.B(e02, this.f8297c, this.f8298d);
                return;
        }
    }
}
