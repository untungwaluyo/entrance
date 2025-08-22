package J1;

import C.c;
import H1.h;
import H1.j;
import V1.a;
import android.util.Log;
import com.bumptech.glide.load.data.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final Class f3030a;

    /* renamed from: b  reason: collision with root package name */
    public final List f3031b;

    /* renamed from: c  reason: collision with root package name */
    public final a f3032c;

    /* renamed from: d  reason: collision with root package name */
    public final c f3033d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3034e;

    public l(Class cls, Class cls2, Class cls3, List list, a aVar, c cVar) {
        this.f3030a = cls;
        this.f3031b = list;
        this.f3032c = aVar;
        this.f3033d = cVar;
        this.f3034e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: J1.y} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: J1.B} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: J1.f} */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b8, code lost:
        if (r0 == 3) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ba, code lost:
        if (r0 == 1) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00bd, code lost:
        if (r1 != 2) goto L_0x00c0;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final J1.z a(int r18, int r19, B1.j r20, H1.h r21, com.bumptech.glide.load.data.g r22) {
        /*
            r17 = this;
            r7 = r17
            r0 = r20
            C.c r8 = r7.f3033d
            java.lang.Object r1 = r8.j()
            r9 = r1
            java.util.List r9 = (java.util.List) r9
            r1 = r17
            r2 = r22
            r3 = r18
            r4 = r19
            r5 = r21
            r6 = r9
            J1.z r1 = r1.b(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0147 }
            r8.A(r9)
            java.lang.Object r2 = r0.f360b
            J1.k r2 = (J1.k) r2
            r2.getClass()
            java.lang.Object r3 = r1.get()
            java.lang.Class r15 = r3.getClass()
            r3 = 4
            int r0 = r0.f359a
            J1.i r4 = r2.f3006a
            r5 = 0
            if (r0 == r3) goto L_0x0046
            H1.l r3 = r4.e(r15)
            com.bumptech.glide.e r6 = r2.f3013h
            int r8 = r2.f3016l
            int r9 = r2.f3017m
            J1.z r6 = r3.b(r6, r1, r8, r9)
            r14 = r3
            goto L_0x0048
        L_0x0046:
            r6 = r1
            r14 = r5
        L_0x0048:
            boolean r3 = r1.equals(r6)
            if (r3 != 0) goto L_0x0051
            r1.e()
        L_0x0051:
            com.bumptech.glide.e r1 = r4.f2984c
            com.bumptech.glide.i r1 = r1.b()
            Y1.e r1 = r1.f9251d
            java.lang.Class r3 = r6.d()
            H1.k r1 = r1.f(r3)
            if (r1 == 0) goto L_0x0089
            com.bumptech.glide.e r1 = r4.f2984c
            com.bumptech.glide.i r1 = r1.b()
            r1.getClass()
            java.lang.Class r3 = r6.d()
            Y1.e r1 = r1.f9251d
            H1.k r5 = r1.f(r3)
            if (r5 == 0) goto L_0x007f
            H1.h r1 = r2.f3019o
            int r1 = r5.i(r1)
            goto L_0x008a
        L_0x007f:
            com.bumptech.glide.h r0 = new com.bumptech.glide.h
            java.lang.Class r1 = r6.d()
            r0.<init>(r1)
            throw r0
        L_0x0089:
            r1 = 3
        L_0x008a:
            H1.e r3 = r2.f3024t
            java.util.ArrayList r8 = r4.b()
            int r9 = r8.size()
            r13 = 0
            r10 = 0
        L_0x0096:
            r12 = 1
            if (r10 >= r9) goto L_0x00ac
            java.lang.Object r11 = r8.get(r10)
            N1.q r11 = (N1.q) r11
            H1.e r11 = r11.f4236a
            boolean r11 = r11.equals(r3)
            if (r11 == 0) goto L_0x00a9
            r3 = 1
            goto L_0x00ad
        L_0x00a9:
            int r10 = r10 + 1
            goto L_0x0096
        L_0x00ac:
            r3 = 0
        L_0x00ad:
            J1.m r8 = r2.f3018n
            int r8 = r8.f3038a
            switch(r8) {
                case 0: goto L_0x00c0;
                case 1: goto L_0x00c0;
                default: goto L_0x00b4;
            }
        L_0x00b4:
            r8 = 1
            if (r3 != 0) goto L_0x00ba
            r3 = 3
            if (r0 == r3) goto L_0x00bc
        L_0x00ba:
            if (r0 != r8) goto L_0x00c0
        L_0x00bc:
            r0 = 2
            if (r1 != r0) goto L_0x00c0
            goto L_0x00c1
        L_0x00c0:
            r8 = 0
        L_0x00c1:
            if (r8 == 0) goto L_0x013e
            if (r5 == 0) goto L_0x0130
            int r0 = z.e.d(r1)
            if (r0 == 0) goto L_0x010d
            if (r0 != r12) goto L_0x00ed
            J1.B r0 = new J1.B
            com.bumptech.glide.e r1 = r4.f2984c
            K1.f r9 = r1.f9233a
            H1.e r10 = r2.f3024t
            H1.e r11 = r2.f3014i
            int r1 = r2.f3016l
            int r3 = r2.f3017m
            H1.h r4 = r2.f3019o
            r8 = r0
            r18 = r0
            r0 = 1
            r12 = r1
            r1 = 0
            r13 = r3
            r16 = r4
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            r1 = r18
            r3 = 0
            goto L_0x0118
        L_0x00ed:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r2 = 1
            if (r1 == r2) goto L_0x0101
            r2 = 2
            if (r1 == r2) goto L_0x00fe
            r2 = 3
            if (r1 == r2) goto L_0x00fb
            java.lang.String r1 = "null"
            goto L_0x0103
        L_0x00fb:
            java.lang.String r1 = "NONE"
            goto L_0x0103
        L_0x00fe:
            java.lang.String r1 = "TRANSFORMED"
            goto L_0x0103
        L_0x0101:
            java.lang.String r1 = "SOURCE"
        L_0x0103:
            java.lang.String r2 = "Unknown strategy: "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x010d:
            r0 = 1
            r3 = 0
            J1.f r1 = new J1.f
            H1.e r4 = r2.f3024t
            H1.e r8 = r2.f3014i
            r1.<init>(r4, r8)
        L_0x0118:
            C.c r4 = J1.y.f3101e
            java.lang.Object r4 = r4.j()
            J1.y r4 = (J1.y) r4
            r4.f3105d = r3
            r4.f3104c = r0
            r4.f3103b = r6
            C.c r0 = r2.f3011f
            r0.f463b = r1
            r0.f464c = r5
            r0.f465d = r4
            r6 = r4
            goto L_0x013e
        L_0x0130:
            com.bumptech.glide.h r0 = new com.bumptech.glide.h
            java.lang.Object r1 = r6.get()
            java.lang.Class r1 = r1.getClass()
            r0.<init>(r1)
            throw r0
        L_0x013e:
            V1.a r0 = r7.f3032c
            r1 = r21
            J1.z r0 = r0.n(r6, r1)
            return r0
        L_0x0147:
            r0 = move-exception
            r1 = r0
            r8.A(r9)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: J1.l.a(int, int, B1.j, H1.h, com.bumptech.glide.load.data.g):J1.z");
    }

    public final z b(g gVar, int i6, int i9, h hVar, List list) {
        List list2 = this.f3031b;
        int size = list2.size();
        z zVar = null;
        for (int i10 = 0; i10 < size; i10++) {
            j jVar = (j) list2.get(i10);
            try {
                if (jVar.b(gVar.a(), hVar)) {
                    zVar = jVar.a(gVar.a(), i6, i9, hVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e9) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(jVar);
                }
                list.add(e9);
            }
            if (zVar != null) {
                break;
            }
        }
        if (zVar != null) {
            return zVar;
        }
        throw new v(this.f3034e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f3030a + ", decoders=" + this.f3031b + ", transcoder=" + this.f3032c + '}';
    }
}
