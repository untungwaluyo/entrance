package Q2;

import I7.s;
import L7.g;
import L7.h;
import L7.i;
import L7.j;
import M7.a;
import P6.o;
import V7.p;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.c;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.google.android.gms.internal.measurement.B2;
import com.google.android.gms.internal.measurement.C0555h2;
import com.google.android.gms.internal.measurement.C0560i2;
import com.google.android.gms.internal.measurement.C0585n2;
import com.google.android.gms.internal.measurement.I2;
import com.google.android.gms.internal.measurement.M2;
import com.google.android.gms.internal.measurement.T2;
import com.google.android.gms.internal.measurement.V1;
import com.google.android.gms.internal.measurement.Y1;
import d8.l;
import f8.B;
import f8.C0960p;
import f8.C0966w;
import f8.n0;
import io.sentry.android.replay.u;
import io.sentry.android.replay.viewhierarchy.b;
import io.sentry.android.replay.viewhierarchy.f;
import io.sentry.android.replay.x;
import io.sentry.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import k8.r;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import q8.C1634S;
import q8.C1646l;
import q8.C1651q;
import q8.C1653s;
import r8.C1683e;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static ClassLoader f4763a;

    /* renamed from: b  reason: collision with root package name */
    public static Thread f4764b;

    public static final Object A(r rVar, boolean z9, r rVar2, p pVar) {
        Object obj;
        Object S9;
        try {
            w.b(2, pVar);
            obj = pVar.invoke(rVar2, rVar);
        } catch (B e9) {
            Throwable th = e9.f16195a;
            rVar.R(new C0960p(th, false));
            throw th;
        } catch (Throwable th2) {
            obj = new C0960p(th2, false);
        }
        a aVar = a.f4149a;
        if (obj == aVar || (S9 = rVar.S(obj)) == C0966w.f16285e) {
            return aVar;
        }
        rVar.h0();
        if (!(S9 instanceof C0960p)) {
            return C0966w.x(S9);
        }
        if (!z9) {
            Throwable th3 = ((C0960p) S9).f16264a;
            if ((th3 instanceof n0) && ((n0) th3).f16256a == rVar) {
                if (!(obj instanceof C0960p)) {
                    return obj;
                }
                throw ((C0960p) obj).f16264a;
            }
        }
        throw ((C0960p) S9).f16264a;
    }

    public static void B(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, reflectiveOperationException);
    }

    public static final void C(View view, f fVar, m2 m2Var) {
        if (view instanceof ViewGroup) {
            int i6 = b.f18809a;
            l.D(view.getClass().getName(), "AndroidComposeView", false);
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() != 0) {
                ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
                int childCount = viewGroup.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt != null) {
                        viewGroup.indexOfChild(childAt);
                        f l5 = V3.b.l(childAt, fVar, m2Var);
                        arrayList.add(l5);
                        C(childAt, l5, m2Var);
                    }
                }
                fVar.f18818f = arrayList;
            }
        }
    }

    public static int F(byte[] bArr, int i6, V1 v12) {
        int i9 = i6 + 1;
        byte b9 = bArr[i6];
        if (b9 < 0) {
            return H(b9, bArr, i9, v12);
        }
        v12.f13359a = b9;
        return i9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x008c, code lost:
        if (r1 == null) goto L_0x00a2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.lang.ClassLoader G() {
        /*
            java.lang.Class<Q2.e> r0 = Q2.e.class
            monitor-enter(r0)
            java.lang.ClassLoader r1 = f4763a     // Catch:{ all -> 0x008f }
            if (r1 != 0) goto L_0x00a7
            java.lang.Thread r1 = f4764b     // Catch:{ all -> 0x008f }
            r2 = 0
            if (r1 != 0) goto L_0x0093
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x008f }
            java.lang.Thread r1 = r1.getThread()     // Catch:{ all -> 0x008f }
            java.lang.ThreadGroup r1 = r1.getThreadGroup()     // Catch:{ all -> 0x008f }
            if (r1 != 0) goto L_0x001d
            r1 = r2
            goto L_0x008a
        L_0x001d:
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            monitor-enter(r3)     // Catch:{ all -> 0x008f }
            int r4 = r1.activeGroupCount()     // Catch:{ SecurityException -> 0x0041 }
            java.lang.ThreadGroup[] r5 = new java.lang.ThreadGroup[r4]     // Catch:{ SecurityException -> 0x0041 }
            r1.enumerate(r5)     // Catch:{ SecurityException -> 0x0041 }
            r6 = 0
            r7 = 0
        L_0x002b:
            if (r7 >= r4) goto L_0x0043
            r8 = r5[r7]     // Catch:{ SecurityException -> 0x0041 }
            java.lang.String r9 = "dynamiteLoader"
            java.lang.String r10 = r8.getName()     // Catch:{ SecurityException -> 0x0041 }
            boolean r9 = r9.equals(r10)     // Catch:{ SecurityException -> 0x0041 }
            if (r9 == 0) goto L_0x003c
            goto L_0x0044
        L_0x003c:
            int r7 = r7 + 1
            goto L_0x002b
        L_0x003f:
            r1 = move-exception
            goto L_0x0091
        L_0x0041:
            r1 = move-exception
            goto L_0x0083
        L_0x0043:
            r8 = r2
        L_0x0044:
            if (r8 != 0) goto L_0x004d
            java.lang.ThreadGroup r8 = new java.lang.ThreadGroup     // Catch:{ SecurityException -> 0x0041 }
            java.lang.String r4 = "dynamiteLoader"
            r8.<init>(r1, r4)     // Catch:{ SecurityException -> 0x0041 }
        L_0x004d:
            int r1 = r8.activeCount()     // Catch:{ SecurityException -> 0x0041 }
            java.lang.Thread[] r4 = new java.lang.Thread[r1]     // Catch:{ SecurityException -> 0x0041 }
            r8.enumerate(r4)     // Catch:{ SecurityException -> 0x0041 }
        L_0x0056:
            if (r6 >= r1) goto L_0x006a
            r5 = r4[r6]     // Catch:{ SecurityException -> 0x0041 }
            java.lang.String r7 = "GmsDynamite"
            java.lang.String r9 = r5.getName()     // Catch:{ SecurityException -> 0x0041 }
            boolean r7 = r7.equals(r9)     // Catch:{ SecurityException -> 0x0041 }
            if (r7 == 0) goto L_0x0067
            goto L_0x006b
        L_0x0067:
            int r6 = r6 + 1
            goto L_0x0056
        L_0x006a:
            r5 = r2
        L_0x006b:
            if (r5 != 0) goto L_0x0088
            I8.b r1 = new I8.b     // Catch:{ SecurityException -> 0x0081 }
            java.lang.String r4 = "GmsDynamite"
            r1.<init>(r8, r4)     // Catch:{ SecurityException -> 0x0081 }
            r1.setContextClassLoader(r2)     // Catch:{ SecurityException -> 0x007c }
            r1.start()     // Catch:{ SecurityException -> 0x007c }
            r5 = r1
            goto L_0x0088
        L_0x007c:
            r4 = move-exception
            r5 = r1
            goto L_0x0085
        L_0x007f:
            r4 = r1
            goto L_0x0085
        L_0x0081:
            r1 = move-exception
            goto L_0x007f
        L_0x0083:
            r4 = r1
            r5 = r2
        L_0x0085:
            r4.getMessage()     // Catch:{ all -> 0x003f }
        L_0x0088:
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            r1 = r5
        L_0x008a:
            f4764b = r1     // Catch:{ all -> 0x008f }
            if (r1 != 0) goto L_0x0093
            goto L_0x00a2
        L_0x008f:
            r1 = move-exception
            goto L_0x00ab
        L_0x0091:
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            throw r1     // Catch:{ all -> 0x008f }
        L_0x0093:
            monitor-enter(r1)     // Catch:{ all -> 0x008f }
            java.lang.Thread r3 = f4764b     // Catch:{ SecurityException -> 0x009d }
            java.lang.ClassLoader r2 = r3.getContextClassLoader()     // Catch:{ SecurityException -> 0x009d }
            goto L_0x00a1
        L_0x009b:
            r2 = move-exception
            goto L_0x00a5
        L_0x009d:
            r3 = move-exception
            r3.getMessage()     // Catch:{ all -> 0x009b }
        L_0x00a1:
            monitor-exit(r1)     // Catch:{ all -> 0x009b }
        L_0x00a2:
            f4763a = r2     // Catch:{ all -> 0x008f }
            goto L_0x00a7
        L_0x00a5:
            monitor-exit(r1)     // Catch:{ all -> 0x009b }
            throw r2     // Catch:{ all -> 0x008f }
        L_0x00a7:
            java.lang.ClassLoader r1 = f4763a     // Catch:{ all -> 0x008f }
            monitor-exit(r0)
            return r1
        L_0x00ab:
            monitor-exit(r0)     // Catch:{ all -> 0x008f }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.e.G():java.lang.ClassLoader");
    }

    public static int H(int i6, byte[] bArr, int i9, V1 v12) {
        byte b9 = bArr[i9];
        int i10 = i9 + 1;
        int i11 = i6 & 127;
        if (b9 >= 0) {
            v12.f13359a = i11 | (b9 << 7);
            return i10;
        }
        int i12 = i11 | ((b9 & Byte.MAX_VALUE) << 7);
        int i13 = i9 + 2;
        byte b10 = bArr[i10];
        if (b10 >= 0) {
            v12.f13359a = i12 | (b10 << 14);
            return i13;
        }
        int i14 = i12 | ((b10 & Byte.MAX_VALUE) << 14);
        int i15 = i9 + 3;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            v12.f13359a = i14 | (b11 << 21);
            return i15;
        }
        int i16 = i14 | ((b11 & Byte.MAX_VALUE) << 21);
        int i17 = i9 + 4;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            v12.f13359a = i16 | (b12 << 28);
            return i17;
        }
        int i18 = i16 | ((b12 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i19 = i17 + 1;
            if (bArr[i17] < 0) {
                i17 = i19;
            } else {
                v12.f13359a = i18;
                return i19;
            }
        }
    }

    public static int I(byte[] bArr, int i6, V1 v12) {
        long j = (long) bArr[i6];
        int i9 = i6 + 1;
        if (j >= 0) {
            v12.f13360b = j;
            return i9;
        }
        int i10 = i6 + 2;
        byte b9 = bArr[i9];
        long j5 = (j & 127) | (((long) (b9 & Byte.MAX_VALUE)) << 7);
        int i11 = 7;
        while (b9 < 0) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            i11 += 7;
            j5 |= ((long) (b10 & Byte.MAX_VALUE)) << i11;
            int i13 = i12;
            b9 = b10;
            i10 = i13;
        }
        v12.f13360b = j5;
        return i10;
    }

    public static int J(byte[] bArr, int i6) {
        int i9 = (bArr[i6 + 1] & 255) << 8;
        return ((bArr[i6 + 3] & 255) << 24) | i9 | (bArr[i6] & 255) | ((bArr[i6 + 2] & 255) << 16);
    }

    public static long K(byte[] bArr, int i6) {
        return (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48) | ((((long) bArr[i6 + 7]) & 255) << 56);
    }

    public static int L(byte[] bArr, int i6, V1 v12) {
        int i9;
        int i10;
        byte[] bArr2 = bArr;
        V1 v13 = v12;
        int F4 = F(bArr, i6, v12);
        int i11 = v13.f13359a;
        if (i11 < 0) {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else if (i11 == 0) {
            v13.f13361c = "";
            return F4;
        } else {
            int i12 = T2.f13345a;
            int length = bArr2.length;
            if ((((length - F4) - i11) | F4 | i11) >= 0) {
                int i13 = F4 + i11;
                char[] cArr = new char[i11];
                int i14 = 0;
                while (i10 < i13) {
                    byte b9 = bArr2[i10];
                    if (b9 < 0) {
                        break;
                    }
                    F4 = i10 + 1;
                    cArr[i9] = (char) b9;
                    i14 = i9 + 1;
                }
                while (i10 < i13) {
                    int i15 = i10 + 1;
                    byte b10 = bArr2[i10];
                    if (b10 >= 0) {
                        cArr[i9] = (char) b10;
                        i9++;
                        i10 = i15;
                        while (i10 < i13) {
                            byte b11 = bArr2[i10];
                            if (b11 < 0) {
                                break;
                            }
                            i10++;
                            cArr[i9] = (char) b11;
                            i9++;
                        }
                    } else if (b10 < -32) {
                        if (i15 < i13) {
                            int i16 = i9 + 1;
                            i10 += 2;
                            byte b12 = bArr2[i15];
                            if (b10 < -62 || c.u(b12)) {
                                throw new IOException("Protocol message had invalid UTF-8.");
                            }
                            cArr[i9] = (char) ((b12 & 63) | ((b10 & 31) << 6));
                            i9 = i16;
                        } else {
                            throw new IOException("Protocol message had invalid UTF-8.");
                        }
                    } else if (b10 < -16) {
                        if (i15 < i13 - 1) {
                            int i17 = i9 + 1;
                            int i18 = i10 + 2;
                            byte b13 = bArr2[i15];
                            i10 += 3;
                            byte b14 = bArr2[i18];
                            if (!c.u(b13)) {
                                if (b10 == -32) {
                                    if (b13 >= -96) {
                                        b10 = -32;
                                    }
                                }
                                if (b10 == -19) {
                                    if (b13 < -96) {
                                        b10 = -19;
                                    }
                                }
                                if (!c.u(b14)) {
                                    cArr[i9] = (char) (((b10 & 15) << 12) | ((b13 & 63) << 6) | (b14 & 63));
                                    i9 = i17;
                                }
                            }
                            throw new IOException("Protocol message had invalid UTF-8.");
                        }
                        throw new IOException("Protocol message had invalid UTF-8.");
                    } else if (i15 < i13 - 2) {
                        byte b15 = bArr2[i15];
                        int i19 = i10 + 3;
                        byte b16 = bArr2[i10 + 2];
                        i10 += 4;
                        byte b17 = bArr2[i19];
                        if (!c.u(b15)) {
                            if ((((b15 + 112) + (b10 << 28)) >> 30) == 0 && !c.u(b16) && !c.u(b17)) {
                                int i20 = (b16 & 63) << 6;
                                byte b18 = i20 | ((b15 & 63) << 12) | ((b10 & 7) << 18) | (b17 & 63);
                                cArr[i9] = (char) ((b18 >>> 10) + 55232);
                                cArr[i9 + 1] = (char) ((b18 & 1023) + 56320);
                                i9 += 2;
                            }
                        }
                        throw new IOException("Protocol message had invalid UTF-8.");
                    } else {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                v13.f13361c = new String(cArr, 0, i9);
                return i13;
            }
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(length), Integer.valueOf(F4), Integer.valueOf(i11)}));
        }
    }

    public static int M(byte[] bArr, int i6, V1 v12) {
        int F4 = F(bArr, i6, v12);
        int i9 = v12.f13359a;
        if (i9 < 0) {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else if (i9 > bArr.length - F4) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } else if (i9 == 0) {
            v12.f13361c = Y1.f13388c;
            return F4;
        } else {
            v12.f13361c = Y1.f(bArr, F4, i9);
            return F4 + i9;
        }
    }

    public static int N(I2 i22, byte[] bArr, int i6, int i9, int i10, V1 v12) {
        C0555h2 a3 = i22.a();
        int P9 = P(a3, i22, bArr, i6, i9, i10, v12);
        i22.b(a3);
        v12.f13361c = a3;
        return P9;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int O(java.lang.Object r6, com.google.android.gms.internal.measurement.I2 r7, byte[] r8, int r9, int r10, com.google.android.gms.internal.measurement.V1 r11) {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = H(r9, r8, r0, r11)
            int r9 = r11.f13359a
        L_0x000c:
            r3 = r0
            if (r9 < 0) goto L_0x0036
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x0036
            int r10 = r11.f13362d
            int r10 = r10 + 1
            r11.f13362d = r10
            r0 = 100
            if (r10 >= r0) goto L_0x002e
            int r9 = r9 + r3
            r0 = r7
            r1 = r6
            r2 = r8
            r4 = r9
            r5 = r11
            r0.f(r1, r2, r3, r4, r5)
            int r7 = r11.f13362d
            int r7 = r7 + -1
            r11.f13362d = r7
            r11.f13361c = r6
            return r9
        L_0x002e:
            com.google.android.gms.internal.measurement.q2 r6 = new com.google.android.gms.internal.measurement.q2
            java.lang.String r7 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r6.<init>(r7)
            throw r6
        L_0x0036:
            com.google.android.gms.internal.measurement.q2 r6 = new com.google.android.gms.internal.measurement.q2
            java.lang.String r7 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.e.O(java.lang.Object, com.google.android.gms.internal.measurement.I2, byte[], int, int, com.google.android.gms.internal.measurement.V1):int");
    }

    public static int P(Object obj, I2 i22, byte[] bArr, int i6, int i9, int i10, V1 v12) {
        B2 b22 = (B2) i22;
        int i11 = v12.f13362d + 1;
        v12.f13362d = i11;
        if (i11 < 100) {
            int t2 = b22.t(obj, bArr, i6, i9, i10, v12);
            v12.f13362d--;
            v12.f13361c = obj;
            return t2;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static int Q(int i6, byte[] bArr, int i9, int i10, C0585n2 n2Var, V1 v12) {
        C0560i2 i2Var = (C0560i2) n2Var;
        int F4 = F(bArr, i9, v12);
        i2Var.h(v12.f13359a);
        while (F4 < i10) {
            int F9 = F(bArr, F4, v12);
            if (i6 != v12.f13359a) {
                break;
            }
            F4 = F(bArr, F9, v12);
            i2Var.h(v12.f13359a);
        }
        return F4;
    }

    public static int R(byte[] bArr, int i6, C0585n2 n2Var, V1 v12) {
        C0560i2 i2Var = (C0560i2) n2Var;
        int F4 = F(bArr, i6, v12);
        int i9 = v12.f13359a + F4;
        while (F4 < i9) {
            F4 = F(bArr, F4, v12);
            i2Var.h(v12.f13359a);
        }
        if (F4 == i9) {
            return F4;
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int S(I2 i22, int i6, byte[] bArr, int i9, int i10, C0585n2 n2Var, V1 v12) {
        C0555h2 a3 = i22.a();
        int O9 = O(a3, i22, bArr, i9, i10, v12);
        i22.b(a3);
        v12.f13361c = a3;
        n2Var.add(a3);
        while (O9 < i10) {
            int F4 = F(bArr, O9, v12);
            if (i6 != v12.f13359a) {
                break;
            }
            C0555h2 a7 = i22.a();
            int O10 = O(a7, i22, bArr, F4, i10, v12);
            i22.b(a7);
            v12.f13361c = a7;
            n2Var.add(a7);
            O9 = O10;
        }
        return O9;
    }

    public static int T(int i6, byte[] bArr, int i9, int i10, M2 m22, V1 v12) {
        if ((i6 >>> 3) != 0) {
            int i11 = i6 & 7;
            if (i11 == 0) {
                int I5 = I(bArr, i9, v12);
                m22.d(i6, Long.valueOf(v12.f13360b));
                return I5;
            } else if (i11 == 1) {
                m22.d(i6, Long.valueOf(K(bArr, i9)));
                return i9 + 8;
            } else if (i11 == 2) {
                int F4 = F(bArr, i9, v12);
                int i12 = v12.f13359a;
                if (i12 < 0) {
                    throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                } else if (i12 <= bArr.length - F4) {
                    if (i12 == 0) {
                        m22.d(i6, Y1.f13388c);
                    } else {
                        m22.d(i6, Y1.f(bArr, F4, i12));
                    }
                    return F4 + i12;
                } else {
                    throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
            } else if (i11 == 3) {
                int i13 = (i6 & -8) | 4;
                M2 a3 = M2.a();
                int i14 = v12.f13362d + 1;
                v12.f13362d = i14;
                if (i14 < 100) {
                    int i15 = 0;
                    while (true) {
                        if (i9 >= i10) {
                            break;
                        }
                        int F9 = F(bArr, i9, v12);
                        i15 = v12.f13359a;
                        if (i15 == i13) {
                            i9 = F9;
                            break;
                        }
                        i9 = T(i15, bArr, F9, i10, a3, v12);
                    }
                    v12.f13362d--;
                    if (i9 > i10 || i15 != i13) {
                        throw new IOException("Failed to parse the message.");
                    }
                    m22.d(i6, a3);
                    return i9;
                }
                throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            } else if (i11 == 5) {
                m22.d(i6, Integer.valueOf(J(bArr, i9)));
                return i9 + 4;
            } else {
                throw new IOException("Protocol message contained an invalid tag (zero).");
            }
        } else {
            throw new IOException("Protocol message contained an invalid tag (zero).");
        }
    }

    public static int U(int i6, byte[] bArr, int i9, int i10, V1 v12) {
        if ((i6 >>> 3) != 0) {
            int i11 = i6 & 7;
            if (i11 == 0) {
                return I(bArr, i9, v12);
            }
            if (i11 == 1) {
                return i9 + 8;
            }
            if (i11 == 2) {
                return F(bArr, i9, v12) + v12.f13359a;
            }
            if (i11 == 3) {
                int i12 = (i6 & -8) | 4;
                int i13 = 0;
                while (i9 < i10) {
                    i9 = F(bArr, i9, v12);
                    i13 = v12.f13359a;
                    if (i13 == i12) {
                        break;
                    }
                    i9 = U(i13, bArr, i9, i10, v12);
                }
                if (i9 <= i10 && i13 == i12) {
                    return i9;
                }
                throw new IOException("Failed to parse the message.");
            } else if (i11 == 5) {
                return i9 + 4;
            } else {
                throw new IOException("Protocol message contained an invalid tag (zero).");
            }
        } else {
            throw new IOException("Protocol message contained an invalid tag (zero).");
        }
    }

    public static final void a(View view, u uVar) {
        k.f(uVar, "listener");
        if (view != null && view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().addOnDrawListener(uVar);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public static void d(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void e(int i6, int i9) {
        if (i6 > i9) {
            throw new IndexOutOfBoundsException("toIndex (" + i6 + ") is greater than size (" + i9 + ").");
        }
    }

    public static g f(g gVar, h hVar) {
        k.f(hVar, "key");
        if (k.a(gVar.getKey(), hVar)) {
            return gVar;
        }
        return null;
    }

    public static C1653s g(SSLSession sSLSession) {
        Object obj;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        } else if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") || cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        } else {
            C1646l c9 = C1646l.f22555b.c(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            } else if (!"NONE".equals(protocol)) {
                C1634S.f22503b.getClass();
                C1634S d9 = C1651q.d(protocol);
                try {
                    obj = C1683e.l(sSLSession.getPeerCertificates());
                } catch (SSLPeerUnverifiedException unused) {
                    obj = s.f2836a;
                }
                return new C1653s(d9, c9, C1683e.l(sSLSession.getLocalCertificates()), new A6.f(obj, 23));
            } else {
                throw new IOException("tlsVersion == NONE");
            }
        }
    }

    public static i s(g gVar, h hVar) {
        k.f(hVar, "key");
        if (k.a(gVar.getKey(), hVar)) {
            return j.f3822a;
        }
        return gVar;
    }

    public static o t(boolean z9, String str, String str2, String str3, String str4, String str5, String str6) {
        o oVar = new o();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("userId", str);
            bundle.putString("userName", str2);
            bundle.putString("userAttribute", str3);
            bundle.putString("waktuScan", str4);
            bundle.putString("userStatusLabel", str5);
            bundle.putString("absenDataTitle", str6);
            bundle.putBoolean("isInternetAvailable", z9);
            oVar.V(bundle);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        return oVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static E4.b u(java.lang.String r9) {
        /*
            java.lang.String r0 = "statusLine"
            kotlin.jvm.internal.k.f(r9, r0)
            java.lang.String r0 = "HTTP/1."
            r1 = 0
            boolean r0 = d8.s.A(r9, r0, r1)
            q8.D r2 = q8.C1620D.HTTP_1_0
            q8.D r3 = q8.C1620D.HTTP_1_1
            r4 = 4
            r5 = 32
            java.lang.String r6 = "Unexpected status line: "
            if (r0 == 0) goto L_0x0048
            int r0 = r9.length()
            r1 = 9
            if (r0 < r1) goto L_0x003e
            r0 = 8
            char r0 = r9.charAt(r0)
            if (r0 != r5) goto L_0x003e
            r0 = 7
            char r0 = r9.charAt(r0)
            int r0 = r0 + -48
            if (r0 == 0) goto L_0x005d
            r2 = 1
            if (r0 != r2) goto L_0x0034
            goto L_0x005c
        L_0x0034:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r9 = r6.concat(r9)
            r0.<init>(r9)
            throw r0
        L_0x003e:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r9 = r6.concat(r9)
            r0.<init>(r9)
            throw r0
        L_0x0048:
            java.lang.String r0 = "ICY "
            boolean r0 = d8.s.A(r9, r0, r1)
            if (r0 == 0) goto L_0x0052
            r1 = 4
            goto L_0x005d
        L_0x0052:
            java.lang.String r0 = "SOURCETABLE "
            boolean r0 = d8.s.A(r9, r0, r1)
            if (r0 == 0) goto L_0x00b3
            r1 = 12
        L_0x005c:
            r2 = r3
        L_0x005d:
            int r0 = r9.length()
            int r3 = r1 + 3
            if (r0 < r3) goto L_0x00a9
            java.lang.String r0 = r9.substring(r1, r3)
            java.lang.String r7 = "substring(...)"
            kotlin.jvm.internal.k.e(r0, r7)
            java.lang.Integer r0 = d8.s.B(r0)
            if (r0 == 0) goto L_0x009f
            int r0 = r0.intValue()
            int r8 = r9.length()
            if (r8 <= r3) goto L_0x0097
            char r3 = r9.charAt(r3)
            if (r3 != r5) goto L_0x008d
            int r1 = r1 + r4
            java.lang.String r9 = r9.substring(r1)
            kotlin.jvm.internal.k.e(r9, r7)
            goto L_0x0099
        L_0x008d:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r9 = r6.concat(r9)
            r0.<init>(r9)
            throw r0
        L_0x0097:
            java.lang.String r9 = ""
        L_0x0099:
            E4.b r1 = new E4.b
            r1.<init>((q8.C1620D) r2, (int) r0, (java.lang.String) r9)
            return r1
        L_0x009f:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r9 = r6.concat(r9)
            r0.<init>(r9)
            throw r0
        L_0x00a9:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r9 = r6.concat(r9)
            r0.<init>(r9)
            throw r0
        L_0x00b3:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r9 = r6.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.e.u(java.lang.String):E4.b");
    }

    public static OkHttpGlideModule v(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                Object newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (newInstance instanceof OkHttpGlideModule) {
                    return (OkHttpGlideModule) newInstance;
                }
                throw new RuntimeException(android.support.v4.media.session.h.n(newInstance, "Expected instanceof GlideModule, but found: "));
            } catch (InstantiationException e9) {
                B(cls, e9);
                throw null;
            } catch (IllegalAccessException e10) {
                B(cls, e10);
                throw null;
            } catch (NoSuchMethodException e11) {
                B(cls, e11);
                throw null;
            } catch (InvocationTargetException e12) {
                B(cls, e12);
                throw null;
            }
        } catch (ClassNotFoundException e13) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e13);
        }
    }

    public static i w(g gVar, i iVar) {
        k.f(iVar, "context");
        if (iVar == j.f3822a) {
            return gVar;
        }
        return (i) iVar.w(gVar, new L7.b(1));
    }

    public static final void x(View view, x xVar) {
        if (view != null && view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().removeOnPreDrawListener(xVar);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public static int z(int i6) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i6) * -862048943), 15)) * 461845907);
    }

    public abstract void D(ViewGroup.MarginLayoutParams marginLayoutParams, int i6);

    public abstract void E(ViewGroup.MarginLayoutParams marginLayoutParams, int i6, int i9);

    public abstract int b(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float c(int i6);

    public abstract int h(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(CoordinatorLayout coordinatorLayout);

    public abstract int o();

    public abstract boolean p(float f9);

    public abstract boolean q(View view);

    public abstract boolean r(float f9, float f10);

    public abstract boolean y(View view, float f9);
}
