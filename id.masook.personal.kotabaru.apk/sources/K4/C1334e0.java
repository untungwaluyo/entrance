package k4;

import android.support.v4.media.session.h;

/* renamed from: k4.e0  reason: case insensitive filesystem */
public final class C1334e0 {

    /* renamed from: a  reason: collision with root package name */
    public C1338g0 f20081a;

    /* renamed from: b  reason: collision with root package name */
    public String f20082b;

    /* renamed from: c  reason: collision with root package name */
    public String f20083c;

    /* renamed from: d  reason: collision with root package name */
    public long f20084d;

    /* renamed from: e  reason: collision with root package name */
    public byte f20085e;

    public final C1336f0 a() {
        C1338g0 g0Var;
        String str;
        String str2;
        if (this.f20085e == 1 && (g0Var = this.f20081a) != null && (str = this.f20082b) != null && (str2 = this.f20083c) != null) {
            return new C1336f0(g0Var, str, str2, this.f20084d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f20081a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.f20082b == null) {
            sb.append(" parameterKey");
        }
        if (this.f20083c == null) {
            sb.append(" parameterValue");
        }
        if ((1 & this.f20085e) == 0) {
            sb.append(" templateVersion");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }
}
