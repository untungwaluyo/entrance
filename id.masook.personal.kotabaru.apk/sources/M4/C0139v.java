package M4;

import kotlin.jvm.internal.k;

/* renamed from: M4.v  reason: case insensitive filesystem */
public final class C0139v {

    /* renamed from: a  reason: collision with root package name */
    public final String f4113a;

    public C0139v(String str) {
        this.f4113a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0139v) && k.a(this.f4113a, ((C0139v) obj).f4113a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f4113a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return "FirebaseSessionsData(sessionId=" + this.f4113a + ')';
    }
}
