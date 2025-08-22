package H0;

import F3.f;
import F3.g;
import F3.k;
import U.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import c1.K;
import c5.C0459a;
import com.bumptech.glide.d;
import g3.C0975a;
import java.util.ArrayList;
import y1.C1867d;
import y1.C1868e;

/* renamed from: H0.b  reason: case insensitive filesystem */
public final class C0004b {

    /* renamed from: a  reason: collision with root package name */
    public int f1619a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1620b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1621c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1622d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f1623e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f1624f;

    public C0004b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i6, k kVar, Rect rect) {
        K.c(rect.left);
        K.c(rect.top);
        K.c(rect.right);
        K.c(rect.bottom);
        this.f1620b = rect;
        this.f1621c = colorStateList2;
        this.f1622d = colorStateList;
        this.f1623e = colorStateList3;
        this.f1619a = i6;
        this.f1624f = kVar;
    }

    public static C0004b d(Context context, int i6) {
        boolean z9;
        if (i6 != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        K.b("Cannot create a CalendarItemStyle with a styleResId of 0", z9);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, C0975a.f16337t);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList j = d.j(context, obtainStyledAttributes, 4);
        ColorStateList j5 = d.j(context, obtainStyledAttributes, 9);
        ColorStateList j9 = d.j(context, obtainStyledAttributes, 7);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        k a3 = k.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0)).a();
        obtainStyledAttributes.recycle();
        return new C0004b(j, j5, j9, dimensionPixelSize, a3, rect);
    }

    public boolean a(int i6) {
        ArrayList arrayList = (ArrayList) this.f1622d;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0003a aVar = (C0003a) arrayList.get(i9);
            int i10 = aVar.f1615a;
            if (i10 == 8) {
                if (g(aVar.f1618d, i9 + 1) == i6) {
                    return true;
                }
            } else if (i10 == 1) {
                int i11 = aVar.f1616b;
                int i12 = aVar.f1618d + i11;
                while (i11 < i12) {
                    if (g(i11, i9 + 1) == i6) {
                        return true;
                    }
                    i11++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    public void b() {
        ArrayList arrayList = (ArrayList) this.f1622d;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C1867d) this.f1623e).s((C0003a) arrayList.get(i6));
        }
        l(arrayList);
        this.f1619a = 0;
    }

    public void c() {
        b();
        ArrayList arrayList = (ArrayList) this.f1621c;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0003a aVar = (C0003a) arrayList.get(i6);
            int i9 = aVar.f1615a;
            C1867d dVar = (C1867d) this.f1623e;
            if (i9 == 1) {
                dVar.s(aVar);
                dVar.z(aVar.f1616b, aVar.f1618d);
            } else if (i9 == 2) {
                dVar.s(aVar);
                int i10 = aVar.f1616b;
                int i11 = aVar.f1618d;
                RecyclerView recyclerView = (RecyclerView) dVar.f24375b;
                recyclerView.R(i10, i11, true);
                recyclerView.f7787y0 = true;
                recyclerView.v0.f1690c += i11;
            } else if (i9 == 4) {
                dVar.s(aVar);
                dVar.y(aVar.f1616b, aVar.f1618d, aVar.f1617c);
            } else if (i9 == 8) {
                dVar.s(aVar);
                dVar.A(aVar.f1616b, aVar.f1618d);
            }
        }
        l(arrayList);
        this.f1619a = 0;
    }

    public void e(C0003a aVar) {
        int i6;
        int i9 = aVar.f1615a;
        if (i9 == 1 || i9 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int n5 = n(aVar.f1616b, i9);
        int i10 = aVar.f1616b;
        int i11 = aVar.f1615a;
        if (i11 == 2) {
            i6 = 0;
        } else if (i11 == 4) {
            i6 = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + aVar);
        }
        int i12 = 1;
        for (int i13 = 1; i13 < aVar.f1618d; i13++) {
            int n9 = n((i6 * i13) + aVar.f1616b, aVar.f1615a);
            int i14 = aVar.f1615a;
            if (i14 == 2 ? n9 != n5 : !(i14 == 4 && n9 == n5 + 1)) {
                C0003a i15 = i(i14, n5, i12, aVar.f1617c);
                f(i15, i10);
                i15.f1617c = null;
                ((c) this.f1620b).c(i15);
                if (aVar.f1615a == 4) {
                    i10 += i12;
                }
                n5 = n9;
                i12 = 1;
            } else {
                i12++;
            }
        }
        C0459a aVar2 = aVar.f1617c;
        aVar.f1617c = null;
        ((c) this.f1620b).c(aVar);
        if (i12 > 0) {
            C0003a i16 = i(aVar.f1615a, n5, i12, aVar2);
            f(i16, i10);
            i16.f1617c = null;
            ((c) this.f1620b).c(i16);
        }
    }

    public void f(C0003a aVar, int i6) {
        C1867d dVar = (C1867d) this.f1623e;
        dVar.s(aVar);
        int i9 = aVar.f1615a;
        if (i9 == 2) {
            int i10 = aVar.f1618d;
            RecyclerView recyclerView = (RecyclerView) dVar.f24375b;
            recyclerView.R(i6, i10, true);
            recyclerView.f7787y0 = true;
            recyclerView.v0.f1690c += i10;
        } else if (i9 == 4) {
            dVar.y(i6, aVar.f1618d, aVar.f1617c);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    public int g(int i6, int i9) {
        ArrayList arrayList = (ArrayList) this.f1622d;
        int size = arrayList.size();
        while (i9 < size) {
            C0003a aVar = (C0003a) arrayList.get(i9);
            int i10 = aVar.f1615a;
            if (i10 == 8) {
                int i11 = aVar.f1616b;
                if (i11 == i6) {
                    i6 = aVar.f1618d;
                } else {
                    if (i11 < i6) {
                        i6--;
                    }
                    if (aVar.f1618d <= i6) {
                        i6++;
                    }
                }
            } else {
                int i12 = aVar.f1616b;
                if (i12 > i6) {
                    continue;
                } else if (i10 == 2) {
                    int i13 = aVar.f1618d;
                    if (i6 < i12 + i13) {
                        return -1;
                    }
                    i6 -= i13;
                } else if (i10 == 1) {
                    i6 += aVar.f1618d;
                }
            }
            i9++;
        }
        return i6;
    }

    public boolean h() {
        if (((ArrayList) this.f1621c).size() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, H0.a] */
    public C0003a i(int i6, int i9, int i10, C0459a aVar) {
        C0003a aVar2 = (C0003a) ((c) this.f1620b).a();
        if (aVar2 == null) {
            ? obj = new Object();
            obj.f1615a = i6;
            obj.f1616b = i9;
            obj.f1618d = i10;
            obj.f1617c = aVar;
            return obj;
        }
        aVar2.f1615a = i6;
        aVar2.f1616b = i9;
        aVar2.f1618d = i10;
        aVar2.f1617c = aVar;
        return aVar2;
    }

    public void j(C0003a aVar) {
        ((ArrayList) this.f1622d).add(aVar);
        int i6 = aVar.f1615a;
        C1867d dVar = (C1867d) this.f1623e;
        if (i6 == 1) {
            dVar.z(aVar.f1616b, aVar.f1618d);
        } else if (i6 == 2) {
            int i9 = aVar.f1616b;
            int i10 = aVar.f1618d;
            RecyclerView recyclerView = (RecyclerView) dVar.f24375b;
            recyclerView.R(i9, i10, false);
            recyclerView.f7787y0 = true;
        } else if (i6 == 4) {
            dVar.y(aVar.f1616b, aVar.f1618d, aVar.f1617c);
        } else if (i6 == 8) {
            dVar.A(aVar.f1616b, aVar.f1618d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:177:0x000d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0135  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void k() {
        /*
            r17 = this;
            r0 = r17
            java.lang.Object r1 = r0.f1621c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r2 = r0.f1624f
            y1.e r2 = (y1.C1868e) r2
            r2.getClass()
        L_0x000d:
            int r3 = r1.size()
            r4 = 1
            int r3 = r3 - r4
            r6 = 0
        L_0x0014:
            r7 = -1
            r8 = 8
            if (r3 < 0) goto L_0x002a
            java.lang.Object r9 = r1.get(r3)
            H0.a r9 = (H0.C0003a) r9
            int r9 = r9.f1615a
            if (r9 != r8) goto L_0x0026
            if (r6 == 0) goto L_0x0027
            goto L_0x002b
        L_0x0026:
            r6 = 1
        L_0x0027:
            int r3 = r3 + -1
            goto L_0x0014
        L_0x002a:
            r3 = -1
        L_0x002b:
            r6 = 0
            r9 = 4
            r10 = 2
            if (r3 == r7) goto L_0x01d5
            int r8 = r3 + 1
            java.lang.Object r11 = r1.get(r3)
            H0.a r11 = (H0.C0003a) r11
            java.lang.Object r12 = r1.get(r8)
            H0.a r12 = (H0.C0003a) r12
            int r13 = r12.f1615a
            if (r13 == r4) goto L_0x01ab
            java.lang.Object r7 = r2.f24377b
            H0.b r7 = (H0.C0004b) r7
            if (r13 == r10) goto L_0x00af
            if (r13 == r9) goto L_0x004b
            goto L_0x000d
        L_0x004b:
            int r5 = r11.f1618d
            int r10 = r12.f1616b
            if (r5 >= r10) goto L_0x0056
            int r10 = r10 + -1
            r12.f1616b = r10
            goto L_0x0068
        L_0x0056:
            int r13 = r12.f1618d
            int r10 = r10 + r13
            if (r5 >= r10) goto L_0x0068
            int r13 = r13 + -1
            r12.f1618d = r13
            int r5 = r11.f1616b
            c5.a r10 = r12.f1617c
            H0.a r4 = r7.i(r9, r5, r4, r10)
            goto L_0x0069
        L_0x0068:
            r4 = r6
        L_0x0069:
            int r5 = r11.f1616b
            int r10 = r12.f1616b
            if (r5 > r10) goto L_0x0074
            int r10 = r10 + 1
            r12.f1616b = r10
            goto L_0x0088
        L_0x0074:
            int r13 = r12.f1618d
            int r10 = r10 + r13
            if (r5 >= r10) goto L_0x0088
            int r10 = r10 - r5
            int r5 = r5 + 1
            c5.a r13 = r12.f1617c
            H0.a r5 = r7.i(r9, r5, r10, r13)
            int r9 = r12.f1618d
            int r9 = r9 - r10
            r12.f1618d = r9
            goto L_0x0089
        L_0x0088:
            r5 = r6
        L_0x0089:
            r1.set(r8, r11)
            int r8 = r12.f1618d
            if (r8 <= 0) goto L_0x0094
            r1.set(r3, r12)
            goto L_0x00a3
        L_0x0094:
            r1.remove(r3)
            r7.getClass()
            r12.f1617c = r6
            java.lang.Object r6 = r7.f1620b
            U.c r6 = (U.c) r6
            r6.c(r12)
        L_0x00a3:
            if (r4 == 0) goto L_0x00a8
            r1.add(r3, r4)
        L_0x00a8:
            if (r5 == 0) goto L_0x000d
            r1.add(r3, r5)
            goto L_0x000d
        L_0x00af:
            int r9 = r11.f1616b
            int r13 = r11.f1618d
            if (r9 >= r13) goto L_0x00c4
            int r14 = r12.f1616b
            if (r14 != r9) goto L_0x00c2
            int r14 = r12.f1618d
            int r9 = r13 - r9
            if (r14 != r9) goto L_0x00c2
            r5 = 1
        L_0x00c0:
            r9 = 0
            goto L_0x00d4
        L_0x00c2:
            r5 = 0
            goto L_0x00c0
        L_0x00c4:
            int r14 = r12.f1616b
            int r15 = r13 + 1
            if (r14 != r15) goto L_0x00d2
            int r14 = r12.f1618d
            int r9 = r9 - r13
            if (r14 != r9) goto L_0x00d2
            r5 = 1
        L_0x00d0:
            r9 = 1
            goto L_0x00d4
        L_0x00d2:
            r5 = 0
            goto L_0x00d0
        L_0x00d4:
            int r14 = r12.f1616b
            if (r13 >= r14) goto L_0x00dd
            int r14 = r14 + -1
            r12.f1616b = r14
            goto L_0x00ff
        L_0x00dd:
            int r15 = r12.f1618d
            int r14 = r14 + r15
            if (r13 >= r14) goto L_0x00ff
            int r15 = r15 + -1
            r12.f1618d = r15
            r11.f1615a = r10
            r11.f1618d = r4
            int r3 = r12.f1618d
            if (r3 != 0) goto L_0x000d
            r1.remove(r8)
            r7.getClass()
            r12.f1617c = r6
            java.lang.Object r3 = r7.f1620b
            U.c r3 = (U.c) r3
            r3.c(r12)
            goto L_0x000d
        L_0x00ff:
            int r4 = r11.f1616b
            int r13 = r12.f1616b
            if (r4 > r13) goto L_0x010a
            int r13 = r13 + 1
            r12.f1616b = r13
            goto L_0x011e
        L_0x010a:
            int r14 = r12.f1618d
            int r13 = r13 + r14
            if (r4 >= r13) goto L_0x011e
            int r13 = r13 - r4
            int r4 = r4 + 1
            H0.a r4 = r7.i(r10, r4, r13, r6)
            int r10 = r11.f1616b
            int r13 = r12.f1616b
            int r10 = r10 - r13
            r12.f1618d = r10
            goto L_0x011f
        L_0x011e:
            r4 = r6
        L_0x011f:
            if (r5 == 0) goto L_0x0135
            r1.set(r3, r12)
            r1.remove(r8)
            r7.getClass()
            r11.f1617c = r6
            java.lang.Object r3 = r7.f1620b
            U.c r3 = (U.c) r3
            r3.c(r11)
            goto L_0x000d
        L_0x0135:
            if (r9 == 0) goto L_0x0166
            if (r4 == 0) goto L_0x014f
            int r5 = r11.f1616b
            int r6 = r4.f1616b
            if (r5 <= r6) goto L_0x0144
            int r6 = r4.f1618d
            int r5 = r5 - r6
            r11.f1616b = r5
        L_0x0144:
            int r5 = r11.f1618d
            int r6 = r4.f1616b
            if (r5 <= r6) goto L_0x014f
            int r6 = r4.f1618d
            int r5 = r5 - r6
            r11.f1618d = r5
        L_0x014f:
            int r5 = r11.f1616b
            int r6 = r12.f1616b
            if (r5 <= r6) goto L_0x015a
            int r6 = r12.f1618d
            int r5 = r5 - r6
            r11.f1616b = r5
        L_0x015a:
            int r5 = r11.f1618d
            int r6 = r12.f1616b
            if (r5 <= r6) goto L_0x0194
            int r6 = r12.f1618d
            int r5 = r5 - r6
            r11.f1618d = r5
            goto L_0x0194
        L_0x0166:
            if (r4 == 0) goto L_0x017e
            int r5 = r11.f1616b
            int r6 = r4.f1616b
            if (r5 < r6) goto L_0x0173
            int r6 = r4.f1618d
            int r5 = r5 - r6
            r11.f1616b = r5
        L_0x0173:
            int r5 = r11.f1618d
            int r6 = r4.f1616b
            if (r5 < r6) goto L_0x017e
            int r6 = r4.f1618d
            int r5 = r5 - r6
            r11.f1618d = r5
        L_0x017e:
            int r5 = r11.f1616b
            int r6 = r12.f1616b
            if (r5 < r6) goto L_0x0189
            int r6 = r12.f1618d
            int r5 = r5 - r6
            r11.f1616b = r5
        L_0x0189:
            int r5 = r11.f1618d
            int r6 = r12.f1616b
            if (r5 < r6) goto L_0x0194
            int r6 = r12.f1618d
            int r5 = r5 - r6
            r11.f1618d = r5
        L_0x0194:
            r1.set(r3, r12)
            int r5 = r11.f1616b
            int r6 = r11.f1618d
            if (r5 == r6) goto L_0x01a1
            r1.set(r8, r11)
            goto L_0x01a4
        L_0x01a1:
            r1.remove(r8)
        L_0x01a4:
            if (r4 == 0) goto L_0x000d
            r1.add(r3, r4)
            goto L_0x000d
        L_0x01ab:
            int r4 = r11.f1618d
            int r6 = r12.f1616b
            if (r4 >= r6) goto L_0x01b3
            r5 = -1
            goto L_0x01b4
        L_0x01b3:
            r5 = 0
        L_0x01b4:
            int r7 = r11.f1616b
            if (r7 >= r6) goto L_0x01ba
            int r5 = r5 + 1
        L_0x01ba:
            if (r6 > r7) goto L_0x01c1
            int r6 = r12.f1618d
            int r7 = r7 + r6
            r11.f1616b = r7
        L_0x01c1:
            int r6 = r12.f1616b
            if (r6 > r4) goto L_0x01ca
            int r7 = r12.f1618d
            int r4 = r4 + r7
            r11.f1618d = r4
        L_0x01ca:
            int r6 = r6 + r5
            r12.f1616b = r6
            r1.set(r3, r12)
            r1.set(r8, r11)
            goto L_0x000d
        L_0x01d5:
            int r2 = r1.size()
            r3 = 0
        L_0x01da:
            if (r3 >= r2) goto L_0x02af
            java.lang.Object r11 = r1.get(r3)
            H0.a r11 = (H0.C0003a) r11
            int r12 = r11.f1615a
            if (r12 == r4) goto L_0x02a7
            java.lang.Object r13 = r0.f1623e
            y1.d r13 = (y1.C1867d) r13
            if (r12 == r10) goto L_0x024c
            if (r12 == r9) goto L_0x01f7
            if (r12 == r8) goto L_0x01f2
            goto L_0x02aa
        L_0x01f2:
            r0.j(r11)
            goto L_0x02aa
        L_0x01f7:
            int r12 = r11.f1616b
            int r14 = r11.f1618d
            int r14 = r14 + r12
            r15 = r12
            r5 = 0
        L_0x01fe:
            if (r12 >= r14) goto L_0x022e
            H0.o0 r16 = r13.v(r12)
            if (r16 != 0) goto L_0x021c
            boolean r16 = r0.a(r12)
            if (r16 == 0) goto L_0x020d
            goto L_0x021c
        L_0x020d:
            if (r7 != r4) goto L_0x021a
            c5.a r7 = r11.f1617c
            H0.a r5 = r0.i(r9, r15, r5, r7)
            r0.j(r5)
            r15 = r12
            r5 = 0
        L_0x021a:
            r7 = 0
            goto L_0x022a
        L_0x021c:
            if (r7 != 0) goto L_0x0229
            c5.a r7 = r11.f1617c
            H0.a r5 = r0.i(r9, r15, r5, r7)
            r0.e(r5)
            r15 = r12
            r5 = 0
        L_0x0229:
            r7 = 1
        L_0x022a:
            int r5 = r5 + r4
            int r12 = r12 + 1
            goto L_0x01fe
        L_0x022e:
            int r12 = r11.f1618d
            if (r5 == r12) goto L_0x0241
            c5.a r12 = r11.f1617c
            r11.f1617c = r6
            java.lang.Object r13 = r0.f1620b
            U.c r13 = (U.c) r13
            r13.c(r11)
            H0.a r11 = r0.i(r9, r15, r5, r12)
        L_0x0241:
            if (r7 != 0) goto L_0x0248
            r0.e(r11)
            goto L_0x02aa
        L_0x0248:
            r0.j(r11)
            goto L_0x02aa
        L_0x024c:
            int r5 = r11.f1616b
            int r7 = r11.f1618d
            int r7 = r7 + r5
            r12 = r5
            r14 = 0
            r15 = -1
        L_0x0254:
            if (r12 >= r7) goto L_0x028c
            H0.o0 r16 = r13.v(r12)
            if (r16 != 0) goto L_0x0272
            boolean r16 = r0.a(r12)
            if (r16 == 0) goto L_0x0263
            goto L_0x0272
        L_0x0263:
            if (r15 != r4) goto L_0x026e
            H0.a r15 = r0.i(r10, r5, r14, r6)
            r0.j(r15)
            r15 = 1
            goto L_0x026f
        L_0x026e:
            r15 = 0
        L_0x026f:
            r16 = 0
            goto L_0x0280
        L_0x0272:
            if (r15 != 0) goto L_0x027d
            H0.a r15 = r0.i(r10, r5, r14, r6)
            r0.e(r15)
            r15 = 1
            goto L_0x027e
        L_0x027d:
            r15 = 0
        L_0x027e:
            r16 = 1
        L_0x0280:
            if (r15 == 0) goto L_0x0286
            int r12 = r12 - r14
            int r7 = r7 - r14
            r14 = 1
            goto L_0x0288
        L_0x0286:
            int r14 = r14 + 1
        L_0x0288:
            int r12 = r12 + r4
            r15 = r16
            goto L_0x0254
        L_0x028c:
            int r7 = r11.f1618d
            if (r14 == r7) goto L_0x029d
            r11.f1617c = r6
            java.lang.Object r7 = r0.f1620b
            U.c r7 = (U.c) r7
            r7.c(r11)
            H0.a r11 = r0.i(r10, r5, r14, r6)
        L_0x029d:
            if (r15 != 0) goto L_0x02a3
            r0.e(r11)
            goto L_0x02aa
        L_0x02a3:
            r0.j(r11)
            goto L_0x02aa
        L_0x02a7:
            r0.j(r11)
        L_0x02aa:
            int r3 = r3 + 1
            r7 = -1
            goto L_0x01da
        L_0x02af:
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0004b.k():void");
    }

    public void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0003a aVar = (C0003a) arrayList.get(i6);
            aVar.f1617c = null;
            ((c) this.f1620b).c(aVar);
        }
        arrayList.clear();
    }

    public void m(TextView textView) {
        g gVar = new g();
        g gVar2 = new g();
        k kVar = (k) this.f1624f;
        gVar.setShapeAppearanceModel(kVar);
        gVar2.setShapeAppearanceModel(kVar);
        gVar.l((ColorStateList) this.f1622d);
        gVar.f1209a.j = (float) this.f1619a;
        gVar.invalidateSelf();
        f fVar = gVar.f1209a;
        ColorStateList colorStateList = fVar.f1194d;
        ColorStateList colorStateList2 = (ColorStateList) this.f1623e;
        if (colorStateList != colorStateList2) {
            fVar.f1194d = colorStateList2;
            gVar.onStateChange(gVar.getState());
        }
        ColorStateList colorStateList3 = (ColorStateList) this.f1621c;
        textView.setTextColor(colorStateList3);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList3.withAlpha(30), gVar, gVar2);
        Rect rect = (Rect) this.f1620b;
        ViewCompat.f0(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }

    public int n(int i6, int i9) {
        int i10;
        int i11;
        ArrayList arrayList = (ArrayList) this.f1622d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0003a aVar = (C0003a) arrayList.get(size);
            int i12 = aVar.f1615a;
            if (i12 == 8) {
                int i13 = aVar.f1616b;
                int i14 = aVar.f1618d;
                if (i13 < i14) {
                    i11 = i13;
                    i10 = i14;
                } else {
                    i10 = i13;
                    i11 = i14;
                }
                if (i6 < i11 || i6 > i10) {
                    if (i6 < i13) {
                        if (i9 == 1) {
                            aVar.f1616b = i13 + 1;
                            aVar.f1618d = i14 + 1;
                        } else if (i9 == 2) {
                            aVar.f1616b = i13 - 1;
                            aVar.f1618d = i14 - 1;
                        }
                    }
                } else if (i11 == i13) {
                    if (i9 == 1) {
                        aVar.f1618d = i14 + 1;
                    } else if (i9 == 2) {
                        aVar.f1618d = i14 - 1;
                    }
                    i6++;
                } else {
                    if (i9 == 1) {
                        aVar.f1616b = i13 + 1;
                    } else if (i9 == 2) {
                        aVar.f1616b = i13 - 1;
                    }
                    i6--;
                }
            } else {
                int i15 = aVar.f1616b;
                if (i15 <= i6) {
                    if (i12 == 1) {
                        i6 -= aVar.f1618d;
                    } else if (i12 == 2) {
                        i6 += aVar.f1618d;
                    }
                } else if (i9 == 1) {
                    aVar.f1616b = i15 + 1;
                } else if (i9 == 2) {
                    aVar.f1616b = i15 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C0003a aVar2 = (C0003a) arrayList.get(size2);
            if (aVar2.f1615a == 8) {
                int i16 = aVar2.f1618d;
                if (i16 == aVar2.f1616b || i16 < 0) {
                    arrayList.remove(size2);
                    aVar2.f1617c = null;
                    ((c) this.f1620b).c(aVar2);
                }
            } else if (aVar2.f1618d <= 0) {
                arrayList.remove(size2);
                aVar2.f1617c = null;
                ((c) this.f1620b).c(aVar2);
            }
        }
        return i6;
    }

    public C0004b(C1867d dVar) {
        this.f1620b = new c(30);
        this.f1621c = new ArrayList();
        this.f1622d = new ArrayList();
        this.f1619a = 0;
        this.f1623e = dVar;
        this.f1624f = new C1868e(this, 4);
    }
}
