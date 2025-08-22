package Q4;

import H7.r;
import L7.d;
import android.content.Context;
import android.os.Bundle;
import e8.C0879a;
import e8.C0881c;
import kotlin.jvm.internal.k;

public final class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f4767a;

    public a(Context context) {
        k.f(context, "appContext");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f4767a = bundle == null ? Bundle.EMPTY : bundle;
    }

    public final Boolean a() {
        Bundle bundle = this.f4767a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    public final Double b() {
        Bundle bundle = this.f4767a;
        if (bundle.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }

    public final C0879a c() {
        Bundle bundle = this.f4767a;
        if (bundle.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return new C0879a(O2.a.m(bundle.getInt("firebase_sessions_sessions_restart_timeout"), C0881c.SECONDS));
        }
        return null;
    }

    public final Object d(d dVar) {
        return r.f2055a;
    }
}
