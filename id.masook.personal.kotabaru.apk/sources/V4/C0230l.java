package V4;

import S4.B;
import S4.C;
import S4.n;
import W1.u;
import Z4.a;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: V4.l  reason: case insensitive filesystem */
public final class C0230l implements C {

    /* renamed from: c  reason: collision with root package name */
    public static final C0229k f6050c = new C0229k(0);

    /* renamed from: d  reason: collision with root package name */
    public static final C0229k f6051d = new C0229k(0);

    /* renamed from: a  reason: collision with root package name */
    public final u f6052a;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f6053b = new ConcurrentHashMap();

    public C0230l(u uVar) {
        this.f6052a = uVar;
    }

    public final B a(n nVar, a aVar) {
        T4.a aVar2 = (T4.a) aVar.f6647a.getAnnotation(T4.a.class);
        if (aVar2 == null) {
            return null;
        }
        return b(this.f6052a, nVar, aVar, aVar2, true);
    }

    /* JADX WARNING: type inference failed for: r7v21, types: [S4.B] */
    /* JADX WARNING: type inference failed for: r7v23, types: [S4.B] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final S4.B b(W1.u r7, S4.n r8, Z4.a r9, T4.a r10, boolean r11) {
        /*
            r6 = this;
            java.lang.Class r0 = r10.value()
            Z4.a r1 = new Z4.a
            r1.<init>(r0)
            r0 = 1
            U4.o r7 = r7.c(r1, r0)
            java.lang.Object r7 = r7.d()
            boolean r5 = r10.nullSafe()
            boolean r10 = r7 instanceof S4.B
            if (r10 == 0) goto L_0x001d
            S4.B r7 = (S4.B) r7
            goto L_0x0057
        L_0x001d:
            boolean r10 = r7 instanceof S4.C
            if (r10 == 0) goto L_0x0037
            S4.C r7 = (S4.C) r7
            if (r11 == 0) goto L_0x0032
            java.lang.Class r10 = r9.f6647a
            java.util.concurrent.ConcurrentHashMap r11 = r6.f6053b
            java.lang.Object r10 = r11.putIfAbsent(r10, r7)
            S4.C r10 = (S4.C) r10
            if (r10 == 0) goto L_0x0032
            r7 = r10
        L_0x0032:
            S4.B r7 = r7.a(r8, r9)
            goto L_0x0057
        L_0x0037:
            boolean r10 = r7 instanceof h6.C1059n
            if (r10 == 0) goto L_0x0060
            boolean r10 = r7 instanceof h6.C1059n
            if (r10 == 0) goto L_0x0043
            h6.n r7 = (h6.C1059n) r7
        L_0x0041:
            r1 = r7
            goto L_0x0045
        L_0x0043:
            r7 = 0
            goto L_0x0041
        L_0x0045:
            if (r11 == 0) goto L_0x004b
            V4.k r7 = f6050c
        L_0x0049:
            r4 = r7
            goto L_0x004e
        L_0x004b:
            V4.k r7 = f6051d
            goto L_0x0049
        L_0x004e:
            V4.z r7 = new V4.z
            r0 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r5 = 0
        L_0x0057:
            if (r7 == 0) goto L_0x005f
            if (r5 == 0) goto L_0x005f
            S4.A r7 = r7.a()
        L_0x005f:
            return r7
        L_0x0060:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Invalid attempt to bind an instance of "
            r10.<init>(r11)
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getName()
            r10.append(r7)
            java.lang.String r7 = " as a @JsonAdapter for "
            r10.append(r7)
            java.lang.reflect.Type r7 = r9.f6648b
            java.lang.String r7 = U4.h.l(r7)
            r10.append(r7)
            java.lang.String r7 = ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer."
            r10.append(r7)
            java.lang.String r7 = r10.toString()
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: V4.C0230l.b(W1.u, S4.n, Z4.a, T4.a, boolean):S4.B");
    }
}
