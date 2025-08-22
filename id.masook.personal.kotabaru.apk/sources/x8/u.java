package x8;

import A1.c;
import I8.B;
import I8.C0109i;
import I8.l;
import d8.i;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Logger;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import q8.C1654t;
import r8.C1681c;
import r8.C1683e;
import t8.C1744b;

public final class u implements Closeable {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f24300d;

    /* renamed from: a  reason: collision with root package name */
    public final B f24301a;

    /* renamed from: b  reason: collision with root package name */
    public final t f24302b;

    /* renamed from: c  reason: collision with root package name */
    public final e f24303c;

    static {
        Logger logger = Logger.getLogger(h.class.getName());
        k.e(logger, "getLogger(...)");
        f24300d = logger;
    }

    public u(B b9) {
        k.f(b9, "source");
        this.f24301a = b9;
        t tVar = new t(b9);
        this.f24302b = tVar;
        this.f24303c = new e(tVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0154, code lost:
        throw new java.io.IOException(kotlin.jvm.internal.j.e(r9, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(boolean r17, x8.p r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            r2 = 2
            r3 = 6
            r4 = 1
            r5 = 0
            I8.B r6 = r1.f24301a     // Catch:{ EOFException -> 0x0259 }
            r7 = 9
            r6.n0(r7)     // Catch:{ EOFException -> 0x0259 }
            I8.B r6 = r1.f24301a
            int r6 = r8.C1681c.n(r6)
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r6 > r7) goto L_0x024d
            I8.B r8 = r1.f24301a
            byte r8 = r8.e()
            r8 = r8 & 255(0xff, float:3.57E-43)
            I8.B r9 = r1.f24301a
            byte r9 = r9.e()
            r10 = r9 & 255(0xff, float:3.57E-43)
            I8.B r11 = r1.f24301a
            int r11 = r11.p()
            r12 = 2147483647(0x7fffffff, float:NaN)
            r12 = r12 & r11
            r13 = 8
            if (r8 == r13) goto L_0x0048
            java.util.logging.Logger r14 = f24300d
            java.util.logging.Level r15 = java.util.logging.Level.FINE
            boolean r15 = r14.isLoggable(r15)
            if (r15 == 0) goto L_0x0048
            java.lang.String r15 = x8.h.b(r12, r6, r8, r10, r4)
            r14.fine(r15)
        L_0x0048:
            r14 = 4
            if (r17 == 0) goto L_0x0066
            if (r8 != r14) goto L_0x004e
            goto L_0x0066
        L_0x004e:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected a SETTINGS frame but was "
            r2.<init>(r3)
            java.lang.String r3 = x8.h.a(r8)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0066:
            r15 = 5
            switch(r8) {
                case 0: goto L_0x0249;
                case 1: goto L_0x0245;
                case 2: goto L_0x0222;
                case 3: goto L_0x01a3;
                case 4: goto L_0x00f9;
                case 5: goto L_0x00f4;
                case 6: goto L_0x00ef;
                case 7: goto L_0x00ea;
                case 8: goto L_0x0072;
                default: goto L_0x006a;
            }
        L_0x006a:
            I8.B r0 = r1.f24301a
            long r2 = (long) r6
            r0.p0(r2)
            goto L_0x024c
        L_0x0072:
            java.lang.String r2 = "TYPE_WINDOW_UPDATE length !=4: "
            if (r6 != r14) goto L_0x00ce
            I8.B r2 = r1.f24301a     // Catch:{ Exception -> 0x00cc }
            int r2 = r2.p()     // Catch:{ Exception -> 0x00cc }
            long r2 = (long) r2
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r2 = r2 & r7
            r7 = 0
            int r5 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x00c4
            java.util.logging.Logger r7 = f24300d
            java.util.logging.Level r8 = java.util.logging.Level.FINE
            boolean r8 = r7.isLoggable(r8)
            if (r8 == 0) goto L_0x0098
            java.lang.String r6 = x8.h.c(r4, r12, r6, r2)
            r7.fine(r6)
        L_0x0098:
            if (r12 != 0) goto L_0x00ab
            x8.q r5 = r0.f24261b
            monitor-enter(r5)
            long r6 = r5.f24282u     // Catch:{ all -> 0x00a8 }
            long r6 = r6 + r2
            r5.f24282u = r6     // Catch:{ all -> 0x00a8 }
            r5.notifyAll()     // Catch:{ all -> 0x00a8 }
            monitor-exit(r5)
            goto L_0x024c
        L_0x00a8:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L_0x00ab:
            x8.q r0 = r0.f24261b
            x8.y r6 = r0.b(r12)
            if (r6 == 0) goto L_0x024c
            monitor-enter(r6)
            long r7 = r6.f24319e     // Catch:{ all -> 0x00c1 }
            long r7 = r7 + r2
            r6.f24319e = r7     // Catch:{ all -> 0x00c1 }
            if (r5 <= 0) goto L_0x00be
            r6.notifyAll()     // Catch:{ all -> 0x00c1 }
        L_0x00be:
            monitor-exit(r6)
            goto L_0x024c
        L_0x00c1:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        L_0x00c4:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ Exception -> 0x00cc }
            java.lang.String r2 = "windowSizeIncrement was 0"
            r0.<init>(r2)     // Catch:{ Exception -> 0x00cc }
            throw r0     // Catch:{ Exception -> 0x00cc }
        L_0x00cc:
            r0 = move-exception
            goto L_0x00e0
        L_0x00ce:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ Exception -> 0x00cc }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00cc }
            r3.<init>(r2)     // Catch:{ Exception -> 0x00cc }
            r3.append(r6)     // Catch:{ Exception -> 0x00cc }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x00cc }
            r0.<init>(r2)     // Catch:{ Exception -> 0x00cc }
            throw r0     // Catch:{ Exception -> 0x00cc }
        L_0x00e0:
            java.util.logging.Logger r2 = f24300d
            java.lang.String r3 = x8.h.b(r12, r6, r13, r10, r4)
            r2.fine(r3)
            throw r0
        L_0x00ea:
            r1.c(r0, r6, r12)
            goto L_0x024c
        L_0x00ef:
            r1.n(r0, r6, r10, r12)
            goto L_0x024c
        L_0x00f4:
            r1.o(r0, r6, r10, r12)
            goto L_0x024c
        L_0x00f9:
            if (r12 != 0) goto L_0x019b
            r8 = r9 & 1
            if (r8 == 0) goto L_0x010b
            if (r6 != 0) goto L_0x0103
            goto L_0x024c
        L_0x0103:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "FRAME_SIZE_ERROR ack frame should be empty!"
            r0.<init>(r2)
            throw r0
        L_0x010b:
            int r8 = r6 % 6
            if (r8 != 0) goto L_0x018f
            x8.C r8 = new x8.C
            r8.<init>()
            a8.c r5 = l1.C1393f.x(r5, r6)
            a8.a r3 = l1.C1393f.w(r5, r3)
            int r5 = r3.f6748a
            int r6 = r3.f6749b
            int r3 = r3.f6750c
            if (r3 <= 0) goto L_0x0126
            if (r5 <= r6) goto L_0x012a
        L_0x0126:
            if (r3 >= 0) goto L_0x0174
            if (r6 > r5) goto L_0x0174
        L_0x012a:
            I8.B r9 = r1.f24301a
            short r10 = r9.u()
            byte[] r11 = r8.C1681c.f22883a
            r11 = 65535(0xffff, float:9.1834E-41)
            r10 = r10 & r11
            int r9 = r9.p()
            if (r10 == r2) goto L_0x0160
            if (r10 == r14) goto L_0x0155
            if (r10 == r15) goto L_0x0141
            goto L_0x016d
        L_0x0141:
            if (r9 < r7) goto L_0x0149
            r11 = 16777215(0xffffff, float:2.3509886E-38)
            if (r9 > r11) goto L_0x0149
            goto L_0x016d
        L_0x0149:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "
            java.lang.String r2 = kotlin.jvm.internal.j.e(r9, r2)
            r0.<init>(r2)
            throw r0
        L_0x0155:
            if (r9 < 0) goto L_0x0158
            goto L_0x016d
        L_0x0158:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"
            r0.<init>(r2)
            throw r0
        L_0x0160:
            if (r9 == 0) goto L_0x016d
            if (r9 != r4) goto L_0x0165
            goto L_0x016d
        L_0x0165:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"
            r0.<init>(r2)
            throw r0
        L_0x016d:
            r8.c(r10, r9)
            if (r5 == r6) goto L_0x0174
            int r5 = r5 + r3
            goto L_0x012a
        L_0x0174:
            x8.q r3 = r0.f24261b
            t8.b r5 = r3.f24270h
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r3 = r3.f24265c
            java.lang.String r7 = " applyAndAckSettings"
            java.lang.String r3 = A1.c.n(r6, r3, r7)
            d8.i r6 = new d8.i
            r6.<init>(r0, r8, r2)
            t8.C1744b.c(r5, r3, r6)
            goto L_0x024c
        L_0x018f:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "TYPE_SETTINGS length % 6 != 0: "
            java.lang.String r2 = kotlin.jvm.internal.j.e(r6, r2)
            r0.<init>(r2)
            throw r0
        L_0x019b:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "TYPE_SETTINGS streamId != 0"
            r0.<init>(r2)
            throw r0
        L_0x01a3:
            if (r6 != r14) goto L_0x0214
            if (r12 == 0) goto L_0x020c
            I8.B r2 = r1.f24301a
            int r2 = r2.p()
            x8.B r3 = x8.C1846b.f24203b
            r3.getClass()
            x8.b[] r3 = x8.C1846b.values()
            int r6 = r3.length
        L_0x01b7:
            if (r5 >= r6) goto L_0x01c2
            r7 = r3[r5]
            int r8 = r7.f24211a
            if (r8 != r2) goto L_0x01c0
            goto L_0x01c3
        L_0x01c0:
            int r5 = r5 + r4
            goto L_0x01b7
        L_0x01c2:
            r7 = 0
        L_0x01c3:
            if (r7 == 0) goto L_0x0200
            x8.q r0 = r0.f24261b
            r0.getClass()
            if (r12 == 0) goto L_0x01f6
            r2 = r11 & 1
            if (r2 != 0) goto L_0x01f6
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r0.f24265c
            r2.append(r3)
            r3 = 91
            r2.append(r3)
            r2.append(r12)
            java.lang.String r3 = "] onReset"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            x8.l r3 = new x8.l
            r3.<init>(r0, r12, r7)
            t8.b r0 = r0.f24271i
            t8.C1744b.c(r0, r2, r3)
            goto L_0x024c
        L_0x01f6:
            x8.y r0 = r0.n(r12)
            if (r0 == 0) goto L_0x024c
            r0.j(r7)
            goto L_0x024c
        L_0x0200:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r3 = "TYPE_RST_STREAM unexpected error code: "
            java.lang.String r2 = kotlin.jvm.internal.j.e(r2, r3)
            r0.<init>(r2)
            throw r0
        L_0x020c:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "TYPE_RST_STREAM streamId == 0"
            r0.<init>(r2)
            throw r0
        L_0x0214:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "TYPE_RST_STREAM length: "
            java.lang.String r3 = " != 4"
            java.lang.String r2 = A1.c.g(r6, r2, r3)
            r0.<init>(r2)
            throw r0
        L_0x0222:
            if (r6 != r15) goto L_0x0237
            if (r12 == 0) goto L_0x022f
            I8.B r0 = r1.f24301a
            r0.p()
            r0.e()
            goto L_0x024c
        L_0x022f:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "TYPE_PRIORITY streamId == 0"
            r0.<init>(r2)
            throw r0
        L_0x0237:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "TYPE_PRIORITY length: "
            java.lang.String r3 = " != 5"
            java.lang.String r2 = A1.c.g(r6, r2, r3)
            r0.<init>(r2)
            throw r0
        L_0x0245:
            r1.e(r0, r6, r10, r12)
            goto L_0x024c
        L_0x0249:
            r1.b(r0, r6, r10, r12)
        L_0x024c:
            return r4
        L_0x024d:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "FRAME_SIZE_ERROR: "
            java.lang.String r2 = kotlin.jvm.internal.j.e(r6, r2)
            r0.<init>(r2)
            throw r0
        L_0x0259:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.u.a(boolean, x8.p):boolean");
    }

