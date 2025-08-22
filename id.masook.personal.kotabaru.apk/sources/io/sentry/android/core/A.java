package io.sentry.android.core;

public final /* synthetic */ class A implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18213a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppLifecycleIntegration f18214b;

    public /* synthetic */ A(AppLifecycleIntegration appLifecycleIntegration, int i6) {
        this.f18213a = i6;
        this.f18214b = appLifecycleIntegration;
    }

    public final void run() {
        switch (this.f18213a) {
            case 0:
                this.f18214b.b();
                return;
            default:
                this.f18214b.e();
                return;
        }
    }
}
