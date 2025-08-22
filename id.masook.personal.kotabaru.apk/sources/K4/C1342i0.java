package k4;

import android.support.v4.media.session.h;

/* renamed from: k4.i0  reason: case insensitive filesystem */
public final class C1342i0 {

    /* renamed from: a  reason: collision with root package name */
    public int f20114a;

    /* renamed from: b  reason: collision with root package name */
    public String f20115b;

    /* renamed from: c  reason: collision with root package name */
    public String f20116c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f20117d;

    /* renamed from: e  reason: collision with root package name */
    public byte f20118e;

    public final C1344j0 a() {
        String str;
        String str2;
        if (this.f20118e == 3 && (str = this.f20115b) != null && (str2 = this.f20116c) != null) {
            return new C1344j0(this.f20114a, str, str2, this.f20117d);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f20118e & 1) == 0) {
            sb.append(" platform");
        }
        if (this.f20115b == null) {
            sb.append(" version");
        }
        if (this.f20116c == null) {
            sb.append(" buildVersion");
        }
        if ((this.f20118e & 2) == 0) {
            sb.append(" jailbroken");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
