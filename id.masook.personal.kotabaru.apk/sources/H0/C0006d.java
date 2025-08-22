package H0;

import L8.h;
import android.content.Intent;
import b3.C0339b0;
import b3.Y;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* renamed from: H0.d  reason: case insensitive filesystem */
public final class C0006d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1632a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1633b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1634c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1635d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f1636e;

    public /* synthetic */ C0006d(h hVar, int i6, Y y8, Intent intent) {
        this.f1634c = hVar;
        this.f1633b = i6;
        this.f1635d = y8;
        this.f1636e = intent;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: H0.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v44, resolved type: H0.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v45, resolved type: H0.s} */
    /* JADX WARNING: type inference failed for: r6v0, types: [java.lang.Object, H0.s] */
    /* JADX WARNING: type inference failed for: r0v33, types: [java.lang.Object, H0.t] */
    /* JADX WARNING: type inference failed for: r3v27, types: [java.lang.Object, H0.t] */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0108, code lost:
        if (r6[(r3 + 1) + r8] > r6[(r3 - 1) + r8]) goto L_0x0117;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0140 A[LOOP:3: B:36:0x0132->B:42:0x0140, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x016f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r21 = this;
            r0 = r21
            int r1 = r0.f1632a
            switch(r1) {
                case 0: goto L_0x0058;
                case 1: goto L_0x0042;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r1 = r0.f1634c
            L8.h r1 = (L8.h) r1
            java.lang.Object r1 = r1.f3856b
            android.app.Service r1 = (android.app.Service) r1
            r2 = r1
            b3.q1 r2 = (b3.C0385q1) r2
            int r3 = r0.f1633b
            boolean r4 = r2.a(r3)
            if (r4 == 0) goto L_0x0041
            java.lang.Object r4 = r0.f1635d
            b3.Y r4 = (b3.Y) r4
            b3.W r4 = r4.f8428o
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r5 = "Local AppMeasurementService processed last upload request. StartId"
            r4.b(r3, r5)
            r3 = 0
            b3.s0 r1 = b3.C0389s0.r(r1, r3, r3)
            b3.Y r1 = r1.f8737f
            b3.C0389s0.l(r1)
            java.lang.String r3 = "Completed wakeful intent."
            b3.W r1 = r1.f8428o
            r1.a(r3)
            java.lang.Object r1 = r0.f1636e
            android.content.Intent r1 = (android.content.Intent) r1
            r2.b(r1)
        L_0x0041:
            return
        L_0x0042:
            java.lang.Object r1 = r0.f1634c
            b3.b0 r1 = (b3.C0339b0) r1
            java.lang.Object r1 = r1.f8464e
            b3.T0 r1 = (b3.T0) r1
            java.lang.Object r2 = r0.f1635d
            java.io.IOException r2 = (java.io.IOException) r2
            java.lang.Object r3 = r0.f1636e
            byte[] r3 = (byte[]) r3
            int r4 = r0.f1633b
            r1.c(r4, r2, r3)
            return
        L_0x0058:
            y1.d r1 = new y1.d
            r2 = 4
            r1.<init>(r0, r2)
            java.lang.Object r2 = r0.f1634c
            java.util.List r2 = (java.util.List) r2
            int r2 = r2.size()
            java.lang.Object r3 = r0.f1635d
            java.util.List r3 = (java.util.List) r3
            int r3 = r3.size()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            H0.s r6 = new H0.s
            r6.<init>()
            r7 = 0
            r6.f1774a = r7
            r6.f1775b = r2
            r6.f1776c = r7
            r6.f1777d = r3
            r5.add(r6)
            int r2 = r2 + r3
            r3 = 1
            int r2 = r2 + r3
            int r2 = r2 / 2
            int r2 = r2 * 2
            int r2 = r2 + r3
            int[] r6 = new int[r2]
            int r8 = r2 / 2
            int[] r2 = new int[r2]
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L_0x009c:
            boolean r10 = r5.isEmpty()
            if (r10 != 0) goto L_0x02dd
            int r10 = r5.size()
            int r10 = r10 - r3
            java.lang.Object r10 = r5.remove(r10)
            H0.s r10 = (H0.C0020s) r10
            int r11 = r10.b()
            if (r11 < r3) goto L_0x0237
            int r11 = r10.a()
            if (r11 >= r3) goto L_0x00bb
            goto L_0x0237
        L_0x00bb:
            int r11 = r10.b()
            int r13 = r10.a()
            int r13 = r13 + r11
            int r13 = r13 + r3
            int r13 = r13 / 2
            int r11 = r10.f1774a
            int r14 = r3 + r8
            r6[r14] = r11
            int r11 = r10.f1775b
            r2[r14] = r11
            r11 = 0
        L_0x00d2:
            if (r11 >= r13) goto L_0x0237
            int r14 = r10.b()
            int r15 = r10.a()
            int r14 = r14 - r15
            int r14 = java.lang.Math.abs(r14)
            int r14 = r14 % 2
            if (r14 != r3) goto L_0x00e7
            r14 = 1
            goto L_0x00e8
        L_0x00e7:
            r14 = 0
        L_0x00e8:
            int r15 = r10.b()
            int r16 = r10.a()
            int r15 = r15 - r16
            int r12 = -r11
            r3 = r12
        L_0x00f4:
            if (r3 > r11) goto L_0x0181
            if (r3 == r12) goto L_0x0115
            if (r3 == r11) goto L_0x010b
            int r17 = r3 + 1
            int r17 = r17 + r8
            r7 = r6[r17]
            int r17 = r3 + -1
            int r17 = r17 + r8
            r18 = r13
            r13 = r6[r17]
            if (r7 <= r13) goto L_0x010d
            goto L_0x0117
        L_0x010b:
            r18 = r13
        L_0x010d:
            int r7 = r3 + -1
            int r7 = r7 + r8
            r7 = r6[r7]
            int r13 = r7 + 1
            goto L_0x011d
        L_0x0115:
            r18 = r13
        L_0x0117:
            int r7 = r3 + 1
            int r7 = r7 + r8
            r7 = r6[r7]
            r13 = r7
        L_0x011d:
            int r0 = r10.f1776c
            r17 = r5
            int r5 = r10.f1774a
            int r5 = r13 - r5
            int r5 = r5 + r0
            int r5 = r5 - r3
            if (r11 == 0) goto L_0x012f
            if (r13 == r7) goto L_0x012c
            goto L_0x012f
        L_0x012c:
            int r0 = r5 + -1
            goto L_0x0130
        L_0x012f:
            r0 = r5
        L_0x0130:
            r19 = r9
        L_0x0132:
            int r9 = r10.f1775b
            if (r13 >= r9) goto L_0x0145
            int r9 = r10.f1777d
            if (r5 >= r9) goto L_0x0145
            boolean r9 = r1.q(r13, r5)
            if (r9 == 0) goto L_0x0145
            int r13 = r13 + 1
            int r5 = r5 + 1
            goto L_0x0132
        L_0x0145:
            int r9 = r3 + r8
            r6[r9] = r13
            if (r14 == 0) goto L_0x016f
            int r9 = r15 - r3
            r20 = r14
            int r14 = r12 + 1
            if (r9 < r14) goto L_0x016d
            int r14 = r11 + -1
            if (r9 > r14) goto L_0x016d
            int r9 = r9 + r8
            r9 = r2[r9]
            if (r9 > r13) goto L_0x016d
            H0.t r3 = new H0.t
            r3.<init>()
            r3.f1785a = r7
            r3.f1786b = r0
            r3.f1787c = r13
            r3.f1788d = r5
            r0 = 0
            r3.f1789e = r0
            goto L_0x0189
        L_0x016d:
            r0 = 0
            goto L_0x0172
        L_0x016f:
            r20 = r14
            goto L_0x016d
        L_0x0172:
            int r3 = r3 + 2
            r0 = r21
            r5 = r17
            r13 = r18
            r9 = r19
            r14 = r20
            r7 = 0
            goto L_0x00f4
        L_0x0181:
            r17 = r5
            r19 = r9
            r18 = r13
            r0 = 0
            r3 = 0
        L_0x0189:
            if (r3 == 0) goto L_0x0190
            r12 = r3
            r20 = r10
            goto L_0x023e
        L_0x0190:
            int r3 = r10.b()
            int r5 = r10.a()
            int r3 = r3 - r5
            int r3 = r3 % 2
            if (r3 != 0) goto L_0x019f
            r3 = 1
            goto L_0x01a0
        L_0x019f:
            r3 = 0
        L_0x01a0:
            int r5 = r10.b()
            int r7 = r10.a()
            int r5 = r5 - r7
            r7 = r12
        L_0x01aa:
            if (r7 > r11) goto L_0x0220
            if (r7 == r12) goto L_0x01c5
            if (r7 == r11) goto L_0x01bd
            int r9 = r7 + 1
            int r9 = r9 + r8
            r9 = r2[r9]
            int r13 = r7 + -1
            int r13 = r13 + r8
            r13 = r2[r13]
            if (r9 >= r13) goto L_0x01bd
            goto L_0x01c5
        L_0x01bd:
            int r9 = r7 + -1
            int r9 = r9 + r8
            r9 = r2[r9]
            int r13 = r9 + -1
            goto L_0x01cb
        L_0x01c5:
            int r9 = r7 + 1
            int r9 = r9 + r8
            r9 = r2[r9]
            r13 = r9
        L_0x01cb:
            int r14 = r10.f1777d
            int r15 = r10.f1775b
            int r15 = r15 - r13
            int r15 = r15 - r7
            int r14 = r14 - r15
            if (r11 == 0) goto L_0x01da
            if (r13 == r9) goto L_0x01d7
            goto L_0x01da
        L_0x01d7:
            int r15 = r14 + 1
            goto L_0x01db
        L_0x01da:
            r15 = r14
        L_0x01db:
            int r0 = r10.f1774a
            if (r13 <= r0) goto L_0x01f6
            int r0 = r10.f1776c
            if (r14 <= r0) goto L_0x01f6
            int r0 = r13 + -1
            r20 = r10
            int r10 = r14 + -1
            boolean r0 = r1.q(r0, r10)
            if (r0 == 0) goto L_0x01f8
            int r13 = r13 + -1
            int r14 = r14 + -1
            r10 = r20
            goto L_0x01db
        L_0x01f6:
            r20 = r10
        L_0x01f8:
            int r0 = r7 + r8
            r2[r0] = r13
            if (r3 == 0) goto L_0x021a
            int r0 = r5 - r7
            if (r0 < r12) goto L_0x021a
            if (r0 > r11) goto L_0x021a
            int r0 = r0 + r8
            r0 = r6[r0]
            if (r0 < r13) goto L_0x021a
            H0.t r0 = new H0.t
            r0.<init>()
            r0.f1785a = r13
            r0.f1786b = r14
            r0.f1787c = r9
            r0.f1788d = r15
            r3 = 1
            r0.f1789e = r3
            goto L_0x0223
        L_0x021a:
            int r7 = r7 + 2
            r10 = r20
            r0 = 0
            goto L_0x01aa
        L_0x0220:
            r20 = r10
            r0 = 0
        L_0x0223:
            if (r0 == 0) goto L_0x0227
            r12 = r0
            goto L_0x023e
        L_0x0227:
            int r11 = r11 + 1
            r0 = r21
            r5 = r17
            r13 = r18
            r9 = r19
            r10 = r20
            r3 = 1
            r7 = 0
            goto L_0x00d2
        L_0x0237:
            r17 = r5
            r19 = r9
            r20 = r10
            r12 = 0
        L_0x023e:
            if (r12 == 0) goto L_0x02cc
            int r0 = r12.a()
            if (r0 <= 0) goto L_0x0282
            int r0 = r12.f1788d
            int r3 = r12.f1786b
            int r0 = r0 - r3
            int r5 = r12.f1787c
            int r7 = r12.f1785a
            int r5 = r5 - r7
            if (r0 == r5) goto L_0x027a
            boolean r9 = r12.f1789e
            if (r9 == 0) goto L_0x0260
            H0.p r0 = new H0.p
            int r5 = r12.a()
            r0.<init>(r7, r3, r5)
            goto L_0x027f
        L_0x0260:
            if (r0 <= r5) goto L_0x026e
            H0.p r0 = new H0.p
            int r3 = r3 + 1
            int r5 = r12.a()
            r0.<init>(r7, r3, r5)
            goto L_0x027f
        L_0x026e:
            H0.p r0 = new H0.p
            int r7 = r7 + 1
            int r5 = r12.a()
            r0.<init>(r7, r3, r5)
            goto L_0x027f
        L_0x027a:
            H0.p r0 = new H0.p
            r0.<init>(r7, r3, r5)
        L_0x027f:
            r4.add(r0)
        L_0x0282:
            boolean r0 = r19.isEmpty()
            if (r0 == 0) goto L_0x0293
            H0.s r0 = new H0.s
            r0.<init>()
            r5 = r19
            r10 = r20
            r3 = 1
            goto L_0x02a3
        L_0x0293:
            int r0 = r19.size()
            r3 = 1
            int r0 = r0 - r3
            r5 = r19
            java.lang.Object r0 = r5.remove(r0)
            H0.s r0 = (H0.C0020s) r0
            r10 = r20
        L_0x02a3:
            int r7 = r10.f1774a
            r0.f1774a = r7
            int r7 = r10.f1776c
            r0.f1776c = r7
            int r7 = r12.f1785a
            r0.f1775b = r7
            int r7 = r12.f1786b
            r0.f1777d = r7
            r7 = r17
            r7.add(r0)
            int r0 = r10.f1775b
            r10.f1775b = r0
            int r0 = r10.f1777d
            r10.f1777d = r0
            int r0 = r12.f1787c
            r10.f1774a = r0
            int r0 = r12.f1788d
            r10.f1776c = r0
            r7.add(r10)
            goto L_0x02d6
        L_0x02cc:
            r7 = r17
            r5 = r19
            r10 = r20
            r3 = 1
            r5.add(r10)
        L_0x02d6:
            r0 = r21
            r9 = r5
            r5 = r7
            r7 = 0
            goto L_0x009c
        L_0x02dd:
            G.h r0 = H0.C0005c.f1627c
            java.util.Collections.sort(r4, r0)
            H0.q r0 = new H0.q
            r0.<init>(r1, r4, r6, r2)
            r1 = r21
            java.lang.Object r2 = r1.f1636e
            H0.f r2 = (H0.C0008f) r2
            H0.e r2 = r2.f1653c
            U3.a r3 = new U3.a
            r4 = 4
            r5 = 0
            r3.<init>(r4, r1, r0, r5)
            r2.execute(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0006d.run():void");
    }

    public /* synthetic */ C0006d(C0339b0 b0Var, int i6, IOException iOException, byte[] bArr, Map map) {
        this.f1634c = b0Var;
        this.f1633b = i6;
        this.f1635d = iOException;
        this.f1636e = bArr;
    }

    public C0006d(C0008f fVar, List list, List list2, int i6) {
        this.f1636e = fVar;
        this.f1634c = list;
        this.f1635d = list2;
        this.f1633b = i6;
    }
}
