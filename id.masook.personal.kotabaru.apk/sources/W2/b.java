package w2;

import p2.h;
import p2.i;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final long f23890a;

    /* renamed from: b  reason: collision with root package name */
    public final i f23891b;

    /* renamed from: c  reason: collision with root package name */
    public final h f23892c;

    public b(long j, i iVar, h hVar) {
        this.f23890a = j;
        this.f23891b = iVar;
        this.f23892c = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f23890a != bVar.f23890a || !this.f23891b.equals(bVar.f23891b) || !this.f23892c.equals(bVar.f23892c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.f23890a;
        return this.f23892c.hashCode() ^ ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f23891b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f23890a + ", transportContext=" + this.f23891b + ", event=" + this.f23892c + "}";
    }
}
