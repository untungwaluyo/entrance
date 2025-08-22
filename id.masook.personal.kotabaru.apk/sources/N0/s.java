package n0;

import I4.w;
import java.nio.ByteBuffer;
import o0.C1478a;

public final class s {

    /* renamed from: d  reason: collision with root package name */
    public static final ThreadLocal f20775d = new ThreadLocal();

    /* renamed from: a  reason: collision with root package name */
    public final int f20776a;

    /* renamed from: b  reason: collision with root package name */
    public final w f20777b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f20778c = 0;

    public s(w wVar, int i6) {
        this.f20777b = wVar;
        this.f20776a = i6;
    }

    public final int a(int i6) {
        C1478a c9 = c();
        int a3 = c9.a(16);
        if (a3 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) c9.f3203d;
        int i9 = a3 + c9.f3200a;
        return byteBuffer.getInt((i6 * 4) + byteBuffer.getInt(i9) + i9 + 4);
    }

    public final int b() {
        C1478a c9 = c();
        int a3 = c9.a(16);
        if (a3 == 0) {
            return 0;
        }
        int i6 = a3 + c9.f3200a;
        return ((ByteBuffer) c9.f3203d).getInt(((ByteBuffer) c9.f3203d).getInt(i6) + i6);
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [J7.f, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.C1478a c() {
        /*
            r4 = this;
            java.lang.ThreadLocal r0 = f20775d
            java.lang.Object r1 = r0.get()
            o0.a r1 = (o0.C1478a) r1
            if (r1 != 0) goto L_0x0012
            o0.a r1 = new o0.a
            r1.<init>()
            r0.set(r1)
        L_0x0012:
            I4.w r0 = r4.f20777b
            java.lang.Object r0 = r0.f2683b
            o0.b r0 = (o0.C1479b) r0
            r2 = 6
            int r2 = r0.a(r2)
            if (r2 == 0) goto L_0x005e
            int r3 = r0.f3200a
            int r2 = r2 + r3
            java.lang.Object r3 = r0.f3203d
            java.nio.ByteBuffer r3 = (java.nio.ByteBuffer) r3
            int r3 = r3.getInt(r2)
            int r3 = r3 + r2
            int r3 = r3 + 4
            int r2 = r4.f20776a
            int r2 = r2 * 4
            int r2 = r2 + r3
            java.lang.Object r3 = r0.f3203d
            java.nio.ByteBuffer r3 = (java.nio.ByteBuffer) r3
            int r3 = r3.getInt(r2)
            int r3 = r3 + r2
            java.lang.Object r0 = r0.f3203d
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            r1.f3203d = r0
            if (r0 == 0) goto L_0x0057
            r1.f3200a = r3
            int r0 = r0.getInt(r3)
            int r3 = r3 - r0
            r1.f3201b = r3
            java.lang.Object r0 = r1.f3203d
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            short r0 = r0.getShort(r3)
            r1.f3202c = r0
            goto L_0x005e
        L_0x0057:
            r0 = 0
            r1.f3200a = r0
            r1.f3201b = r0
            r1.f3202c = r0
        L_0x005e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.s.c():o0.a");
    }

    public final String toString() {
        int i6;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C1478a c9 = c();
        int a3 = c9.a(4);
        if (a3 != 0) {
            i6 = ((ByteBuffer) c9.f3203d).getInt(a3 + c9.f3200a);
        } else {
            i6 = 0;
        }
        sb.append(Integer.toHexString(i6));
        sb.append(", codepoints:");
        int b9 = b();
        for (int i9 = 0; i9 < b9; i9++) {
            sb.append(Integer.toHexString(a(i9)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
