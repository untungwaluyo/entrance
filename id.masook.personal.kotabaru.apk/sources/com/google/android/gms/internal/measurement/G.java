package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

public final class G extends C0631x implements L {

    /* renamed from: g  reason: collision with root package name */
    public final AtomicReference f13240g = new AtomicReference();

    /* renamed from: h  reason: collision with root package name */
    public boolean f13241h;

    public G() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    public static final Object g(Bundle bundle, Class cls) {
        Object obj;
        if (bundle == null || (obj = bundle.get("r")) == null) {
            return null;
        }
        return cls.cast(obj);
    }

    public final boolean d(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            return false;
        }
        C0636y.d(parcel);
        p((Bundle) C0636y.a(parcel, Bundle.CREATOR));
        parcel2.writeNoException();
        return true;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:5|6|8|9|10) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x000d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.Bundle e(long r3) {
        /*
            r2 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r2.f13240g
            monitor-enter(r0)
            boolean r1 = r2.f13241h     // Catch:{ all -> 0x000b }
            if (r1 != 0) goto L_0x0010
            r0.wait(r3)     // Catch:{ InterruptedException -> 0x000d }
            goto L_0x0010
        L_0x000b:
            r3 = move-exception
            goto L_0x001a
        L_0x000d:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            r3 = 0
            return r3
        L_0x0010:
            java.util.concurrent.atomic.AtomicReference r3 = r2.f13240g     // Catch:{ all -> 0x000b }
            java.lang.Object r3 = r3.get()     // Catch:{ all -> 0x000b }
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch:{ all -> 0x000b }
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return r3
        L_0x001a:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.G.e(long):android.os.Bundle");
    }

    public final void p(Bundle bundle) {
        AtomicReference atomicReference = this.f13240g;
        synchronized (atomicReference) {
            try {
                atomicReference.set(bundle);
                this.f13241h = true;
                this.f13240g.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
