package l1;

import kotlin.jvm.internal.k;

/* renamed from: l1.d  reason: case insensitive filesystem */
public final class C1391d {

    /* renamed from: a  reason: collision with root package name */
    public final String f20353a;

    /* renamed from: b  reason: collision with root package name */
    public final Long f20354b;

    public C1391d(String str, Long l5) {
        this.f20353a = str;
        this.f20354b = l5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1391d)) {
            return false;
        }
        C1391d dVar = (C1391d) obj;
        if (k.a(this.f20353a, dVar.f20353a) && k.a(this.f20354b, dVar.f20354b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f20353a.hashCode() * 31;
        Long l5 = this.f20354b;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        return hashCode + i6;
    }

    public final String toString() {
        return "Preference(key=" + this.f20353a + ", value=" + this.f20354b + ')';
    }
}
