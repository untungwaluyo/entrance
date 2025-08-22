package k4;

import android.support.v4.media.session.h;

/* renamed from: k4.A  reason: case insensitive filesystem */
public final class C1322A {

    /* renamed from: a  reason: collision with root package name */
    public String f19878a;

    /* renamed from: b  reason: collision with root package name */
    public String f19879b;

    /* renamed from: c  reason: collision with root package name */
    public int f19880c;

    /* renamed from: d  reason: collision with root package name */
    public String f19881d;

    /* renamed from: e  reason: collision with root package name */
    public String f19882e;

    /* renamed from: f  reason: collision with root package name */
    public String f19883f;

    /* renamed from: g  reason: collision with root package name */
    public String f19884g;

    /* renamed from: h  reason: collision with root package name */
    public String f19885h;

    /* renamed from: i  reason: collision with root package name */
    public String f19886i;
    public J j;

    /* renamed from: k  reason: collision with root package name */
    public G f19887k;

    /* renamed from: l  reason: collision with root package name */
    public D f19888l;

    /* renamed from: m  reason: collision with root package name */
    public byte f19889m;

    public final C1323B a() {
        if (this.f19889m == 1 && this.f19878a != null && this.f19879b != null && this.f19881d != null && this.f19885h != null && this.f19886i != null) {
            return new C1323B(this.f19878a, this.f19879b, this.f19880c, this.f19881d, this.f19882e, this.f19883f, this.f19884g, this.f19885h, this.f19886i, this.j, this.f19887k, this.f19888l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f19878a == null) {
            sb.append(" sdkVersion");
        }
        if (this.f19879b == null) {
            sb.append(" gmpAppId");
        }
        if ((1 & this.f19889m) == 0) {
            sb.append(" platform");
        }
        if (this.f19881d == null) {
            sb.append(" installationUuid");
        }
        if (this.f19885h == null) {
            sb.append(" buildVersion");
        }
        if (this.f19886i == null) {
            sb.append(" displayVersion");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
