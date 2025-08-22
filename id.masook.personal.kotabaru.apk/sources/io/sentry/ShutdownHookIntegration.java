package io.sentry;

import com.google.android.gms.internal.measurement.C0540e2;
import java.io.Closeable;
import k4.u0;

public final class ShutdownHookIntegration implements C1227m0, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final Runtime f18149a;

    /* renamed from: b  reason: collision with root package name */
    public Thread f18150b;

    public ShutdownHookIntegration() {
        Runtime runtime = Runtime.getRuntime();
        u0.y(runtime, "Runtime is required");
        this.f18149a = runtime;
    }

    public final void close() {
        if (this.f18150b != null) {
            try {
                this.f18149a.removeShutdownHook(this.f18150b);
            } catch (IllegalStateException e9) {
                String message = e9.getMessage();
                if (message == null || (!message.equals("Shutdown in progress") && !message.equals("VM already shutting down"))) {
                    throw e9;
                }
            }
        }
    }

    public final void o(m2 m2Var) {
        if (m2Var.isEnableShutdownHook()) {
            this.f18150b = new Thread(new C1264w1(m2Var, 3));
            try {
                this.f18149a.addShutdownHook(this.f18150b);
                m2Var.getLogger().h(S1.DEBUG, "ShutdownHookIntegration installed.", new Object[0]);
                C0540e2.d("ShutdownHook");
            } catch (IllegalStateException e9) {
                String message = e9.getMessage();
                if (message == null || (!message.equals("Shutdown in progress") && !message.equals("VM already shutting down"))) {
                    throw e9;
                }
            }
        } else {
            m2Var.getLogger().h(S1.INFO, "enableShutdownHook is disabled.", new Object[0]);
        }
    }
}
