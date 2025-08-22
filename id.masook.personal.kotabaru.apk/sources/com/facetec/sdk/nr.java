package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.pi;
import java.lang.ref.Reference;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class nr {

    /* renamed from: c  reason: collision with root package name */
    static final Executor f12039c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), or.b("OkHttp ConnectionPool", true));

    /* renamed from: f  reason: collision with root package name */
    static final /* synthetic */ boolean f12040f = true;

    /* renamed from: a  reason: collision with root package name */
    final Deque<pc> f12041a;

    /* renamed from: b  reason: collision with root package name */
    final pd f12042b;

    /* renamed from: d  reason: collision with root package name */
    final Runnable f12043d;

    /* renamed from: e  reason: collision with root package name */
    final int f12044e;

    /* renamed from: g  reason: collision with root package name */
    private final long f12045g;
    boolean j;

    public nr() {
        this(TimeUnit.MINUTES);
    }

    public final long c(long j5) {
        int size;
        synchronized (this) {
            try {
                pc pcVar = null;
                long j9 = Long.MIN_VALUE;
                int i6 = 0;
                int i9 = 0;
                for (pc next : this.f12041a) {
                    List<Reference<pi>> list = next.f12450l;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= list.size()) {
                            size = list.size();
                            break;
                        }
                        Reference reference = list.get(i10);
                        if (reference.get() != null) {
                            i10++;
                        } else {
                            StringBuilder sb = new StringBuilder("A connection to ");
                            sb.append(next.b().e().d());
                            sb.append(" was leaked. Did you forget to close a response body?");
                            qp.f().d(sb.toString(), ((pi.c) reference).f12497b);
                            list.remove(i10);
                            next.f12445f = true;
                            if (list.isEmpty()) {
                                next.f12449k = j5 - this.f12045g;
                                size = 0;
                                break;
                            }
                        }
                    }
                    if (size > 0) {
                        i9++;
                    } else {
                        i6++;
                        long j10 = j5 - next.f12449k;
                        if (j10 > j9) {
                            pcVar = next;
                            j9 = j10;
                        }
                    }
                }
                long j11 = this.f12045g;
                if (j9 < j11) {
                    if (i6 <= this.f12044e) {
                        if (i6 > 0) {
                            long j12 = j11 - j9;
                            return j12;
                        } else if (i9 > 0) {
                            return j11;
                        } else {
                            this.j = false;
                            return -1;
                        }
                    }
                }
                this.f12041a.remove(pcVar);
                or.b(pcVar.d());
                return 0;
            } finally {
            }
        }
    }

    private nr(TimeUnit timeUnit) {
        this.f12043d = new Runnable() {
            private static final byte[] $$a = null;
            private static final int $$b = 0;

            /* renamed from: a  reason: collision with root package name */
            private static long f12046a = 251945181873642129L;

            /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String $$c(short r7, byte r8, int r9) {
                /*
                    int r9 = r9 * 4
                    int r9 = r9 + 4
                    int r8 = r8 * 3
                    int r8 = r8 + 1
                    byte[] r0 = $$a
                    int r7 = r7 * 2
                    int r7 = 118 - r7
                    byte[] r1 = new byte[r8]
                    r2 = 0
                    if (r0 != 0) goto L_0x0017
                    r3 = r8
                    r7 = r9
                    r5 = 0
                    goto L_0x002a
                L_0x0017:
                    r3 = 0
                    r6 = r9
                    r9 = r7
                    r7 = r6
                L_0x001b:
                    byte r4 = (byte) r9
                    int r5 = r3 + 1
                    r1[r3] = r4
                    if (r5 != r8) goto L_0x0028
                    java.lang.String r7 = new java.lang.String
                    r7.<init>(r1, r2)
                    return r7
                L_0x0028:
                    byte r3 = r0[r7]
                L_0x002a:
                    int r3 = -r3
                    int r9 = r9 + r3
                    int r7 = r7 + 1
                    r3 = r5
                    goto L_0x001b
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nr.AnonymousClass2.$$c(short, byte, int):java.lang.String");
            }

            static {
                init$0();
            }

            private static void d(String str, int i6, Object[] objArr) {
                Object obj;
                if (str != null) {
                    obj = str.toCharArray();
                } else {
                    obj = str;
                }
                hg hgVar = new hg();
                char[] b9 = hg.b(f12046a ^ -2999983094288759713L, (char[]) obj, i6);
                hgVar.f11805e = 4;
                while (true) {
                    int i9 = hgVar.f11805e;
                    if (i9 < b9.length) {
                        int i10 = i9 - 4;
                        hgVar.f11804d = i10;
                        long j = (long) (b9[i9] ^ b9[i9 % 4]);
                        long j5 = (long) i10;
                        try {
                            Object[] objArr2 = new Object[3];
                            objArr2[2] = Long.valueOf(f12046a);
                            objArr2[1] = Long.valueOf(j5);
                            objArr2[0] = Long.valueOf(j);
                            Object c9 = jf.c(-797244403);
                            if (c9 == null) {
                                byte b10 = (byte) 0;
                                byte b11 = (byte) b10;
                                String $$c = $$c(b10, b11, (byte) b11);
                                Class cls = Long.TYPE;
                                c9 = jf.c(25 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) (-1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))), Color.green(0) + 364, 14696483, false, $$c, new Class[]{cls, cls, cls});
                            }
                            b9[i9] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                            Object[] objArr3 = new Object[2];
                            objArr3[1] = hgVar;
                            objArr3[0] = hgVar;
                            Object c10 = jf.c(789480839);
                            if (c10 == null) {
                                Class<Object> cls2 = Object.class;
                                c10 = jf.c(22 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 61294), 191 - TextUtils.getTrimmedLength(""), -6962775, false, "y", new Class[]{cls2, cls2});
                            }
                            ((Method) c10).invoke((Object) null, objArr3);
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th;
                        }
                    } else {
                        objArr[0] = new String(b9, 4, b9.length - 4);
                        return;
                    }
                }
            }

            public static void init$0() {
                $$a = new byte[]{4, -51, 84, 16};
                $$b = 25;
            }

            /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
            /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x005c */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void run() {
                /*
                    r6 = this;
                L_0x0000:
                    com.facetec.sdk.nr r0 = com.facetec.sdk.nr.this
                    java.lang.String r1 = "㰂㱨ᰙꏛ슶ḱ嗕䜔짞飜⚄?쨕ឦꩮ孽䷙銴ㄐ잡"
                    r2 = 0
                    int r3 = android.graphics.Color.red(r2)     // Catch:{ all -> 0x0060 }
                    r4 = 1
                    java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x0060 }
                    d(r1, r3, r5)     // Catch:{ all -> 0x0060 }
                    r1 = r5[r2]     // Catch:{ all -> 0x0060 }
                    java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0060 }
                    java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x0060 }
                    java.lang.String r3 = "⁠‎ꓓ뀋穼෹優嬌촯–㕀?"
                    int r5 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0060 }
                    int r5 = r5 >> 16
                    java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch:{ all -> 0x0060 }
                    d(r3, r5, r4)     // Catch:{ all -> 0x0060 }
                    r2 = r4[r2]     // Catch:{ all -> 0x0060 }
                    java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0060 }
                    r3 = 0
                    java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch:{ all -> 0x0060 }
                    java.lang.Object r1 = r1.invoke(r3, r3)     // Catch:{ all -> 0x0060 }
                    java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x0060 }
                    long r1 = r1.longValue()     // Catch:{ all -> 0x0060 }
                    long r0 = r0.c(r1)
                    r2 = -1
                    int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r4 != 0) goto L_0x0042
                    return
                L_0x0042:
                    r2 = 0
                    int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r4 <= 0) goto L_0x0000
                    r2 = 1000000(0xf4240, double:4.940656E-318)
                    long r4 = r0 / r2
                    long r2 = r2 * r4
                    long r0 = r0 - r2
                    com.facetec.sdk.nr r2 = com.facetec.sdk.nr.this
                    monitor-enter(r2)
                    com.facetec.sdk.nr r3 = com.facetec.sdk.nr.this     // Catch:{ InterruptedException -> 0x005c }
                    int r1 = (int) r0     // Catch:{ InterruptedException -> 0x005c }
                    r3.wait(r4, r1)     // Catch:{ InterruptedException -> 0x005c }
                    goto L_0x005c
                L_0x005a:
                    r0 = move-exception
                    goto L_0x005e
                L_0x005c:
                    monitor-exit(r2)     // Catch:{ all -> 0x005a }
                    goto L_0x0000
                L_0x005e:
                    monitor-exit(r2)
                    throw r0
                L_0x0060:
                    r0 = move-exception
                    java.lang.Throwable r1 = r0.getCause()
                    if (r1 == 0) goto L_0x0068
                    throw r1
                L_0x0068:
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nr.AnonymousClass2.run():void");
            }
        };
        this.f12041a = new ArrayDeque();
        this.f12042b = new pd();
        this.f12044e = 5;
        this.f12045g = timeUnit.toNanos(5);
    }
}
