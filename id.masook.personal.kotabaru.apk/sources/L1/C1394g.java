package l1;

import android.support.v4.media.session.h;
import kotlin.jvm.internal.k;

/* renamed from: l1.g  reason: case insensitive filesystem */
public final class C1394g {

    /* renamed from: a  reason: collision with root package name */
    public final String f20357a;

    /* renamed from: b  reason: collision with root package name */
    public final int f20358b;

    /* renamed from: c  reason: collision with root package name */
    public final int f20359c;

    public C1394g(String str, int i6, int i9) {
        k.f(str, "workSpecId");
        this.f20357a = str;
        this.f20358b = i6;
        this.f20359c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1394g)) {
            return false;
        }
        C1394g gVar = (C1394g) obj;
        if (k.a(this.f20357a, gVar.f20357a) && this.f20358b == gVar.f20358b && this.f20359c == gVar.f20359c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f20357a.hashCode() * 31) + this.f20358b) * 31) + this.f20359c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.f20357a);
        sb.append(", generation=");
        sb.append(this.f20358b);
        sb.append(", systemId=");
        return h.o(sb, this.f20359c, ')');
    }
}
