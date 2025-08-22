package com.google.firebase.analytics;

import C4.d;
import C4.e;
import I2.D;
import V3.g;
import W3.a;
import a.C0252a;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import b3.S0;
import com.google.android.gms.internal.measurement.C0518a0;
import com.google.android.gms.internal.measurement.C0573l0;
import com.google.android.gms.internal.measurement.W;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class FirebaseAnalytics {

    /* renamed from: b  reason: collision with root package name */
    public static volatile FirebaseAnalytics f14309b;

    /* renamed from: a  reason: collision with root package name */
    public final C0573l0 f14310a;

    public FirebaseAnalytics(C0573l0 l0Var) {
        D.g(l0Var);
        this.f14310a = l0Var;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (f14309b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f14309b == null) {
                        f14309b = new FirebaseAnalytics(C0573l0.c(context, (Bundle) null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14309b;
    }

    public static S0 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C0573l0 c9 = C0573l0.c(context, bundle);
        if (c9 == null) {
            return null;
        }
        return new a(c9);
    }

    public String getFirebaseInstanceId() {
        try {
            Object obj = d.f567m;
            return (String) C0252a.f(((d) g.c().b(e.class)).d(), 30000, TimeUnit.MILLISECONDS);
        } catch (ExecutionException e9) {
            throw new IllegalStateException(e9.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        W a3 = W.a(activity);
        C0573l0 l0Var = this.f14310a;
        l0Var.getClass();
        l0Var.a(new C0518a0(l0Var, a3, str, str2));
    }
}
