package k4;

import android.support.v4.media.session.h;

public final class O {

    /* renamed from: a  reason: collision with root package name */
    public long f19975a;

    /* renamed from: b  reason: collision with root package name */
    public String f19976b;

    /* renamed from: c  reason: collision with root package name */
    public Q f19977c;

    /* renamed from: d  reason: collision with root package name */
    public C1330c0 f19978d;

    /* renamed from: e  reason: collision with root package name */
    public C1332d0 f19979e;

    /* renamed from: f  reason: collision with root package name */
    public C1340h0 f19980f;

    /* renamed from: g  reason: collision with root package name */
    public byte f19981g;

    public final P a() {
        String str;
        Q q5;
        C1330c0 c0Var;
        if (this.f19981g == 1 && (str = this.f19976b) != null && (q5 = this.f19977c) != null && (c0Var = this.f19978d) != null) {
            return new P(this.f19975a, str, q5, c0Var, this.f19979e, this.f19980f);
        }
        StringBuilder sb = new StringBuilder();
        if ((1 & this.f19981g) == 0) {
            sb.append(" timestamp");
        }
        if (this.f19976b == null) {
            sb.append(" type");
        }
        if (this.f19977c == null) {
            sb.append(" app");
        }
        if (this.f19978d == null) {
            sb.append(" device");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
