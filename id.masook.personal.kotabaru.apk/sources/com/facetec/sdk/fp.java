package com.facetec.sdk;

import android.content.Context;
import android.os.Process;
import com.facetec.sdk.bu;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;

public final class fp implements ex {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static int f11365a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static int f11366b = 1;

    /* renamed from: d  reason: collision with root package name */
    public static int f11367d;

    /* renamed from: e  reason: collision with root package name */
    public static int f11368e;

    /* renamed from: c  reason: collision with root package name */
    private final fa f11369c;

    static {
        init$0();
    }

    public fp(fa faVar) {
        this.f11369c = faVar;
    }

    public static void b(long j, long j5) {
        int i6 = f11366b;
        int i9 = i6 & 115;
        int i10 = (i6 ^ 115) | i9;
        f11365a = ((i9 ^ i10) + ((i10 & i9) << 1)) % 128;
        Class<bu.a> cls = bu.a.class;
        Object obj = cls.getField("b").get((Object) null);
        int i11 = f11366b;
        f11365a = (((i11 & 48) + (i11 | 48)) - 1) % 128;
        try {
            Object[] objArr = new Object[2];
            objArr[1] = obj;
            objArr[0] = null;
            byte[] bArr = $$a;
            byte b9 = bArr[9];
            byte b10 = (byte) b9;
            Object[] objArr2 = new Object[1];
            f(b10, (byte) (-b10), (byte) b9, objArr2);
            Class<?> cls2 = Class.forName((String) objArr2[0]);
            byte b11 = bArr[9];
            Object[] objArr3 = new Object[1];
            f((byte) (b11 - 1), (byte) (-bArr[20]), (byte) (b11 - 1), objArr3);
            Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
            method.setAccessible(true);
            method.invoke((Object) null, objArr);
            int i12 = f11366b;
            int i13 = i12 & 55;
            f11365a = (i13 + ((i12 ^ 55) | i13)) % 128;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(int r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 97
            int r9 = r9 * 17
            int r9 = r9 + 1
            int r8 = r8 + 4
            byte[] r0 = $$a
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L_0x0016
            r3 = r0
            r4 = 0
            r0 = r8
            r8 = r9
            goto L_0x002f
        L_0x0016:
            r3 = 0
        L_0x0017:
            int r8 = r8 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L_0x0028
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L_0x0028:
            byte r3 = r0[r8]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L_0x002f:
            int r7 = -r7
            int r8 = r8 + r7
            int r7 = r8 + 3
            r8 = r0
            r0 = r3
            r3 = r4
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fp.f(int, short, int, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{6, Framer.STDIN_FRAME_PREFIX, 105, -37, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
        $$b = 193;
    }

    public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
        Type a3 = gjVar.a();
        Class<? super T> d9 = gjVar.d();
        if (!Collection.class.isAssignableFrom(d9)) {
            return null;
        }
        Type e9 = fd.e(a3, (Class<?>) d9);
        return new e(eaVar, e9, eaVar.d(gj.d(e9)), this.f11369c.c(gjVar));
    }

    public static final class e<E> extends ey<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        public static int f11370a;

        /* renamed from: c  reason: collision with root package name */
        public static int f11371c;

        /* renamed from: b  reason: collision with root package name */
        private final ey<E> f11372b;

        /* renamed from: e  reason: collision with root package name */
        private final fk<? extends Collection<E>> f11373e;

        public e(ea eaVar, Type type, ey<E> eyVar, fk<? extends Collection<E>> fkVar) {
            this.f11372b = new fy(eaVar, eyVar, type);
            this.f11373e = fkVar;
        }

        public static int a() {
            int i6 = f11370a;
            int i9 = i6 % 8397794;
            f11370a = i6 + 1;
            if (i9 != 0) {
                return f11371c;
            }
            int freeMemory = (int) Runtime.getRuntime().freeMemory();
            f11371c = freeMemory;
            return freeMemory;
        }

        public final /* synthetic */ void b(gr grVar, Object obj) {
            Collection<Object> collection = (Collection) obj;
            if (collection == null) {
                grVar.f();
                return;
            }
            grVar.e();
            for (Object b9 : collection) {
                this.f11372b.b(grVar, b9);
            }
            grVar.a();
        }

        public final /* synthetic */ Object b(gm gmVar) {
            if (gmVar.h() == gi.NULL) {
                gmVar.m();
                return null;
            }
            Collection collection = (Collection) this.f11373e.a();
            gmVar.a();
            while (gmVar.d()) {
                collection.add(this.f11372b.b(gmVar));
            }
            gmVar.e();
            return collection;
        }
    }

    public static int a() {
        int i6 = f11367d;
        int i9 = i6 % 5608850;
        f11367d = i6 + 1;
        if (i9 != 0) {
            return f11368e;
        }
        int myUid = Process.myUid();
        f11368e = myUid;
        return myUid;
    }
}
