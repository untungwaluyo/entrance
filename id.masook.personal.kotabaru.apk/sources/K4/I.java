package k4;

import android.support.v4.media.session.h;
import java.util.List;

public final class I {

    /* renamed from: a  reason: collision with root package name */
    public String f19928a;

    /* renamed from: b  reason: collision with root package name */
    public String f19929b;

    /* renamed from: c  reason: collision with root package name */
    public String f19930c;

    /* renamed from: d  reason: collision with root package name */
    public long f19931d;

    /* renamed from: e  reason: collision with root package name */
    public Long f19932e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f19933f;

    /* renamed from: g  reason: collision with root package name */
    public K f19934g;

    /* renamed from: h  reason: collision with root package name */
    public C1346k0 f19935h;

    /* renamed from: i  reason: collision with root package name */
    public C1344j0 f19936i;
    public N j;

    /* renamed from: k  reason: collision with root package name */
    public List f19937k;

    /* renamed from: l  reason: collision with root package name */
    public int f19938l;

    /* renamed from: m  reason: collision with root package name */
    public byte f19939m;

    public final J a() {
        String str;
        String str2;
        K k2;
        if (this.f19939m == 7 && (str = this.f19928a) != null && (str2 = this.f19929b) != null && (k2 = this.f19934g) != null) {
            return new J(str, str2, this.f19930c, this.f19931d, this.f19932e, this.f19933f, k2, this.f19935h, this.f19936i, this.j, this.f19937k, this.f19938l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f19928a == null) {
            sb.append(" generator");
        }
        if (this.f19929b == null) {
            sb.append(" identifier");
        }
        if ((this.f19939m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.f19939m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.f19934g == null) {
            sb.append(" app");
        }
        if ((this.f19939m & 4) == 0) {
            sb.append(" generatorType");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
