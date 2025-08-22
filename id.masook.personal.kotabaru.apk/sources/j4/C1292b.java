package j4;

import android.support.v4.media.session.h;

/* renamed from: j4.b  reason: case insensitive filesystem */
public final class C1292b extends m {

    /* renamed from: b  reason: collision with root package name */
    public final String f19672b;

    /* renamed from: c  reason: collision with root package name */
    public final String f19673c;

    /* renamed from: d  reason: collision with root package name */
    public final String f19674d;

    /* renamed from: e  reason: collision with root package name */
    public final String f19675e;

    /* renamed from: f  reason: collision with root package name */
    public final long f19676f;

    public C1292b(String str, String str2, String str3, String str4, long j) {
        if (str != null) {
            this.f19672b = str;
            if (str2 != null) {
                this.f19673c = str2;
                if (str3 != null) {
                    this.f19674d = str3;
                    if (str4 != null) {
                        this.f19675e = str4;
                        this.f19676f = j;
                        return;
                    }
                    throw new NullPointerException("Null variantId");
                }
                throw new NullPointerException("Null parameterValue");
            }
            throw new NullPointerException("Null parameterKey");
        }
        throw new NullPointerException("Null rolloutId");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f19672b.equals(((C1292b) mVar).f19672b)) {
            C1292b bVar = (C1292b) mVar;
            if (!this.f19673c.equals(bVar.f19673c) || !this.f19674d.equals(bVar.f19674d) || !this.f19675e.equals(bVar.f19675e) || this.f19676f != bVar.f19676f) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f19676f;
        return ((((((((this.f19672b.hashCode() ^ 1000003) * 1000003) ^ this.f19673c.hashCode()) * 1000003) ^ this.f19674d.hashCode()) * 1000003) ^ this.f19675e.hashCode()) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.f19672b);
        sb.append(", parameterKey=");
        sb.append(this.f19673c);
        sb.append(", parameterValue=");
        sb.append(this.f19674d);
        sb.append(", variantId=");
        sb.append(this.f19675e);
        sb.append(", templateVersion=");
        return h.p(sb, this.f19676f, "}");
    }
}
