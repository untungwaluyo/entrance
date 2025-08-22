package h4;

import kotlin.jvm.internal.k;

public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final String f17021a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17022b;

    public x(String str, String str2) {
        this.f17021a = str;
        this.f17022b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (k.a(this.f17021a, xVar.f17021a) && k.a(this.f17022b, xVar.f17022b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        String str = this.f17021a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i10 = i6 * 31;
        String str2 = this.f17022b;
        if (str2 != null) {
            i9 = str2.hashCode();
        }
        return i10 + i9;
    }

    public final String toString() {
        return "FirebaseInstallationId(fid=" + this.f17021a + ", authToken=" + this.f17022b + ')';
    }
}
