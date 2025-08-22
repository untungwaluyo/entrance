package q8;

import I8.B;
import I8.G;
import R8.C0184u;
import a.C0252a;
import d8.k;
import r8.C1681c;
import s8.d;

/* renamed from: q8.c  reason: case insensitive filesystem */
public final class C1637c extends C1632P {

    /* renamed from: a  reason: collision with root package name */
    public final d f22521a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22522b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22523c;

    /* renamed from: d  reason: collision with root package name */
    public final B f22524d;

    public C1637c(d dVar, String str, String str2) {
        this.f22521a = dVar;
        this.f22522b = str;
        this.f22523c = str2;
        this.f22524d = com.bumptech.glide.d.b(new C0184u((G) dVar.f23293c.get(1), this));
    }

    public final long contentLength() {
        String str = this.f22523c;
        if (str == null) {
            return -1;
        }
        byte[] bArr = C1681c.f22883a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final C1659y contentType() {
        String str = this.f22522b;
        if (str == null) {
            return null;
        }
        k kVar = C1659y.f22632e;
        return C0252a.v(str);
    }

    public final I8.k source() {
        return this.f22524d;
    }
}
