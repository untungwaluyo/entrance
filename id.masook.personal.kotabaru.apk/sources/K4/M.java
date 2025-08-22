package k4;

import android.support.v4.media.session.h;

public final class M {

    /* renamed from: a  reason: collision with root package name */
    public int f19957a;

    /* renamed from: b  reason: collision with root package name */
    public String f19958b;

    /* renamed from: c  reason: collision with root package name */
    public int f19959c;

    /* renamed from: d  reason: collision with root package name */
    public long f19960d;

    /* renamed from: e  reason: collision with root package name */
    public long f19961e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f19962f;

    /* renamed from: g  reason: collision with root package name */
    public int f19963g;

    /* renamed from: h  reason: collision with root package name */
    public String f19964h;

    /* renamed from: i  reason: collision with root package name */
    public String f19965i;
    public byte j;

    public final N a() {
        String str;
        String str2;
        String str3;
        if (this.j == 63 && (str = this.f19958b) != null && (str2 = this.f19964h) != null && (str3 = this.f19965i) != null) {
            return new N(this.f19957a, str, this.f19959c, this.f19960d, this.f19961e, this.f19962f, this.f19963g, str2, str3);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.j & 1) == 0) {
            sb.append(" arch");
        }
        if (this.f19958b == null) {
            sb.append(" model");
        }
        if ((this.j & 2) == 0) {
            sb.append(" cores");
        }
        if ((this.j & 4) == 0) {
            sb.append(" ram");
        }
        if ((this.j & 8) == 0) {
            sb.append(" diskSpace");
        }
        if ((this.j & 16) == 0) {
            sb.append(" simulator");
        }
        if ((this.j & 32) == 0) {
            sb.append(" state");
        }
        if (this.f19964h == null) {
            sb.append(" manufacturer");
        }
        if (this.f19965i == null) {
            sb.append(" modelClass");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
