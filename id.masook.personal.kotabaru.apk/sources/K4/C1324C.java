package k4;

import android.support.v4.media.session.h;
import java.util.List;

/* renamed from: k4.C  reason: case insensitive filesystem */
public final class C1324C {

    /* renamed from: a  reason: collision with root package name */
    public int f19901a;

    /* renamed from: b  reason: collision with root package name */
    public String f19902b;

    /* renamed from: c  reason: collision with root package name */
    public int f19903c;

    /* renamed from: d  reason: collision with root package name */
    public int f19904d;

    /* renamed from: e  reason: collision with root package name */
    public long f19905e;

    /* renamed from: f  reason: collision with root package name */
    public long f19906f;

    /* renamed from: g  reason: collision with root package name */
    public long f19907g;

    /* renamed from: h  reason: collision with root package name */
    public String f19908h;

    /* renamed from: i  reason: collision with root package name */
    public List f19909i;
    public byte j;

    public final D a() {
        String str;
        if (this.j == 63 && (str = this.f19902b) != null) {
            return new D(this.f19901a, str, this.f19903c, this.f19904d, this.f19905e, this.f19906f, this.f19907g, this.f19908h, this.f19909i);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.j & 1) == 0) {
            sb.append(" pid");
        }
        if (this.f19902b == null) {
            sb.append(" processName");
        }
        if ((this.j & 2) == 0) {
            sb.append(" reasonCode");
        }
        if ((this.j & 4) == 0) {
            sb.append(" importance");
        }
        if ((this.j & 8) == 0) {
            sb.append(" pss");
        }
        if ((this.j & 16) == 0) {
            sb.append(" rss");
        }
        if ((this.j & 32) == 0) {
            sb.append(" timestamp");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
