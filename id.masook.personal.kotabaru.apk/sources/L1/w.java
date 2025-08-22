package l1;

import A1.c;
import android.os.Build;
import c1.C0432a;
import c1.E;
import c1.I;
import c1.x;
import kotlin.jvm.internal.k;

public abstract class w {
    public static final int backoffPolicyToInt(C0432a aVar) {
        k.f(aVar, "backoffPolicy");
        int ordinal = aVar.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        if (ordinal == 1) {
            return 1;
        }
        throw new RuntimeException();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0047, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        w.C1807a.d(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004b, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.Set<c1.C0435d> byteArrayToSetOfTriggers(byte[] r9) {
        /*
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.k.f(r9, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            int r1 = r9.length
            if (r1 != 0) goto L_0x000e
            return r0
        L_0x000e:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r9)
            r9 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x0044 }
            r2.<init>(r1)     // Catch:{ IOException -> 0x0044 }
            int r3 = r2.readInt()     // Catch:{ all -> 0x003c }
            r4 = 0
        L_0x001e:
            if (r4 >= r3) goto L_0x003e
            java.lang.String r5 = r2.readUTF()     // Catch:{ all -> 0x003c }
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ all -> 0x003c }
            boolean r6 = r2.readBoolean()     // Catch:{ all -> 0x003c }
            c1.d r7 = new c1.d     // Catch:{ all -> 0x003c }
            java.lang.String r8 = "uri"
            kotlin.jvm.internal.k.e(r5, r8)     // Catch:{ all -> 0x003c }
            r7.<init>(r5, r6)     // Catch:{ all -> 0x003c }
            r0.add(r7)     // Catch:{ all -> 0x003c }
            int r4 = r4 + 1
            goto L_0x001e
        L_0x003c:
            r3 = move-exception
            goto L_0x0046
        L_0x003e:
            w.C1807a.d(r2, r9)     // Catch:{ IOException -> 0x0044 }
            goto L_0x004f
        L_0x0042:
            r9 = move-exception
            goto L_0x0053
        L_0x0044:
            r2 = move-exception
            goto L_0x004c
        L_0x0046:
            throw r3     // Catch:{ all -> 0x0047 }
        L_0x0047:
            r4 = move-exception
            w.C1807a.d(r2, r3)     // Catch:{ IOException -> 0x0044 }
            throw r4     // Catch:{ IOException -> 0x0044 }
        L_0x004c:
            r2.printStackTrace()     // Catch:{ all -> 0x0042 }
        L_0x004f:
            w.C1807a.d(r1, r9)
            return r0
        L_0x0053:
            throw r9     // Catch:{ all -> 0x0054 }
        L_0x0054:
            r0 = move-exception
            w.C1807a.d(r1, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.w.byteArrayToSetOfTriggers(byte[]):java.util.Set");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00c1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00c2, code lost:
        w.C1807a.d(r3, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00c5, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final byte[] fromNetworkRequest$work_runtime_release(m1.f r11) {
        /*
            r0 = 30
            r1 = 10
            java.lang.String r2 = "requestCompat"
            kotlin.jvm.internal.k.f(r11, r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            r4 = 0
            if (r2 >= r3) goto L_0x0013
            byte[] r11 = new byte[r4]
            return r11
        L_0x0013:
            android.net.NetworkRequest r11 = r11.f20521a
            if (r11 != 0) goto L_0x001a
            byte[] r11 = new byte[r4]
            return r11
        L_0x001a:
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            java.io.ObjectOutputStream r5 = new java.io.ObjectOutputStream     // Catch:{ all -> 0x00b8 }
            r5.<init>(r3)     // Catch:{ all -> 0x00b8 }
            r6 = 31
            if (r2 < r6) goto L_0x0032
            int[] r1 = r11.getTransportTypes()     // Catch:{ all -> 0x0096 }
            java.lang.String r2 = "request.transportTypes"
            kotlin.jvm.internal.k.e(r1, r2)     // Catch:{ all -> 0x0096 }
            goto L_0x0055
        L_0x0032:
            int[] r2 = new int[r1]     // Catch:{ all -> 0x0096 }
            r2 = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5} // fill-array     // Catch:{ all -> 0x0096 }
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x0096 }
            r7.<init>()     // Catch:{ all -> 0x0096 }
            r8 = 0
        L_0x003d:
            if (r8 >= r1) goto L_0x0051
            r9 = r2[r8]     // Catch:{ all -> 0x0096 }
            boolean r10 = r11.hasTransport(r9)     // Catch:{ all -> 0x0096 }
            if (r10 == 0) goto L_0x004e
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0096 }
            r7.add(r9)     // Catch:{ all -> 0x0096 }
        L_0x004e:
            int r8 = r8 + 1
            goto L_0x003d
        L_0x0051:
            int[] r1 = I7.n.o0(r7)     // Catch:{ all -> 0x0096 }
        L_0x0055:
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0096 }
            if (r2 < r6) goto L_0x0063
            int[] r11 = r11.getCapabilities()     // Catch:{ all -> 0x0096 }
            java.lang.String r0 = "request.capabilities"
            kotlin.jvm.internal.k.e(r11, r0)     // Catch:{ all -> 0x0096 }
            goto L_0x0086
        L_0x0063:
            int[] r2 = new int[r0]     // Catch:{ all -> 0x0096 }
            r2 = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9} // fill-array     // Catch:{ all -> 0x0096 }
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x0096 }
            r6.<init>()     // Catch:{ all -> 0x0096 }
            r7 = 0
        L_0x006e:
            if (r7 >= r0) goto L_0x0082
            r8 = r2[r7]     // Catch:{ all -> 0x0096 }
            boolean r9 = r11.hasCapability(r8)     // Catch:{ all -> 0x0096 }
            if (r9 == 0) goto L_0x007f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0096 }
            r6.add(r8)     // Catch:{ all -> 0x0096 }
        L_0x007f:
            int r7 = r7 + 1
            goto L_0x006e
        L_0x0082:
            int[] r11 = I7.n.o0(r6)     // Catch:{ all -> 0x0096 }
        L_0x0086:
            int r0 = r1.length     // Catch:{ all -> 0x0096 }
            r5.writeInt(r0)     // Catch:{ all -> 0x0096 }
            int r0 = r1.length     // Catch:{ all -> 0x0096 }
            r2 = 0
        L_0x008c:
            if (r2 >= r0) goto L_0x0098
            r6 = r1[r2]     // Catch:{ all -> 0x0096 }
            r5.writeInt(r6)     // Catch:{ all -> 0x0096 }
            int r2 = r2 + 1
            goto L_0x008c
        L_0x0096:
            r11 = move-exception
            goto L_0x00ba
        L_0x0098:
            int r0 = r11.length     // Catch:{ all -> 0x0096 }
            r5.writeInt(r0)     // Catch:{ all -> 0x0096 }
            int r0 = r11.length     // Catch:{ all -> 0x0096 }
        L_0x009d:
            if (r4 >= r0) goto L_0x00a7
            r1 = r11[r4]     // Catch:{ all -> 0x0096 }
            r5.writeInt(r1)     // Catch:{ all -> 0x0096 }
            int r4 = r4 + 1
            goto L_0x009d
        L_0x00a7:
            r11 = 0
            w.C1807a.d(r5, r11)     // Catch:{ all -> 0x00b8 }
            w.C1807a.d(r3, r11)
            byte[] r11 = r3.toByteArray()
            java.lang.String r0 = "outputStream.toByteArray()"
            kotlin.jvm.internal.k.e(r11, r0)
            return r11
        L_0x00b8:
            r11 = move-exception
            goto L_0x00c0
        L_0x00ba:
            throw r11     // Catch:{ all -> 0x00bb }
        L_0x00bb:
            r0 = move-exception
            w.C1807a.d(r5, r11)     // Catch:{ all -> 0x00b8 }
            throw r0     // Catch:{ all -> 0x00b8 }
        L_0x00c0:
            throw r11     // Catch:{ all -> 0x00c1 }
        L_0x00c1:
            r0 = move-exception
            w.C1807a.d(r3, r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.w.fromNetworkRequest$work_runtime_release(m1.f):byte[]");
    }

    public static final C0432a intToBackoffPolicy(int i6) {
        if (i6 == 0) {
            return C0432a.f9000a;
        }
        if (i6 == 1) {
            return C0432a.f9001b;
        }
        throw new IllegalArgumentException(c.g(i6, "Could not convert ", " to BackoffPolicy"));
    }

    public static final x intToNetworkType(int i6) {
        if (i6 == 0) {
            return x.f9057a;
        }
        if (i6 == 1) {
            return x.f9058b;
        }
        if (i6 == 2) {
            return x.f9059c;
        }
        if (i6 == 3) {
            return x.f9060d;
        }
        if (i6 == 4) {
            return x.f9061e;
        }
        if (Build.VERSION.SDK_INT >= 30 && i6 == 5) {
            return x.f9062f;
        }
        throw new IllegalArgumentException(c.g(i6, "Could not convert ", " to NetworkType"));
    }

    public static final E intToOutOfQuotaPolicy(int i6) {
        if (i6 == 0) {
            return E.f8963a;
        }
        if (i6 == 1) {
            return E.f8964b;
        }
        throw new IllegalArgumentException(c.g(i6, "Could not convert ", " to OutOfQuotaPolicy"));
    }

    public static final I intToState(int i6) {
        if (i6 == 0) {
            return I.f8974a;
        }
        if (i6 == 1) {
            return I.f8975b;
        }
        if (i6 == 2) {
            return I.f8976c;
        }
        if (i6 == 3) {
            return I.f8977d;
        }
        if (i6 == 4) {
            return I.f8978e;
        }
        if (i6 == 5) {
            return I.f8979f;
        }
        throw new IllegalArgumentException(c.g(i6, "Could not convert ", " to State"));
    }

    public static final int networkTypeToInt(x xVar) {
        k.f(xVar, "networkType");
        int ordinal = xVar.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        if (ordinal == 1) {
            return 1;
        }
        if (ordinal == 2) {
            return 2;
        }
        if (ordinal == 3) {
            return 3;
        }
        if (ordinal == 4) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && xVar == x.f9062f) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + xVar + " to int");
    }

    public static final int outOfQuotaPolicyToInt(E e9) {
        k.f(e9, "policy");
        int ordinal = e9.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        if (ordinal == 1) {
            return 1;
        }
        throw new RuntimeException();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0055, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        w.C1807a.d(r1, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0059, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005b, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005c, code lost:
        w.C1807a.d(r0, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x005f, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final byte[] setOfTriggersToByteArray(java.util.Set<c1.C0435d> r4) {
        /*
            java.lang.String r0 = "triggers"
            kotlin.jvm.internal.k.f(r4, r0)
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L_0x000f
            r4 = 0
            byte[] r4 = new byte[r4]
            return r4
        L_0x000f:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch:{ all -> 0x0052 }
            r1.<init>(r0)     // Catch:{ all -> 0x0052 }
            int r2 = r4.size()     // Catch:{ all -> 0x003f }
            r1.writeInt(r2)     // Catch:{ all -> 0x003f }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x003f }
        L_0x0024:
            boolean r2 = r4.hasNext()     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x0041
            java.lang.Object r2 = r4.next()     // Catch:{ all -> 0x003f }
            c1.d r2 = (c1.C0435d) r2     // Catch:{ all -> 0x003f }
            android.net.Uri r3 = r2.f9016a     // Catch:{ all -> 0x003f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x003f }
            r1.writeUTF(r3)     // Catch:{ all -> 0x003f }
            boolean r2 = r2.f9017b     // Catch:{ all -> 0x003f }
            r1.writeBoolean(r2)     // Catch:{ all -> 0x003f }
            goto L_0x0024
        L_0x003f:
            r4 = move-exception
            goto L_0x0054
        L_0x0041:
            r4 = 0
            w.C1807a.d(r1, r4)     // Catch:{ all -> 0x0052 }
            w.C1807a.d(r0, r4)
            byte[] r4 = r0.toByteArray()
            java.lang.String r0 = "outputStream.toByteArray()"
            kotlin.jvm.internal.k.e(r4, r0)
            return r4
        L_0x0052:
            r4 = move-exception
            goto L_0x005a
        L_0x0054:
            throw r4     // Catch:{ all -> 0x0055 }
        L_0x0055:
            r2 = move-exception
            w.C1807a.d(r1, r4)     // Catch:{ all -> 0x0052 }
            throw r2     // Catch:{ all -> 0x0052 }
        L_0x005a:
            throw r4     // Catch:{ all -> 0x005b }
        L_0x005b:
            r1 = move-exception
            w.C1807a.d(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.w.setOfTriggersToByteArray(java.util.Set):byte[]");
    }

    public static final int stateToInt(I i6) {
        k.f(i6, "state");
        int ordinal = i6.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        if (ordinal == 1) {
            return 1;
        }
        if (ordinal == 2) {
            return 2;
        }
        if (ordinal == 3) {
            return 3;
        }
        if (ordinal == 4) {
            return 4;
        }
        if (ordinal == 5) {
            return 5;
        }
        throw new RuntimeException();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0054, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0055, code lost:
        w.C1807a.d(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0058, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final m1.f toNetworkRequest$work_runtime_release(byte[] r7) {
        /*
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.k.f(r7, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 0
            if (r0 < r1) goto L_0x0059
            int r0 = r7.length
            if (r0 != 0) goto L_0x0010
            goto L_0x0059
        L_0x0010:
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r7)
            java.io.ObjectInputStream r7 = new java.io.ObjectInputStream     // Catch:{ all -> 0x004b }
            r7.<init>(r0)     // Catch:{ all -> 0x004b }
            int r1 = r7.readInt()     // Catch:{ all -> 0x002d }
            int[] r3 = new int[r1]     // Catch:{ all -> 0x002d }
            r4 = 0
            r5 = 0
        L_0x0022:
            if (r5 >= r1) goto L_0x002f
            int r6 = r7.readInt()     // Catch:{ all -> 0x002d }
            r3[r5] = r6     // Catch:{ all -> 0x002d }
            int r5 = r5 + 1
            goto L_0x0022
        L_0x002d:
            r1 = move-exception
            goto L_0x004d
        L_0x002f:
            int r1 = r7.readInt()     // Catch:{ all -> 0x002d }
            int[] r5 = new int[r1]     // Catch:{ all -> 0x002d }
        L_0x0035:
            if (r4 >= r1) goto L_0x0040
            int r6 = r7.readInt()     // Catch:{ all -> 0x002d }
            r5[r4] = r6     // Catch:{ all -> 0x002d }
            int r4 = r4 + 1
            goto L_0x0035
        L_0x0040:
            m1.f r1 = m1.g.d(r5, r3)     // Catch:{ all -> 0x002d }
            w.C1807a.d(r7, r2)     // Catch:{ all -> 0x004b }
            w.C1807a.d(r0, r2)
            return r1
        L_0x004b:
            r7 = move-exception
            goto L_0x0053
        L_0x004d:
            throw r1     // Catch:{ all -> 0x004e }
        L_0x004e:
            r2 = move-exception
            w.C1807a.d(r7, r1)     // Catch:{ all -> 0x004b }
            throw r2     // Catch:{ all -> 0x004b }
        L_0x0053:
            throw r7     // Catch:{ all -> 0x0054 }
        L_0x0054:
            r1 = move-exception
            w.C1807a.d(r0, r7)
            throw r1
        L_0x0059:
            m1.f r7 = new m1.f
            r7.<init>(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.w.toNetworkRequest$work_runtime_release(byte[]):m1.f");
    }
}
