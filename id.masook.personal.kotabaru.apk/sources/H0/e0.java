package H0;

import A1.c;
import K5.e;
import V.C0192b;
import android.support.v4.media.session.h;
import android.util.SparseArray;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1642a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f1643b = null;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f1644c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final List f1645d;

    /* renamed from: e  reason: collision with root package name */
    public int f1646e;

    /* renamed from: f  reason: collision with root package name */
    public int f1647f;

    /* renamed from: g  reason: collision with root package name */
    public d0 f1648g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1649h;

    public e0(RecyclerView recyclerView) {
        this.f1649h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f1642a = arrayList;
        this.f1645d = Collections.unmodifiableList(arrayList);
        this.f1646e = 2;
        this.f1647f = 2;
    }

    public final void a(o0 o0Var, boolean z9) {
        C0192b bVar;
        RecyclerView.l(o0Var);
        RecyclerView recyclerView = this.f1649h;
        q0 q0Var = recyclerView.f7725C0;
        View view = o0Var.f1737a;
        if (q0Var != null) {
            p0 p0Var = q0Var.f1768b;
            if (p0Var instanceof p0) {
                bVar = (C0192b) p0Var.f1759b.remove(view);
            } else {
                bVar = null;
            }
            ViewCompat.b0(view, bVar);
        }
        if (z9) {
            ArrayList arrayList = recyclerView.f7769o;
            if (arrayList.size() <= 0) {
                O o5 = recyclerView.f7767m;
                if (o5 != null) {
                    o5.h(o0Var);
                }
                if (recyclerView.v0 != null) {
                    recyclerView.f7762g.K(o0Var);
                }
                if (RecyclerView.f7711P0) {
                    Objects.toString(o0Var);
                }
            } else {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
        o0Var.f1754s = null;
        o0Var.f1753r = null;
        d0 c9 = c();
        c9.getClass();
        int i6 = o0Var.f1742f;
        ArrayList arrayList2 = c9.a(i6).f1628a;
        if (((c0) c9.f1637a.get(i6)).f1629b <= arrayList2.size()) {
            e.c(view);
        } else if (!RecyclerView.f7710O0 || !arrayList2.contains(o0Var)) {
            o0Var.n();
            arrayList2.add(o0Var);
        } else {
            throw new IllegalArgumentException("this scrap item already exists");
        }
    }

    public final int b(int i6) {
        RecyclerView recyclerView = this.f1649h;
        if (i6 < 0 || i6 >= recyclerView.v0.b()) {
            StringBuilder r7 = h.r(i6, "invalid position ", ". State item count is ");
            r7.append(recyclerView.v0.b());
            r7.append(recyclerView.B());
            throw new IndexOutOfBoundsException(r7.toString());
        } else if (!recyclerView.v0.f1694g) {
            return i6;
        } else {
            return recyclerView.f7760e.g(i6, 0);
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, H0.d0] */
    public final d0 c() {
        if (this.f1648g == null) {
            ? obj = new Object();
            obj.f1637a = new SparseArray();
            obj.f1638b = 0;
            obj.f1639c = Collections.newSetFromMap(new IdentityHashMap());
            this.f1648g = obj;
            d();
        }
        return this.f1648g;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r3.f1649h;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r3 = this;
            H0.d0 r0 = r3.f1648g
            if (r0 == 0) goto L_0x0013
            androidx.recyclerview.widget.RecyclerView r1 = r3.f1649h
            H0.O r2 = r1.f7767m
            if (r2 == 0) goto L_0x0013
            boolean r1 = r1.f7776s
            if (r1 == 0) goto L_0x0013
            java.util.Set r0 = r0.f1639c
            r0.add(r2)
        L_0x0013:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.e0.d():void");
    }

    public final void e(O o5, boolean z9) {
        d0 d0Var = this.f1648g;
        if (d0Var != null) {
            Set set = d0Var.f1639c;
            set.remove(o5);
            if (set.size() == 0 && !z9) {
                int i6 = 0;
                while (true) {
                    SparseArray sparseArray = d0Var.f1637a;
                    if (i6 < sparseArray.size()) {
                        ArrayList arrayList = ((c0) sparseArray.get(sparseArray.keyAt(i6))).f1628a;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            e.c(((o0) arrayList.get(i9)).f1737a);
                        }
                        i6++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.f1644c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        if (RecyclerView.f7716U0) {
            C0024w wVar = this.f1649h.f7781u0;
            int[] iArr = (int[]) wVar.f1839e;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            wVar.f1838d = 0;
        }
    }

    public final void g(int i6) {
        boolean z9 = RecyclerView.f7710O0;
        ArrayList arrayList = this.f1644c;
        o0 o0Var = (o0) arrayList.get(i6);
        if (RecyclerView.f7711P0) {
            Objects.toString(o0Var);
        }
        a(o0Var, true);
        arrayList.remove(i6);
    }

    public final void h(View view) {
        o0 L9 = RecyclerView.L(view);
        boolean k2 = L9.k();
        RecyclerView recyclerView = this.f1649h;
        if (k2) {
            recyclerView.removeDetachedView(view, false);
        }
        if (L9.j()) {
            L9.f1749n.l(L9);
        } else if (L9.q()) {
            L9.j &= -33;
        }
        i(L9);
        if (recyclerView.f7742L != null && !L9.h()) {
            recyclerView.f7742L.d(L9);
        }
    }

    public final void i(o0 o0Var) {
        boolean z9;
        boolean z10;
        boolean j = o0Var.j();
        boolean z11 = false;
        boolean z12 = true;
        RecyclerView recyclerView = this.f1649h;
        View view = o0Var.f1737a;
        if (j || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(o0Var.j());
            sb.append(" isAttached:");
            if (view.getParent() != null) {
                z11 = true;
            }
            sb.append(z11);
            sb.append(recyclerView.B());
            throw new IllegalArgumentException(sb.toString());
        } else if (o0Var.k()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(o0Var);
            throw new IllegalArgumentException(c.i(recyclerView, sb2));
        } else if (!o0Var.p()) {
            if ((o0Var.j & 16) != 0 || !ViewCompat.F(view)) {
                z9 = false;
            } else {
                z9 = true;
            }
            O o5 = recyclerView.f7767m;
            boolean z13 = RecyclerView.f7710O0;
            ArrayList arrayList = this.f1644c;
            if (!z13 || !arrayList.contains(o0Var)) {
                if (o0Var.h()) {
                    if (this.f1647f <= 0 || o0Var.d(526)) {
                        z10 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.f1647f && size > 0) {
                            g(0);
                            size--;
                        }
                        if (RecyclerView.f7716U0 && size > 0) {
                            C0024w wVar = recyclerView.f7781u0;
                            int i6 = o0Var.f1739c;
                            if (((int[]) wVar.f1839e) != null) {
                                int i9 = wVar.f1838d * 2;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= i9) {
                                        break;
                                    } else if (((int[]) wVar.f1839e)[i10] == i6) {
                                        break;
                                    } else {
                                        i10 += 2;
                                    }
                                }
                            }
                            int i11 = size - 1;
                            loop1:
                            while (i11 >= 0) {
                                int i12 = ((o0) arrayList.get(i11)).f1739c;
                                C0024w wVar2 = recyclerView.f7781u0;
                                if (((int[]) wVar2.f1839e) == null) {
                                    break;
                                }
                                int i13 = wVar2.f1838d * 2;
                                int i14 = 0;
                                while (i14 < i13) {
                                    if (((int[]) wVar2.f1839e)[i14] == i12) {
                                        i11--;
                                    } else {
                                        i14 += 2;
                                    }
                                }
                                break loop1;
                            }
                            size = i11 + 1;
                        }
                        arrayList.add(size, o0Var);
                        z10 = true;
                    }
                    if (!z10) {
                        a(o0Var, true);
                        z11 = z10;
                        recyclerView.f7762g.K(o0Var);
                        if (!z11 && !z12 && z9) {
                            e.c(view);
                            o0Var.f1754s = null;
                            o0Var.f1753r = null;
                            return;
                        }
                        return;
                    }
                    z11 = z10;
                } else if (RecyclerView.f7711P0) {
                    recyclerView.B();
                }
                z12 = false;
                recyclerView.f7762g.K(o0Var);
                if (!z11) {
                    return;
                }
                return;
            }
            StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
            sb3.append(o0Var);
            throw new IllegalArgumentException(c.i(recyclerView, sb3));
        } else {
            throw new IllegalArgumentException(c.i(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
    }

    public final void j(View view) {
        V v9;
        o0 L9 = RecyclerView.L(view);
        boolean d9 = L9.d(12);
        RecyclerView recyclerView = this.f1649h;
        if (!d9 && L9.l() && (v9 = recyclerView.f7742L) != null) {
            C0017o oVar = (C0017o) v9;
            if (L9.c().isEmpty() && oVar.f1725g && !L9.g()) {
                if (this.f1643b == null) {
                    this.f1643b = new ArrayList();
                }
                L9.f1749n = this;
                L9.f1750o = true;
                this.f1643b.add(L9);
                return;
            }
        }
        if (!L9.g() || L9.i() || recyclerView.f7767m.f1583b) {
            L9.f1749n = this;
            L9.f1750o = false;
            this.f1642a.add(L9);
            return;
        }
        throw new IllegalArgumentException(c.i(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v26, resolved type: H0.o0} */
    /* JADX WARNING: type inference failed for: r2v47, types: [java.lang.Object, H0.U] */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x02ea, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x0438, code lost:
        if (r11.g() == false) goto L_0x043b;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x05c3  */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x05cd  */
    /* JADX WARNING: Removed duplicated region for block: B:329:0x05e3 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0143  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final H0.o0 k(int r24, long r25) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            r2 = -1
            r3 = 1
            androidx.recyclerview.widget.RecyclerView r4 = r1.f1649h
            if (r0 < 0) goto L_0x05eb
            H0.k0 r5 = r4.v0
            int r5 = r5.b()
            if (r0 >= r5) goto L_0x05eb
            H0.k0 r5 = r4.v0
            boolean r6 = r5.f1694g
            r8 = 0
            r9 = 32
            if (r6 == 0) goto L_0x0084
            java.util.ArrayList r6 = r1.f1643b
            if (r6 == 0) goto L_0x007d
            int r6 = r6.size()
            if (r6 != 0) goto L_0x0026
            goto L_0x007d
        L_0x0026:
            r10 = 0
        L_0x0027:
            if (r10 >= r6) goto L_0x0043
            java.util.ArrayList r11 = r1.f1643b
            java.lang.Object r11 = r11.get(r10)
            H0.o0 r11 = (H0.o0) r11
            boolean r12 = r11.q()
            if (r12 != 0) goto L_0x0041
            int r12 = r11.b()
            if (r12 != r0) goto L_0x0041
            r11.a(r9)
            goto L_0x007e
        L_0x0041:
            int r10 = r10 + r3
            goto L_0x0027
        L_0x0043:
            H0.O r10 = r4.f7767m
            boolean r10 = r10.f1583b
            if (r10 == 0) goto L_0x007d
            H0.b r10 = r4.f7760e
            int r10 = r10.g(r0, r8)
            if (r10 <= 0) goto L_0x007d
            H0.O r11 = r4.f7767m
            int r11 = r11.a()
            if (r10 >= r11) goto L_0x007d
            H0.O r11 = r4.f7767m
            long r10 = r11.b(r10)
            r12 = 0
        L_0x0060:
            if (r12 >= r6) goto L_0x007d
            java.util.ArrayList r13 = r1.f1643b
            java.lang.Object r13 = r13.get(r12)
            H0.o0 r13 = (H0.o0) r13
            boolean r14 = r13.q()
            if (r14 != 0) goto L_0x007b
            long r14 = r13.f1741e
            int r16 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r16 != 0) goto L_0x007b
            r13.a(r9)
            r11 = r13
            goto L_0x007e
        L_0x007b:
            int r12 = r12 + r3
            goto L_0x0060
        L_0x007d:
            r11 = 0
        L_0x007e:
            if (r11 == 0) goto L_0x0082
            r6 = 1
            goto L_0x0086
        L_0x0082:
            r6 = 0
            goto L_0x0086
        L_0x0084:
            r6 = 0
            r11 = 0
        L_0x0086:
            java.util.ArrayList r10 = r1.f1644c
            java.util.ArrayList r12 = r1.f1642a
            if (r11 != 0) goto L_0x0241
            int r11 = r12.size()
            r13 = 0
        L_0x0091:
            if (r13 >= r11) goto L_0x00bd
            java.lang.Object r14 = r12.get(r13)
            H0.o0 r14 = (H0.o0) r14
            boolean r15 = r14.q()
            if (r15 != 0) goto L_0x00bb
            int r15 = r14.b()
            if (r15 != r0) goto L_0x00bb
            boolean r15 = r14.g()
            if (r15 != 0) goto L_0x00bb
            boolean r15 = r5.f1694g
            if (r15 != 0) goto L_0x00b5
            boolean r15 = r14.i()
            if (r15 != 0) goto L_0x00bb
        L_0x00b5:
            r14.a(r9)
            r11 = r14
            goto L_0x01ad
        L_0x00bb:
            int r13 = r13 + r3
            goto L_0x0091
        L_0x00bd:
            C.c r11 = r4.f7761f
            java.lang.Object r11 = r11.f463b
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            int r13 = r11.size()
            r14 = 0
        L_0x00c8:
            if (r14 >= r13) goto L_0x00e9
            java.lang.Object r15 = r11.get(r14)
            android.view.View r15 = (android.view.View) r15
            H0.o0 r16 = androidx.recyclerview.widget.RecyclerView.L(r15)
            int r7 = r16.b()
            if (r7 != r0) goto L_0x00e7
            boolean r7 = r16.g()
            if (r7 != 0) goto L_0x00e7
            boolean r7 = r16.i()
            if (r7 != 0) goto L_0x00e7
            goto L_0x00ea
        L_0x00e7:
            int r14 = r14 + r3
            goto L_0x00c8
        L_0x00e9:
            r15 = 0
        L_0x00ea:
            if (r15 == 0) goto L_0x017f
            H0.o0 r7 = androidx.recyclerview.widget.RecyclerView.L(r15)
            C.c r11 = r4.f7761f
            java.lang.Object r13 = r11.f464c
            L8.h r13 = (L8.h) r13
            java.lang.Object r13 = r13.f3856b
            androidx.recyclerview.widget.RecyclerView r13 = (androidx.recyclerview.widget.RecyclerView) r13
            int r13 = r13.indexOfChild(r15)
            if (r13 < 0) goto L_0x016b
            java.lang.Object r14 = r11.f465d
            H0.h r14 = (H0.C0010h) r14
            boolean r16 = r14.d(r13)
            if (r16 == 0) goto L_0x0157
            r14.a(r13)
            r11.E(r15)
            C.c r11 = r4.f7761f
            java.lang.Object r13 = r11.f464c
            L8.h r13 = (L8.h) r13
            java.lang.Object r13 = r13.f3856b
            androidx.recyclerview.widget.RecyclerView r13 = (androidx.recyclerview.widget.RecyclerView) r13
            int r13 = r13.indexOfChild(r15)
            if (r13 != r2) goto L_0x0122
        L_0x0120:
            r13 = -1
            goto L_0x0132
        L_0x0122:
            java.lang.Object r11 = r11.f465d
            H0.h r11 = (H0.C0010h) r11
            boolean r14 = r11.d(r13)
            if (r14 == 0) goto L_0x012d
            goto L_0x0120
        L_0x012d:
            int r11 = r11.b(r13)
            int r13 = r13 - r11
        L_0x0132:
            if (r13 == r2) goto L_0x0143
            C.c r11 = r4.f7761f
            r11.o(r13)
            r1.j(r15)
            r11 = 8224(0x2020, float:1.1524E-41)
            r7.a(r11)
            r11 = r7
            goto L_0x01ad
        L_0x0143:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "layout index should not be -1 after unhiding a view:"
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r2 = A1.c.i(r4, r2)
            r0.<init>(r2)
            throw r0
        L_0x0157:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "trying to unhide a view that was not hidden"
            r2.<init>(r3)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x016b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "view is not a child, cannot hide "
            r2.<init>(r3)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x017f:
            int r7 = r10.size()
            r11 = 0
        L_0x0184:
            if (r11 >= r7) goto L_0x01ac
            java.lang.Object r13 = r10.get(r11)
            H0.o0 r13 = (H0.o0) r13
            boolean r14 = r13.g()
            if (r14 != 0) goto L_0x01aa
            int r14 = r13.b()
            if (r14 != r0) goto L_0x01aa
            boolean r14 = r13.e()
            if (r14 != 0) goto L_0x01aa
            r10.remove(r11)
            boolean r7 = androidx.recyclerview.widget.RecyclerView.f7711P0
            if (r7 == 0) goto L_0x01a8
            r13.toString()
        L_0x01a8:
            r11 = r13
            goto L_0x01ad
        L_0x01aa:
            int r11 = r11 + r3
            goto L_0x0184
        L_0x01ac:
            r11 = 0
        L_0x01ad:
            if (r11 == 0) goto L_0x0241
            boolean r7 = r11.i()
            if (r7 == 0) goto L_0x01d2
            boolean r7 = androidx.recyclerview.widget.RecyclerView.f7710O0
            if (r7 == 0) goto L_0x01cf
            boolean r7 = r5.f1694g
            if (r7 == 0) goto L_0x01be
            goto L_0x01cf
        L_0x01be:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "should not receive a removed view unless it is pre layout"
            r2.<init>(r3)
            java.lang.String r2 = A1.c.i(r4, r2)
            r0.<init>(r2)
            throw r0
        L_0x01cf:
            boolean r7 = r5.f1694g
            goto L_0x0203
        L_0x01d2:
            int r7 = r11.f1739c
            if (r7 < 0) goto L_0x022d
            H0.O r13 = r4.f7767m
            int r13 = r13.a()
            if (r7 >= r13) goto L_0x022d
            boolean r7 = r5.f1694g
            if (r7 != 0) goto L_0x01f0
            H0.O r7 = r4.f7767m
            int r13 = r11.f1739c
            int r7 = r7.c(r13)
            int r13 = r11.f1742f
            if (r7 == r13) goto L_0x01f0
        L_0x01ee:
            r7 = 0
            goto L_0x0203
        L_0x01f0:
            H0.O r7 = r4.f7767m
            boolean r13 = r7.f1583b
            if (r13 == 0) goto L_0x0202
            long r13 = r11.f1741e
            int r15 = r11.f1739c
            long r15 = r7.b(r15)
            int r7 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r7 != 0) goto L_0x01ee
        L_0x0202:
            r7 = 1
        L_0x0203:
            if (r7 != 0) goto L_0x022b
            r7 = 4
            r11.a(r7)
            boolean r7 = r11.j()
            if (r7 == 0) goto L_0x021a
            android.view.View r7 = r11.f1737a
            r4.removeDetachedView(r7, r8)
            H0.e0 r7 = r11.f1749n
            r7.l(r11)
            goto L_0x0226
        L_0x021a:
            boolean r7 = r11.q()
            if (r7 == 0) goto L_0x0226
            int r7 = r11.j
            r7 = r7 & -33
            r11.j = r7
        L_0x0226:
            r1.i(r11)
            r11 = 0
            goto L_0x0241
        L_0x022b:
            r6 = 1
            goto L_0x0241
        L_0x022d:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Inconsistency detected. Invalid view holder adapter position"
            r2.<init>(r3)
            r2.append(r11)
            java.lang.String r2 = A1.c.i(r4, r2)
            r0.<init>(r2)
            throw r0
        L_0x0241:
            r18 = 0
            r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r11 != 0) goto L_0x03e6
            H0.b r7 = r4.f7760e
            int r7 = r7.g(r0, r8)
            if (r7 < 0) goto L_0x03b7
            H0.O r13 = r4.f7767m
            int r13 = r13.a()
            if (r7 >= r13) goto L_0x03b7
            H0.O r13 = r4.f7767m
            int r13 = r13.c(r7)
            H0.O r14 = r4.f7767m
            boolean r15 = r14.f1583b
            if (r15 == 0) goto L_0x02f6
            long r14 = r14.b(r7)
            int r11 = r12.size()
            int r11 = r11 - r3
        L_0x026f:
            if (r11 < 0) goto L_0x02c4
            java.lang.Object r16 = r12.get(r11)
            r3 = r16
            H0.o0 r3 = (H0.o0) r3
            long r8 = r3.f1741e
            int r22 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r22 != 0) goto L_0x02be
            boolean r8 = r3.q()
            if (r8 != 0) goto L_0x02be
            int r8 = r3.f1742f
            if (r13 != r8) goto L_0x02a1
            r8 = 32
            r3.a(r8)
            boolean r8 = r3.i()
            if (r8 == 0) goto L_0x02ee
            boolean r8 = r5.f1694g
            if (r8 != 0) goto L_0x02ee
            int r8 = r3.j
            r8 = r8 & -15
            r8 = r8 | 2
            r3.j = r8
            goto L_0x02ee
        L_0x02a1:
            r8 = 32
            r12.remove(r11)
            android.view.View r3 = r3.f1737a
            r9 = 0
            r4.removeDetachedView(r3, r9)
            H0.o0 r3 = androidx.recyclerview.widget.RecyclerView.L(r3)
            r8 = 0
            r3.f1749n = r8
            r3.f1750o = r9
            int r8 = r3.j
            r8 = r8 & -33
            r3.j = r8
            r1.i(r3)
        L_0x02be:
            int r11 = r11 + r2
            r3 = 1
            r8 = 0
            r9 = 32
            goto L_0x026f
        L_0x02c4:
            int r3 = r10.size()
            r8 = 1
            int r3 = r3 - r8
        L_0x02ca:
            if (r3 < 0) goto L_0x02ea
            java.lang.Object r8 = r10.get(r3)
            H0.o0 r8 = (H0.o0) r8
            long r11 = r8.f1741e
            int r9 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r9 != 0) goto L_0x02ec
            boolean r9 = r8.e()
            if (r9 != 0) goto L_0x02ec
            int r9 = r8.f1742f
            if (r13 != r9) goto L_0x02e7
            r10.remove(r3)
            r3 = r8
            goto L_0x02ee
        L_0x02e7:
            r1.g(r3)
        L_0x02ea:
            r3 = 0
            goto L_0x02ee
        L_0x02ec:
            int r3 = r3 + r2
            goto L_0x02ca
        L_0x02ee:
            if (r3 == 0) goto L_0x02f5
            r3.f1739c = r7
            r11 = r3
            r6 = 1
            goto L_0x02f6
        L_0x02f5:
            r11 = r3
        L_0x02f6:
            if (r11 != 0) goto L_0x0336
            boolean r3 = androidx.recyclerview.widget.RecyclerView.f7710O0
            H0.d0 r3 = r23.c()
            android.util.SparseArray r3 = r3.f1637a
            java.lang.Object r3 = r3.get(r13)
            H0.c0 r3 = (H0.c0) r3
            if (r3 == 0) goto L_0x032d
            java.util.ArrayList r3 = r3.f1628a
            boolean r7 = r3.isEmpty()
            if (r7 != 0) goto L_0x032d
            int r7 = r3.size()
            r8 = 1
            int r7 = r7 - r8
        L_0x0316:
            if (r7 < 0) goto L_0x032d
            java.lang.Object r8 = r3.get(r7)
            H0.o0 r8 = (H0.o0) r8
            boolean r8 = r8.e()
            if (r8 != 0) goto L_0x032b
            java.lang.Object r2 = r3.remove(r7)
            H0.o0 r2 = (H0.o0) r2
            goto L_0x032e
        L_0x032b:
            int r7 = r7 + r2
            goto L_0x0316
        L_0x032d:
            r2 = 0
        L_0x032e:
            if (r2 == 0) goto L_0x0335
            r2.n()
            boolean r3 = androidx.recyclerview.widget.RecyclerView.f7710O0
        L_0x0335:
            r11 = r2
        L_0x0336:
            if (r11 != 0) goto L_0x03e6
            long r2 = r4.getNanoTime()
            int r7 = (r25 > r20 ? 1 : (r25 == r20 ? 0 : -1))
            if (r7 == 0) goto L_0x0359
            H0.d0 r7 = r1.f1648g
            H0.c0 r7 = r7.a(r13)
            long r7 = r7.f1630c
            int r9 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r9 == 0) goto L_0x0354
            long r7 = r7 + r2
            int r9 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r9 >= 0) goto L_0x0352
            goto L_0x0354
        L_0x0352:
            r7 = 0
            goto L_0x0355
        L_0x0354:
            r7 = 1
        L_0x0355:
            if (r7 != 0) goto L_0x0359
            r7 = 0
            return r7
        L_0x0359:
            H0.O r7 = r4.f7767m
            r7.getClass()
            java.lang.String r8 = "RV CreateView"
            int r9 = R.j.f5017a     // Catch:{ all -> 0x03a7 }
            android.os.Trace.beginSection(r8)     // Catch:{ all -> 0x03a7 }
            H0.o0 r11 = r7.g(r4, r13)     // Catch:{ all -> 0x03a7 }
            android.view.View r7 = r11.f1737a     // Catch:{ all -> 0x03a7 }
            android.view.ViewParent r7 = r7.getParent()     // Catch:{ all -> 0x03a7 }
            if (r7 != 0) goto L_0x03a9
            r11.f1742f = r13     // Catch:{ all -> 0x03a7 }
            android.os.Trace.endSection()
            boolean r7 = androidx.recyclerview.widget.RecyclerView.f7716U0
            if (r7 == 0) goto L_0x0389
            android.view.View r7 = r11.f1737a
            androidx.recyclerview.widget.RecyclerView r7 = androidx.recyclerview.widget.RecyclerView.G(r7)
            if (r7 == 0) goto L_0x0389
            java.lang.ref.WeakReference r8 = new java.lang.ref.WeakReference
            r8.<init>(r7)
            r11.f1738b = r8
        L_0x0389:
            long r7 = r4.getNanoTime()
            H0.d0 r9 = r1.f1648g
            long r7 = r7 - r2
            H0.c0 r2 = r9.a(r13)
            long r9 = r2.f1630c
            int r3 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r3 != 0) goto L_0x039b
            goto L_0x03a4
        L_0x039b:
            r12 = 4
            long r9 = r9 / r12
            r14 = 3
            long r9 = r9 * r14
            long r7 = r7 / r12
            long r7 = r7 + r9
        L_0x03a4:
            r2.f1630c = r7
            goto L_0x03e6
        L_0x03a7:
            r0 = move-exception
            goto L_0x03b1
        L_0x03a9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x03a7 }
            java.lang.String r2 = "ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)"
            r0.<init>(r2)     // Catch:{ all -> 0x03a7 }
            throw r0     // Catch:{ all -> 0x03a7 }
        L_0x03b1:
            int r2 = R.j.f5017a
            android.os.Trace.endSection()
            throw r0
        L_0x03b7:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "Inconsistency detected. Invalid item position "
            r3.<init>(r6)
            r3.append(r0)
            java.lang.String r0 = "(offset:"
            r3.append(r0)
            r3.append(r7)
            java.lang.String r0 = ").state:"
            r3.append(r0)
            int r0 = r5.b()
            r3.append(r0)
            java.lang.String r0 = r4.B()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x03e6:
            if (r6 == 0) goto L_0x0414
            boolean r2 = r5.f1694g
            if (r2 != 0) goto L_0x0414
            r2 = 8192(0x2000, float:1.14794E-41)
            boolean r2 = r11.d(r2)
            if (r2 == 0) goto L_0x0414
            int r2 = r11.j
            r2 = r2 & -8193(0xffffffffffffdfff, float:NaN)
            r11.j = r2
            boolean r2 = r5.j
            if (r2 == 0) goto L_0x0414
            H0.V.b(r11)
            H0.V r2 = r4.f7742L
            r11.c()
            r2.getClass()
            H0.U r2 = new H0.U
            r2.<init>()
            r2.a(r11)
            r4.Y(r11, r2)
        L_0x0414:
            boolean r2 = r5.f1694g
            android.view.View r3 = r11.f1737a
            if (r2 == 0) goto L_0x0423
            boolean r2 = r11.f()
            if (r2 == 0) goto L_0x0423
            r11.f1743g = r0
            goto L_0x043b
        L_0x0423:
            boolean r2 = r11.f()
            if (r2 == 0) goto L_0x0441
            int r2 = r11.j
            r2 = r2 & 2
            if (r2 == 0) goto L_0x0431
            r2 = 1
            goto L_0x0432
        L_0x0431:
            r2 = 0
        L_0x0432:
            if (r2 != 0) goto L_0x0441
            boolean r2 = r11.g()
            if (r2 == 0) goto L_0x043b
            goto L_0x0441
        L_0x043b:
            r2 = 1
            r9 = 0
            r16 = 0
            goto L_0x05bd
        L_0x0441:
            boolean r2 = androidx.recyclerview.widget.RecyclerView.f7710O0
            if (r2 == 0) goto L_0x0460
            boolean r2 = r11.i()
            if (r2 != 0) goto L_0x044c
            goto L_0x0460
        L_0x044c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Removed holder should be bound and it should come here only in pre-layout. Holder: "
            r2.<init>(r3)
            r2.append(r11)
            java.lang.String r2 = A1.c.i(r4, r2)
            r0.<init>(r2)
            throw r0
        L_0x0460:
            H0.b r2 = r4.f7760e
            r9 = 0
            int r2 = r2.g(r0, r9)
            r7 = 0
            r11.f1754s = r7
            r11.f1753r = r4
            int r7 = r11.f1742f
            long r12 = r4.getNanoTime()
            int r8 = (r25 > r20 ? 1 : (r25 == r20 ? 0 : -1))
            if (r8 == 0) goto L_0x048c
            H0.d0 r8 = r1.f1648g
            H0.c0 r7 = r8.a(r7)
            long r7 = r7.f1631d
            int r10 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r10 == 0) goto L_0x048c
            long r7 = r7 + r12
            int r10 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r10 >= 0) goto L_0x0488
            goto L_0x048c
        L_0x0488:
            r0 = 0
            r2 = 1
            goto L_0x05bb
        L_0x048c:
            boolean r7 = r11.k()
            if (r7 == 0) goto L_0x049f
            int r7 = r4.getChildCount()
            android.view.ViewGroup$LayoutParams r8 = r3.getLayoutParams()
            r4.attachViewToParent(r3, r7, r8)
            r7 = 1
            goto L_0x04a0
        L_0x049f:
            r7 = 0
        L_0x04a0:
            H0.O r8 = r4.f7767m
            r8.getClass()
            H0.O r10 = r11.f1754s
            if (r10 != 0) goto L_0x04ab
            r10 = 1
            goto L_0x04ac
        L_0x04ab:
            r10 = 0
        L_0x04ac:
            if (r10 == 0) goto L_0x04c9
            r11.f1739c = r2
            boolean r14 = r8.f1583b
            if (r14 == 0) goto L_0x04ba
            long r14 = r8.b(r2)
            r11.f1741e = r14
        L_0x04ba:
            int r14 = r11.j
            r14 = r14 & -520(0xfffffffffffffdf8, float:NaN)
            r15 = 1
            r14 = r14 | r15
            r11.j = r14
            int r14 = R.j.f5017a
            java.lang.String r14 = "RV OnBindView"
            android.os.Trace.beginSection(r14)
        L_0x04c9:
            r11.f1754s = r8
            boolean r14 = androidx.recyclerview.widget.RecyclerView.f7710O0
            if (r14 == 0) goto L_0x052d
            android.view.ViewParent r14 = r3.getParent()
            if (r14 != 0) goto L_0x050c
            boolean r14 = androidx.core.view.ViewCompat.H(r3)
            boolean r15 = r11.k()
            if (r14 != r15) goto L_0x04e0
            goto L_0x050c
        L_0x04e0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Temp-detached state out of sync with reality. holder.isTmpDetached(): "
            r2.<init>(r4)
            boolean r4 = r11.k()
            r2.append(r4)
            java.lang.String r4 = ", attached to window: "
            r2.append(r4)
            boolean r3 = androidx.core.view.ViewCompat.H(r3)
            r2.append(r3)
            java.lang.String r3 = ", holder: "
            r2.append(r3)
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x050c:
            android.view.ViewParent r14 = r3.getParent()
            if (r14 != 0) goto L_0x052d
            boolean r14 = androidx.core.view.ViewCompat.H(r3)
            if (r14 != 0) goto L_0x0519
            goto L_0x052d
        L_0x0519:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Attempting to bind attached holder with no parent (AKA temp detached): "
            r2.<init>(r3)
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x052d:
            java.util.List r14 = r11.c()
            r8.f(r11, r2, r14)
            if (r10 == 0) goto L_0x0555
            java.util.ArrayList r2 = r11.f1746k
            if (r2 == 0) goto L_0x053d
            r2.clear()
        L_0x053d:
            int r2 = r11.j
            r2 = r2 & -1025(0xfffffffffffffbff, float:NaN)
            r11.j = r2
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            boolean r8 = r2 instanceof H0.Z
            if (r8 == 0) goto L_0x0550
            H0.Z r2 = (H0.Z) r2
            r8 = 1
            r2.f1613c = r8
        L_0x0550:
            int r2 = R.j.f5017a
            android.os.Trace.endSection()
        L_0x0555:
            if (r7 == 0) goto L_0x055a
            r4.detachViewFromParent(r3)
        L_0x055a:
            long r7 = r4.getNanoTime()
            H0.d0 r2 = r1.f1648g
            int r10 = r11.f1742f
            long r7 = r7 - r12
            H0.c0 r2 = r2.a(r10)
            long r12 = r2.f1631d
            int r10 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r10 != 0) goto L_0x056e
            goto L_0x0577
        L_0x056e:
            r14 = 4
            long r12 = r12 / r14
            r16 = 3
            long r12 = r12 * r16
            long r7 = r7 / r14
            long r7 = r7 + r12
        L_0x0577:
            r2.f1631d = r7
            android.view.accessibility.AccessibilityManager r2 = r4.f7722B
            if (r2 == 0) goto L_0x0585
            boolean r2 = r2.isEnabled()
            if (r2 == 0) goto L_0x0585
            r2 = 1
            goto L_0x0586
        L_0x0585:
            r2 = 0
        L_0x0586:
            if (r2 == 0) goto L_0x05b3
            int r2 = androidx.core.view.ViewCompat.q(r3)
            if (r2 != 0) goto L_0x0593
            r2 = 1
            androidx.core.view.ViewCompat.j0(r3, r2)
            goto L_0x0594
        L_0x0593:
            r2 = 1
        L_0x0594:
            H0.q0 r7 = r4.f7725C0
            if (r7 != 0) goto L_0x0599
            goto L_0x05b4
        L_0x0599:
            H0.p0 r7 = r7.f1768b
            boolean r8 = r7 instanceof H0.p0
            if (r8 == 0) goto L_0x05af
            r7.getClass()
            V.b r8 = androidx.core.view.ViewCompat.g(r3)
            if (r8 == 0) goto L_0x05af
            if (r8 == r7) goto L_0x05af
            java.util.WeakHashMap r10 = r7.f1759b
            r10.put(r3, r8)
        L_0x05af:
            androidx.core.view.ViewCompat.b0(r3, r7)
            goto L_0x05b4
        L_0x05b3:
            r2 = 1
        L_0x05b4:
            boolean r5 = r5.f1694g
            if (r5 == 0) goto L_0x05ba
            r11.f1743g = r0
        L_0x05ba:
            r0 = 1
        L_0x05bb:
            r16 = r0
        L_0x05bd:
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            if (r0 != 0) goto L_0x05cd
            android.view.ViewGroup$LayoutParams r0 = r4.generateDefaultLayoutParams()
            H0.Z r0 = (H0.Z) r0
            r3.setLayoutParams(r0)
            goto L_0x05df
        L_0x05cd:
            boolean r5 = r4.checkLayoutParams(r0)
            if (r5 != 0) goto L_0x05dd
            android.view.ViewGroup$LayoutParams r0 = r4.generateLayoutParams((android.view.ViewGroup.LayoutParams) r0)
            H0.Z r0 = (H0.Z) r0
            r3.setLayoutParams(r0)
            goto L_0x05df
        L_0x05dd:
            H0.Z r0 = (H0.Z) r0
        L_0x05df:
            r0.f1611a = r11
            if (r6 == 0) goto L_0x05e7
            if (r16 == 0) goto L_0x05e7
            r3 = 1
            goto L_0x05e8
        L_0x05e7:
            r3 = 0
        L_0x05e8:
            r0.f1614d = r3
            return r11
        L_0x05eb:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Invalid item position "
            r3.<init>(r5)
            r3.append(r0)
            java.lang.String r5 = "("
            r3.append(r5)
            r3.append(r0)
            java.lang.String r0 = "). Item count:"
            r3.append(r0)
            H0.k0 r0 = r4.v0
            int r0 = r0.b()
            r3.append(r0)
            java.lang.String r0 = r4.B()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.e0.k(int, long):H0.o0");
    }

    public final void l(o0 o0Var) {
        if (o0Var.f1750o) {
            this.f1643b.remove(o0Var);
        } else {
            this.f1642a.remove(o0Var);
        }
        o0Var.f1749n = null;
        o0Var.f1750o = false;
        o0Var.j &= -33;
    }

    public final void m() {
        int i6;
        Y y8 = this.f1649h.f7768n;
        if (y8 != null) {
            i6 = y8.j;
        } else {
            i6 = 0;
        }
        this.f1647f = this.f1646e + i6;
        ArrayList arrayList = this.f1644c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f1647f; size--) {
            g(size);
        }
    }
}
