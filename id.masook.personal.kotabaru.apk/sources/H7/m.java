package H7;

import kotlin.jvm.internal.k;

public final class m implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final int f2053a;

    public /* synthetic */ m(int i6) {
        this.f2053a = i6;
    }

    public final int compareTo(Object obj) {
        return k.i(this.f2053a ^ Integer.MIN_VALUE, ((m) obj).f2053a ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof m) && this.f2053a == ((m) obj).f2053a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2053a;
    }

    public final String toString() {
        return String.valueOf(((long) this.f2053a) & 4294967295L);
    }
}
