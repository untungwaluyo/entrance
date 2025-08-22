package c1;

import java.util.HashSet;
import java.util.UUID;
import kotlin.jvm.internal.k;

public final class J {

    /* renamed from: a  reason: collision with root package name */
    public final UUID f8981a;

    /* renamed from: b  reason: collision with root package name */
    public final I f8982b;

    /* renamed from: c  reason: collision with root package name */
    public final HashSet f8983c;

    /* renamed from: d  reason: collision with root package name */
    public final C0443l f8984d;

    /* renamed from: e  reason: collision with root package name */
    public final C0443l f8985e;

    /* renamed from: f  reason: collision with root package name */
    public final int f8986f;

    /* renamed from: g  reason: collision with root package name */
    public final int f8987g;

    /* renamed from: h  reason: collision with root package name */
    public final C0436e f8988h;

    /* renamed from: i  reason: collision with root package name */
    public final long f8989i;
    public final H j;

    /* renamed from: k  reason: collision with root package name */
    public final long f8990k;

    /* renamed from: l  reason: collision with root package name */
    public final int f8991l;

    public J(UUID uuid, I i6, HashSet hashSet, C0443l lVar, C0443l lVar2, int i9, int i10, C0436e eVar, long j5, H h5, long j9, int i11) {
        k.f(i6, "state");
        k.f(lVar, "outputData");
        k.f(lVar2, "progress");
        this.f8981a = uuid;
        this.f8982b = i6;
        this.f8983c = hashSet;
        this.f8984d = lVar;
        this.f8985e = lVar2;
        this.f8986f = i9;
        this.f8987g = i10;
        this.f8988h = eVar;
        this.f8989i = j5;
        this.j = h5;
        this.f8990k = j9;
        this.f8991l = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!J.class.equals(obj.getClass())) {
            return false;
        }
        J j5 = (J) obj;
        if (this.f8986f == j5.f8986f && this.f8987g == j5.f8987g && this.f8981a.equals(j5.f8981a) && this.f8982b == j5.f8982b && k.a(this.f8984d, j5.f8984d) && this.f8988h.equals(j5.f8988h) && this.f8989i == j5.f8989i && k.a(this.j, j5.j) && this.f8990k == j5.f8990k && this.f8991l == j5.f8991l && this.f8983c.equals(j5.f8983c)) {
            return k.a(this.f8985e, j5.f8985e);
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f8982b.hashCode();
        int hashCode2 = this.f8984d.hashCode();
        int hashCode3 = this.f8983c.hashCode();
        int hashCode4 = this.f8985e.hashCode();
        int hashCode5 = this.f8988h.hashCode();
        long j5 = this.f8989i;
        int hashCode6 = (((hashCode5 + ((((((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f8981a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f8986f) * 31) + this.f8987g) * 31)) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        H h5 = this.j;
        if (h5 != null) {
            i6 = h5.hashCode();
        } else {
            i6 = 0;
        }
        long j9 = this.f8990k;
        return ((((hashCode6 + i6) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f8991l;
    }

    public final String toString() {
        return "WorkInfo{id='" + this.f8981a + "', state=" + this.f8982b + ", outputData=" + this.f8984d + ", tags=" + this.f8983c + ", progress=" + this.f8985e + ", runAttemptCount=" + this.f8986f + ", generation=" + this.f8987g + ", constraints=" + this.f8988h + ", initialDelayMillis=" + this.f8989i + ", periodicityInfo=" + this.j + ", nextScheduleTimeMillis=" + this.f8990k + "}, stopReason=" + this.f8991l;
    }
}
