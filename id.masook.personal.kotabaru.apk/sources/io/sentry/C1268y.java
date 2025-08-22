package io.sentry;

import com.facebook.stetho.common.Utf8Charset;
import java.nio.charset.Charset;

/* renamed from: io.sentry.y  reason: case insensitive filesystem */
public final class C1268y implements O {

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f19554b = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final C1191c0 f19555a;

    public C1268y(C1191c0 c0Var) {
        this.f19555a = c0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00a8, code lost:
        if (r13[r10] != 10) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00aa, code lost:
        r13 = new io.sentry.C1219j1(r2, (java.util.List) r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00af, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00b2, code lost:
        return r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00ba, code lost:
        throw new java.lang.IllegalArgumentException("Envelope has invalid data following an item.");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.sentry.C1219j1 a(java.io.BufferedInputStream r13) {
        /*
            r12 = this;
            io.sentry.c0 r0 = r12.f19555a
            java.nio.charset.Charset r1 = f19554b
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            r4 = 0
            r5 = -1
            r6 = -1
            r7 = 0
        L_0x0011:
            int r8 = r13.read(r2)     // Catch:{ all -> 0x0028 }
            r9 = 10
            if (r8 <= 0) goto L_0x0030
            r10 = 0
        L_0x001a:
            if (r6 != r5) goto L_0x002b
            if (r10 >= r8) goto L_0x002b
            byte r11 = r2[r10]     // Catch:{ all -> 0x0028 }
            if (r11 != r9) goto L_0x0025
            int r6 = r7 + r10
            goto L_0x002b
        L_0x0025:
            int r10 = r10 + 1
            goto L_0x001a
        L_0x0028:
            r13 = move-exception
            goto L_0x0158
        L_0x002b:
            r3.write(r2, r4, r8)     // Catch:{ all -> 0x0028 }
            int r7 = r7 + r8
            goto L_0x0011
        L_0x0030:
            byte[] r13 = r3.toByteArray()     // Catch:{ all -> 0x0028 }
            int r2 = r13.length     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x0150
            if (r6 == r5) goto L_0x0148
            java.lang.String r2 = new java.lang.String     // Catch:{ all -> 0x0028 }
            r2.<init>(r13, r4, r6, r1)     // Catch:{ all -> 0x0028 }
            java.io.StringReader r4 = new java.io.StringReader     // Catch:{ all -> 0x0028 }
            r4.<init>(r2)     // Catch:{ all -> 0x0028 }
            java.lang.Class<io.sentry.G1> r2 = io.sentry.G1.class
            java.lang.Object r2 = r0.a(r4, r2)     // Catch:{ all -> 0x013e }
            io.sentry.G1 r2 = (io.sentry.G1) r2     // Catch:{ all -> 0x013e }
            r4.close()     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x0136
            int r6 = r6 + 1
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x0028 }
            r4.<init>()     // Catch:{ all -> 0x0028 }
        L_0x0057:
            r7 = r6
        L_0x0058:
            int r8 = r13.length     // Catch:{ all -> 0x0028 }
            if (r7 >= r8) goto L_0x0063
            byte r8 = r13[r7]     // Catch:{ all -> 0x0028 }
            if (r8 != r9) goto L_0x0060
            goto L_0x0064
        L_0x0060:
            int r7 = r7 + 1
            goto L_0x0058
        L_0x0063:
            r7 = -1
        L_0x0064:
            if (r7 == r5) goto L_0x0116
            int r8 = r7 - r6
            java.lang.String r10 = new java.lang.String     // Catch:{ all -> 0x0028 }
            r10.<init>(r13, r6, r8, r1)     // Catch:{ all -> 0x0028 }
            java.io.StringReader r6 = new java.io.StringReader     // Catch:{ all -> 0x0028 }
            r6.<init>(r10)     // Catch:{ all -> 0x0028 }
            java.lang.Class<io.sentry.L1> r8 = io.sentry.L1.class
            java.lang.Object r8 = r0.a(r6, r8)     // Catch:{ all -> 0x010c }
            io.sentry.L1 r8 = (io.sentry.L1) r8     // Catch:{ all -> 0x010c }
            r6.close()     // Catch:{ all -> 0x0028 }
            if (r8 == 0) goto L_0x00ec
            int r6 = r8.a()     // Catch:{ all -> 0x0028 }
            if (r6 <= 0) goto L_0x00ec
            int r6 = r8.a()     // Catch:{ all -> 0x0028 }
            int r6 = r6 + r7
            int r10 = r6 + 1
            int r11 = r13.length     // Catch:{ all -> 0x0028 }
            if (r10 > r11) goto L_0x00bb
            int r7 = r7 + 1
            byte[] r7 = java.util.Arrays.copyOfRange(r13, r7, r10)     // Catch:{ all -> 0x0028 }
            io.sentry.K1 r11 = new io.sentry.K1     // Catch:{ all -> 0x0028 }
            r11.<init>((io.sentry.L1) r8, (byte[]) r7)     // Catch:{ all -> 0x0028 }
            r4.add(r11)     // Catch:{ all -> 0x0028 }
            int r7 = r13.length     // Catch:{ all -> 0x0028 }
            if (r10 != r7) goto L_0x00a1
            goto L_0x00aa
        L_0x00a1:
            int r6 = r6 + 2
            int r7 = r13.length     // Catch:{ all -> 0x0028 }
            if (r6 != r7) goto L_0x0057
            byte r13 = r13[r10]     // Catch:{ all -> 0x0028 }
            if (r13 != r9) goto L_0x00b3
        L_0x00aa:
            io.sentry.j1 r13 = new io.sentry.j1     // Catch:{ all -> 0x0028 }
            r13.<init>((io.sentry.G1) r2, (java.util.List) r4)     // Catch:{ all -> 0x0028 }
            r3.close()
            return r13
        L_0x00b3:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0028 }
            java.lang.String r0 = "Envelope has invalid data following an item."
            r13.<init>(r0)     // Catch:{ all -> 0x0028 }
            throw r13     // Catch:{ all -> 0x0028 }
        L_0x00bb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0028 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0028 }
            r1.<init>()     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "Invalid length for item at index '"
            r1.append(r2)     // Catch:{ all -> 0x0028 }
            int r2 = r4.size()     // Catch:{ all -> 0x0028 }
            r1.append(r2)     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "'. Item is '"
            r1.append(r2)     // Catch:{ all -> 0x0028 }
            r1.append(r10)     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "' bytes. There are '"
            r1.append(r2)     // Catch:{ all -> 0x0028 }
            int r13 = r13.length     // Catch:{ all -> 0x0028 }
            r1.append(r13)     // Catch:{ all -> 0x0028 }
            java.lang.String r13 = "' in the buffer."
            r1.append(r13)     // Catch:{ all -> 0x0028 }
            java.lang.String r13 = r1.toString()     // Catch:{ all -> 0x0028 }
            r0.<init>(r13)     // Catch:{ all -> 0x0028 }
            throw r0     // Catch:{ all -> 0x0028 }
        L_0x00ec:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0028 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0028 }
            r0.<init>()     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "Item header at index '"
            r0.append(r1)     // Catch:{ all -> 0x0028 }
            int r1 = r4.size()     // Catch:{ all -> 0x0028 }
            r0.append(r1)     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "' is null or empty."
            r0.append(r1)     // Catch:{ all -> 0x0028 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0028 }
            r13.<init>(r0)     // Catch:{ all -> 0x0028 }
            throw r13     // Catch:{ all -> 0x0028 }
        L_0x010c:
            r13 = move-exception
            r6.close()     // Catch:{ all -> 0x0111 }
            goto L_0x0115
        L_0x0111:
            r0 = move-exception
            r13.addSuppressed(r0)     // Catch:{ all -> 0x0028 }
        L_0x0115:
            throw r13     // Catch:{ all -> 0x0028 }
        L_0x0116:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0028 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0028 }
            r0.<init>()     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "Invalid envelope. Item at index '"
            r0.append(r1)     // Catch:{ all -> 0x0028 }
            int r1 = r4.size()     // Catch:{ all -> 0x0028 }
            r0.append(r1)     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "'. has no header delimiter."
            r0.append(r1)     // Catch:{ all -> 0x0028 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0028 }
            r13.<init>(r0)     // Catch:{ all -> 0x0028 }
            throw r13     // Catch:{ all -> 0x0028 }
        L_0x0136:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0028 }
            java.lang.String r0 = "Envelope header is null."
            r13.<init>(r0)     // Catch:{ all -> 0x0028 }
            throw r13     // Catch:{ all -> 0x0028 }
        L_0x013e:
            r13 = move-exception
            r4.close()     // Catch:{ all -> 0x0143 }
            goto L_0x0147
        L_0x0143:
            r0 = move-exception
            r13.addSuppressed(r0)     // Catch:{ all -> 0x0028 }
        L_0x0147:
            throw r13     // Catch:{ all -> 0x0028 }
        L_0x0148:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0028 }
            java.lang.String r0 = "Envelope contains no header."
            r13.<init>(r0)     // Catch:{ all -> 0x0028 }
            throw r13     // Catch:{ all -> 0x0028 }
        L_0x0150:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0028 }
            java.lang.String r0 = "Empty stream."
            r13.<init>(r0)     // Catch:{ all -> 0x0028 }
            throw r13     // Catch:{ all -> 0x0028 }
        L_0x0158:
            r3.close()     // Catch:{ all -> 0x015c }
            goto L_0x0160
        L_0x015c:
            r0 = move-exception
            r13.addSuppressed(r0)
        L_0x0160:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1268y.a(java.io.BufferedInputStream):io.sentry.j1");
    }
}
