package E;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f759a;

    /* renamed from: b  reason: collision with root package name */
    public int f760b;

    /* renamed from: c  reason: collision with root package name */
    public int f761c;

    /* renamed from: d  reason: collision with root package name */
    public int f762d;

    /* renamed from: e  reason: collision with root package name */
    public int f763e;

    /* renamed from: f  reason: collision with root package name */
    public int f764f;

    /* renamed from: g  reason: collision with root package name */
    public int f765g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f766h;

    public f(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f766h = constraintLayout;
        this.f759a = constraintLayout2;
    }

    public static boolean a(int i6, int i9, int i10) {
        if (i6 == i9) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (mode2 == 1073741824 && ((mode == Integer.MIN_VALUE || mode == 0) && i10 == size)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00ea, code lost:
        if (r10 == 2) goto L_0x00ee;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0120  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(B.d r18, C.b r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            if (r1 != 0) goto L_0x0009
            return
        L_0x0009:
            int r3 = r1.g0
            r4 = 8
            r5 = 0
            if (r3 != r4) goto L_0x0017
            r2.f456e = r5
            r2.f457f = r5
            r2.f458g = r5
            return
        L_0x0017:
            B.d r3 = r1.f208T
            if (r3 != 0) goto L_0x001c
            return
        L_0x001c:
            E.t r3 = androidx.constraintlayout.widget.ConstraintLayout.f7162p
            androidx.constraintlayout.widget.ConstraintLayout r3 = r0.f766h
            int r4 = r2.f452a
            int r6 = r2.f453b
            int r7 = r2.f454c
            int r8 = r2.f455d
            int r9 = r0.f760b
            int r10 = r0.f761c
            int r9 = r9 + r10
            int r10 = r0.f762d
            android.view.View r11 = r1.f225f0
            int r12 = z.e.d(r4)
            B.c r13 = r1.f200K
            B.c r14 = r1.f198I
            r15 = 1
            r5 = 2
            if (r12 == 0) goto L_0x00a5
            if (r12 == r15) goto L_0x009b
            if (r12 == r5) goto L_0x005b
            r7 = 3
            if (r12 == r7) goto L_0x0047
            r7 = 0
            goto L_0x00ac
        L_0x0047:
            int r7 = r0.f764f
            if (r14 == 0) goto L_0x004e
            int r12 = r14.f187g
            goto L_0x004f
        L_0x004e:
            r12 = 0
        L_0x004f:
            if (r13 == 0) goto L_0x0054
            int r5 = r13.f187g
            int r12 = r12 + r5
        L_0x0054:
            int r10 = r10 + r12
            r5 = -1
            int r7 = android.view.ViewGroup.getChildMeasureSpec(r7, r10, r5)
            goto L_0x00ac
        L_0x005b:
            int r5 = r0.f764f
            r7 = -2
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r10, r7)
            int r7 = r1.f245r
            if (r7 != r15) goto L_0x0068
            r7 = 1
            goto L_0x0069
        L_0x0068:
            r7 = 0
        L_0x0069:
            int r10 = r2.j
            r12 = 2
            if (r10 == r15) goto L_0x0070
            if (r10 != r12) goto L_0x008e
        L_0x0070:
            int r10 = r11.getMeasuredHeight()
            int r15 = r18.k()
            if (r10 != r15) goto L_0x007c
            r10 = 1
            goto L_0x007d
        L_0x007c:
            r10 = 0
        L_0x007d:
            int r15 = r2.j
            if (r15 == r12) goto L_0x0090
            if (r7 == 0) goto L_0x0090
            if (r7 == 0) goto L_0x0087
            if (r10 != 0) goto L_0x0090
        L_0x0087:
            boolean r7 = r18.A()
            if (r7 == 0) goto L_0x008e
            goto L_0x0090
        L_0x008e:
            r7 = r5
            goto L_0x00ac
        L_0x0090:
            int r5 = r18.q()
            r12 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r12)
            goto L_0x008e
        L_0x009b:
            r12 = 1073741824(0x40000000, float:2.0)
            int r5 = r0.f764f
            r7 = -2
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r10, r7)
            goto L_0x008e
        L_0x00a5:
            r12 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r12)
            goto L_0x008e
        L_0x00ac:
            int r5 = z.e.d(r6)
            if (r5 == 0) goto L_0x0120
            r10 = 1
            if (r5 == r10) goto L_0x0116
            r8 = 2
            if (r5 == r8) goto L_0x00d6
            r8 = 3
            if (r5 == r8) goto L_0x00be
            r5 = 0
            goto L_0x0126
        L_0x00be:
            int r5 = r0.f765g
            if (r14 == 0) goto L_0x00c7
            B.c r8 = r1.f199J
            int r8 = r8.f187g
            goto L_0x00c8
        L_0x00c7:
            r8 = 0
        L_0x00c8:
            if (r13 == 0) goto L_0x00cf
            B.c r10 = r1.f201L
            int r10 = r10.f187g
            int r8 = r8 + r10
        L_0x00cf:
            int r9 = r9 + r8
            r8 = -1
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r9, r8)
            goto L_0x0126
        L_0x00d6:
            int r5 = r0.f765g
            r8 = -2
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r9, r8)
            int r8 = r1.f246s
            r9 = 1
            if (r8 != r9) goto L_0x00e4
            r8 = 1
            goto L_0x00e5
        L_0x00e4:
            r8 = 0
        L_0x00e5:
            int r10 = r2.j
            if (r10 == r9) goto L_0x00ed
            r9 = 2
            if (r10 != r9) goto L_0x0126
            goto L_0x00ee
        L_0x00ed:
            r9 = 2
        L_0x00ee:
            int r10 = r11.getMeasuredWidth()
            int r12 = r18.q()
            if (r10 != r12) goto L_0x00fa
            r10 = 1
            goto L_0x00fb
        L_0x00fa:
            r10 = 0
        L_0x00fb:
            int r12 = r2.j
            if (r12 == r9) goto L_0x010b
            if (r8 == 0) goto L_0x010b
            if (r8 == 0) goto L_0x0105
            if (r10 != 0) goto L_0x010b
        L_0x0105:
            boolean r8 = r18.B()
            if (r8 == 0) goto L_0x0126
        L_0x010b:
            int r5 = r18.k()
            r10 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r10)
            goto L_0x0126
        L_0x0116:
            r10 = 1073741824(0x40000000, float:2.0)
            int r5 = r0.f765g
            r8 = -2
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r9, r8)
            goto L_0x0126
        L_0x0120:
            r10 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r10)
        L_0x0126:
            B.d r8 = r1.f208T
            B.e r8 = (B.e) r8
            if (r8 == 0) goto L_0x0195
            int r9 = r3.f7171i
            r10 = 256(0x100, float:3.59E-43)
            boolean r9 = B.j.c(r9, r10)
            if (r9 == 0) goto L_0x0195
            int r9 = r11.getMeasuredWidth()
            int r10 = r18.q()
            if (r9 != r10) goto L_0x0195
            int r9 = r11.getMeasuredWidth()
            int r10 = r8.q()
            if (r9 >= r10) goto L_0x0195
            int r9 = r11.getMeasuredHeight()
            int r10 = r18.k()
            if (r9 != r10) goto L_0x0195
            int r9 = r11.getMeasuredHeight()
            int r8 = r8.k()
            if (r9 >= r8) goto L_0x0195
            int r8 = r11.getBaseline()
            int r9 = r1.f216a0
            if (r8 != r9) goto L_0x0195
            boolean r8 = r18.z()
            if (r8 != 0) goto L_0x0195
            int r8 = r1.f196G
            int r9 = r18.q()
            boolean r8 = a(r8, r7, r9)
            if (r8 == 0) goto L_0x0195
            int r8 = r1.f197H
            int r9 = r18.k()
            boolean r8 = a(r8, r5, r9)
            if (r8 == 0) goto L_0x0195
            int r3 = r18.q()
            r2.f456e = r3
            int r3 = r18.k()
            r2.f457f = r3
            int r1 = r1.f216a0
            r2.f458g = r1
            return
        L_0x0195:
            r8 = 3
            if (r4 != r8) goto L_0x019a
            r9 = 1
            goto L_0x019b
        L_0x019a:
            r9 = 0
        L_0x019b:
            if (r6 != r8) goto L_0x019f
            r8 = 1
            goto L_0x01a0
        L_0x019f:
            r8 = 0
        L_0x01a0:
            r10 = 4
            r12 = 1
            if (r6 == r10) goto L_0x01a9
            if (r6 != r12) goto L_0x01a7
            goto L_0x01a9
        L_0x01a7:
            r6 = 0
            goto L_0x01aa
        L_0x01a9:
            r6 = 1
        L_0x01aa:
            if (r4 == r10) goto L_0x01b1
            if (r4 != r12) goto L_0x01af
            goto L_0x01b1
        L_0x01af:
            r10 = 0
            goto L_0x01b2
        L_0x01b1:
            r10 = 1
        L_0x01b2:
            r4 = 0
            if (r9 == 0) goto L_0x01bd
            float r12 = r1.f211W
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 <= 0) goto L_0x01bd
            r12 = 1
            goto L_0x01be
        L_0x01bd:
            r12 = 0
        L_0x01be:
            if (r8 == 0) goto L_0x01c8
            float r13 = r1.f211W
            int r4 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x01c8
            r4 = 1
            goto L_0x01c9
        L_0x01c8:
            r4 = 0
        L_0x01c9:
            if (r11 != 0) goto L_0x01cc
            return
        L_0x01cc:
            android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
            E.e r13 = (E.e) r13
            int r14 = r2.j
            r15 = 1
            if (r14 == r15) goto L_0x01ee
            r15 = 2
            if (r14 == r15) goto L_0x01ee
            if (r9 == 0) goto L_0x01ee
            int r9 = r1.f245r
            if (r9 != 0) goto L_0x01ee
            if (r8 == 0) goto L_0x01ee
            int r8 = r1.f246s
            if (r8 == 0) goto L_0x01e7
            goto L_0x01ee
        L_0x01e7:
            r0 = 0
            r3 = -1
            r8 = 0
            r10 = 0
            r15 = 0
            goto L_0x0293
        L_0x01ee:
            boolean r8 = r11 instanceof E.u
            if (r8 == 0) goto L_0x0200
            boolean r8 = r1 instanceof B.g
            if (r8 == 0) goto L_0x0200
            r8 = r1
            B.g r8 = (B.g) r8
            r9 = r11
            E.u r9 = (E.u) r9
            r9.j(r8, r7, r5)
            goto L_0x0203
        L_0x0200:
            r11.measure(r7, r5)
        L_0x0203:
            r1.f196G = r7
            r1.f197H = r5
            r8 = 0
            r1.f226g = r8
            int r8 = r11.getMeasuredWidth()
            int r9 = r11.getMeasuredHeight()
            int r14 = r11.getBaseline()
            int r15 = r1.f248u
            if (r15 <= 0) goto L_0x021f
            int r15 = java.lang.Math.max(r15, r8)
            goto L_0x0220
        L_0x021f:
            r15 = r8
        L_0x0220:
            int r0 = r1.f249v
            if (r0 <= 0) goto L_0x0228
            int r15 = java.lang.Math.min(r0, r15)
        L_0x0228:
            int r0 = r1.x
            if (r0 <= 0) goto L_0x0233
            int r0 = java.lang.Math.max(r0, r9)
            r16 = r5
            goto L_0x0236
        L_0x0233:
            r16 = r5
            r0 = r9
        L_0x0236:
            int r5 = r1.f251y
            if (r5 <= 0) goto L_0x023e
            int r0 = java.lang.Math.min(r5, r0)
        L_0x023e:
            int r3 = r3.f7171i
            r5 = 1
            boolean r3 = B.j.c(r3, r5)
            if (r3 != 0) goto L_0x0260
            r3 = 1056964608(0x3f000000, float:0.5)
            if (r12 == 0) goto L_0x0256
            if (r6 == 0) goto L_0x0256
            float r4 = r1.f211W
            float r5 = (float) r0
            float r5 = r5 * r4
            float r5 = r5 + r3
            int r3 = (int) r5
            r15 = r3
            goto L_0x0260
        L_0x0256:
            if (r4 == 0) goto L_0x0260
            if (r10 == 0) goto L_0x0260
            float r0 = r1.f211W
            float r4 = (float) r15
            float r4 = r4 / r0
            float r4 = r4 + r3
            int r0 = (int) r4
        L_0x0260:
            if (r8 != r15) goto L_0x0269
            if (r9 == r0) goto L_0x0265
            goto L_0x0269
        L_0x0265:
            r8 = r14
            r3 = -1
            r10 = 0
            goto L_0x0293
        L_0x0269:
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == r15) goto L_0x0271
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r3)
        L_0x0271:
            if (r9 == r0) goto L_0x0278
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L_0x027a
        L_0x0278:
            r5 = r16
        L_0x027a:
            r11.measure(r7, r5)
            r1.f196G = r7
            r1.f197H = r5
            r10 = 0
            r1.f226g = r10
            int r8 = r11.getMeasuredWidth()
            int r0 = r11.getMeasuredHeight()
            int r3 = r11.getBaseline()
            r15 = r8
            r8 = r3
            r3 = -1
        L_0x0293:
            if (r8 == r3) goto L_0x0297
            r3 = 1
            goto L_0x0298
        L_0x0297:
            r3 = 0
        L_0x0298:
            int r4 = r2.f454c
            if (r15 != r4) goto L_0x02a3
            int r4 = r2.f455d
            if (r0 == r4) goto L_0x02a1
            goto L_0x02a3
        L_0x02a1:
            r5 = 0
            goto L_0x02a4
        L_0x02a3:
            r5 = 1
        L_0x02a4:
            r2.f460i = r5
            boolean r4 = r13.f726c0
            if (r4 == 0) goto L_0x02ac
            r10 = 1
            goto L_0x02ad
        L_0x02ac:
            r10 = r3
        L_0x02ad:
            if (r10 == 0) goto L_0x02b9
            r3 = -1
            if (r8 == r3) goto L_0x02b9
            int r1 = r1.f216a0
            if (r1 == r8) goto L_0x02b9
            r1 = 1
            r2.f460i = r1
        L_0x02b9:
            r2.f456e = r15
            r2.f457f = r0
            r2.f459h = r10
            r2.f458g = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: E.f.b(B.d, C.b):void");
    }
}
