package androidx.constraintlayout.helper.widget;

import B.d;
import B.g;
import B.i;
import E.s;
import E.u;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.HashMap;

public class Flow extends u {
    public final g j;

    /* JADX WARNING: type inference failed for: r8v1, types: [B.g, B.i] */
    /* JADX WARNING: type inference failed for: r1v0, types: [C.b, java.lang.Object] */
    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f688a = new int[32];
        this.f694g = new HashMap();
        this.f690c = context;
        super.g(attributeSet);
        ? iVar = new i();
        iVar.f317s0 = 0;
        iVar.f318t0 = 0;
        iVar.f319u0 = 0;
        iVar.v0 = 0;
        iVar.f320w0 = 0;
        iVar.f321x0 = 0;
        iVar.f322y0 = false;
        iVar.z0 = 0;
        iVar.f290A0 = 0;
        iVar.f291B0 = new Object();
        iVar.f292C0 = null;
        iVar.f293D0 = -1;
        iVar.f294E0 = -1;
        iVar.f295F0 = -1;
        iVar.f296G0 = -1;
        iVar.f297H0 = -1;
        iVar.f298I0 = -1;
        iVar.f299J0 = 0.5f;
        iVar.f300K0 = 0.5f;
        iVar.f301L0 = 0.5f;
        iVar.f302M0 = 0.5f;
        iVar.f303N0 = 0.5f;
        iVar.f304O0 = 0.5f;
        iVar.f305P0 = 0;
        iVar.f306Q0 = 0;
        iVar.f307R0 = 2;
        iVar.f308S0 = 2;
        iVar.f309T0 = 0;
        iVar.f310U0 = -1;
        iVar.f311V0 = 0;
        iVar.f312W0 = new ArrayList();
        iVar.f313X0 = null;
        iVar.f314Y0 = null;
        iVar.Z0 = null;
        iVar.f316b1 = 0;
        this.j = iVar;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.f889b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == 0) {
                    this.j.f311V0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    g gVar = this.j;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar.f317s0 = dimensionPixelSize;
                    gVar.f318t0 = dimensionPixelSize;
                    gVar.f319u0 = dimensionPixelSize;
                    gVar.v0 = dimensionPixelSize;
                } else if (index == 18) {
                    g gVar2 = this.j;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar2.f319u0 = dimensionPixelSize2;
                    gVar2.f320w0 = dimensionPixelSize2;
                    gVar2.f321x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.j.v0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.j.f320w0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.j.f317s0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.j.f321x0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.j.f318t0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.j.f309T0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.j.f293D0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.j.f294E0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.j.f295F0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.j.f297H0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.j.f296G0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.j.f298I0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.j.f299J0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.j.f301L0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.j.f303N0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.j.f302M0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.j.f304O0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.j.f300K0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.j.f307R0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.j.f308S0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.j.f305P0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.j.f306Q0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.j.f310U0 = obtainStyledAttributes.getInt(index, -1);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f691d = this.j;
        i();
    }

    public final void h(d dVar, boolean z9) {
        g gVar = this.j;
        int i6 = gVar.f319u0;
        if (i6 <= 0 && gVar.v0 <= 0) {
            return;
        }
        if (z9) {
            gVar.f320w0 = gVar.v0;
            gVar.f321x0 = i6;
            return;
        }
        gVar.f320w0 = i6;
        gVar.f321x0 = gVar.v0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v0, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: B.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v3, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v6, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v101, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v13, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v103, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v7, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v8, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v9, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x03e1  */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x0410  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x0414  */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x041b  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0462  */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x047a  */
    /* JADX WARNING: Removed duplicated region for block: B:266:0x0496 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x049e A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:381:0x078b  */
    /* JADX WARNING: Removed duplicated region for block: B:382:0x0790  */
    /* JADX WARNING: Removed duplicated region for block: B:389:0x07a4  */
    /* JADX WARNING: Removed duplicated region for block: B:390:0x07a7  */
    /* JADX WARNING: Removed duplicated region for block: B:397:0x07c3  */
    /* JADX WARNING: Removed duplicated region for block: B:398:0x07c5  */
    /* JADX WARNING: Removed duplicated region for block: B:440:0x04a6 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(B.g r41, int r42, int r43) {
        /*
            r40 = this;
            r0 = r40
            r9 = r41
            int r10 = android.view.View.MeasureSpec.getMode(r42)
            int r11 = android.view.View.MeasureSpec.getSize(r42)
            int r12 = android.view.View.MeasureSpec.getMode(r43)
            int r13 = android.view.View.MeasureSpec.getSize(r43)
            r14 = 0
            if (r9 == 0) goto L_0x07d2
            int r1 = r9.f329r0
            r15 = 1
            r8 = 2
            r7 = 3
            if (r1 <= 0) goto L_0x0085
            B.d r1 = r9.f208T
            if (r1 == 0) goto L_0x0027
            B.e r1 = (B.e) r1
            E.f r1 = r1.f269u0
            goto L_0x0028
        L_0x0027:
            r1 = 0
        L_0x0028:
            if (r1 != 0) goto L_0x0032
            r9.z0 = r14
            r9.f290A0 = r14
            r9.f322y0 = r14
            goto L_0x07c8
        L_0x0032:
            r3 = 0
        L_0x0033:
            int r4 = r9.f329r0
            if (r3 >= r4) goto L_0x0085
            B.d[] r4 = r9.f328q0
            r4 = r4[r3]
            if (r4 != 0) goto L_0x003e
            goto L_0x0082
        L_0x003e:
            boolean r5 = r4 instanceof B.h
            if (r5 == 0) goto L_0x0043
            goto L_0x0082
        L_0x0043:
            int r5 = r4.j(r14)
            int r6 = r4.j(r15)
            if (r5 != r7) goto L_0x0058
            int r2 = r4.f245r
            if (r2 == r15) goto L_0x0058
            if (r6 != r7) goto L_0x0058
            int r2 = r4.f246s
            if (r2 == r15) goto L_0x0058
            goto L_0x0082
        L_0x0058:
            if (r5 != r7) goto L_0x005b
            r5 = 2
        L_0x005b:
            if (r6 != r7) goto L_0x005e
            r6 = 2
        L_0x005e:
            C.b r2 = r9.f291B0
            r2.f452a = r5
            r2.f453b = r6
            int r5 = r4.q()
            r2.f454c = r5
            int r5 = r4.k()
            r2.f455d = r5
            r1.b(r4, r2)
            int r5 = r2.f456e
            r4.O(r5)
            int r5 = r2.f457f
            r4.L(r5)
            int r2 = r2.f458g
            r4.I(r2)
        L_0x0082:
            int r3 = r3 + 1
            goto L_0x0033
        L_0x0085:
            int r6 = r9.f320w0
            int r5 = r9.f321x0
            int r4 = r9.f317s0
            int r3 = r9.f318t0
            int[] r2 = new int[r8]
            int r1 = r11 - r6
            int r1 = r1 - r5
            int r7 = r9.f311V0
            if (r7 != r15) goto L_0x0099
            int r1 = r13 - r4
            int r1 = r1 - r3
        L_0x0099:
            r26 = r1
            r1 = -1
            if (r7 != 0) goto L_0x00ab
            int r7 = r9.f293D0
            if (r7 != r1) goto L_0x00a4
            r9.f293D0 = r14
        L_0x00a4:
            int r7 = r9.f294E0
            if (r7 != r1) goto L_0x00b7
            r9.f294E0 = r14
            goto L_0x00b7
        L_0x00ab:
            int r7 = r9.f293D0
            if (r7 != r1) goto L_0x00b1
            r9.f293D0 = r14
        L_0x00b1:
            int r7 = r9.f294E0
            if (r7 != r1) goto L_0x00b7
            r9.f294E0 = r14
        L_0x00b7:
            B.d[] r1 = r9.f328q0
            r7 = 0
            r16 = 0
        L_0x00bc:
            int r14 = r9.f329r0
            r8 = 8
            if (r7 >= r14) goto L_0x00d0
            B.d[] r14 = r9.f328q0
            r14 = r14[r7]
            int r14 = r14.g0
            if (r14 != r8) goto L_0x00cc
            int r16 = r16 + 1
        L_0x00cc:
            int r7 = r7 + 1
            r8 = 2
            goto L_0x00bc
        L_0x00d0:
            if (r16 <= 0) goto L_0x00ef
            int r14 = r14 - r16
            B.d[] r1 = new B.d[r14]
            r7 = 0
            r14 = 0
        L_0x00d8:
            int r15 = r9.f329r0
            if (r7 >= r15) goto L_0x00ef
            B.d[] r15 = r9.f328q0
            r15 = r15[r7]
            r16 = r2
            int r2 = r15.g0
            if (r2 == r8) goto L_0x00ea
            r1[r14] = r15
            int r14 = r14 + 1
        L_0x00ea:
            int r7 = r7 + 1
            r2 = r16
            goto L_0x00d8
        L_0x00ef:
            r16 = r2
            r15 = r14
            r14 = r1
            r9.f315a1 = r14
            r9.f316b1 = r15
            int r1 = r9.f309T0
            java.util.ArrayList r8 = r9.f312W0
            if (r1 == 0) goto L_0x06e5
            B.c r7 = r9.f199J
            B.c r2 = r9.f198I
            B.c r0 = r9.f200K
            r27 = r0
            B.c r0 = r9.f201L
            r28 = r0
            int[] r0 = r9.f243p0
            r18 = r2
            r2 = 1
            if (r1 == r2) goto L_0x04b0
            r2 = 2
            if (r1 == r2) goto L_0x035e
            r17 = r7
            r7 = 3
            if (r1 == r7) goto L_0x012e
        L_0x0118:
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
            r39 = r10
            r38 = r11
            r36 = r12
            r43 = r13
            r31 = r16
        L_0x012a:
            r1 = 0
            r2 = 1
            goto L_0x0777
        L_0x012e:
            int r1 = r9.f311V0
            if (r15 != 0) goto L_0x0133
            goto L_0x0118
        L_0x0133:
            r8.clear()
            r43 = r13
            B.f r13 = new B.f
            B.c r7 = r9.f198I
            r20 = r5
            B.c r5 = r9.f199J
            r21 = r6
            B.c r6 = r9.f200K
            r22 = r8
            B.c r8 = r9.f201L
            r30 = r1
            r29 = r26
            r1 = r13
            r31 = r16
            r16 = 2
            r2 = r41
            r32 = r3
            r3 = r30
            r33 = r4
            r4 = r7
            r34 = r20
            r35 = r21
            r36 = r12
            r12 = 3
            r7 = r8
            r12 = r22
            r8 = r29
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r12.add(r13)
            if (r30 != 0) goto L_0x01fa
            r1 = 0
            r2 = 0
            r3 = 0
            r8 = 0
        L_0x0172:
            if (r8 >= r15) goto L_0x01f4
            r4 = 1
            int r1 = r1 + r4
            r7 = r14[r8]
            r6 = r29
            int r16 = r9.U(r7, r6)
            int[] r4 = r7.f243p0
            r5 = 0
            r4 = r4[r5]
            r5 = 3
            if (r4 != r5) goto L_0x0188
            int r2 = r2 + 1
        L_0x0188:
            r20 = r2
            if (r3 == r6) goto L_0x0193
            int r2 = r9.f305P0
            int r2 = r2 + r3
            int r2 = r2 + r16
            if (r2 <= r6) goto L_0x0199
        L_0x0193:
            B.d r2 = r13.f274b
            if (r2 == 0) goto L_0x0199
            r2 = 1
            goto L_0x019a
        L_0x0199:
            r2 = 0
        L_0x019a:
            if (r2 != 0) goto L_0x01a5
            if (r8 <= 0) goto L_0x01a5
            int r4 = r9.f310U0
            if (r4 <= 0) goto L_0x01a5
            if (r1 <= r4) goto L_0x01a5
            r2 = 1
        L_0x01a5:
            if (r2 == 0) goto L_0x01d4
            B.f r13 = new B.f
            B.c r4 = r9.f198I
            B.c r5 = r9.f199J
            B.c r3 = r9.f200K
            B.c r2 = r9.f201L
            r1 = r13
            r21 = r2
            r2 = r41
            r22 = r3
            r3 = r30
            r29 = r6
            r6 = r22
            r38 = r11
            r11 = r7
            r7 = r21
            r39 = r10
            r10 = r8
            r8 = r29
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r13.f285n = r10
            r12.add(r13)
            r3 = r16
            r1 = 1
            goto L_0x01e7
        L_0x01d4:
            r29 = r6
            r39 = r10
            r38 = r11
            r11 = r7
            r10 = r8
            if (r10 <= 0) goto L_0x01e5
            int r2 = r9.f305P0
            int r2 = r2 + r16
            int r2 = r2 + r3
            r3 = r2
            goto L_0x01e7
        L_0x01e5:
            r3 = r16
        L_0x01e7:
            r13.a(r11)
            int r8 = r10 + 1
            r2 = r20
            r11 = r38
            r10 = r39
            goto L_0x0172
        L_0x01f4:
            r39 = r10
            r38 = r11
            goto L_0x0268
        L_0x01fa:
            r39 = r10
            r38 = r11
            r1 = 0
            r2 = 0
            r3 = 0
            r10 = 0
        L_0x0202:
            if (r10 >= r15) goto L_0x0268
            r4 = 1
            int r1 = r1 + r4
            r11 = r14[r10]
            r8 = r29
            int r16 = r9.T(r11, r8)
            int[] r5 = r11.f243p0
            r5 = r5[r4]
            r4 = 3
            if (r5 != r4) goto L_0x0217
            int r2 = r2 + 1
        L_0x0217:
            r20 = r2
            if (r3 == r8) goto L_0x0222
            int r2 = r9.f306Q0
            int r2 = r2 + r3
            int r2 = r2 + r16
            if (r2 <= r8) goto L_0x0228
        L_0x0222:
            B.d r2 = r13.f274b
            if (r2 == 0) goto L_0x0228
            r2 = 1
            goto L_0x0229
        L_0x0228:
            r2 = 0
        L_0x0229:
            if (r2 != 0) goto L_0x0234
            if (r10 <= 0) goto L_0x0234
            int r4 = r9.f310U0
            if (r4 <= 0) goto L_0x0234
            if (r1 <= r4) goto L_0x0234
            r2 = 1
        L_0x0234:
            if (r2 == 0) goto L_0x0253
            B.f r13 = new B.f
            B.c r4 = r9.f198I
            B.c r5 = r9.f199J
            B.c r6 = r9.f200K
            B.c r7 = r9.f201L
            r1 = r13
            r2 = r41
            r3 = r30
            r29 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r13.f285n = r10
            r12.add(r13)
            r3 = r16
            r1 = 1
            goto L_0x0260
        L_0x0253:
            r29 = r8
            if (r10 <= 0) goto L_0x025e
            int r2 = r9.f306Q0
            int r2 = r2 + r16
            int r2 = r2 + r3
            r3 = r2
            goto L_0x0260
        L_0x025e:
            r3 = r16
        L_0x0260:
            r13.a(r11)
            int r10 = r10 + 1
            r2 = r20
            goto L_0x0202
        L_0x0268:
            int r1 = r12.size()
            int r3 = r9.f320w0
            int r4 = r9.f317s0
            int r5 = r9.f321x0
            int r6 = r9.f318t0
            r7 = 0
            r8 = r0[r7]
            r10 = 2
            if (r8 == r10) goto L_0x0282
            r7 = 1
            r0 = r0[r7]
            if (r0 != r10) goto L_0x0280
            goto L_0x0282
        L_0x0280:
            r0 = 0
            goto L_0x0283
        L_0x0282:
            r0 = 1
        L_0x0283:
            if (r2 <= 0) goto L_0x02a8
            if (r0 == 0) goto L_0x02a8
            r0 = 0
        L_0x0288:
            if (r0 >= r1) goto L_0x02a8
            java.lang.Object r2 = r12.get(r0)
            B.f r2 = (B.f) r2
            if (r30 != 0) goto L_0x029c
            int r7 = r2.d()
            int r7 = r29 - r7
            r2.e(r7)
            goto L_0x02a5
        L_0x029c:
            int r7 = r2.c()
            int r7 = r29 - r7
            r2.e(r7)
        L_0x02a5:
            int r0 = r0 + 1
            goto L_0x0288
        L_0x02a8:
            r2 = r17
            r0 = r18
            r13 = r27
            r11 = r28
            r7 = 0
            r8 = 0
            r10 = 0
        L_0x02b3:
            if (r7 >= r1) goto L_0x0356
            java.lang.Object r14 = r12.get(r7)
            B.f r14 = (B.f) r14
            if (r30 != 0) goto L_0x0308
            int r6 = r1 + -1
            if (r7 >= r6) goto L_0x02d0
            int r6 = r7 + 1
            java.lang.Object r6 = r12.get(r6)
            B.f r6 = (B.f) r6
            B.d r6 = r6.f274b
            B.c r6 = r6.f199J
            r11 = r6
            r6 = 0
            goto L_0x02d4
        L_0x02d0:
            int r6 = r9.f318t0
            r11 = r28
        L_0x02d4:
            B.d r15 = r14.f274b
            B.c r15 = r15.f201L
            r16 = r14
            r17 = r30
            r18 = r0
            r19 = r2
            r20 = r13
            r21 = r11
            r22 = r3
            r23 = r4
            r24 = r5
            r25 = r6
            r26 = r29
            r16.f(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            int r2 = r14.d()
            int r2 = java.lang.Math.max(r8, r2)
            int r4 = r14.c()
            int r4 = r4 + r10
            if (r7 <= 0) goto L_0x0303
            int r8 = r9.f306Q0
            int r4 = r4 + r8
        L_0x0303:
            r8 = r2
            r10 = r4
            r2 = r15
            r4 = 0
            goto L_0x0352
        L_0x0308:
            int r5 = r1 + -1
            if (r7 >= r5) goto L_0x031b
            int r5 = r7 + 1
            java.lang.Object r5 = r12.get(r5)
            B.f r5 = (B.f) r5
            B.d r5 = r5.f274b
            B.c r5 = r5.f198I
            r13 = r5
            r5 = 0
            goto L_0x031f
        L_0x031b:
            int r5 = r9.f321x0
            r13 = r27
        L_0x031f:
            B.d r15 = r14.f274b
            B.c r15 = r15.f200K
            r16 = r14
            r17 = r30
            r18 = r0
            r19 = r2
            r20 = r13
            r21 = r11
            r22 = r3
            r23 = r4
            r24 = r5
            r25 = r6
            r26 = r29
            r16.f(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            int r0 = r14.d()
            int r0 = r0 + r8
            int r3 = r14.c()
            int r3 = java.lang.Math.max(r10, r3)
            if (r7 <= 0) goto L_0x034e
            int r8 = r9.f305P0
            int r0 = r0 + r8
        L_0x034e:
            r8 = r0
            r10 = r3
            r0 = r15
            r3 = 0
        L_0x0352:
            int r7 = r7 + 1
            goto L_0x02b3
        L_0x0356:
            r0 = 0
            r31[r0] = r8
            r0 = 1
            r31[r0] = r10
            goto L_0x012a
        L_0x035e:
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
            r39 = r10
            r38 = r11
            r36 = r12
            r43 = r13
            r31 = r16
            r29 = r26
            r10 = 2
            int r0 = r9.f311V0
            if (r0 != 0) goto L_0x03a6
            int r1 = r9.f310U0
            if (r1 > 0) goto L_0x03a2
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x037e:
            if (r1 >= r15) goto L_0x039e
            if (r1 <= 0) goto L_0x0385
            int r4 = r9.f305P0
            int r2 = r2 + r4
        L_0x0385:
            r4 = r14[r1]
            if (r4 != 0) goto L_0x038c
            r11 = r29
            goto L_0x0399
        L_0x038c:
            r11 = r29
            int r4 = r9.U(r4, r11)
            int r4 = r4 + r2
            if (r4 <= r11) goto L_0x0396
            goto L_0x03a0
        L_0x0396:
            int r3 = r3 + 1
            r2 = r4
        L_0x0399:
            int r1 = r1 + 1
            r29 = r11
            goto L_0x037e
        L_0x039e:
            r11 = r29
        L_0x03a0:
            r1 = 0
            goto L_0x03cb
        L_0x03a2:
            r11 = r29
            r3 = r1
            goto L_0x03a0
        L_0x03a6:
            r11 = r29
            int r1 = r9.f310U0
            if (r1 > 0) goto L_0x03ca
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x03af:
            if (r1 >= r15) goto L_0x03c9
            if (r1 <= 0) goto L_0x03b6
            int r4 = r9.f306Q0
            int r2 = r2 + r4
        L_0x03b6:
            r4 = r14[r1]
            if (r4 != 0) goto L_0x03bb
            goto L_0x03c6
        L_0x03bb:
            int r4 = r9.T(r4, r11)
            int r4 = r4 + r2
            if (r4 <= r11) goto L_0x03c3
            goto L_0x03c9
        L_0x03c3:
            int r3 = r3 + 1
            r2 = r4
        L_0x03c6:
            int r1 = r1 + 1
            goto L_0x03af
        L_0x03c9:
            r1 = r3
        L_0x03ca:
            r3 = 0
        L_0x03cb:
            int[] r2 = r9.Z0
            if (r2 != 0) goto L_0x03d3
            int[] r2 = new int[r10]
            r9.Z0 = r2
        L_0x03d3:
            if (r1 != 0) goto L_0x03d8
            r2 = 1
            if (r0 == r2) goto L_0x03dc
        L_0x03d8:
            if (r3 != 0) goto L_0x03de
            if (r0 != 0) goto L_0x03de
        L_0x03dc:
            r2 = 1
            goto L_0x03df
        L_0x03de:
            r2 = 0
        L_0x03df:
            if (r2 != 0) goto L_0x04a6
            if (r0 != 0) goto L_0x03ed
            float r1 = (float) r15
            float r4 = (float) r3
            float r1 = r1 / r4
            double r4 = (double) r1
            double r4 = java.lang.Math.ceil(r4)
            int r1 = (int) r4
            goto L_0x03f6
        L_0x03ed:
            float r3 = (float) r15
            float r4 = (float) r1
            float r3 = r3 / r4
            double r3 = (double) r3
            double r3 = java.lang.Math.ceil(r3)
            int r3 = (int) r3
        L_0x03f6:
            B.d[] r4 = r9.f314Y0
            if (r4 == 0) goto L_0x03fd
            int r5 = r4.length
            if (r5 >= r3) goto L_0x03ff
        L_0x03fd:
            r5 = 0
            goto L_0x0404
        L_0x03ff:
            r5 = 0
            java.util.Arrays.fill(r4, r5)
            goto L_0x0408
        L_0x0404:
            B.d[] r4 = new B.d[r3]
            r9.f314Y0 = r4
        L_0x0408:
            B.d[] r4 = r9.f313X0
            if (r4 == 0) goto L_0x0414
            int r6 = r4.length
            if (r6 >= r1) goto L_0x0410
            goto L_0x0414
        L_0x0410:
            java.util.Arrays.fill(r4, r5)
            goto L_0x0418
        L_0x0414:
            B.d[] r4 = new B.d[r1]
            r9.f313X0 = r4
        L_0x0418:
            r4 = 0
        L_0x0419:
            if (r4 >= r3) goto L_0x045e
            r5 = 0
        L_0x041c:
            if (r5 >= r1) goto L_0x045b
            int r6 = r5 * r3
            int r6 = r6 + r4
            r7 = 1
            if (r0 != r7) goto L_0x0427
            int r6 = r4 * r1
            int r6 = r6 + r5
        L_0x0427:
            int r7 = r14.length
            if (r6 < r7) goto L_0x042b
            goto L_0x0458
        L_0x042b:
            r6 = r14[r6]
            if (r6 != 0) goto L_0x0430
            goto L_0x0458
        L_0x0430:
            int r7 = r9.U(r6, r11)
            B.d[] r8 = r9.f314Y0
            r8 = r8[r4]
            if (r8 == 0) goto L_0x0440
            int r8 = r8.q()
            if (r8 >= r7) goto L_0x0444
        L_0x0440:
            B.d[] r7 = r9.f314Y0
            r7[r4] = r6
        L_0x0444:
            int r7 = r9.T(r6, r11)
            B.d[] r8 = r9.f313X0
            r8 = r8[r5]
            if (r8 == 0) goto L_0x0454
            int r8 = r8.k()
            if (r8 >= r7) goto L_0x0458
        L_0x0454:
            B.d[] r7 = r9.f313X0
            r7[r5] = r6
        L_0x0458:
            int r5 = r5 + 1
            goto L_0x041c
        L_0x045b:
            int r4 = r4 + 1
            goto L_0x0419
        L_0x045e:
            r4 = 0
            r5 = 0
        L_0x0460:
            if (r4 >= r3) goto L_0x0476
            B.d[] r6 = r9.f314Y0
            r6 = r6[r4]
            if (r6 == 0) goto L_0x0473
            if (r4 <= 0) goto L_0x046d
            int r7 = r9.f305P0
            int r5 = r5 + r7
        L_0x046d:
            int r6 = r9.U(r6, r11)
            int r6 = r6 + r5
            r5 = r6
        L_0x0473:
            int r4 = r4 + 1
            goto L_0x0460
        L_0x0476:
            r4 = 0
            r6 = 0
        L_0x0478:
            if (r4 >= r1) goto L_0x048e
            B.d[] r7 = r9.f313X0
            r7 = r7[r4]
            if (r7 == 0) goto L_0x048b
            if (r4 <= 0) goto L_0x0485
            int r8 = r9.f306Q0
            int r6 = r6 + r8
        L_0x0485:
            int r7 = r9.T(r7, r11)
            int r7 = r7 + r6
            r6 = r7
        L_0x048b:
            int r4 = r4 + 1
            goto L_0x0478
        L_0x048e:
            r4 = 0
            r31[r4] = r5
            r4 = 1
            r31[r4] = r6
            if (r0 != 0) goto L_0x049e
            if (r5 <= r11) goto L_0x03dc
            if (r3 <= r4) goto L_0x03dc
            int r3 = r3 + -1
            goto L_0x03df
        L_0x049e:
            if (r6 <= r11) goto L_0x03dc
            if (r1 <= r4) goto L_0x03dc
            int r1 = r1 + -1
            goto L_0x03df
        L_0x04a6:
            r4 = 1
            int[] r0 = r9.Z0
            r2 = 0
            r0[r2] = r3
            r0[r4] = r1
            goto L_0x012a
        L_0x04b0:
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
            r17 = r7
            r39 = r10
            r38 = r11
            r36 = r12
            r43 = r13
            r31 = r16
            r11 = r26
            r10 = 2
            r12 = r8
            int r13 = r9.f311V0
            if (r15 != 0) goto L_0x04ce
            goto L_0x012a
        L_0x04ce:
            r12.clear()
            B.f r8 = new B.f
            B.c r4 = r9.f198I
            B.c r5 = r9.f199J
            B.c r6 = r9.f200K
            B.c r7 = r9.f201L
            r1 = r8
            r2 = r41
            r3 = r13
            r10 = r8
            r8 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r12.add(r10)
            if (r13 != 0) goto L_0x0564
            r8 = r10
            r1 = 0
            r2 = 0
            r10 = 0
        L_0x04ed:
            if (r10 >= r15) goto L_0x055e
            r7 = r14[r10]
            int r16 = r9.U(r7, r11)
            int[] r3 = r7.f243p0
            r4 = 0
            r3 = r3[r4]
            r4 = 3
            if (r3 != r4) goto L_0x04ff
            int r1 = r1 + 1
        L_0x04ff:
            r20 = r1
            if (r2 == r11) goto L_0x050a
            int r1 = r9.f305P0
            int r1 = r1 + r2
            int r1 = r1 + r16
            if (r1 <= r11) goto L_0x0510
        L_0x050a:
            B.d r1 = r8.f274b
            if (r1 == 0) goto L_0x0510
            r1 = 1
            goto L_0x0511
        L_0x0510:
            r1 = 0
        L_0x0511:
            if (r1 != 0) goto L_0x051e
            if (r10 <= 0) goto L_0x051e
            int r3 = r9.f310U0
            if (r3 <= 0) goto L_0x051e
            int r3 = r10 % r3
            if (r3 != 0) goto L_0x051e
            r1 = 1
        L_0x051e:
            if (r1 == 0) goto L_0x0545
            B.f r8 = new B.f
            B.c r4 = r9.f198I
            B.c r5 = r9.f199J
            B.c r6 = r9.f200K
            B.c r3 = r9.f201L
            r1 = r8
            r2 = r41
            r21 = r3
            r3 = r13
            r22 = r0
            r0 = r7
            r7 = r21
            r29 = r13
            r13 = r8
            r8 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r13.f285n = r10
            r12.add(r13)
            r8 = r13
        L_0x0542:
            r2 = r16
            goto L_0x0552
        L_0x0545:
            r22 = r0
            r0 = r7
            r29 = r13
            if (r10 <= 0) goto L_0x0542
            int r1 = r9.f305P0
            int r1 = r1 + r16
            int r1 = r1 + r2
            r2 = r1
        L_0x0552:
            r8.a(r0)
            int r10 = r10 + 1
            r1 = r20
            r0 = r22
            r13 = r29
            goto L_0x04ed
        L_0x055e:
            r22 = r0
            r29 = r13
            goto L_0x05d9
        L_0x0564:
            r22 = r0
            r29 = r13
            r8 = r10
            r0 = 0
            r1 = 0
            r2 = 0
        L_0x056c:
            if (r0 >= r15) goto L_0x05d9
            r10 = r14[r0]
            int r13 = r9.T(r10, r11)
            int[] r3 = r10.f243p0
            r4 = 1
            r3 = r3[r4]
            r7 = 3
            if (r3 != r7) goto L_0x057e
            int r1 = r1 + 1
        L_0x057e:
            r16 = r1
            if (r2 == r11) goto L_0x0588
            int r1 = r9.f306Q0
            int r1 = r1 + r2
            int r1 = r1 + r13
            if (r1 <= r11) goto L_0x058e
        L_0x0588:
            B.d r1 = r8.f274b
            if (r1 == 0) goto L_0x058e
            r1 = 1
            goto L_0x058f
        L_0x058e:
            r1 = 0
        L_0x058f:
            if (r1 != 0) goto L_0x059c
            if (r0 <= 0) goto L_0x059c
            int r3 = r9.f310U0
            if (r3 <= 0) goto L_0x059c
            int r3 = r0 % r3
            if (r3 != 0) goto L_0x059c
            r1 = 1
        L_0x059c:
            if (r1 == 0) goto L_0x05c2
            B.f r8 = new B.f
            B.c r4 = r9.f198I
            B.c r5 = r9.f199J
            B.c r6 = r9.f200K
            B.c r3 = r9.f201L
            r1 = r8
            r2 = r41
            r19 = r3
            r3 = r29
            r20 = 3
            r7 = r19
            r30 = r14
            r14 = r8
            r8 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r14.f285n = r0
            r12.add(r14)
            r2 = r13
            r8 = r14
            goto L_0x05cf
        L_0x05c2:
            r30 = r14
            r20 = 3
            if (r0 <= 0) goto L_0x05ce
            int r1 = r9.f306Q0
            int r1 = r1 + r13
            int r1 = r1 + r2
            r2 = r1
            goto L_0x05cf
        L_0x05ce:
            r2 = r13
        L_0x05cf:
            r8.a(r10)
            int r0 = r0 + 1
            r1 = r16
            r14 = r30
            goto L_0x056c
        L_0x05d9:
            int r0 = r12.size()
            int r2 = r9.f320w0
            int r3 = r9.f317s0
            int r4 = r9.f321x0
            int r5 = r9.f318t0
            r6 = 0
            r7 = r22[r6]
            r6 = 2
            if (r7 == r6) goto L_0x05f3
            r7 = 1
            r8 = r22[r7]
            if (r8 != r6) goto L_0x05f1
            goto L_0x05f3
        L_0x05f1:
            r6 = 0
            goto L_0x05f4
        L_0x05f3:
            r6 = 1
        L_0x05f4:
            if (r1 <= 0) goto L_0x0619
            if (r6 == 0) goto L_0x0619
            r1 = 0
        L_0x05f9:
            if (r1 >= r0) goto L_0x0619
            java.lang.Object r6 = r12.get(r1)
            B.f r6 = (B.f) r6
            if (r29 != 0) goto L_0x060d
            int r7 = r6.d()
            int r7 = r11 - r7
            r6.e(r7)
            goto L_0x0616
        L_0x060d:
            int r7 = r6.c()
            int r7 = r11 - r7
            r6.e(r7)
        L_0x0616:
            int r1 = r1 + 1
            goto L_0x05f9
        L_0x0619:
            r6 = r3
            r1 = r18
            r14 = r27
            r13 = r28
            r7 = 0
            r8 = 0
            r10 = 0
            r3 = r2
            r2 = r17
        L_0x0626:
            if (r7 >= r0) goto L_0x06dd
            java.lang.Object r15 = r12.get(r7)
            B.f r15 = (B.f) r15
            if (r29 != 0) goto L_0x0683
            int r5 = r0 + -1
            if (r7 >= r5) goto L_0x0645
            int r5 = r7 + 1
            java.lang.Object r5 = r12.get(r5)
            B.f r5 = (B.f) r5
            B.d r5 = r5.f274b
            B.c r5 = r5.f199J
            r13 = r5
            r37 = r12
            r5 = 0
            goto L_0x064b
        L_0x0645:
            int r5 = r9.f318t0
            r37 = r12
            r13 = r28
        L_0x064b:
            B.d r12 = r15.f274b
            B.c r12 = r12.f201L
            r16 = r15
            r17 = r29
            r18 = r1
            r19 = r2
            r20 = r14
            r21 = r13
            r22 = r3
            r23 = r6
            r24 = r4
            r25 = r5
            r26 = r11
            r16.f(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            int r2 = r15.d()
            int r2 = java.lang.Math.max(r8, r2)
            int r6 = r15.c()
            int r6 = r6 + r10
            if (r7 <= 0) goto L_0x067a
            int r8 = r9.f306Q0
            int r6 = r6 + r8
        L_0x067a:
            r42 = r0
            r8 = r2
            r10 = r6
            r2 = r12
            r12 = r37
            r6 = 0
            goto L_0x06d7
        L_0x0683:
            r37 = r12
            int r4 = r0 + -1
            if (r7 >= r4) goto L_0x069c
            int r4 = r7 + 1
            r12 = r37
            java.lang.Object r4 = r12.get(r4)
            B.f r4 = (B.f) r4
            B.d r4 = r4.f274b
            B.c r4 = r4.f198I
            r42 = r0
            r14 = r4
            r4 = 0
            goto L_0x06a4
        L_0x069c:
            r12 = r37
            int r4 = r9.f321x0
            r42 = r0
            r14 = r27
        L_0x06a4:
            B.d r0 = r15.f274b
            B.c r0 = r0.f200K
            r16 = r15
            r17 = r29
            r18 = r1
            r19 = r2
            r20 = r14
            r21 = r13
            r22 = r3
            r23 = r6
            r24 = r4
            r25 = r5
            r26 = r11
            r16.f(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            int r1 = r15.d()
            int r1 = r1 + r8
            int r3 = r15.c()
            int r3 = java.lang.Math.max(r10, r3)
            if (r7 <= 0) goto L_0x06d3
            int r8 = r9.f305P0
            int r1 = r1 + r8
        L_0x06d3:
            r8 = r1
            r10 = r3
            r3 = 0
            r1 = r0
        L_0x06d7:
            int r7 = r7 + 1
            r0 = r42
            goto L_0x0626
        L_0x06dd:
            r0 = 0
            r31[r0] = r8
            r0 = 1
            r31[r0] = r10
            goto L_0x012a
        L_0x06e5:
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
            r39 = r10
            r38 = r11
            r36 = r12
            r43 = r13
            r30 = r14
            r31 = r16
            r11 = r26
            r12 = r8
            int r0 = r9.f311V0
            if (r15 != 0) goto L_0x0702
            goto L_0x012a
        L_0x0702:
            int r1 = r12.size()
            if (r1 != 0) goto L_0x071e
            B.f r10 = new B.f
            B.c r4 = r9.f198I
            B.c r5 = r9.f199J
            B.c r6 = r9.f200K
            B.c r7 = r9.f201L
            r1 = r10
            r2 = r41
            r3 = r0
            r8 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r12.add(r10)
            goto L_0x075e
        L_0x071e:
            r1 = 0
            java.lang.Object r2 = r12.get(r1)
            r10 = r2
            B.f r10 = (B.f) r10
            r10.f275c = r1
            r2 = 0
            r10.f274b = r2
            r10.f283l = r1
            r10.f284m = r1
            r10.f285n = r1
            r10.f286o = r1
            r10.f287p = r1
            int r1 = r9.f320w0
            int r2 = r9.f317s0
            int r3 = r9.f321x0
            int r4 = r9.f318t0
            B.c r5 = r9.f200K
            B.c r6 = r9.f201L
            B.c r7 = r9.f198I
            B.c r8 = r9.f199J
            r16 = r10
            r17 = r0
            r18 = r7
            r19 = r8
            r20 = r5
            r21 = r6
            r22 = r1
            r23 = r2
            r24 = r3
            r25 = r4
            r26 = r11
            r16.f(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L_0x075e:
            r0 = 0
        L_0x075f:
            if (r0 >= r15) goto L_0x0769
            r1 = r30[r0]
            r10.a(r1)
            int r0 = r0 + 1
            goto L_0x075f
        L_0x0769:
            int r0 = r10.d()
            r1 = 0
            r31[r1] = r0
            int r0 = r10.c()
            r2 = 1
            r31[r2] = r0
        L_0x0777:
            r0 = r31[r1]
            int r0 = r0 + r35
            int r0 = r0 + r34
            r1 = r31[r2]
            int r1 = r1 + r33
            int r1 = r1 + r32
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = r39
            if (r5 != r4) goto L_0x0790
            r0 = r36
            r11 = r38
            goto L_0x07a2
        L_0x0790:
            if (r5 != r3) goto L_0x079b
            r6 = r38
            int r11 = java.lang.Math.min(r0, r6)
        L_0x0798:
            r0 = r36
            goto L_0x07a2
        L_0x079b:
            if (r5 != 0) goto L_0x079f
            r11 = r0
            goto L_0x0798
        L_0x079f:
            r0 = r36
            r11 = 0
        L_0x07a2:
            if (r0 != r4) goto L_0x07a7
            r13 = r43
            goto L_0x07b5
        L_0x07a7:
            if (r0 != r3) goto L_0x07b0
            r3 = r43
            int r13 = java.lang.Math.min(r1, r3)
            goto L_0x07b5
        L_0x07b0:
            if (r0 != 0) goto L_0x07b4
            r13 = r1
            goto L_0x07b5
        L_0x07b4:
            r13 = 0
        L_0x07b5:
            r9.z0 = r11
            r9.f290A0 = r13
            r9.O(r11)
            r9.L(r13)
            int r0 = r9.f329r0
            if (r0 <= 0) goto L_0x07c5
            r14 = 1
            goto L_0x07c6
        L_0x07c5:
            r14 = 0
        L_0x07c6:
            r9.f322y0 = r14
        L_0x07c8:
            int r0 = r9.z0
            int r1 = r9.f290A0
            r2 = r40
            r2.setMeasuredDimension(r0, r1)
            goto L_0x07d7
        L_0x07d2:
            r2 = r0
            r0 = 0
            r2.setMeasuredDimension(r0, r0)
        L_0x07d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Flow.j(B.g, int, int):void");
    }

    public final void onMeasure(int i6, int i9) {
        j(this.j, i6, i9);
    }

    public void setFirstHorizontalBias(float f9) {
        this.j.f301L0 = f9;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i6) {
        this.j.f295F0 = i6;
        requestLayout();
    }

    public void setFirstVerticalBias(float f9) {
        this.j.f302M0 = f9;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i6) {
        this.j.f296G0 = i6;
        requestLayout();
    }

    public void setHorizontalAlign(int i6) {
        this.j.f307R0 = i6;
        requestLayout();
    }

    public void setHorizontalBias(float f9) {
        this.j.f299J0 = f9;
        requestLayout();
    }

    public void setHorizontalGap(int i6) {
        this.j.f305P0 = i6;
        requestLayout();
    }

    public void setHorizontalStyle(int i6) {
        this.j.f293D0 = i6;
        requestLayout();
    }

    public void setLastHorizontalBias(float f9) {
        this.j.f303N0 = f9;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i6) {
        this.j.f297H0 = i6;
        requestLayout();
    }

    public void setLastVerticalBias(float f9) {
        this.j.f304O0 = f9;
        requestLayout();
    }

    public void setLastVerticalStyle(int i6) {
        this.j.f298I0 = i6;
        requestLayout();
    }

    public void setMaxElementsWrap(int i6) {
        this.j.f310U0 = i6;
        requestLayout();
    }

    public void setOrientation(int i6) {
        this.j.f311V0 = i6;
        requestLayout();
    }

    public void setPadding(int i6) {
        g gVar = this.j;
        gVar.f317s0 = i6;
        gVar.f318t0 = i6;
        gVar.f319u0 = i6;
        gVar.v0 = i6;
        requestLayout();
    }

    public void setPaddingBottom(int i6) {
        this.j.f318t0 = i6;
        requestLayout();
    }

    public void setPaddingLeft(int i6) {
        this.j.f320w0 = i6;
        requestLayout();
    }

    public void setPaddingRight(int i6) {
        this.j.f321x0 = i6;
        requestLayout();
    }

    public void setPaddingTop(int i6) {
        this.j.f317s0 = i6;
        requestLayout();
    }

    public void setVerticalAlign(int i6) {
        this.j.f308S0 = i6;
        requestLayout();
    }

    public void setVerticalBias(float f9) {
        this.j.f300K0 = f9;
        requestLayout();
    }

    public void setVerticalGap(int i6) {
        this.j.f306Q0 = i6;
        requestLayout();
    }

    public void setVerticalStyle(int i6) {
        this.j.f294E0 = i6;
        requestLayout();
    }

    public void setWrapMode(int i6) {
        this.j.f309T0 = i6;
        requestLayout();
    }
}
