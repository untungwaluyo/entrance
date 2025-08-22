package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.bu;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

public final class fu implements ex {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    public static int f11401a;

    /* renamed from: c  reason: collision with root package name */
    public static int f11402c;

    /* renamed from: e  reason: collision with root package name */
    private static int f11403e = 0;

    /* renamed from: h  reason: collision with root package name */
    private static int f11404h = 1;

    /* renamed from: b  reason: collision with root package name */
    final boolean f11405b;

    /* renamed from: d  reason: collision with root package name */
    private final fa f11406d;

    static {
        init$0();
    }

    public fu(fa faVar, boolean z9) {
        this.f11406d = faVar;
        this.f11405b = z9;
    }

    public static void c(long j, long j5) {
        Object obj;
        int i6 = f11404h;
        int i9 = ((i6 ^ 109) | (i6 & 109)) << 1;
        int i10 = -((109 & (~i6)) | (i6 & -110));
        int i11 = (i9 & i10) + (i10 | i9);
        f11403e = i11 % 128;
        Class<bu.a> cls = bu.a.class;
        if (i11 % 2 != 0) {
            obj = cls.getField("c").get((Object) null);
            int i12 = 92 / 0;
        } else {
            obj = cls.getField("c").get((Object) null);
        }
        int i13 = f11404h;
        int i14 = ((((i13 | 108) << 1) - (i13 ^ 108)) - 1) % 128;
        f11403e = i14;
        int i15 = i14 & 31;
        int i16 = ((i14 ^ 31) | i15) << 1;
        int i17 = -((i14 | 31) & (~i15));
        f11404h = ((i16 & i17) + (i16 | i17)) % 128;
        try {
            Object[] objArr = new Object[2];
            objArr[1] = obj;
            objArr[0] = null;
            byte[] bArr = $$a;
            byte b9 = bArr[9];
            byte b10 = (byte) b9;
            Object[] objArr2 = new Object[1];
            f((byte) (b9 - 1), b10, (byte) (-b10), objArr2);
            Class<?> cls2 = Class.forName((String) objArr2[0]);
            byte b11 = (byte) bArr[9];
            Object[] objArr3 = new Object[1];
            f(b11, (byte) (b11 - 1), (byte) (-bArr[20]), objArr3);
            Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
            method.setAccessible(true);
            method.invoke((Object) null, objArr);
            int i18 = f11404h;
            int i19 = (i18 | 39) << 1;
            int i20 = -(i18 ^ 39);
            f11403e = (((i19 | i20) << 1) - (i20 ^ i19)) % 128;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int e() {
        int i6 = f11401a;
        int i9 = i6 % 7654738;
        f11401a = i6 + 1;
        if (i9 != 0) {
            return f11402c;
        }
        int activeCount = Thread.activeCount();
        f11402c = activeCount;
        return activeCount;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(short r7, short r8, byte r9, java.lang.Object[] r10) {
        /*
            byte[] r0 = $$a
            int r7 = r7 * 2
            int r7 = 99 - r7
            int r9 = r9 + 4
            int r8 = r8 * 17
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L_0x0016
            r7 = r8
            r3 = r0
            r4 = 0
            r0 = r9
            goto L_0x002e
        L_0x0016:
            r3 = 0
        L_0x0017:
            int r9 = r9 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L_0x0028
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L_0x0028:
            byte r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L_0x002e:
            int r9 = -r9
            int r7 = r7 + r9
            int r7 = r7 + 3
            r9 = r0
            r0 = r3
            r3 = r4
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fu.f(short, short, byte, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{63, 102, -25, 77, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
        $$b = 235;
    }

    public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
        ey<Boolean> eyVar;
        Type a3 = gjVar.a();
        Class<? super T> d9 = gjVar.d();
        if (!Map.class.isAssignableFrom(d9)) {
            return null;
        }
        Type[] c9 = fd.c(a3, (Class<?>) d9);
        Type type = c9[0];
        if (type == Boolean.TYPE || type == Boolean.class) {
            eyVar = gd.f11537d;
        } else {
            eyVar = eaVar.d(gj.d(type));
        }
        return new e(eaVar, c9[0], eyVar, c9[1], eaVar.d(gj.d(c9[1])), this.f11406d.c(gjVar));
    }

    public final class e<K, V> extends ey<Map<K, V>> {

        /* renamed from: b  reason: collision with root package name */
        public static int f11407b;

        /* renamed from: e  reason: collision with root package name */
        public static int f11408e;

        /* renamed from: a  reason: collision with root package name */
        private final fk<? extends Map<K, V>> f11409a;

        /* renamed from: c  reason: collision with root package name */
        private final ey<V> f11410c;

        /* renamed from: d  reason: collision with root package name */
        private final ey<K> f11411d;

        public e(ea eaVar, Type type, ey<K> eyVar, Type type2, ey<V> eyVar2, fk<? extends Map<K, V>> fkVar) {
            this.f11411d = new fy(eaVar, eyVar, type);
            this.f11410c = new fy(eaVar, eyVar2, type2);
            this.f11409a = fkVar;
        }

        public static int c() {
            int i6 = f11408e;
            int i9 = i6 % 6673074;
            f11408e = i6 + 1;
            if (i9 != 0) {
                return f11407b;
            }
            int priority = Thread.currentThread().getPriority();
            f11407b = priority;
            return priority;
        }

        public final /* synthetic */ void b(gr grVar, Object obj) {
            String str;
            Map map = (Map) obj;
            if (map == null) {
                grVar.f();
            } else if (!fu.this.f11405b) {
                grVar.d();
                for (Map.Entry entry : map.entrySet()) {
                    grVar.e(String.valueOf(entry.getKey()));
                    this.f11410c.b(grVar, entry.getValue());
                }
                grVar.b();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i6 = 0;
                boolean z9 = false;
                for (Map.Entry entry2 : map.entrySet()) {
                    ej c9 = this.f11411d.c(entry2.getKey());
                    arrayList.add(c9);
                    arrayList2.add(entry2.getValue());
                    z9 |= c9.h() || c9.i();
                }
                if (z9) {
                    grVar.e();
                    int size = arrayList.size();
                    while (i6 < size) {
                        grVar.e();
                        fm.a((ej) arrayList.get(i6), grVar);
                        this.f11410c.b(grVar, arrayList2.get(i6));
                        grVar.a();
                        i6++;
                    }
                    grVar.a();
                    return;
                }
                grVar.d();
                int size2 = arrayList.size();
                while (i6 < size2) {
                    ej ejVar = (ej) arrayList.get(i6);
                    if (ejVar.j()) {
                        el o5 = ejVar.o();
                        if (o5.m()) {
                            str = String.valueOf(o5.b());
                        } else if (o5.f()) {
                            str = Boolean.toString(o5.g());
                        } else if (o5.k()) {
                            str = o5.c();
                        } else {
                            throw new AssertionError();
                        }
                    } else if (ejVar.l()) {
                        str = "null";
                    } else {
                        throw new AssertionError();
                    }
                    grVar.e(str);
                    this.f11410c.b(grVar, arrayList2.get(i6));
                    i6++;
                }
                grVar.b();
            }
        }

        public final /* synthetic */ Object b(gm gmVar) {
            gi h5 = gmVar.h();
            if (h5 == gi.NULL) {
                gmVar.m();
                return null;
            }
            Map map = (Map) this.f11409a.a();
            if (h5 == gi.BEGIN_ARRAY) {
                gmVar.a();
                while (gmVar.d()) {
                    gmVar.a();
                    K b9 = this.f11411d.b(gmVar);
                    if (map.put(b9, this.f11410c.b(gmVar)) == null) {
                        gmVar.e();
                    } else {
                        throw new ep("duplicate key: ".concat(String.valueOf(b9)));
                    }
                }
                gmVar.e();
            } else {
                gmVar.c();
                while (gmVar.d()) {
                    fe.f11274c.d(gmVar);
                    K b10 = this.f11411d.b(gmVar);
                    if (map.put(b10, this.f11410c.b(gmVar)) != null) {
                        throw new ep("duplicate key: ".concat(String.valueOf(b10)));
                    }
                }
                gmVar.b();
            }
            return map;
        }
    }
}
