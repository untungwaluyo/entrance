package H0;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import y1.C1867d;

/* renamed from: H0.q  reason: case insensitive filesystem */
public final class C0019q {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1760a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f1761b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f1762c;

    /* renamed from: d  reason: collision with root package name */
    public final C1867d f1763d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1764e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1765f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f1766g = true;

    public C0019q(C1867d dVar, ArrayList arrayList, int[] iArr, int[] iArr2) {
        C0018p pVar;
        int[] iArr3;
        int[] iArr4;
        C1867d dVar2;
        int i6;
        C0018p pVar2;
        int i9;
        int i10;
        int i11;
        this.f1760a = arrayList;
        this.f1761b = iArr;
        this.f1762c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f1763d = dVar;
        C0006d dVar3 = (C0006d) dVar.f24375b;
        int size = ((List) dVar3.f1634c).size();
        this.f1764e = size;
        int size2 = ((List) dVar3.f1635d).size();
        this.f1765f = size2;
        if (arrayList.isEmpty()) {
            pVar = null;
        } else {
            pVar = (C0018p) arrayList.get(0);
        }
        if (!(pVar != null && pVar.f1755a == 0 && pVar.f1756b == 0)) {
            arrayList.add(0, new C0018p(0, 0, 0));
        }
        arrayList.add(new C0018p(size, size2, 0));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            iArr3 = this.f1762c;
            iArr4 = this.f1761b;
            dVar2 = this.f1763d;
            if (!hasNext) {
                break;
            }
            C0018p pVar3 = (C0018p) it.next();
            for (int i12 = 0; i12 < pVar3.f1757c; i12++) {
                int i13 = pVar3.f1755a + i12;
                int i14 = pVar3.f1756b + i12;
                if (dVar2.g(i13, i14)) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
                iArr4[i13] = (i14 << 4) | i11;
                iArr3[i14] = (i13 << 4) | i11;
            }
        }
        if (this.f1766g) {
            Iterator it2 = arrayList.iterator();
            int i15 = 0;
            while (it2.hasNext()) {
                C0018p pVar4 = (C0018p) it2.next();
                while (true) {
                    i6 = pVar4.f1755a;
                    if (i15 >= i6) {
                        break;
                    }
                    if (iArr4[i15] == 0) {
                        int size3 = arrayList.size();
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            if (i16 >= size3) {
                                break;
                            }
                            pVar2 = (C0018p) arrayList.get(i16);
                            while (true) {
                                i9 = pVar2.f1756b;
                                if (i17 >= i9) {
                                    break;
                                } else if (iArr3[i17] != 0 || !dVar2.q(i15, i17)) {
                                    i17++;
                                } else {
                                    if (dVar2.g(i15, i17)) {
                                        i10 = 8;
                                    } else {
                                        i10 = 4;
                                    }
                                    iArr4[i15] = (i17 << 4) | i10;
                                    iArr3[i17] = i10 | (i15 << 4);
                                }
                            }
                            i17 = pVar2.f1757c + i9;
                            i16++;
                        }
                    }
                    i15++;
                }
                i15 = pVar4.f1757c + i6;
            }
        }
    }

    public static r a(ArrayDeque arrayDeque, int i6, boolean z9) {
        r rVar;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                rVar = null;
                break;
            }
            rVar = (r) it.next();
            if (rVar.f1769a == i6 && rVar.f1771c == z9) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            r rVar2 = (r) it.next();
            if (z9) {
                rVar2.f1770b--;
            } else {
                rVar2.f1770b++;
            }
        }
        return rVar;
    }
}
