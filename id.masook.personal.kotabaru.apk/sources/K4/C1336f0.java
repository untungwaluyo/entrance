package k4;

import android.support.v4.media.session.h;

/* renamed from: k4.f0  reason: case insensitive filesystem */
public final class C1336f0 extends I0 {

    /* renamed from: a  reason: collision with root package name */
    public final C1338g0 f20089a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20090b;

    /* renamed from: c  reason: collision with root package name */
    public final String f20091c;

    /* renamed from: d  reason: collision with root package name */
    public final long f20092d;

    public C1336f0(C1338g0 g0Var, String str, String str2, long j) {
        this.f20089a = g0Var;
        this.f20090b = str;
        this.f20091c = str2;
        this.f20092d = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof I0)) {
            return false;
        }
        C1336f0 f0Var = (C1336f0) ((I0) obj);
        if (this.f20089a.equals(f0Var.f20089a)) {
            if (!this.f20090b.equals(f0Var.f20090b) || !this.f20091c.equals(f0Var.f20091c) || this.f20092d != f0Var.f20092d) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f20092d;
        return ((((((this.f20089a.hashCode() ^ 1000003) * 1000003) ^ this.f20090b.hashCode()) * 1000003) ^ this.f20091c.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb.append(this.f20089a);
        sb.append(", parameterKey=");
        sb.append(this.f20090b);
        sb.append(", parameterValue=");
        sb.append(this.f20091c);
        sb.append(", templateVersion=");
        return h.p(sb, this.f20092d, "}");
    }
}
