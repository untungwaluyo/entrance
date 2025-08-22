package d5;

import A3.u;
import H0.O;
import H0.V;
import H0.Y;
import H0.g0;
import H0.o0;
import I7.s;
import V3.b;
import V7.l;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.protobuf.i0;
import androidx.recyclerview.widget.RecyclerView;
import c5.C0459a;
import c5.C0460b;
import c5.g;
import c5.i;
import com.kizitonwose.calendarview.CalendarView;
import com.kizitonwose.calendarview.ui.CalendarLayoutManager;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;

/* renamed from: d5.c  reason: case insensitive filesystem */
public final class C0850c extends O {

    /* renamed from: d  reason: collision with root package name */
    public final CalendarView f15702d;

    /* renamed from: e  reason: collision with root package name */
    public j f15703e;

    /* renamed from: f  reason: collision with root package name */
    public g f15704f;

    /* renamed from: g  reason: collision with root package name */
    public int f15705g = ViewCompat.f();

    /* renamed from: h  reason: collision with root package name */
    public int f15706h = ViewCompat.f();

    /* renamed from: i  reason: collision with root package name */
    public C0460b f15707i;
    public Boolean j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f15708k;

    public C0850c(CalendarView calendarView, j jVar, g gVar) {
        k.f(calendarView, "calView");
        this.f15702d = calendarView;
        this.f15703e = jVar;
        this.f15704f = gVar;
        i();
        this.f1582a.registerObserver(new g0(this, 1));
        this.f15708k = true;
    }

    public static final void l(C0850c cVar, ViewGroup viewGroup) {
        int monthPaddingStart = cVar.f15702d.getMonthPaddingStart();
        CalendarView calendarView = cVar.f15702d;
        ViewCompat.n0(viewGroup, monthPaddingStart, calendarView.getMonthPaddingTop(), calendarView.getMonthPaddingEnd(), calendarView.getMonthPaddingBottom());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.bottomMargin = calendarView.getMonthMarginBottom();
        marginLayoutParams.topMargin = calendarView.getMonthMarginTop();
        marginLayoutParams.setMarginStart(calendarView.getMonthMarginStart());
        marginLayoutParams.setMarginEnd(calendarView.getMonthMarginEnd());
        viewGroup.setLayoutParams(marginLayoutParams);
    }

    public final int a() {
        return this.f15704f.f9130i.size();
    }

    public final long b(int i6) {
        return (long) ((C0460b) this.f15704f.f9130i.get(i6)).hashCode();
    }

    public final void d(RecyclerView recyclerView) {
        this.f15702d.post(new u((Object) this, 21));
    }

