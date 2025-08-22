package l1;

import c1.C0432a;
import c1.C0436e;
import c1.C0443l;
import c1.I;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final String f20367a;

    /* renamed from: b  reason: collision with root package name */
    public final I f20368b;

    /* renamed from: c  reason: collision with root package name */
    public final C0443l f20369c;

    /* renamed from: d  reason: collision with root package name */
    public final long f20370d;

    /* renamed from: e  reason: collision with root package name */
    public final long f20371e;

    /* renamed from: f  reason: collision with root package name */
    public final long f20372f;

    /* renamed from: g  reason: collision with root package name */
    public final C0436e f20373g;

    /* renamed from: h  reason: collision with root package name */
    public final int f20374h;

    /* renamed from: i  reason: collision with root package name */
    public final C0432a f20375i;
    public final long j;

    /* renamed from: k  reason: collision with root package name */
    public final long f20376k;

    /* renamed from: l  reason: collision with root package name */
    public final int f20377l;

    /* renamed from: m  reason: collision with root package name */
    public final int f20378m;

    /* renamed from: n  reason: collision with root package name */
    public final long f20379n;

    /* renamed from: o  reason: collision with root package name */
    public final int f20380o;

    /* renamed from: p  reason: collision with root package name */
    public final ArrayList f20381p;

    /* renamed from: q  reason: collision with root package name */
    public final ArrayList f20382q;

    public p(String str, I i6, C0443l lVar, long j5, long j9, long j10, C0436e eVar, int i9, C0432a aVar, long j11, long j12, int i10, int i11, long j13, int i12, ArrayList arrayList, ArrayList arrayList2) {
        C0432a aVar2 = aVar;
        ArrayList arrayList3 = arrayList;
        ArrayList arrayList4 = arrayList2;
        k.f(str, "id");
        k.f(i6, "state");
        k.f(lVar, "output");
        k.f(aVar2, "backoffPolicy");
        k.f(arrayList3, "tags");
        k.f(arrayList4, "progress");
        this.f20367a = str;
        this.f20368b = i6;
        this.f20369c = lVar;
        this.f20370d = j5;
        this.f20371e = j9;
        this.f20372f = j10;
        this.f20373g = eVar;
        this.f20374h = i9;
        this.f20375i = aVar2;
        this.j = j11;
        this.f20376k = j12;
        this.f20377l = i10;
        this.f20378m = i11;
        this.f20379n = j13;
        this.f20380o = i12;
        this.f20381p = arrayList3;
        this.f20382q = arrayList4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (k.a(this.f20367a, pVar.f20367a) && this.f20368b == pVar.f20368b && k.a(this.f20369c, pVar.f20369c) && this.f20370d == pVar.f20370d && this.f20371e == pVar.f20371e && this.f20372f == pVar.f20372f && this.f20373g.equals(pVar.f20373g) && this.f20374h == pVar.f20374h && this.f20375i == pVar.f20375i && this.j == pVar.j && this.f20376k == pVar.f20376k && this.f20377l == pVar.f20377l && this.f20378m == pVar.f20378m && this.f20379n == pVar.f20379n && this.f20380o == pVar.f20380o && k.a(this.f20381p, pVar.f20381p) && k.a(this.f20382q, pVar.f20382q)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f20368b.hashCode();
        int hashCode2 = this.f20369c.hashCode();
        long j5 = this.f20370d;
        long j9 = this.f20371e;
        long j10 = this.f20372f;
        int hashCode3 = this.f20373g.hashCode();
        int hashCode4 = this.f20375i.hashCode();
        long j11 = this.j;
        long j12 = this.f20376k;
        long j13 = this.f20379n;
        int hashCode5 = this.f20381p.hashCode();
        return this.f20382q.hashCode() + ((hashCode5 + ((((((((((((((hashCode4 + ((((hashCode3 + ((((((((hashCode2 + ((hashCode + (this.f20367a.hashCode() * 31)) * 31)) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31) + this.f20374h) * 31)) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31) + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f20377l) * 31) + this.f20378m) * 31) + ((int) (j13 ^ (j13 >>> 32)))) * 31) + this.f20380o) * 31)) * 31);
    }

    public final String toString() {
        return "WorkInfoPojo(id=" + this.f20367a + ", state=" + this.f20368b + ", output=" + this.f20369c + ", initialDelay=" + this.f20370d + ", intervalDuration=" + this.f20371e + ", flexDuration=" + this.f20372f + ", constraints=" + this.f20373g + ", runAttemptCount=" + this.f20374h + ", backoffPolicy=" + this.f20375i + ", backoffDelayDuration=" + this.j + ", lastEnqueueTime=" + this.f20376k + ", periodCount=" + this.f20377l + ", generation=" + this.f20378m + ", nextScheduleTimeOverride=" + this.f20379n + ", stopReason=" + this.f20380o + ", tags=" + this.f20381p + ", progress=" + this.f20382q + ')';
    }
}