    /* JADX WARNING: type inference failed for: r5v10, types: [I8.i, java.lang.Object] */
    public final void b(p pVar, int i6, int i9, int i10) {
        boolean z9;
        byte b9;
        int i11;
        y yVar;
        boolean z10;
        boolean z11;
        p pVar2 = pVar;
        int i12 = i9;
        int i13 = i10;
        if (i13 != 0) {
            if ((i12 & 1) != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if ((i12 & 32) == 0) {
                if ((i12 & 8) != 0) {
                    byte e9 = this.f24301a.e();
                    byte[] bArr = C1681c.f22883a;
                    b9 = e9 & 255;
                    i11 = i6;
                } else {
                    i11 = i6;
                    b9 = 0;
                }
                int a3 = s.a(i11, i12, b9);
                B b10 = this.f24301a;
                k.f(b10, "source");
                pVar2.f24261b.getClass();
                if (i13 == 0 || (i13 & 1) != 0) {
                    y b11 = pVar2.f24261b.b(i13);
                    if (b11 == null) {
                        pVar2.f24261b.t(i13, C1846b.PROTOCOL_ERROR);
                        long j = (long) a3;
                        pVar2.f24261b.p(j);
                        b10.p0(j);
                    } else {
                        TimeZone timeZone = C1683e.f22887a;
                        w wVar = b11.f24322h;
                        long j5 = (long) a3;
                        wVar.getClass();
                        long j9 = j5;
                        while (true) {
                            if (j9 <= 0) {
                                TimeZone timeZone2 = C1683e.f22887a;
                                wVar.f24313f.f24316b.p(j5);
                                wVar.f24313f.f24316b.f24277p.getClass();
                                break;
                            }
                            y yVar2 = wVar.f24313f;
                            synchronized (yVar2) {
                                try {
                                    boolean z12 = wVar.f24309b;
                                    yVar = yVar2;
                                    try {
                                        if (wVar.f24311d.f2893b + j9 > wVar.f24308a) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            b10.p0(j9);
                                            wVar.f24313f.e(C1846b.FLOW_CONTROL_ERROR);
                                            break;
                                        } else if (z12) {
                                            b10.p0(j9);
                                            break;
                                        } else {
                                            long h5 = b10.h(wVar.f24310c, j9);
                                            if (h5 != -1) {
                                                j9 -= h5;
                                                y yVar3 = wVar.f24313f;
                                                synchronized (yVar3) {
                                                    try {
                                                        if (wVar.f24312e) {
                                                            wVar.f24310c.b();
                                                        } else {
                                                            C0109i iVar = wVar.f24311d;
                                                            if (iVar.f2893b == 0) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            iVar.O(wVar.f24310c);
                                                            if (z11) {
                                                                yVar3.notifyAll();
                                                            }
                                                        }
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                            } else {
                                                throw new EOFException();
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    yVar = yVar2;
                                    throw th;
                                }
                            }
                        }
                        if (z9) {
                            b11.i(C1654t.f22613b, true);
                        }
                    }
                } else {
                    q qVar = pVar2.f24261b;
                    qVar.getClass();
                    ? obj = new Object();
                    long j10 = (long) a3;
                    b10.n0(j10);
                    b10.h(obj, j10);
                    C1744b.c(qVar.f24271i, qVar.f24265c + '[' + i13 + "] onData", new j(qVar, i10, obj, a3, z9));
                }
                this.f24301a.p0((long) b9);
                return;
            }
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    public final void c(p pVar, int i6, int i9) {
        C1846b bVar;
        Object[] array;
        if (i6 < 8) {
            throw new IOException(j.e(i6, "TYPE_GOAWAY length < 8: "));
        } else if (i9 == 0) {
            int p5 = this.f24301a.p();
            int p7 = this.f24301a.p();
            int i10 = i6 - 8;
            C1846b.f24203b.getClass();
            C1846b[] values = C1846b.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    bVar = null;
                    break;
                }
                bVar = values[i11];
                if (bVar.f24211a == p7) {
                    break;
                }
                i11++;
            }
            if (bVar != null) {
                l lVar = l.f2894d;
                if (i10 > 0) {
                    lVar = this.f24301a.n((long) i10);
                }
                k.f(lVar, "debugData");
                lVar.d();
                q qVar = pVar.f24261b;
                synchronized (qVar) {
                    array = qVar.f24264b.values().toArray(new y[0]);
                    qVar.f24268f = true;
                }
                for (y yVar : (y[]) array) {
                    if (yVar.f24315a > p5 && yVar.g()) {
                        yVar.j(C1846b.REFUSED_STREAM);
                        pVar.f24261b.n(yVar.f24315a);
                    }
                }
                return;
            }
            throw new IOException(j.e(p7, "TYPE_GOAWAY unexpected error code: "));
        } else {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
    }

    public final void close() {
        this.f24301a.close();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0067, code lost:
        throw new java.io.IOException(kotlin.jvm.internal.j.e(r7, "Header index too large "));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List d(int r6, int r7, int r8, int r9) {
        /*
            r5 = this;
            r0 = 32
            r1 = 64
            r2 = 128(0x80, float:1.794E-43)
            x8.t r3 = r5.f24302b
            r3.f24298e = r6
            r3.f24295b = r6
            r3.f24299f = r7
            r3.f24296c = r8
            r3.f24297d = r9
        L_0x0012:
            x8.e r6 = r5.f24303c
            I8.B r7 = r6.f24224c
            boolean r8 = r7.b()
            java.util.ArrayList r9 = r6.f24223b
            if (r8 != 0) goto L_0x0125
            byte r7 = r7.e()
            byte[] r8 = r8.C1681c.f22883a
            r8 = r7 & 255(0xff, float:3.57E-43)
            if (r8 == r2) goto L_0x011d
            r3 = r7 & 128(0x80, float:1.794E-43)
            if (r3 != r2) goto L_0x0068
            r7 = 127(0x7f, float:1.78E-43)
            int r7 = r6.e(r8, r7)
            int r8 = r7 + -1
            if (r8 < 0) goto L_0x0043
            x8.d[] r3 = x8.g.f24237a
            int r4 = r3.length
            int r4 = r4 + -1
            if (r8 > r4) goto L_0x0043
            r6 = r3[r8]
            r9.add(r6)
            goto L_0x0012
        L_0x0043:
            x8.d[] r3 = x8.g.f24237a
            int r3 = r3.length
            int r8 = r8 - r3
            int r3 = r6.f24226e
            int r3 = r3 + 1
            int r3 = r3 + r8
            if (r3 < 0) goto L_0x005c
            x8.d[] r6 = r6.f24225d
            int r8 = r6.length
            if (r3 >= r8) goto L_0x005c
            r6 = r6[r3]
            kotlin.jvm.internal.k.c(r6)
            r9.add(r6)
            goto L_0x0012
        L_0x005c:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r8 = "Header index too large "
            java.lang.String r7 = kotlin.jvm.internal.j.e(r7, r8)
            r6.<init>(r7)
            throw r6
        L_0x0068:
            if (r8 != r1) goto L_0x0080
            x8.d[] r7 = x8.g.f24237a
            I8.l r7 = r6.d()
            x8.g.a(r7)
            I8.l r8 = r6.d()
            x8.d r9 = new x8.d
            r9.<init>((I8.l) r7, (I8.l) r8)
            r6.c(r9)
            goto L_0x0012
        L_0x0080:
            r3 = r7 & 64
            if (r3 != r1) goto L_0x009e
            r7 = 63
            int r7 = r6.e(r8, r7)
            int r7 = r7 + -1
            I8.l r7 = r6.b(r7)
            I8.l r8 = r6.d()
            x8.d r9 = new x8.d
            r9.<init>((I8.l) r7, (I8.l) r8)
            r6.c(r9)
            goto L_0x0012
        L_0x009e:
            r7 = r7 & r0
            if (r7 != r0) goto L_0x00e5
            r7 = 31
            int r7 = r6.e(r8, r7)
            r6.f24222a = r7
            if (r7 < 0) goto L_0x00cf
            r8 = 4096(0x1000, float:5.74E-42)
            if (r7 > r8) goto L_0x00cf
            int r8 = r6.f24228g
            if (r7 >= r8) goto L_0x0012
            if (r7 != 0) goto L_0x00c9
            x8.d[] r7 = r6.f24225d
            r8 = 0
            I7.m.e0(r7, r8, 0, r7.length)
            x8.d[] r7 = r6.f24225d
            int r7 = r7.length
            int r7 = r7 + -1
            r6.f24226e = r7
            r7 = 0
            r6.f24227f = r7
            r6.f24228g = r7
            goto L_0x0012
        L_0x00c9:
            int r8 = r8 - r7
            r6.a(r8)
            goto L_0x0012
        L_0x00cf:
            java.io.IOException r7 = new java.io.IOException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Invalid dynamic table size update "
            r8.<init>(r9)
            int r6 = r6.f24222a
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r7.<init>(r6)
            throw r7
        L_0x00e5:
            r7 = 16
            if (r8 == r7) goto L_0x0106
            if (r8 != 0) goto L_0x00ec
            goto L_0x0106
        L_0x00ec:
            r7 = 15
            int r7 = r6.e(r8, r7)
            int r7 = r7 + -1
            I8.l r7 = r6.b(r7)
            I8.l r6 = r6.d()
            x8.d r8 = new x8.d
            r8.<init>((I8.l) r7, (I8.l) r6)
            r9.add(r8)
            goto L_0x0012
        L_0x0106:
            x8.d[] r7 = x8.g.f24237a
            I8.l r7 = r6.d()
            x8.g.a(r7)
            I8.l r6 = r6.d()
            x8.d r8 = new x8.d
            r8.<init>((I8.l) r7, (I8.l) r6)
            r9.add(r8)
            goto L_0x0012
        L_0x011d:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r7 = "index == 0"
            r6.<init>(r7)
            throw r6
        L_0x0125:
            java.util.List r6 = I7.n.p0(r9)
            r9.clear()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.u.d(int, int, int, int):java.util.List");
    }

    public final void e(p pVar, int i6, int i9, int i10) {
        boolean z9;
        byte b9;
        if (i10 != 0) {
            boolean z10 = false;
            if ((i9 & 1) != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if ((i9 & 8) != 0) {
                byte e9 = this.f24301a.e();
                byte[] bArr = C1681c.f22883a;
                b9 = e9 & 255;
            } else {
                b9 = 0;
            }
            if ((i9 & 32) != 0) {
                B b10 = this.f24301a;
                b10.p();
                b10.e();
                byte[] bArr2 = C1681c.f22883a;
                i6 -= 5;
            }
            List d9 = d(s.a(i6, i9, b9), b9, i9, i10);
            pVar.f24261b.getClass();
            if (i10 != 0 && (i10 & 1) == 0) {
                z10 = true;
            }
            if (z10) {
                q qVar = pVar.f24261b;
                qVar.getClass();
                C1744b.c(qVar.f24271i, qVar.f24265c + '[' + i10 + "] onHeaders", new k(qVar, i10, d9, z9));
                return;
            }
            q qVar2 = pVar.f24261b;
            synchronized (qVar2) {
                y b11 = qVar2.b(i10);
                if (b11 != null) {
                    b11.i(C1683e.i(d9), z9);
                } else if (!qVar2.f24268f) {
                    if (i10 > qVar2.f24266d) {
                        if (i10 % 2 != qVar2.f24267e % 2) {
                            y yVar = new y(i10, qVar2, false, z9, C1683e.i(d9));
                            qVar2.f24266d = i10;
                            qVar2.f24264b.put(Integer.valueOf(i10), yVar);
                            C1744b.c(qVar2.f24269g.d(), qVar2.f24265c + '[' + i10 + "] onStream", new i(qVar2, yVar, 1));
                        }
                    }
                }
            }
        } else {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
    }

    public final void n(p pVar, int i6, int i9, int i10) {
        if (i6 != 8) {
            throw new IOException(j.e(i6, "TYPE_PING length != 8: "));
        } else if (i10 == 0) {
            int p5 = this.f24301a.p();
            int p7 = this.f24301a.p();
            if ((i9 & 1) != 0) {
                q qVar = pVar.f24261b;
                synchronized (qVar) {
                    if (p5 == 1) {
                        qVar.f24273l++;
                    } else if (p5 == 2) {
                        qVar.f24275n++;
                    } else if (p5 == 3) {
                        try {
                            qVar.notifyAll();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return;
            }
            C1744b.c(pVar.f24261b.f24270h, c.n(new StringBuilder(), pVar.f24261b.f24265c, " ping"), new o(pVar.f24261b, p5, p7));
        } else {
            throw new IOException("TYPE_PING streamId != 0");
        }
    }

    public final void o(p pVar, int i6, int i9, int i10) {
        byte b9;
        if (i10 != 0) {
            if ((i9 & 8) != 0) {
                byte e9 = this.f24301a.e();
                byte[] bArr = C1681c.f22883a;
                b9 = e9 & 255;
            } else {
                b9 = 0;
            }
            int p5 = this.f24301a.p() & Integer.MAX_VALUE;
            List d9 = d(s.a(i6 - 4, i9, b9), b9, i9, i10);
            q qVar = pVar.f24261b;
            qVar.getClass();
            synchronized (qVar) {
                if (qVar.f24285y.contains(Integer.valueOf(p5))) {
                    qVar.t(p5, C1846b.PROTOCOL_ERROR);
                    return;
                }
                qVar.f24285y.add(Integer.valueOf(p5));
                C1744b bVar = qVar.f24271i;
                C1744b.c(bVar, qVar.f24265c + '[' + p5 + "] onRequest", new k(qVar, p5, (Object) d9, 0));
                return;
            }
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }
}
