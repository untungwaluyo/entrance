package com.facetec.sdk;

import android.content.Context;
import android.os.Process;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.bu;
import java.io.Writer;
import java.lang.reflect.Method;
import java.util.Objects;

public final class fm {

    /* renamed from: a  reason: collision with root package name */
    public static int f11344a;

    /* renamed from: e  reason: collision with root package name */
    public static int f11345e;

    /* renamed from: com.facetec.sdk.fm$4  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;

        /* renamed from: a  reason: collision with root package name */
        private static int f11346a = 1;

        /* renamed from: c  reason: collision with root package name */
        public static int f11347c;

        /* renamed from: d  reason: collision with root package name */
        public static int f11348d;

        /* renamed from: e  reason: collision with root package name */
        private static int f11349e = 0;

        static {
            init$0();
        }

        public static void b(Context context, long j, long j5) {
            int i6 = f11349e;
            int i9 = i6 ^ 45;
            f11346a = (((((i6 & 45) | i9) << 1) - (~(-i9))) - 1) % 128;
            if (context == null) {
                int i10 = i6 | 33;
                int i11 = i10 << 1;
                int i12 = -(i10 & (~(i6 & 33)));
                int i13 = (i11 ^ i12) + ((i12 & i11) << 1);
                f11346a = i13 % 128;
                if (i13 % 2 == 0) {
                    throw null;
                }
                return;
            }
            Class<bu.a> cls = bu.a.class;
            Object obj = cls.getField("h").get((Object) null);
            int i14 = f11346a;
            int i15 = i14 & 79;
            int i16 = i14 | 79;
            f11349e = ((i15 & i16) + (i16 | i15)) % 128;
            try {
                Object[] objArr = new Object[2];
                objArr[1] = obj;
                objArr[0] = context;
                byte[] bArr = $$a;
                byte b9 = bArr[9];
                byte b10 = (byte) b9;
                Object[] objArr2 = new Object[1];
                f((byte) (-b9), b10, (byte) b10, objArr2);
                Class<?> cls2 = Class.forName((String) objArr2[0]);
                byte b11 = (byte) (bArr[9] - 1);
                Object[] objArr3 = new Object[1];
                f((byte) (-bArr[20]), b11, (byte) b11, objArr3);
                Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
                method.setAccessible(true);
                method.invoke((Object) null, objArr);
                int i17 = f11346a + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
                f11349e = i17 % 128;
                if (i17 % 2 != 0) {
                    int i18 = 64 / 0;
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }

        public static int d() {
            int i6 = f11348d;
            int i9 = i6 % 8076785;
            f11348d = i6 + 1;
            if (i9 != 0) {
                return f11347c;
            }
            int myPid = Process.myPid();
            f11347c = myPid;
            return myPid;
        }

        /* JADX WARNING: Removed duplicated region for block: B:7:0x0023  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void f(int r4, short r5, int r6, java.lang.Object[] r7) {
            /*
                int r6 = r6 * 2
                int r6 = r6 + 97
                byte[] r0 = $$a
                int r5 = r5 * 17
                int r1 = r5 + 1
                int r4 = r4 + 4
                byte[] r1 = new byte[r1]
                r2 = -1
                if (r0 != 0) goto L_0x0013
                r3 = r5
                goto L_0x0027
            L_0x0013:
                int r2 = r2 + 1
                byte r3 = (byte) r6
                r1[r2] = r3
                if (r2 != r5) goto L_0x0023
                java.lang.String r4 = new java.lang.String
                r5 = 0
                r4.<init>(r1, r5)
                r7[r5] = r4
                return
            L_0x0023:
                int r4 = r4 + 1
                byte r3 = r0[r4]
            L_0x0027:
                int r3 = -r3
                int r6 = r6 + r3
                int r6 = r6 + 3
                goto L_0x0013
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fm.AnonymousClass4.f(int, short, int, java.lang.Object[]):void");
        }

        public static void init$0() {
            $$a = new byte[]{88, 60, 12, -15, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
            $$b = 20;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        throw new com.facetec.sdk.ep((java.lang.Throwable) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        throw new com.facetec.sdk.eg((java.lang.Throwable) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0026, code lost:
        throw new com.facetec.sdk.ep((java.lang.Throwable) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0027, code lost:
        r2 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0028, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002d, code lost:
        return com.facetec.sdk.ek.f11144b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0033, code lost:
        throw new com.facetec.sdk.ep((java.lang.Throwable) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000d, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000f, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0011, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x000d A[ExcHandler: NumberFormatException (r2v6 'e' java.lang.NumberFormatException A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x000f A[ExcHandler: IOException (r2v5 'e' java.io.IOException A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0011 A[ExcHandler: gq (r2v4 'e' com.facetec.sdk.gq A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.facetec.sdk.ej a(com.facetec.sdk.gm r2) {
        /*
            r2.h()     // Catch:{ EOFException -> 0x0027, gq -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            r0 = 0
            com.facetec.sdk.ey<com.facetec.sdk.ej> r1 = com.facetec.sdk.gd.f11513C     // Catch:{ EOFException -> 0x0013, gq -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            java.lang.Object r2 = r1.b(r2)     // Catch:{ EOFException -> 0x0013, gq -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            com.facetec.sdk.ej r2 = (com.facetec.sdk.ej) r2     // Catch:{ EOFException -> 0x0013, gq -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            return r2
        L_0x000d:
            r2 = move-exception
            goto L_0x0015
        L_0x000f:
            r2 = move-exception
            goto L_0x001b
        L_0x0011:
            r2 = move-exception
            goto L_0x0021
        L_0x0013:
            r2 = move-exception
            goto L_0x0029
        L_0x0015:
            com.facetec.sdk.ep r0 = new com.facetec.sdk.ep
            r0.<init>((java.lang.Throwable) r2)
            throw r0
        L_0x001b:
            com.facetec.sdk.eg r0 = new com.facetec.sdk.eg
            r0.<init>((java.lang.Throwable) r2)
            throw r0
        L_0x0021:
            com.facetec.sdk.ep r0 = new com.facetec.sdk.ep
            r0.<init>((java.lang.Throwable) r2)
            throw r0
        L_0x0027:
            r2 = move-exception
            r0 = 1
        L_0x0029:
            if (r0 == 0) goto L_0x002e
            com.facetec.sdk.ek r2 = com.facetec.sdk.ek.f11144b
            return r2
        L_0x002e:
            com.facetec.sdk.ep r0 = new com.facetec.sdk.ep
            r0.<init>((java.lang.Throwable) r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fm.a(com.facetec.sdk.gm):com.facetec.sdk.ej");
    }

    public static final class b extends Writer {

        /* renamed from: b  reason: collision with root package name */
        public static int f11350b;

        /* renamed from: d  reason: collision with root package name */
        public static int f11351d;

        /* renamed from: a  reason: collision with root package name */
        private final Appendable f11352a;

        /* renamed from: e  reason: collision with root package name */
        private final d f11353e = new d((byte) 0);

        public static class d implements CharSequence {

            /* renamed from: b  reason: collision with root package name */
            public static int f11354b;

            /* renamed from: d  reason: collision with root package name */
            public static int f11355d;

            /* renamed from: c  reason: collision with root package name */
            char[] f11356c;

            /* renamed from: e  reason: collision with root package name */
            String f11357e;

            private d() {
            }

            public static int e() {
                int i6 = f11355d;
                int i9 = i6 % 8541467;
                f11355d = i6 + 1;
                if (i9 != 0) {
                    return f11354b;
                }
                int maxMemory = (int) Runtime.getRuntime().maxMemory();
                f11354b = maxMemory;
                return maxMemory;
            }

            public final char charAt(int i6) {
                return this.f11356c[i6];
            }

            public final int length() {
                return this.f11356c.length;
            }

            public final CharSequence subSequence(int i6, int i9) {
                return new String(this.f11356c, i6, i9 - i6);
            }

            public final String toString() {
                if (this.f11357e == null) {
                    this.f11357e = new String(this.f11356c);
                }
                return this.f11357e;
            }

            public /* synthetic */ d(byte b9) {
                this();
            }
        }

        public b(Appendable appendable) {
            this.f11352a = appendable;
        }

        public static int d() {
            int i6 = f11351d;
            int i9 = i6 % 5507396;
            f11351d = i6 + 1;
            if (i9 != 0) {
                return f11350b;
            }
            int priority = Thread.currentThread().getPriority();
            f11350b = priority;
            return priority;
        }

        public final void close() {
        }

        public final void flush() {
        }

        public final void write(char[] cArr, int i6, int i9) {
            d dVar = this.f11353e;
            dVar.f11356c = cArr;
            dVar.f11357e = null;
            this.f11352a.append(dVar, i6, i9 + i6);
        }

        public final Writer append(CharSequence charSequence) {
            this.f11352a.append(charSequence);
            return this;
        }

        public final Writer append(CharSequence charSequence, int i6, int i9) {
            this.f11352a.append(charSequence, i6, i9);
            return this;
        }

        public final void write(int i6) {
            this.f11352a.append((char) i6);
        }

        public final void write(String str, int i6, int i9) {
            Objects.requireNonNull(str);
            this.f11352a.append(str, i6, i9 + i6);
        }
    }

    public static void a(ej ejVar, gr grVar) {
        gd.f11513C.b(grVar, ejVar);
    }

    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }

    public static int a() {
        int i6 = f11344a;
        int i9 = i6 % 8244727;
        f11344a = i6 + 1;
        if (i9 != 0) {
            return f11345e;
        }
        int myTid = Process.myTid();
        f11345e = myTid;
        return myTid;
    }
}