    public final void e(o0 o0Var, int i6) {
        Object obj;
        int i9;
        Object obj2;
        i iVar = (i) o0Var;
        C0460b bVar = (C0460b) this.f15704f.f9130i.get(i6);
        k.f(bVar, "month");
        if (iVar.f15719v != null) {
            k.c((Object) null);
            throw null;
        } else if (iVar.f15720w == null) {
            Iterator it = iVar.f15718u.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i11 = i10 + 1;
                if (i10 >= 0) {
                    k kVar = (k) next;
                    List list = bVar.f9111b;
                    if (i10 < 0 || i10 >= list.size()) {
                        obj = null;
                    } else {
                        obj = list.get(i10);
                    }
                    List list2 = (List) obj;
                    if (list2 == null) {
                        list2 = s.f2836a;
                    }
                    kVar.getClass();
                    LinearLayout linearLayout = kVar.f15726b;
                    if (linearLayout != null) {
                        if (list2.isEmpty()) {
                            i9 = 8;
                        } else {
                            i9 = 0;
                        }
                        linearLayout.setVisibility(i9);
                        Iterator it2 = kVar.f15725a.iterator();
                        int i12 = 0;
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            int i13 = i12 + 1;
                            if (i12 >= 0) {
                                g gVar = (g) next2;
                                if (i12 < 0 || i12 >= list2.size()) {
                                    obj2 = null;
                                } else {
                                    obj2 = list2.get(i12);
                                }
                                gVar.a((C0459a) obj2);
                                i12 = i13;
                            } else {
                                b.K();
                                throw null;
                            }
                        }
                        i10 = i11;
                    } else {
                        k.m("container");
                        throw null;
                    }
                } else {
                    b.K();
                    throw null;
                }
            }
        } else {
            k.c((Object) null);
            throw null;
        }
    }

    public final void f(o0 o0Var, int i6, List list) {
        i iVar = (i) o0Var;
        k.f(list, "payloads");
        if (list.isEmpty()) {
            e(iVar, i6);
            return;
        }
        for (Object next : list) {
            k.d(next, "null cannot be cast to non-null type com.kizitonwose.calendarview.model.CalendarDay");
            C0459a aVar = (C0459a) next;
            Iterator it = iVar.f15718u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                k kVar = (k) it.next();
                kVar.getClass();
                ArrayList arrayList = kVar.f15725a;
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        g gVar = (g) it2.next();
                        gVar.getClass();
                        if (aVar.equals(gVar.f15717d)) {
                            gVar.a(gVar.f15717d);
                            break;
                        }
                    }
                    continue;
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: android.widget.LinearLayout} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: android.widget.LinearLayout} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: android.widget.LinearLayout} */
    /* JADX WARNING: type inference failed for: r1v20, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final H0.o0 g(android.view.ViewGroup r19, int r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 1
            java.lang.String r3 = "parent"
            r4 = r19
            kotlin.jvm.internal.k.f(r4, r3)
            android.content.Context r3 = r19.getContext()
            android.widget.LinearLayout r4 = new android.widget.LinearLayout
            r4.<init>(r3)
            r4.setOrientation(r2)
            d5.j r5 = r0.f15703e
            int r5 = r5.f15722b
            r6 = -1
            if (r5 == 0) goto L_0x0037
            android.view.View r5 = androidx.datastore.preferences.protobuf.i0.n(r4, r5)
            int r7 = r5.getId()
            if (r7 != r6) goto L_0x002e
            int r7 = r0.f15705g
            r5.setId(r7)
            goto L_0x0034
        L_0x002e:
            int r7 = r5.getId()
            r0.f15705g = r7
        L_0x0034:
            r4.addView(r5)
        L_0x0037:
            d5.f r5 = new d5.f
            com.kizitonwose.calendarview.CalendarView r7 = r0.f15702d
            e5.a r8 = r7.getDaySize()
            d5.j r9 = r0.f15703e
            int r9 = r9.f15721a
            d5.e r10 = r7.getDayBinder()
            java.lang.String r11 = "null cannot be cast to non-null type com.kizitonwose.calendarview.ui.DayBinder<com.kizitonwose.calendarview.ui.ViewContainer>"
            kotlin.jvm.internal.k.d(r10, r11)
            r5.<init>(r8, r9, r10)
            a8.c r8 = new a8.c
            r9 = 6
            r8.<init>(r2, r9, r2)
            java.util.ArrayList r9 = new java.util.ArrayList
            int r10 = I7.o.L(r8)
            r9.<init>(r10)
            java.util.Iterator r8 = r8.iterator()
        L_0x0062:
            r10 = r8
            a8.b r10 = (a8.C0272b) r10
            boolean r10 = r10.f6753c
            if (r10 == 0) goto L_0x00a1
            r10 = r8
            a8.b r10 = (a8.C0272b) r10
            r10.a()
            d5.k r10 = new d5.k
            a8.c r11 = new a8.c
            r12 = 7
            r11.<init>(r2, r12, r2)
            java.util.ArrayList r12 = new java.util.ArrayList
            int r13 = I7.o.L(r11)
            r12.<init>(r13)
            java.util.Iterator r11 = r11.iterator()
        L_0x0084:
            r13 = r11
            a8.b r13 = (a8.C0272b) r13
            boolean r13 = r13.f6753c
            if (r13 == 0) goto L_0x009a
            r13 = r11
            a8.b r13 = (a8.C0272b) r13
            r13.a()
            d5.g r13 = new d5.g
            r13.<init>(r5)
            r12.add(r13)
            goto L_0x0084
        L_0x009a:
            r10.<init>(r12)
            r9.add(r10)
            goto L_0x0062
        L_0x00a1:
            java.util.Iterator r5 = r9.iterator()
        L_0x00a5:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x0157
            java.lang.Object r8 = r5.next()
            d5.k r8 = (d5.k) r8
            r8.getClass()
            android.widget.LinearLayout r10 = new android.widget.LinearLayout
            android.content.Context r11 = r4.getContext()
            r10.<init>(r11)
            android.widget.LinearLayout$LayoutParams r11 = new android.widget.LinearLayout$LayoutParams
            r12 = -2
            r11.<init>(r12, r12)
            r10.setLayoutParams(r11)
            r10.setOrientation(r1)
            java.util.ArrayList r11 = r8.f15725a
            int r12 = r11.size()
            float r12 = (float) r12
            r10.setWeightSum(r12)
            java.util.Iterator r11 = r11.iterator()
        L_0x00d7:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x014e
            java.lang.Object r12 = r11.next()
            d5.g r12 = (d5.g) r12
            r12.getClass()
            d5.f r13 = r12.f15714a
            int r14 = r13.f15712b
            android.view.View r14 = androidx.datastore.preferences.protobuf.i0.n(r10, r14)
            android.view.ViewGroup$LayoutParams r15 = r14.getLayoutParams()
            if (r15 == 0) goto L_0x0146
            android.widget.LinearLayout$LayoutParams r15 = (android.widget.LinearLayout.LayoutParams) r15
            e5.a r13 = r13.f15711a
            int r1 = r13.f15877a
            int r16 = r15.getMarginStart()
            int r1 = r1 - r16
            int r16 = r15.getMarginEnd()
            int r1 = r1 - r16
            r15.width = r1
            android.view.ViewGroup$LayoutParams r1 = r14.getLayoutParams()
            boolean r2 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            r17 = 0
            if (r2 == 0) goto L_0x0115
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            goto L_0x0117
        L_0x0115:
            r1 = r17
        L_0x0117:
            if (r1 == 0) goto L_0x011c
            int r1 = r1.topMargin
            goto L_0x011d
        L_0x011c:
            r1 = 0
        L_0x011d:
            int r2 = r13.f15878b
            int r2 = r2 - r1
            android.view.ViewGroup$LayoutParams r1 = r14.getLayoutParams()
            boolean r13 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r13 == 0) goto L_0x012c
            r17 = r1
            android.view.ViewGroup$MarginLayoutParams r17 = (android.view.ViewGroup.MarginLayoutParams) r17
        L_0x012c:
            r1 = r17
            if (r1 == 0) goto L_0x0133
            int r1 = r1.bottomMargin
            goto L_0x0134
        L_0x0133:
            r1 = 0
        L_0x0134:
            int r2 = r2 - r1
            r15.height = r2
            r1 = 1065353216(0x3f800000, float:1.0)
            r15.weight = r1
            r14.setLayoutParams(r15)
            r12.f15715b = r14
            r10.addView(r14)
            r1 = 0
            r2 = 1
            goto L_0x00d7
        L_0x0146:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams"
            r1.<init>(r2)
            throw r1
        L_0x014e:
            r8.f15726b = r10
            r4.addView(r10)
            r1 = 0
            r2 = 1
            goto L_0x00a5
        L_0x0157:
            d5.j r1 = r0.f15703e
            int r1 = r1.f15723c
            if (r1 == 0) goto L_0x0176
            android.view.View r1 = androidx.datastore.preferences.protobuf.i0.n(r4, r1)
            int r2 = r1.getId()
            if (r2 != r6) goto L_0x016d
            int r2 = r0.f15706h
            r1.setId(r2)
            goto L_0x0173
        L_0x016d:
            int r2 = r1.getId()
            r0.f15706h = r2
        L_0x0173:
            r4.addView(r1)
        L_0x0176:
            d5.j r1 = r0.f15703e
            java.lang.String r1 = r1.f15724d
            if (r1 == 0) goto L_0x01a3
            java.lang.Class r1 = java.lang.Class.forName(r1)
            r2 = 1
            java.lang.Class[] r5 = new java.lang.Class[r2]
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r8 = 0
            r5[r8] = r6
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r5)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r8] = r3
            java.lang.Object r1 = r1.newInstance(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.k.d(r1, r2)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            l(r0, r1)
            r1.addView(r4)
            r4 = r1
            goto L_0x01a6
        L_0x01a3:
            l(r0, r4)
        L_0x01a6:
            d5.i r1 = new d5.i
            r7.getMonthHeaderBinder()
            r7.getMonthFooterBinder()
            r1.<init>(r0, r4, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.C0850c.g(android.view.ViewGroup, int):H0.o0");
    }

    public final int j(YearMonth yearMonth) {
        int i6 = 0;
        for (C0460b bVar : this.f15704f.f9130i) {
            if (k.a(bVar.f9110a, yearMonth)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    public final void k() {
        i iVar;
        Integer num;
        int i6;
        Integer num2;
        int i9;
        Integer num3;
        int i10;
        int i11;
        long j5;
        int i12;
        int i13;
        CalendarView calendarView = this.f15702d;
        if (calendarView.getAdapter() == this) {
            V v9 = calendarView.f7742L;
            if (v9 == null || !v9.f()) {
                Y layoutManager = calendarView.getLayoutManager();
                k.d(layoutManager, "null cannot be cast to non-null type com.kizitonwose.calendarview.ui.CalendarLayoutManager");
                int L02 = ((CalendarLayoutManager) layoutManager).L0();
                boolean z9 = true;
                if (L02 != -1) {
                    Rect rect = new Rect();
                    Y layoutManager2 = calendarView.getLayoutManager();
                    k.d(layoutManager2, "null cannot be cast to non-null type com.kizitonwose.calendarview.ui.CalendarLayoutManager");
                    View q5 = ((CalendarLayoutManager) layoutManager2).q(L02);
                    if (q5 == null) {
                        L02 = -1;
                    } else {
                        q5.getGlobalVisibleRect(rect);
                        if (calendarView.f14605e1 == 1) {
                            i12 = rect.bottom;
                            i13 = rect.top;
                        } else {
                            i12 = rect.right;
                            i13 = rect.left;
                        }
                        if (i12 - i13 <= 7) {
                            int i14 = L02 + 1;
                            if (b.o(this.f15704f.f9130i).a(i14)) {
                                L02 = i14;
                            }
                        }
                    }
                }
                if (L02 != -1) {
                    C0460b bVar = (C0460b) this.f15704f.f9130i.get(L02);
                    if (!k.a(bVar, this.f15707i)) {
                        this.f15707i = bVar;
                        l monthScrollListener = calendarView.getMonthScrollListener();
                        if (monthScrollListener != null) {
                            monthScrollListener.invoke(bVar);
                        }
                        if (calendarView.getScrollMode() == i.f9136b) {
                            Boolean bool = this.j;
                            if (bool != null) {
                                z9 = bool.booleanValue();
                            } else {
                                if (calendarView.getLayoutParams().height != -2) {
                                    z9 = false;
                                }
                                this.j = Boolean.valueOf(z9);
                            }
                            if (z9) {
                                o0 H8 = calendarView.H(L02);
                                Integer num4 = null;
                                if (H8 instanceof i) {
                                    iVar = (i) H8;
                                } else {
                                    iVar = null;
                                }
                                if (iVar != null) {
                                    View view = iVar.f15719v;
                                    if (view != null) {
                                        num = Integer.valueOf(view.getHeight());
                                    } else {
                                        num = null;
                                    }
                                    if (num != null) {
                                        i6 = num.intValue();
                                    } else {
                                        i6 = 0;
                                    }
                                    if (view != null) {
                                        num2 = Integer.valueOf(i0.k(view));
                                    } else {
                                        num2 = null;
                                    }
                                    if (num2 != null) {
                                        i9 = num2.intValue();
                                    } else {
                                        i9 = 0;
                                    }
                                    int size = (bVar.f9111b.size() * calendarView.getDaySize().f15878b) + i6 + i9;
                                    View view2 = iVar.f15720w;
                                    if (view2 != null) {
                                        num3 = Integer.valueOf(view2.getHeight());
                                    } else {
                                        num3 = null;
                                    }
                                    if (num3 != null) {
                                        i10 = num3.intValue();
                                    } else {
                                        i10 = 0;
                                    }
                                    int i15 = size + i10;
                                    if (view2 != null) {
                                        num4 = Integer.valueOf(i0.k(view2));
                                    }
                                    if (num4 != null) {
                                        i11 = num4.intValue();
                                    } else {
                                        i11 = 0;
                                    }
                                    int i16 = i15 + i11;
                                    if (calendarView.getHeight() != i16) {
                                        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{calendarView.getHeight(), i16});
                                        if (this.f15708k) {
                                            j5 = 0;
                                        } else {
                                            j5 = (long) calendarView.getWrappedPageHeightAnimationDuration();
                                        }
                                        ofInt.setDuration(j5);
                                        ofInt.addUpdateListener(new C0849b(this, iVar));
                                        ofInt.start();
                                    } else {
                                        iVar.f1737a.requestLayout();
                                    }
                                    if (this.f15708k) {
                                        this.f15708k = false;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            V itemAnimator = calendarView.getItemAnimator();
            if (itemAnimator != null) {
                C0848a aVar = new C0848a(this);
                if (!itemAnimator.f()) {
                    aVar.a();
                } else {
                    itemAnimator.f1588b.add(aVar);
                }
            }
        }
    }
}
