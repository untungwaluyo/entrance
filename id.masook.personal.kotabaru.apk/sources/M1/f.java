package m1;

import android.net.NetworkRequest;
import c1.G;
import kotlin.jvm.internal.k;

public final class f {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f20520b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final NetworkRequest f20521a;

    static {
        k.e(G.c("NetworkRequestCompat"), "tagWithPrefix(\"NetworkRequestCompat\")");
    }

    public f(NetworkRequest networkRequest) {
        this.f20521a = networkRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof f) && k.a(this.f20521a, ((f) obj).f20521a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        NetworkRequest networkRequest = this.f20521a;
        if (networkRequest == null) {
            return 0;
        }
        return networkRequest.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f20521a + ')';
    }
}
