package k4;

import android.support.v4.media.session.h;

/* renamed from: k4.b0  reason: case insensitive filesystem */
public final class C1328b0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f20049a;

    /* renamed from: b  reason: collision with root package name */
    public int f20050b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f20051c;

    /* renamed from: d  reason: collision with root package name */
    public int f20052d;

    /* renamed from: e  reason: collision with root package name */
    public long f20053e;

    /* renamed from: f  reason: collision with root package name */
    public long f20054f;

    /* renamed from: g  reason: collision with root package name */
    public byte f20055g;

    public final C1330c0 a() {
        if (this.f20055g == 31) {
            return new C1330c0(this.f20049a, this.f20050b, this.f20051c, this.f20052d, this.f20053e, this.f20054f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f20055g & 1) == 0) {
            sb.append(" batteryVelocity");
        }
        if ((this.f20055g & 2) == 0) {
            sb.append(" proximityOn");
        }
        if ((this.f20055g & 4) == 0) {
            sb.append(" orientation");
        }
        if ((this.f20055g & 8) == 0) {
            sb.append(" ramUsed");
        }
        if ((this.f20055g & 16) == 0) {
            sb.append(" diskUsed");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
