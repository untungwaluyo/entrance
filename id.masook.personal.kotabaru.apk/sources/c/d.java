package C;

import B.c;
import B.e;
import java.util.ArrayList;
import java.util.Iterator;

public final class d extends p {

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f466k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    public int f467l;

    public d(B.d dVar, int i6) {
        super(dVar);
        B.d dVar2;
        Object obj;
        int i9;
        Object obj2;
        this.f506f = i6;
        B.d dVar3 = this.f502b;
        B.d m4 = dVar3.m(i6);
        while (true) {
            B.d dVar4 = m4;
            dVar2 = dVar3;
            dVar3 = dVar4;
            if (dVar3 == null) {
                break;
            }
            m4 = dVar3.m(this.f506f);
        }
        this.f502b = dVar2;
        int i10 = this.f506f;
        if (i10 == 0) {
            obj = dVar2.f221d;
        } else if (i10 == 1) {
            obj = dVar2.f223e;
        } else {
            obj = null;
        }
        ArrayList arrayList = this.f466k;
        arrayList.add(obj);
        B.d l5 = dVar2.l(this.f506f);
        while (l5 != null) {
            int i11 = this.f506f;
            if (i11 == 0) {
                obj2 = l5.f221d;
            } else if (i11 == 1) {
                obj2 = l5.f223e;
            } else {
                obj2 = null;
            }
            arrayList.add(obj2);
            l5 = l5.l(this.f506f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            int i12 = this.f506f;
            if (i12 == 0) {
                pVar.f502b.f217b = this;
            } else if (i12 == 1) {
                pVar.f502b.f219c = this;
            }
        }
        if (this.f506f == 0 && ((e) this.f502b.f208T).v0 && arrayList.size() > 1) {
            this.f502b = ((p) arrayList.get(arrayList.size() - 1)).f502b;
        }
        if (this.f506f == 0) {
            i9 = this.f502b.f230i0;
        } else {
            i9 = this.f502b.f231j0;
        }
        this.f467l = i9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(C.e r27) {
        /*
            r26 = this;
            r0 = r26
            C.g r1 = r0.f508h
            boolean r2 = r1.j
            if (r2 == 0) goto L_0x03ca
            C.g r2 = r0.f509i
            boolean r3 = r2.j
            if (r3 != 0) goto L_0x0010
            goto L_0x03ca
        L_0x0010:
            B.d r3 = r0.f502b
            B.d r3 = r3.f208T
            boolean r4 = r3 instanceof B.e
            if (r4 == 0) goto L_0x001d
            B.e r3 = (B.e) r3
            boolean r3 = r3.v0
            goto L_0x001e
        L_0x001d:
            r3 = 0
        L_0x001e:
            int r4 = r2.f483g
            int r6 = r1.f483g
            int r4 = r4 - r6
            java.util.ArrayList r6 = r0.f466k
            int r7 = r6.size()
            r8 = 0
        L_0x002a:
            r9 = -1
            r10 = 8
            if (r8 >= r7) goto L_0x003e
            java.lang.Object r11 = r6.get(r8)
            C.p r11 = (C.p) r11
            B.d r11 = r11.f502b
            int r11 = r11.g0
            if (r11 != r10) goto L_0x003f
            int r8 = r8 + 1
            goto L_0x002a
        L_0x003e:
            r8 = -1
        L_0x003f:
            int r11 = r7 + -1
            r12 = r11
        L_0x0042:
            if (r12 < 0) goto L_0x0054
            java.lang.Object r13 = r6.get(r12)
            C.p r13 = (C.p) r13
            B.d r13 = r13.f502b
            int r13 = r13.g0
            if (r13 != r10) goto L_0x0053
            int r12 = r12 + -1
            goto L_0x0042
        L_0x0053:
            r9 = r12
        L_0x0054:
            r12 = 0
        L_0x0055:
            r5 = 2
            if (r12 >= r5) goto L_0x0107
            r5 = 0
            r14 = 0
            r17 = 0
            r18 = 0
            r19 = 0
        L_0x0060:
            if (r5 >= r7) goto L_0x00ef
            java.lang.Object r20 = r6.get(r5)
            r13 = r20
            C.p r13 = (C.p) r13
            B.d r15 = r13.f502b
            r21 = r6
            int r6 = r15.g0
            if (r6 != r10) goto L_0x0076
            r23 = r8
            goto L_0x00e5
        L_0x0076:
            int r18 = r18 + 1
            if (r5 <= 0) goto L_0x0081
            if (r5 < r8) goto L_0x0081
            C.g r6 = r13.f508h
            int r6 = r6.f482f
            int r14 = r14 + r6
        L_0x0081:
            C.h r6 = r13.f505e
            int r10 = r6.f483g
            r22 = r10
            int r10 = r13.f504d
            r23 = r8
            r8 = 3
            if (r10 == r8) goto L_0x0090
            r8 = 1
            goto L_0x0091
        L_0x0090:
            r8 = 0
        L_0x0091:
            if (r8 == 0) goto L_0x00af
            int r6 = r0.f506f
            if (r6 != 0) goto L_0x00a0
            C.l r10 = r15.f221d
            C.h r10 = r10.f505e
            boolean r10 = r10.j
            if (r10 != 0) goto L_0x00a0
            return
        L_0x00a0:
            r10 = 1
            if (r6 != r10) goto L_0x00ac
            C.n r6 = r15.f223e
            C.h r6 = r6.f505e
            boolean r6 = r6.j
            if (r6 != 0) goto L_0x00ac
            return
        L_0x00ac:
            r24 = r8
            goto L_0x00c6
        L_0x00af:
            r24 = r8
            r10 = 1
            int r8 = r13.f501a
            if (r8 != r10) goto L_0x00bf
            if (r12 != 0) goto L_0x00bf
            int r10 = r6.f488m
            int r17 = r17 + 1
        L_0x00bc:
            r24 = 1
            goto L_0x00c8
        L_0x00bf:
            boolean r6 = r6.j
            if (r6 == 0) goto L_0x00c6
            r10 = r22
            goto L_0x00bc
        L_0x00c6:
            r10 = r22
        L_0x00c8:
            if (r24 != 0) goto L_0x00da
            int r17 = r17 + 1
            float[] r6 = r15.f233k0
            int r8 = r0.f506f
            r6 = r6[r8]
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x00db
            float r19 = r19 + r6
            goto L_0x00db
        L_0x00da:
            int r14 = r14 + r10
        L_0x00db:
            if (r5 >= r11) goto L_0x00e5
            if (r5 >= r9) goto L_0x00e5
            C.g r6 = r13.f509i
            int r6 = r6.f482f
            int r6 = -r6
            int r14 = r14 + r6
        L_0x00e5:
            int r5 = r5 + 1
            r6 = r21
            r8 = r23
            r10 = 8
            goto L_0x0060
        L_0x00ef:
            r21 = r6
            r23 = r8
            if (r14 < r4) goto L_0x0102
            if (r17 != 0) goto L_0x00f8
            goto L_0x0102
        L_0x00f8:
            int r12 = r12 + 1
            r6 = r21
            r8 = r23
            r10 = 8
            goto L_0x0055
        L_0x0102:
            r5 = r17
            r6 = r18
            goto L_0x0110
        L_0x0107:
            r21 = r6
            r23 = r8
            r5 = 0
            r6 = 0
            r14 = 0
            r19 = 0
        L_0x0110:
            int r1 = r1.f483g
            if (r3 == 0) goto L_0x0116
            int r1 = r2.f483g
        L_0x0116:
            r2 = 1056964608(0x3f000000, float:0.5)
            if (r14 <= r4) goto L_0x012d
            r8 = 1073741824(0x40000000, float:2.0)
            if (r3 == 0) goto L_0x0126
            int r10 = r14 - r4
            float r10 = (float) r10
            float r10 = r10 / r8
            float r10 = r10 + r2
            int r8 = (int) r10
            int r1 = r1 + r8
            goto L_0x012d
        L_0x0126:
            int r10 = r14 - r4
            float r10 = (float) r10
            float r10 = r10 / r8
            float r10 = r10 + r2
            int r8 = (int) r10
            int r1 = r1 - r8
        L_0x012d:
            if (r5 <= 0) goto L_0x0210
            int r8 = r4 - r14
            float r8 = (float) r8
            float r10 = (float) r5
            float r10 = r8 / r10
            float r10 = r10 + r2
            int r10 = (int) r10
            r12 = 0
            r13 = 0
        L_0x0139:
            if (r12 >= r7) goto L_0x01bd
            r15 = r21
            java.lang.Object r17 = r15.get(r12)
            r2 = r17
            C.p r2 = (C.p) r2
            r17 = r10
            B.d r10 = r2.f502b
            r21 = r14
            int r14 = r10.g0
            r22 = r1
            r1 = 8
            if (r14 != r1) goto L_0x0158
        L_0x0153:
            r24 = r3
            r25 = r8
            goto L_0x01ab
        L_0x0158:
            int r1 = r2.f504d
            r14 = 3
            if (r1 != r14) goto L_0x0153
            C.h r1 = r2.f505e
            boolean r14 = r1.j
            if (r14 != 0) goto L_0x0153
            r14 = 0
            int r16 = (r19 > r14 ? 1 : (r19 == r14 ? 0 : -1))
            if (r16 <= 0) goto L_0x0179
            float[] r14 = r10.f233k0
            r24 = r3
            int r3 = r0.f506f
            r3 = r14[r3]
            float r3 = r3 * r8
            float r3 = r3 / r19
            r14 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 + r14
            int r3 = (int) r3
            goto L_0x017d
        L_0x0179:
            r24 = r3
            r3 = r17
        L_0x017d:
            int r14 = r0.f506f
            if (r14 != 0) goto L_0x0186
            int r14 = r10.f249v
            int r10 = r10.f248u
            goto L_0x018a
        L_0x0186:
            int r14 = r10.f251y
            int r10 = r10.x
        L_0x018a:
            int r2 = r2.f501a
            r25 = r8
            r8 = 1
            if (r2 != r8) goto L_0x0198
            int r2 = r1.f488m
            int r2 = java.lang.Math.min(r3, r2)
            goto L_0x0199
        L_0x0198:
            r2 = r3
        L_0x0199:
            int r2 = java.lang.Math.max(r10, r2)
            if (r14 <= 0) goto L_0x01a3
            int r2 = java.lang.Math.min(r14, r2)
        L_0x01a3:
            if (r2 == r3) goto L_0x01a8
            int r13 = r13 + 1
            r3 = r2
        L_0x01a8:
            r1.d(r3)
        L_0x01ab:
            int r12 = r12 + 1
            r10 = r17
            r14 = r21
            r1 = r22
            r3 = r24
            r8 = r25
            r2 = 1056964608(0x3f000000, float:0.5)
            r21 = r15
            goto L_0x0139
        L_0x01bd:
            r22 = r1
            r24 = r3
            r15 = r21
            r21 = r14
            if (r13 <= 0) goto L_0x01ff
            int r5 = r5 - r13
            r1 = 0
            r14 = 0
        L_0x01ca:
            if (r1 >= r7) goto L_0x01fc
            java.lang.Object r2 = r15.get(r1)
            C.p r2 = (C.p) r2
            B.d r3 = r2.f502b
            int r3 = r3.g0
            r8 = 8
            if (r3 != r8) goto L_0x01dd
            r8 = r23
            goto L_0x01f7
        L_0x01dd:
            r8 = r23
            if (r1 <= 0) goto L_0x01e8
            if (r1 < r8) goto L_0x01e8
            C.g r3 = r2.f508h
            int r3 = r3.f482f
            int r14 = r14 + r3
        L_0x01e8:
            C.h r3 = r2.f505e
            int r3 = r3.f483g
            int r14 = r14 + r3
            if (r1 >= r11) goto L_0x01f7
            if (r1 >= r9) goto L_0x01f7
            C.g r2 = r2.f509i
            int r2 = r2.f482f
            int r2 = -r2
            int r14 = r14 + r2
        L_0x01f7:
            int r1 = r1 + 1
            r23 = r8
            goto L_0x01ca
        L_0x01fc:
            r8 = r23
            goto L_0x0203
        L_0x01ff:
            r8 = r23
            r14 = r21
        L_0x0203:
            int r1 = r0.f467l
            r2 = 2
            if (r1 != r2) goto L_0x020e
            if (r13 != 0) goto L_0x020e
            r1 = 0
            r0.f467l = r1
            goto L_0x021c
        L_0x020e:
            r1 = 0
            goto L_0x021c
        L_0x0210:
            r22 = r1
            r24 = r3
            r15 = r21
            r8 = r23
            r1 = 0
            r2 = 2
            r21 = r14
        L_0x021c:
            if (r14 <= r4) goto L_0x0220
            r0.f467l = r2
        L_0x0220:
            if (r6 <= 0) goto L_0x0228
            if (r5 != 0) goto L_0x0228
            if (r8 != r9) goto L_0x0228
            r0.f467l = r2
        L_0x0228:
            int r2 = r0.f467l
            r3 = 1
            if (r2 != r3) goto L_0x02b4
            if (r6 <= r3) goto L_0x0233
            int r4 = r4 - r14
            int r6 = r6 - r3
            int r4 = r4 / r6
            goto L_0x023a
        L_0x0233:
            if (r6 != r3) goto L_0x0239
            int r4 = r4 - r14
            r2 = 2
            int r4 = r4 / r2
            goto L_0x023a
        L_0x0239:
            r4 = 0
        L_0x023a:
            if (r5 <= 0) goto L_0x023d
            r4 = 0
        L_0x023d:
            r1 = r22
            r5 = 0
        L_0x0240:
            if (r5 >= r7) goto L_0x03ca
            if (r24 == 0) goto L_0x0249
            int r2 = r5 + 1
            int r2 = r7 - r2
            goto L_0x024a
        L_0x0249:
            r2 = r5
        L_0x024a:
            java.lang.Object r2 = r15.get(r2)
            C.p r2 = (C.p) r2
            B.d r3 = r2.f502b
            int r3 = r3.g0
            C.g r6 = r2.f509i
            C.g r10 = r2.f508h
            r12 = 8
            if (r3 != r12) goto L_0x0263
            r10.d(r1)
            r6.d(r1)
            goto L_0x02b1
        L_0x0263:
            if (r5 <= 0) goto L_0x026a
            if (r24 == 0) goto L_0x0269
            int r1 = r1 - r4
            goto L_0x026a
        L_0x0269:
            int r1 = r1 + r4
        L_0x026a:
            if (r5 <= 0) goto L_0x0277
            if (r5 < r8) goto L_0x0277
            if (r24 == 0) goto L_0x0274
            int r3 = r10.f482f
            int r1 = r1 - r3
            goto L_0x0277
        L_0x0274:
            int r3 = r10.f482f
            int r1 = r1 + r3
        L_0x0277:
            if (r24 == 0) goto L_0x027d
            r6.d(r1)
            goto L_0x0280
        L_0x027d:
            r10.d(r1)
        L_0x0280:
            C.h r3 = r2.f505e
            int r12 = r3.f483g
            int r13 = r2.f504d
            r14 = 3
            if (r13 != r14) goto L_0x0290
            int r13 = r2.f501a
            r14 = 1
            if (r13 != r14) goto L_0x0290
            int r12 = r3.f488m
        L_0x0290:
            if (r24 == 0) goto L_0x0294
            int r1 = r1 - r12
            goto L_0x0295
        L_0x0294:
            int r1 = r1 + r12
        L_0x0295:
            if (r24 == 0) goto L_0x029c
            r10.d(r1)
        L_0x029a:
            r3 = 1
            goto L_0x02a0
        L_0x029c:
            r6.d(r1)
            goto L_0x029a
        L_0x02a0:
            r2.f507g = r3
            if (r5 >= r11) goto L_0x02b1
            if (r5 >= r9) goto L_0x02b1
            if (r24 == 0) goto L_0x02ad
            int r2 = r6.f482f
            int r2 = -r2
            int r1 = r1 - r2
            goto L_0x02b1
        L_0x02ad:
            int r2 = r6.f482f
            int r2 = -r2
            int r1 = r1 + r2
        L_0x02b1:
            int r5 = r5 + 1
            goto L_0x0240
        L_0x02b4:
            if (r2 != 0) goto L_0x0332
            int r4 = r4 - r14
            r2 = 1
            int r6 = r6 + r2
            int r4 = r4 / r6
            if (r5 <= 0) goto L_0x02bd
            r4 = 0
        L_0x02bd:
            r1 = r22
            r5 = 0
        L_0x02c0:
            if (r5 >= r7) goto L_0x03ca
            if (r24 == 0) goto L_0x02c9
            int r2 = r5 + 1
            int r2 = r7 - r2
            goto L_0x02ca
        L_0x02c9:
            r2 = r5
        L_0x02ca:
            java.lang.Object r2 = r15.get(r2)
            C.p r2 = (C.p) r2
            B.d r3 = r2.f502b
            int r3 = r3.g0
            C.g r6 = r2.f509i
            C.g r10 = r2.f508h
            r12 = 8
            if (r3 != r12) goto L_0x02e3
            r10.d(r1)
            r6.d(r1)
            goto L_0x032f
        L_0x02e3:
            if (r24 == 0) goto L_0x02e7
            int r1 = r1 - r4
            goto L_0x02e8
        L_0x02e7:
            int r1 = r1 + r4
        L_0x02e8:
            if (r5 <= 0) goto L_0x02f5
            if (r5 < r8) goto L_0x02f5
            if (r24 == 0) goto L_0x02f2
            int r3 = r10.f482f
            int r1 = r1 - r3
            goto L_0x02f5
        L_0x02f2:
            int r3 = r10.f482f
            int r1 = r1 + r3
        L_0x02f5:
            if (r24 == 0) goto L_0x02fb
            r6.d(r1)
            goto L_0x02fe
        L_0x02fb:
            r10.d(r1)
        L_0x02fe:
            C.h r3 = r2.f505e
            int r12 = r3.f483g
            int r13 = r2.f504d
            r14 = 3
            if (r13 != r14) goto L_0x0312
            int r2 = r2.f501a
            r13 = 1
            if (r2 != r13) goto L_0x0312
            int r2 = r3.f488m
            int r12 = java.lang.Math.min(r12, r2)
        L_0x0312:
            if (r24 == 0) goto L_0x0316
            int r1 = r1 - r12
            goto L_0x0317
        L_0x0316:
            int r1 = r1 + r12
        L_0x0317:
            if (r24 == 0) goto L_0x031d
            r10.d(r1)
            goto L_0x0320
        L_0x031d:
            r6.d(r1)
        L_0x0320:
            if (r5 >= r11) goto L_0x032f
            if (r5 >= r9) goto L_0x032f
            if (r24 == 0) goto L_0x032b
            int r2 = r6.f482f
            int r2 = -r2
            int r1 = r1 - r2
            goto L_0x032f
        L_0x032b:
            int r2 = r6.f482f
            int r2 = -r2
            int r1 = r1 + r2
        L_0x032f:
            int r5 = r5 + 1
            goto L_0x02c0
        L_0x0332:
            r3 = 2
            if (r2 != r3) goto L_0x03ca
            int r2 = r0.f506f
            if (r2 != 0) goto L_0x033e
            B.d r2 = r0.f502b
            float r2 = r2.f222d0
            goto L_0x0342
        L_0x033e:
            B.d r2 = r0.f502b
            float r2 = r2.e0
        L_0x0342:
            if (r24 == 0) goto L_0x0348
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r3 - r2
        L_0x0348:
            int r4 = r4 - r14
            float r3 = (float) r4
            float r3 = r3 * r2
            r2 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 + r2
            int r2 = (int) r3
            if (r2 < 0) goto L_0x0354
            if (r5 <= 0) goto L_0x0355
        L_0x0354:
            r2 = 0
        L_0x0355:
            if (r24 == 0) goto L_0x035a
            int r2 = r22 - r2
            goto L_0x035c
        L_0x035a:
            int r2 = r22 + r2
        L_0x035c:
            r5 = 0
        L_0x035d:
            if (r5 >= r7) goto L_0x03ca
            if (r24 == 0) goto L_0x0366
            int r1 = r5 + 1
            int r1 = r7 - r1
            goto L_0x0367
        L_0x0366:
            r1 = r5
        L_0x0367:
            java.lang.Object r1 = r15.get(r1)
            C.p r1 = (C.p) r1
            B.d r3 = r1.f502b
            int r3 = r3.g0
            C.g r4 = r1.f509i
            C.g r6 = r1.f508h
            r10 = 8
            if (r3 != r10) goto L_0x0382
            r6.d(r2)
            r4.d(r2)
            r13 = 1
            r14 = 3
            goto L_0x03c7
        L_0x0382:
            if (r5 <= 0) goto L_0x038f
            if (r5 < r8) goto L_0x038f
            if (r24 == 0) goto L_0x038c
            int r3 = r6.f482f
            int r2 = r2 - r3
            goto L_0x038f
        L_0x038c:
            int r3 = r6.f482f
            int r2 = r2 + r3
        L_0x038f:
            if (r24 == 0) goto L_0x0395
            r4.d(r2)
            goto L_0x0398
        L_0x0395:
            r6.d(r2)
        L_0x0398:
            C.h r3 = r1.f505e
            int r12 = r3.f483g
            int r13 = r1.f504d
            r14 = 3
            if (r13 != r14) goto L_0x03a9
            int r1 = r1.f501a
            r13 = 1
            if (r1 != r13) goto L_0x03aa
            int r12 = r3.f488m
            goto L_0x03aa
        L_0x03a9:
            r13 = 1
        L_0x03aa:
            if (r24 == 0) goto L_0x03ae
            int r2 = r2 - r12
            goto L_0x03af
        L_0x03ae:
            int r2 = r2 + r12
        L_0x03af:
            if (r24 == 0) goto L_0x03b5
            r6.d(r2)
            goto L_0x03b8
        L_0x03b5:
            r4.d(r2)
        L_0x03b8:
            if (r5 >= r11) goto L_0x03c7
            if (r5 >= r9) goto L_0x03c7
            if (r24 == 0) goto L_0x03c3
            int r1 = r4.f482f
            int r1 = -r1
            int r2 = r2 - r1
            goto L_0x03c7
        L_0x03c3:
            int r1 = r4.f482f
            int r1 = -r1
            int r2 = r2 + r1
        L_0x03c7:
            int r5 = r5 + 1
            goto L_0x035d
        L_0x03ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.d.a(C.e):void");
    }

    public final void d() {
        ArrayList arrayList = this.f466k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).d();
        }
        int size = arrayList.size();
        if (size >= 1) {
            B.d dVar = ((p) arrayList.get(0)).f502b;
            B.d dVar2 = ((p) arrayList.get(size - 1)).f502b;
            int i6 = this.f506f;
            g gVar = this.f509i;
            g gVar2 = this.f508h;
            if (i6 == 0) {
                c cVar = dVar.f198I;
                c cVar2 = dVar2.f200K;
                g i9 = p.i(cVar, 0);
                int e9 = cVar.e();
                B.d m4 = m();
                if (m4 != null) {
                    e9 = m4.f198I.e();
                }
                if (i9 != null) {
                    p.b(gVar2, i9, e9);
                }
                g i10 = p.i(cVar2, 0);
                int e10 = cVar2.e();
                B.d n5 = n();
                if (n5 != null) {
                    e10 = n5.f200K.e();
                }
                if (i10 != null) {
                    p.b(gVar, i10, -e10);
                }
            } else {
                c cVar3 = dVar.f199J;
                c cVar4 = dVar2.f201L;
                g i11 = p.i(cVar3, 1);
                int e11 = cVar3.e();
                B.d m9 = m();
                if (m9 != null) {
                    e11 = m9.f199J.e();
                }
                if (i11 != null) {
                    p.b(gVar2, i11, e11);
                }
                g i12 = p.i(cVar4, 1);
                int e12 = cVar4.e();
                B.d n9 = n();
                if (n9 != null) {
                    e12 = n9.f201L.e();
                }
                if (i12 != null) {
                    p.b(gVar, i12, -e12);
                }
            }
            gVar2.f477a = this;
            gVar.f477a = this;
        }
    }

    public final void e() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f466k;
            if (i6 < arrayList.size()) {
                ((p) arrayList.get(i6)).e();
                i6++;
            } else {
                return;
            }
        }
    }

    public final void f() {
        this.f503c = null;
        Iterator it = this.f466k.iterator();
        while (it.hasNext()) {
            ((p) it.next()).f();
        }
    }

    public final long j() {
        ArrayList arrayList = this.f466k;
        int size = arrayList.size();
        long j = 0;
        for (int i6 = 0; i6 < size; i6++) {
            p pVar = (p) arrayList.get(i6);
            j = ((long) pVar.f509i.f482f) + pVar.j() + j + ((long) pVar.f508h.f482f);
        }
        return j;
    }

    public final boolean k() {
        ArrayList arrayList = this.f466k;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!((p) arrayList.get(i6)).k()) {
                return false;
            }
        }
        return true;
    }

    public final B.d m() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f466k;
            if (i6 >= arrayList.size()) {
                return null;
            }
            B.d dVar = ((p) arrayList.get(i6)).f502b;
            if (dVar.g0 != 8) {
                return dVar;
            }
            i6++;
        }
    }

    public final B.d n() {
        ArrayList arrayList = this.f466k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            B.d dVar = ((p) arrayList.get(size)).f502b;
            if (dVar.g0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ChainRun ");
        if (this.f506f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb.append(str);
        Iterator it = this.f466k.iterator();
        while (it.hasNext()) {
            sb.append("<");
            sb.append((p) it.next());
            sb.append("> ");
        }
        return sb.toString();
    }
}
