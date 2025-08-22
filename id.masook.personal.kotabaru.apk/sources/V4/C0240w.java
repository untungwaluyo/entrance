package V4;

import S4.B;
import S4.C;
import S4.h;
import S4.j;
import S4.n;
import U4.d;
import V3.b;
import W1.u;
import X4.c;
import Z4.a;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;

/* renamed from: V4.w  reason: case insensitive filesystem */
public final class C0240w implements C {

    /* renamed from: a  reason: collision with root package name */
    public final u f6083a;

    /* renamed from: b  reason: collision with root package name */
    public final h f6084b;

    /* renamed from: c  reason: collision with root package name */
    public final d f6085c;

    /* renamed from: d  reason: collision with root package name */
    public final C0230l f6086d;

    /* renamed from: e  reason: collision with root package name */
    public final List f6087e;

    public C0240w(u uVar, h hVar, d dVar, C0230l lVar, List list) {
        this.f6083a = uVar;
        this.f6084b = hVar;
        this.f6085c = dVar;
        this.f6086d = lVar;
        this.f6087e = list;
    }

    public static void b(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + c.c(field) + " and " + c.c(field2) + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("duplicate-fields"));
    }

    public final B a(n nVar, a aVar) {
        Class cls = aVar.f6647a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        b bVar = c.f6378a;
        if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
            return new j(2);
        }
        U4.h.f(this.f6087e);
        if (c.f6378a.E(cls)) {
            return new C0239v(cls, c(nVar, aVar, cls, true));
        }
        return new C0237t(this.f6083a.c(aVar, true), c(nVar, aVar, cls, false));
    }

    /* JADX WARNING: type inference failed for: r2v15, types: [java.util.List] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final V4.C0238u c(S4.n r32, Z4.a r33, java.lang.Class r34, boolean r35) {
        /*
            r31 = this;
            r0 = r31
            r7 = r32
            r8 = r34
            boolean r1 = r34.isInterface()
            if (r1 == 0) goto L_0x000f
            V4.u r1 = V4.C0238u.f6076c
            return r1
        L_0x000f:
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            r11 = r33
            r12 = r8
        L_0x001c:
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r12 == r1) goto L_0x01d7
            java.lang.reflect.Field[] r13 = r12.getDeclaredFields()
            if (r12 == r8) goto L_0x002e
            int r1 = r13.length
            if (r1 <= 0) goto L_0x002e
            java.util.List r1 = r0.f6087e
            U4.h.f(r1)
        L_0x002e:
            int r14 = r13.length
            r15 = 0
            r6 = 0
        L_0x0031:
            if (r6 >= r14) goto L_0x01bf
            r5 = r13[r6]
            r4 = 1
            boolean r24 = r0.d(r5, r4)
            boolean r1 = r0.d(r5, r15)
            if (r24 != 0) goto L_0x0048
            if (r1 != 0) goto L_0x0048
            r29 = r6
            r28 = 0
            goto L_0x01ba
        L_0x0048:
            r25 = 0
            java.lang.Class<T4.b> r2 = T4.b.class
            if (r35 == 0) goto L_0x008a
            int r3 = r5.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isStatic(r3)
            if (r3 == 0) goto L_0x005d
            r19 = r25
            r26 = 0
            goto L_0x008e
        L_0x005d:
            V3.b r3 = X4.c.f6378a
            java.lang.reflect.Method r3 = r3.m(r12, r5)
            X4.c.f(r3)
            java.lang.annotation.Annotation r16 = r3.getAnnotation(r2)
            if (r16 == 0) goto L_0x0085
            java.lang.annotation.Annotation r16 = r5.getAnnotation(r2)
            if (r16 == 0) goto L_0x0073
            goto L_0x0085
        L_0x0073:
            java.lang.String r1 = X4.c.d(r3, r15)
            S4.r r2 = new S4.r
            java.lang.String r3 = "@SerializedName on "
            java.lang.String r4 = " is not supported"
            java.lang.String r1 = A1.c.k(r3, r1, r4)
            r2.<init>(r1)
            throw r2
        L_0x0085:
            r26 = r1
            r19 = r3
            goto L_0x008e
        L_0x008a:
            r26 = r1
            r19 = r25
        L_0x008e:
            if (r19 != 0) goto L_0x0093
            X4.c.f(r5)
        L_0x0093:
            java.lang.reflect.Type r1 = r11.f6648b
            java.lang.reflect.Type r3 = r5.getGenericType()
            java.util.HashMap r15 = new java.util.HashMap
            r15.<init>()
            java.lang.reflect.Type r1 = U4.h.k(r1, r12, r3, r15)
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)
            T4.b r2 = (T4.b) r2
            if (r2 != 0) goto L_0x00b5
            S4.h r2 = r0.f6084b
            java.lang.String r2 = r2.b(r5)
            java.util.List r3 = java.util.Collections.emptyList()
            goto L_0x00c6
        L_0x00b5:
            java.lang.String r3 = r2.value()
            java.lang.String[] r2 = r2.alternate()
            java.util.List r2 = java.util.Arrays.asList(r2)
            r30 = r3
            r3 = r2
            r2 = r30
        L_0x00c6:
            boolean r15 = r3.isEmpty()
            if (r15 == 0) goto L_0x00d5
            java.util.List r2 = java.util.Collections.singletonList(r2)
            r15 = r2
            r17 = r6
        L_0x00d3:
            r6 = 0
            goto L_0x00e9
        L_0x00d5:
            java.util.ArrayList r15 = new java.util.ArrayList
            int r16 = r3.size()
            r17 = r6
            int r6 = r16 + 1
            r15.<init>(r6)
            r15.add(r2)
            r15.addAll(r3)
            goto L_0x00d3
        L_0x00e9:
            java.lang.Object r2 = r15.get(r6)
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            Z4.a r2 = new Z4.a
            r2.<init>(r1)
            java.lang.Class r1 = r2.f6647a
            boolean r4 = r1 instanceof java.lang.Class
            if (r4 == 0) goto L_0x0104
            boolean r1 = r1.isPrimitive()
            if (r1 == 0) goto L_0x0104
            r22 = 1
            goto L_0x0106
        L_0x0104:
            r22 = 0
        L_0x0106:
            int r1 = r5.getModifiers()
            boolean r4 = java.lang.reflect.Modifier.isStatic(r1)
            if (r4 == 0) goto L_0x0119
            boolean r1 = java.lang.reflect.Modifier.isFinal(r1)
            if (r1 == 0) goto L_0x0119
            r23 = 1
            goto L_0x011b
        L_0x0119:
            r23 = 0
        L_0x011b:
            java.lang.Class<T4.a> r1 = T4.a.class
            java.lang.annotation.Annotation r1 = r5.getAnnotation(r1)
            r16 = r1
            T4.a r16 = (T4.a) r16
            if (r16 == 0) goto L_0x0148
            V4.l r1 = r0.f6086d
            W1.u r4 = r0.f6083a
            r18 = 0
            r20 = r2
            r2 = r4
            r4 = r3
            r3 = r32
            r33 = r4
            r21 = 1
            r4 = r20
            r27 = r5
            r5 = r16
            r29 = r17
            r28 = 0
            r6 = r18
            S4.B r1 = r1.b(r2, r3, r4, r5, r6)
            goto L_0x0156
        L_0x0148:
            r20 = r2
            r33 = r3
            r27 = r5
            r29 = r17
            r21 = 1
            r28 = 0
            r1 = r25
        L_0x0156:
            if (r1 == 0) goto L_0x015a
            r4 = 1
            goto L_0x015b
        L_0x015a:
            r4 = 0
        L_0x015b:
            r2 = r20
            if (r1 != 0) goto L_0x0163
            S4.B r1 = r7.c(r2)
        L_0x0163:
            if (r24 == 0) goto L_0x0173
            if (r4 == 0) goto L_0x0169
            r3 = r1
            goto L_0x0170
        L_0x0169:
            V4.A r3 = new V4.A
            java.lang.reflect.Type r2 = r2.f6648b
            r3.<init>(r7, r1, r2)
        L_0x0170:
            r20 = r3
            goto L_0x0175
        L_0x0173:
            r20 = r1
        L_0x0175:
            V4.r r2 = new V4.r
            r16 = r2
            r17 = r33
            r18 = r27
            r21 = r1
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            if (r26 == 0) goto L_0x01a5
            java.util.Iterator r1 = r15.iterator()
        L_0x0188:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x01a5
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r9.put(r3, r2)
            V4.r r4 = (V4.r) r4
            if (r4 != 0) goto L_0x019d
            goto L_0x0188
        L_0x019d:
            java.lang.reflect.Field r1 = r4.f6067b
            r4 = r27
            b(r8, r3, r1, r4)
            throw r25
        L_0x01a5:
            r4 = r27
            if (r24 == 0) goto L_0x01ba
            r1 = r33
            java.lang.Object r2 = r10.put(r1, r2)
            V4.r r2 = (V4.r) r2
            if (r2 != 0) goto L_0x01b4
            goto L_0x01ba
        L_0x01b4:
            java.lang.reflect.Field r2 = r2.f6067b
            b(r8, r1, r2, r4)
            throw r25
        L_0x01ba:
            int r6 = r29 + 1
            r15 = 0
            goto L_0x0031
        L_0x01bf:
            java.lang.reflect.Type r1 = r11.f6648b
            java.lang.reflect.Type r2 = r12.getGenericSuperclass()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.reflect.Type r1 = U4.h.k(r1, r12, r2, r3)
            Z4.a r11 = new Z4.a
            r11.<init>(r1)
            java.lang.Class r12 = r11.f6647a
            goto L_0x001c
        L_0x01d7:
            V4.u r1 = new V4.u
            java.util.ArrayList r2 = new java.util.ArrayList
            java.util.Collection r3 = r10.values()
            r2.<init>(r3)
            r1.<init>(r9, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: V4.C0240w.c(S4.n, Z4.a, java.lang.Class, boolean):V4.u");
    }

    public final boolean d(Field field, boolean z9) {
        boolean z10;
        List list;
        d dVar = this.f6085c;
        dVar.getClass();
        if ((field.getModifiers() & 136) == 0 && !field.isSynthetic() && !dVar.b(field.getType(), z9)) {
            if (z9) {
                list = dVar.f5583a;
            } else {
                list = dVar.f5584b;
            }
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    throw A1.c.f(it);
                }
            }
            z10 = false;
        } else {
            z10 = true;
        }
        return !z10;
    }
}
