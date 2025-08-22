package l1;

import android.support.v4.media.session.h;
import kotlin.jvm.internal.k;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final String f20361a;

    /* renamed from: b  reason: collision with root package name */
    public final int f20362b;

    public j(String str, int i6) {
        k.f(str, "workSpecId");
        this.f20361a = str;
        this.f20362b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (k.a(this.f20361a, jVar.f20361a) && this.f20362b == jVar.f20362b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f20361a.hashCode() * 31) + this.f20362b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb.append(this.f20361a);
        sb.append(", generation=");
        return h.o(sb, this.f20362b, ')');
    }
}
