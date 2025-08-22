package q2;

import android.support.v4.media.session.h;
import z.e;

/* renamed from: q2.a  reason: case insensitive filesystem */
public final class C1604a {

    /* renamed from: a  reason: collision with root package name */
    public final int f22320a;

    /* renamed from: b  reason: collision with root package name */
    public final long f22321b;

    public C1604a(int i6, long j) {
        if (i6 != 0) {
            this.f22320a = i6;
            this.f22321b = j;
            return;
        }
        throw new NullPointerException("Null status");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1604a)) {
            return false;
        }
        C1604a aVar = (C1604a) obj;
        if (!e.a(this.f22320a, aVar.f22320a) || this.f22321b != aVar.f22321b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.f22321b;
        return ((e.d(this.f22320a) ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i6 = this.f22320a;
        if (i6 == 1) {
            str = "OK";
        } else if (i6 == 2) {
            str = "TRANSIENT_ERROR";
        } else if (i6 == 3) {
            str = "FATAL_ERROR";
        } else if (i6 != 4) {
            str = "null";
        } else {
            str = "INVALID_PAYLOAD";
        }
        sb.append(str);
        sb.append(", nextRequestWaitMillis=");
        return h.p(sb, this.f22321b, "}");
    }
}
