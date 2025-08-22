package k4;

import android.support.v4.media.session.h;

public final class X {

    /* renamed from: a  reason: collision with root package name */
    public long f20016a;

    /* renamed from: b  reason: collision with root package name */
    public String f20017b;

    /* renamed from: c  reason: collision with root package name */
    public String f20018c;

    /* renamed from: d  reason: collision with root package name */
    public long f20019d;

    /* renamed from: e  reason: collision with root package name */
    public int f20020e;

    /* renamed from: f  reason: collision with root package name */
    public byte f20021f;

    public final Y a() {
        String str;
        if (this.f20021f == 7 && (str = this.f20017b) != null) {
            return new Y(this.f20016a, str, this.f20018c, this.f20019d, this.f20020e);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f20021f & 1) == 0) {
            sb.append(" pc");
        }
        if (this.f20017b == null) {
            sb.append(" symbol");
        }
        if ((this.f20021f & 2) == 0) {
            sb.append(" offset");
        }
        if ((this.f20021f & 4) == 0) {
            sb.append(" importance");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
