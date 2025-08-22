package io.sentry.internal.gestures;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import k4.u0;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f18997a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18998b;

    /* renamed from: c  reason: collision with root package name */
    public final String f18999c;

    /* renamed from: d  reason: collision with root package name */
    public final String f19000d = "old_view_system";

    public b(View view, String str, String str2) {
        this.f18997a = new WeakReference(view);
        this.f18998b = str;
        this.f18999c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (!u0.d(this.f18998b, bVar.f18998b) || !u0.d(this.f18999c, bVar.f18999c) || !u0.d((Object) null, (Object) null)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18997a, this.f18999c, null});
    }
}
