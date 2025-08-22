package q8;

import I8.C0110j;
import I8.l;
import a.C0252a;
import d8.k;
import java.util.Collection;
import java.util.List;

/* renamed from: q8.A  reason: case insensitive filesystem */
public final class C1617A extends C1625I {

    /* renamed from: f  reason: collision with root package name */
    public static final C1659y f22382f = C0252a.r("multipart/mixed");

    /* renamed from: g  reason: collision with root package name */
    public static final C1659y f22383g = C0252a.r("multipart/form-data");

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f22384h = {58, 32};

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f22385i = {13, 10};
    public static final byte[] j = {Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX};

    /* renamed from: b  reason: collision with root package name */
    public final l f22386b;

    /* renamed from: c  reason: collision with root package name */
    public final List f22387c;

    /* renamed from: d  reason: collision with root package name */
    public final C1659y f22388d;

    /* renamed from: e  reason: collision with root package name */
    public long f22389e = -1;

    static {
        k kVar = C1659y.f22632e;
        C0252a.r("multipart/alternative");
        C0252a.r("multipart/digest");
        C0252a.r("multipart/parallel");
    }

    public C1617A(l lVar, C1659y yVar, List list) {
        kotlin.jvm.internal.k.f(lVar, "boundaryByteString");
        kotlin.jvm.internal.k.f(yVar, "type");
        this.f22386b = lVar;
        this.f22387c = list;
        k kVar = C1659y.f22632e;
        this.f22388d = C0252a.r(yVar + "; boundary=" + lVar.r());
    }

    public final long a() {
        long j5 = this.f22389e;
        if (j5 != -1) {
            return j5;
        }
        long e9 = e((C0110j) null, true);
        this.f22389e = e9;
        return e9;
    }

    public final C1659y b() {
        return this.f22388d;
    }

    public final boolean c() {
        List<C1660z> list = this.f22387c;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C1660z zVar : list) {
            if (zVar.f22639b.c()) {
                return true;
            }
        }
        return false;
    }

    public final void d(C0110j jVar) {
        e(jVar, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: I8.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: I8.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: I8.j} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long e(I8.C0110j r17, boolean r18) {
        /*
            r16 = this;
            r0 = r16
            if (r18 == 0) goto L_0x000b
            I8.i r1 = new I8.i
            r1.<init>()
            r2 = r1
            goto L_0x000f
        L_0x000b:
            r1 = 0
            r2 = r1
            r1 = r17
        L_0x000f:
            java.util.List r3 = r0.f22387c
            int r4 = r3.size()
            r5 = 0
            r6 = 0
            r8 = 0
        L_0x0019:
            I8.l r9 = r0.f22386b
            byte[] r10 = j
            byte[] r11 = f22385i
            if (r8 >= r4) goto L_0x0092
            java.lang.Object r12 = r3.get(r8)
            q8.z r12 = (q8.C1660z) r12
            q8.t r13 = r12.f22638a
            kotlin.jvm.internal.k.c(r1)
            r1.W(r10)
            r1.V(r9)
            r1.W(r11)
            int r9 = r13.size()
            r10 = 0
        L_0x003a:
            if (r10 >= r9) goto L_0x0058
            java.lang.String r14 = r13.b(r10)
            I8.j r14 = r1.f0(r14)
            byte[] r15 = f22384h
            I8.j r14 = r14.W(r15)
            java.lang.String r15 = r13.f(r10)
            I8.j r14 = r14.f0(r15)
            r14.W(r11)
            int r10 = r10 + 1
            goto L_0x003a
        L_0x0058:
            q8.I r9 = r12.f22639b
            q8.y r10 = r9.b()
            if (r10 == 0) goto L_0x006f
            java.lang.String r12 = "Content-Type: "
            I8.j r12 = r1.f0(r12)
            java.lang.String r10 = r10.f22634a
            I8.j r10 = r12.f0(r10)
            r10.W(r11)
        L_0x006f:
            long r12 = r9.a()
            r14 = -1
            int r10 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r10 != 0) goto L_0x0082
            if (r18 == 0) goto L_0x0082
            kotlin.jvm.internal.k.c(r2)
            r2.b()
            return r14
        L_0x0082:
            r1.W(r11)
            if (r18 == 0) goto L_0x0089
            long r6 = r6 + r12
            goto L_0x008c
        L_0x0089:
            r9.d(r1)
        L_0x008c:
            r1.W(r11)
            int r8 = r8 + 1
            goto L_0x0019
        L_0x0092:
            kotlin.jvm.internal.k.c(r1)
            r1.W(r10)
            r1.V(r9)
            r1.W(r10)
            r1.W(r11)
            if (r18 == 0) goto L_0x00ac
            kotlin.jvm.internal.k.c(r2)
            long r3 = r2.f2893b
            long r6 = r6 + r3
            r2.b()
        L_0x00ac:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.C1617A.e(I8.j, boolean):long");
    }
}
