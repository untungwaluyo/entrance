package J1;

import H1.e;
import H1.h;
import H1.l;
import K1.d;
import K1.f;
import d2.j;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

public final class B implements e {
    public static final j j = new j(50);

    /* renamed from: b  reason: collision with root package name */
    public final f f2948b;

    /* renamed from: c  reason: collision with root package name */
    public final e f2949c;

    /* renamed from: d  reason: collision with root package name */
    public final e f2950d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2951e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2952f;

    /* renamed from: g  reason: collision with root package name */
    public final Class f2953g;

    /* renamed from: h  reason: collision with root package name */
    public final h f2954h;

    /* renamed from: i  reason: collision with root package name */
    public final l f2955i;

    public B(f fVar, e eVar, e eVar2, int i6, int i9, l lVar, Class cls, h hVar) {
        this.f2948b = fVar;
        this.f2949c = eVar;
        this.f2950d = eVar2;
        this.f2951e = i6;
        this.f2952f = i9;
        this.f2955i = lVar;
        this.f2953g = cls;
        this.f2954h = hVar;
    }

    public final void a(MessageDigest messageDigest) {
        Object f9;
        f fVar = this.f2948b;
        Class<byte[]> cls = byte[].class;
        synchronized (fVar) {
            K1.e eVar = fVar.f3387b;
            K1.h hVar = (K1.h) ((ArrayDeque) eVar.f2148b).poll();
            if (hVar == null) {
                hVar = eVar.n();
            }
            d dVar = (d) hVar;
            dVar.f3383b = 8;
            dVar.f3384c = cls;
            f9 = fVar.f(dVar, cls);
        }
        byte[] bArr = (byte[]) f9;
        ByteBuffer.wrap(bArr).putInt(this.f2951e).putInt(this.f2952f).array();
        this.f2950d.a(messageDigest);
        this.f2949c.a(messageDigest);
        messageDigest.update(bArr);
        l lVar = this.f2955i;
        if (lVar != null) {
            lVar.a(messageDigest);
        }
        this.f2954h.a(messageDigest);
        j jVar = j;
        Class cls2 = this.f2953g;
        byte[] bArr2 = (byte[]) jVar.a(cls2);
        if (bArr2 == null) {
            bArr2 = cls2.getName().getBytes(e.f1874a);
            jVar.d(cls2, bArr2);
        }
        messageDigest.update(bArr2);
        this.f2948b.h(bArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r4 = (J1.B) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof J1.B
            r1 = 0
            if (r0 == 0) goto L_0x0046
            J1.B r4 = (J1.B) r4
            int r0 = r4.f2952f
            int r2 = r3.f2952f
            if (r2 != r0) goto L_0x0046
            int r0 = r3.f2951e
            int r2 = r4.f2951e
            if (r0 != r2) goto L_0x0046
            H1.l r0 = r3.f2955i
            H1.l r2 = r4.f2955i
            boolean r0 = d2.m.b(r0, r2)
            if (r0 == 0) goto L_0x0046
            java.lang.Class r0 = r3.f2953g
            java.lang.Class r2 = r4.f2953g
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0046
            H1.e r0 = r3.f2949c
            H1.e r2 = r4.f2949c
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0046
            H1.e r0 = r3.f2950d
            H1.e r2 = r4.f2950d
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0046
            H1.h r0 = r3.f2954h
            H1.h r4 = r4.f2954h
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0046
            r1 = 1
        L_0x0046:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: J1.B.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = ((((this.f2950d.hashCode() + (this.f2949c.hashCode() * 31)) * 31) + this.f2951e) * 31) + this.f2952f;
        l lVar = this.f2955i;
        if (lVar != null) {
            hashCode = (hashCode * 31) + lVar.hashCode();
        }
        int hashCode2 = this.f2953g.hashCode();
        return this.f2954h.f1880b.hashCode() + ((hashCode2 + (hashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f2949c + ", signature=" + this.f2950d + ", width=" + this.f2951e + ", height=" + this.f2952f + ", decodedResourceClass=" + this.f2953g + ", transformation='" + this.f2955i + "', options=" + this.f2954h + '}';
    }
}
