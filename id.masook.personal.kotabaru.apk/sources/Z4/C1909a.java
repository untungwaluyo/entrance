package z4;

import java.util.ArrayList;

/* renamed from: z4.a  reason: case insensitive filesystem */
public final class C1909a {

    /* renamed from: a  reason: collision with root package name */
    public final String f24672a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f24673b;

    public C1909a(String str, ArrayList arrayList) {
        if (str != null) {
            this.f24672a = str;
            this.f24673b = arrayList;
            return;
        }
        throw new NullPointerException("Null userAgent");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1909a)) {
            return false;
        }
        C1909a aVar = (C1909a) obj;
        if (!this.f24672a.equals(aVar.f24672a) || !this.f24673b.equals(aVar.f24673b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f24672a.hashCode() ^ 1000003) * 1000003) ^ this.f24673b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f24672a + ", usedDates=" + this.f24673b + "}";
    }
}
