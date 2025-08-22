package k4;

import android.support.v4.media.session.h;

public final class Z {

    /* renamed from: a  reason: collision with root package name */
    public String f20027a;

    /* renamed from: b  reason: collision with root package name */
    public int f20028b;

    /* renamed from: c  reason: collision with root package name */
    public int f20029c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f20030d;

    /* renamed from: e  reason: collision with root package name */
    public byte f20031e;

    public final C1326a0 a() {
        String str;
        if (this.f20031e == 7 && (str = this.f20027a) != null) {
            return new C1326a0(str, this.f20028b, this.f20029c, this.f20030d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f20027a == null) {
            sb.append(" processName");
        }
        if ((this.f20031e & 1) == 0) {
            sb.append(" pid");
        }
        if ((this.f20031e & 2) == 0) {
            sb.append(" importance");
        }
        if ((this.f20031e & 4) == 0) {
            sb.append(" defaultProcess");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
