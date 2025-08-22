package k4;

import A1.c;
import java.util.List;

public final class J extends N0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f19940a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19941b;

    /* renamed from: c  reason: collision with root package name */
    public final String f19942c;

    /* renamed from: d  reason: collision with root package name */
    public final long f19943d;

    /* renamed from: e  reason: collision with root package name */
    public final Long f19944e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f19945f;

    /* renamed from: g  reason: collision with root package name */
    public final K f19946g;

    /* renamed from: h  reason: collision with root package name */
    public final C1346k0 f19947h;

    /* renamed from: i  reason: collision with root package name */
    public final C1344j0 f19948i;
    public final N j;

    /* renamed from: k  reason: collision with root package name */
    public final List f19949k;

    /* renamed from: l  reason: collision with root package name */
    public final int f19950l;

    public J(String str, String str2, String str3, long j5, Long l5, boolean z9, K k2, C1346k0 k0Var, C1344j0 j0Var, N n5, List list, int i6) {
        this.f19940a = str;
        this.f19941b = str2;
        this.f19942c = str3;
        this.f19943d = j5;
        this.f19944e = l5;
        this.f19945f = z9;
        this.f19946g = k2;
        this.f19947h = k0Var;
        this.f19948i = j0Var;
        this.j = n5;
        this.f19949k = list;
        this.f19950l = i6;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [k4.I, java.lang.Object] */
    public final I a() {
        ? obj = new Object();
        obj.f19928a = this.f19940a;
        obj.f19929b = this.f19941b;
        obj.f19930c = this.f19942c;
        obj.f19931d = this.f19943d;
        obj.f19932e = this.f19944e;
        obj.f19933f = this.f19945f;
        obj.f19934g = this.f19946g;
        obj.f19935h = this.f19947h;
        obj.f19936i = this.f19948i;
        obj.j = this.j;
        obj.f19937k = this.f19949k;
        obj.f19938l = this.f19950l;
        obj.f19939m = 7;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof N0)) {
            return false;
        }
        J j5 = (J) ((N0) obj);
        if (this.f19940a.equals(j5.f19940a)) {
            if (this.f19941b.equals(j5.f19941b)) {
                String str = j5.f19942c;
                String str2 = this.f19942c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.f19943d == j5.f19943d) {
                        Long l5 = j5.f19944e;
                        Long l7 = this.f19944e;
                        if (l7 != null ? l7.equals(l5) : l5 == null) {
                            if (this.f19945f == j5.f19945f && this.f19946g.equals(j5.f19946g)) {
                                C1346k0 k0Var = j5.f19947h;
                                C1346k0 k0Var2 = this.f19947h;
                                if (k0Var2 != null ? k0Var2.equals(k0Var) : k0Var == null) {
                                    C1344j0 j0Var = j5.f19948i;
                                    C1344j0 j0Var2 = this.f19948i;
                                    if (j0Var2 != null ? j0Var2.equals(j0Var) : j0Var == null) {
                                        N n5 = j5.j;
                                        N n9 = this.j;
                                        if (n9 != null ? n9.equals(n5) : n5 == null) {
                                            List list = j5.f19949k;
                                            List list2 = this.f19949k;
                                            if (list2 != null ? list2.equals(list) : list == null) {
                                                if (this.f19950l == j5.f19950l) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int hashCode = (((this.f19940a.hashCode() ^ 1000003) * 1000003) ^ this.f19941b.hashCode()) * 1000003;
        int i14 = 0;
        String str = this.f19942c;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        long j5 = this.f19943d;
        int i15 = (((hashCode ^ i6) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        Long l5 = this.f19944e;
        if (l5 == null) {
            i9 = 0;
        } else {
            i9 = l5.hashCode();
        }
        int i16 = (i15 ^ i9) * 1000003;
        if (this.f19945f) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int hashCode2 = (((i16 ^ i10) * 1000003) ^ this.f19946g.hashCode()) * 1000003;
        C1346k0 k0Var = this.f19947h;
        if (k0Var == null) {
            i11 = 0;
        } else {
            i11 = k0Var.hashCode();
        }
        int i17 = (hashCode2 ^ i11) * 1000003;
        C1344j0 j0Var = this.f19948i;
        if (j0Var == null) {
            i12 = 0;
        } else {
            i12 = j0Var.hashCode();
        }
        int i18 = (i17 ^ i12) * 1000003;
        N n5 = this.j;
        if (n5 == null) {
            i13 = 0;
        } else {
            i13 = n5.hashCode();
        }
        int i19 = (i18 ^ i13) * 1000003;
        List list = this.f19949k;
        if (list != null) {
            i14 = list.hashCode();
        }
        return ((i19 ^ i14) * 1000003) ^ this.f19950l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.f19940a);
        sb.append(", identifier=");
        sb.append(this.f19941b);
        sb.append(", appQualitySessionId=");
        sb.append(this.f19942c);
        sb.append(", startedAt=");
        sb.append(this.f19943d);
        sb.append(", endedAt=");
        sb.append(this.f19944e);
        sb.append(", crashed=");
        sb.append(this.f19945f);
        sb.append(", app=");
        sb.append(this.f19946g);
        sb.append(", user=");
        sb.append(this.f19947h);
        sb.append(", os=");
        sb.append(this.f19948i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.f19949k);
        sb.append(", generatorType=");
        return c.l(sb, this.f19950l, "}");
    }
}
