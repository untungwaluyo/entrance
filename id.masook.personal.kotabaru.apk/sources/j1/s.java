package J1;

import H1.e;
import H1.h;
import d2.c;
import d2.f;
import java.security.MessageDigest;

public final class s implements e {

    /* renamed from: b  reason: collision with root package name */
    public final Object f3075b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3076c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3077d;

    /* renamed from: e  reason: collision with root package name */
    public final Class f3078e;

    /* renamed from: f  reason: collision with root package name */
    public final Class f3079f;

    /* renamed from: g  reason: collision with root package name */
    public final e f3080g;

    /* renamed from: h  reason: collision with root package name */
    public final c f3081h;

    /* renamed from: i  reason: collision with root package name */
    public final h f3082i;
    public int j;

    public s(Object obj, e eVar, int i6, int i9, c cVar, Class cls, Class cls2, h hVar) {
        f.c(obj, "Argument must not be null");
        this.f3075b = obj;
        this.f3080g = eVar;
        this.f3076c = i6;
        this.f3077d = i9;
        f.c(cVar, "Argument must not be null");
        this.f3081h = cVar;
        f.c(cls, "Resource class must not be null");
        this.f3078e = cls;
        f.c(cls2, "Transcode class must not be null");
        this.f3079f = cls2;
        f.c(hVar, "Argument must not be null");
        this.f3082i = hVar;
    }

    public final void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (!this.f3075b.equals(sVar.f3075b) || !this.f3080g.equals(sVar.f3080g) || this.f3077d != sVar.f3077d || this.f3076c != sVar.f3076c || !this.f3081h.equals(sVar.f3081h) || !this.f3078e.equals(sVar.f3078e) || !this.f3079f.equals(sVar.f3079f) || !this.f3082i.equals(sVar.f3082i)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        if (this.j == 0) {
            int hashCode = this.f3075b.hashCode();
            this.j = hashCode;
            int hashCode2 = ((((this.f3080g.hashCode() + (hashCode * 31)) * 31) + this.f3076c) * 31) + this.f3077d;
            this.j = hashCode2;
            int hashCode3 = this.f3081h.hashCode() + (hashCode2 * 31);
            this.j = hashCode3;
            int hashCode4 = this.f3078e.hashCode() + (hashCode3 * 31);
            this.j = hashCode4;
            int hashCode5 = this.f3079f.hashCode() + (hashCode4 * 31);
            this.j = hashCode5;
            this.j = this.f3082i.f1880b.hashCode() + (hashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f3075b + ", width=" + this.f3076c + ", height=" + this.f3077d + ", resourceClass=" + this.f3078e + ", transcodeClass=" + this.f3079f + ", signature=" + this.f3080g + ", hashCode=" + this.j + ", transformations=" + this.f3081h + ", options=" + this.f3082i + '}';
    }
}
