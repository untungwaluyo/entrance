package com.kizitonwose.calendarview;

import A1.c;
import A3.u;
import H0.E;
import H0.L;
import H0.O;
import H0.Y;
import V7.l;
import a8.C0271a;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import b5.C0407a;
import b5.C0408b;
import c5.C0461c;
import c5.g;
import c5.h;
import c5.i;
import com.facebook.stetho.server.http.HttpStatus;
import com.kizitonwose.calendarview.ui.CalendarLayoutManager;
import d5.C0850c;
import d5.d;
import d5.e;
import d5.j;
import e5.C0873a;
import f8.C0966w;
import f8.Z;
import java.time.DayOfWeek;
import java.time.YearMonth;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

public class CalendarView extends RecyclerView {

    /* renamed from: u1  reason: collision with root package name */
    public static final C0873a f14599u1 = new C0873a(Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: Y0  reason: collision with root package name */
    public e f14600Y0;
    public l Z0;

    /* renamed from: a1  reason: collision with root package name */
    public int f14601a1;

    /* renamed from: b1  reason: collision with root package name */
    public int f14602b1;

    /* renamed from: c1  reason: collision with root package name */
    public int f14603c1;

    /* renamed from: d1  reason: collision with root package name */
    public String f14604d1;

    /* renamed from: e1  reason: collision with root package name */
    public int f14605e1 = 1;

    /* renamed from: f1  reason: collision with root package name */
    public i f14606f1 = i.f9135a;

    /* renamed from: g1  reason: collision with root package name */
    public C0461c f14607g1 = C0461c.f9114a;

    /* renamed from: h1  reason: collision with root package name */
    public h f14608h1 = h.f9131a;

    /* renamed from: i1  reason: collision with root package name */
    public int f14609i1 = 6;

    /* renamed from: j1  reason: collision with root package name */
    public boolean f14610j1 = true;

    /* renamed from: k1  reason: collision with root package name */
    public int f14611k1 = HttpStatus.HTTP_OK;

    /* renamed from: l1  reason: collision with root package name */
    public final d f14612l1 = new L();

    /* renamed from: m1  reason: collision with root package name */
    public YearMonth f14613m1;
    public YearMonth n1;

    /* renamed from: o1  reason: collision with root package name */
    public DayOfWeek f14614o1;

    /* renamed from: p1  reason: collision with root package name */
    public boolean f14615p1 = true;

    /* renamed from: q1  reason: collision with root package name */
    public int f14616q1 = Integer.MIN_VALUE;

    /* renamed from: r1  reason: collision with root package name */
    public boolean f14617r1;

    /* renamed from: s1  reason: collision with root package name */
    public C0873a f14618s1 = f14599u1;

    /* renamed from: t1  reason: collision with root package name */
    public final A6.h f14619t1 = new A6.h(this, 4);

    /* JADX WARNING: type inference failed for: r2v1, types: [H0.L, d5.d] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        k.f(attributeSet, "attrs");
        if (!isInEditMode()) {
            setHasFixedSize(true);
            Context context2 = getContext();
            k.e(context2, "context");
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C0408b.f8888a, 0, 0);
            k.e(obtainStyledAttributes, "obtainStyledAttributes(s…efStyleAttr, defStyleRes)");
            setDayViewResource(obtainStyledAttributes.getResourceId(0, this.f14601a1));
            setMonthHeaderResource(obtainStyledAttributes.getResourceId(5, this.f14602b1));
            setMonthFooterResource(obtainStyledAttributes.getResourceId(4, this.f14603c1));
            setOrientation(obtainStyledAttributes.getInt(7, this.f14605e1));
            setScrollMode(i.values()[obtainStyledAttributes.getInt(9, this.f14606f1.ordinal())]);
            setOutDateStyle(h.values()[obtainStyledAttributes.getInt(8, this.f14608h1.ordinal())]);
            setInDateStyle(C0461c.values()[obtainStyledAttributes.getInt(2, this.f14607g1.ordinal())]);
            setMaxRowCount(obtainStyledAttributes.getInt(3, this.f14609i1));
            setMonthViewClass(obtainStyledAttributes.getString(6));
            setHasBoundaries(obtainStyledAttributes.getBoolean(1, this.f14610j1));
            this.f14611k1 = obtainStyledAttributes.getInt(10, this.f14611k1);
            obtainStyledAttributes.recycle();
            if (this.f14601a1 == 0) {
                throw new IllegalStateException("No value set for `cv_dayViewResource` attribute.");
            }
        }
    }

    /* access modifiers changed from: private */
    public final C0850c getCalendarAdapter() {
        O adapter = getAdapter();
        k.d(adapter, "null cannot be cast to non-null type com.kizitonwose.calendarview.ui.CalendarAdapter");
        return (C0850c) adapter;
    }

    private final CalendarLayoutManager getCalendarLayoutManager() {
        Y layoutManager = getLayoutManager();
        k.d(layoutManager, "null cannot be cast to non-null type com.kizitonwose.calendarview.ui.CalendarLayoutManager");
        return (CalendarLayoutManager) layoutManager;
    }

    public static /* synthetic */ void getOrientation$annotations() {
    }

    public static void l0(CalendarView calendarView) {
        k.f(calendarView, "this$0");
        calendarView.getCalendarAdapter().k();
    }

    public static void m0(CalendarView calendarView) {
        calendarView.getCalendarAdapter().k();
    }

    public static IllegalStateException o0(String str) {
        return new IllegalStateException(c.k("`", str, "` is not set. Have you called `setup()`?"));
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void q0(com.kizitonwose.calendarview.CalendarView r8, java.time.LocalDate r9) {
        /*
            r8.getClass()
            java.lang.String r0 = "date"
            kotlin.jvm.internal.k.f(r9, r0)
            java.lang.String r0 = "owner"
            r1 = 2
            kotlin.jvm.internal.j.k(r1, r0)
            c5.a r0 = new c5.a
            r0.<init>(r9, r1)
            d5.c r8 = r8.getCalendarAdapter()
            r8.getClass()
            c5.g r2 = r8.f15704f
            boolean r3 = r2.f9128g
            r4 = 1
            r5 = -1
            r6 = 0
            if (r3 == 0) goto L_0x00e6
            int r2 = z.e.d(r1)
            if (r2 == 0) goto L_0x0046
            if (r2 == r4) goto L_0x0041
            if (r2 != r1) goto L_0x003b
            java.time.YearMonth r9 = androidx.datastore.preferences.protobuf.i0.l(r9)
            java.time.YearMonth r9 = r9.minusMonths(1)
            java.lang.String r1 = "this.minusMonths(1)"
            kotlin.jvm.internal.k.e(r9, r1)
            goto L_0x0053
        L_0x003b:
            A1.a r8 = new A1.a
            r8.<init>()
            throw r8
        L_0x0041:
            java.time.YearMonth r9 = androidx.datastore.preferences.protobuf.i0.l(r9)
            goto L_0x0053
        L_0x0046:
            java.time.YearMonth r9 = androidx.datastore.preferences.protobuf.i0.l(r9)
            java.time.YearMonth r9 = r9.plusMonths(1)
            java.lang.String r1 = "this.plusMonths(1)"
            kotlin.jvm.internal.k.e(r9, r1)
        L_0x0053:
            int r9 = r8.j(r9)
            if (r9 != r5) goto L_0x005c
        L_0x0059:
            r9 = -1
            goto L_0x0137
        L_0x005c:
            c5.g r1 = r8.f15704f
            java.util.ArrayList r1 = r1.f9130i
            java.lang.Object r1 = r1.get(r9)
            c5.b r1 = (c5.C0460b) r1
            c5.g r2 = r8.f15704f
            java.util.ArrayList r2 = r2.f9130i
            int r1 = r1.f9113d
            int r1 = r1 + r9
            a8.c r1 = l1.C1393f.x(r9, r1)
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.k.f(r2, r3)
            java.lang.String r3 = "indices"
            kotlin.jvm.internal.k.f(r1, r3)
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L_0x0084
            I7.s r1 = I7.s.f2836a
            goto L_0x0091
        L_0x0084:
            int r3 = r1.f6749b
            int r3 = r3 + r4
            int r1 = r1.f6748a
            java.util.List r1 = r2.subList(r1, r3)
            java.util.List r1 = I7.n.p0(r1)
        L_0x0091:
            java.util.Iterator r1 = r1.iterator()
        L_0x0095:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00df
            java.lang.Object r2 = r1.next()
            c5.b r2 = (c5.C0460b) r2
            java.util.List r2 = r2.f9111b
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L_0x00aa
            goto L_0x00dc
        L_0x00aa:
            java.util.Iterator r2 = r2.iterator()
        L_0x00ae:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00dc
            java.lang.Object r3 = r2.next()
            java.util.List r3 = (java.util.List) r3
            boolean r7 = r3 instanceof java.util.Collection
            if (r7 == 0) goto L_0x00c5
            boolean r7 = r3.isEmpty()
            if (r7 == 0) goto L_0x00c5
            goto L_0x00ae
        L_0x00c5:
            java.util.Iterator r3 = r3.iterator()
        L_0x00c9:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L_0x00ae
            java.lang.Object r7 = r3.next()
            c5.a r7 = (c5.C0459a) r7
            boolean r7 = kotlin.jvm.internal.k.a(r7, r0)
            if (r7 == 0) goto L_0x00c9
            goto L_0x00e0
        L_0x00dc:
            int r6 = r6 + 1
            goto L_0x0095
        L_0x00df:
            r6 = -1
        L_0x00e0:
            if (r6 != r5) goto L_0x00e4
            goto L_0x0059
        L_0x00e4:
            int r9 = r9 + r6
            goto L_0x0137
        L_0x00e6:
            java.util.ArrayList r9 = r2.f9130i
            java.util.Iterator r9 = r9.iterator()
        L_0x00ec:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L_0x0059
            java.lang.Object r1 = r9.next()
            c5.b r1 = (c5.C0460b) r1
            java.util.List r1 = r1.f9111b
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x0101
            goto L_0x0134
        L_0x0101:
            java.util.Iterator r1 = r1.iterator()
        L_0x0105:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0134
            java.lang.Object r2 = r1.next()
            java.util.List r2 = (java.util.List) r2
            boolean r3 = r2 instanceof java.util.Collection
            if (r3 == 0) goto L_0x011c
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L_0x011c
            goto L_0x0105
        L_0x011c:
            java.util.Iterator r2 = r2.iterator()
        L_0x0120:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0105
            java.lang.Object r3 = r2.next()
            c5.a r3 = (c5.C0459a) r3
            boolean r3 = kotlin.jvm.internal.k.a(r3, r0)
            if (r3 == 0) goto L_0x0120
            r9 = r6
            goto L_0x0137
        L_0x0134:
            int r6 = r6 + 1
            goto L_0x00ec
        L_0x0137:
            if (r9 == r5) goto L_0x013e
            H0.P r8 = r8.f1582a
            r8.d(r9, r4, r0)
        L_0x013e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kizitonwose.calendarview.CalendarView.q0(com.kizitonwose.calendarview.CalendarView, java.time.LocalDate):void");
    }

    public static void t0(CalendarView calendarView) {
        YearMonth yearMonth;
        DayOfWeek dayOfWeek;
        if (calendarView.getAdapter() != null) {
            C0850c calendarAdapter = calendarView.getCalendarAdapter();
            h hVar = calendarView.f14608h1;
            C0461c cVar = calendarView.f14607g1;
            int i6 = calendarView.f14609i1;
            YearMonth yearMonth2 = calendarView.f14613m1;
            if (yearMonth2 != null && (yearMonth = calendarView.n1) != null && (dayOfWeek = calendarView.f14614o1) != null) {
                g gVar = new g(hVar, cVar, i6, yearMonth2, yearMonth, dayOfWeek, calendarView.f14610j1, C0966w.c());
                calendarAdapter.getClass();
                calendarAdapter.f15704f = gVar;
                calendarView.getCalendarAdapter().f1582a.b();
                calendarView.post(new C0407a(calendarView, 0));
            }
        }
    }

    public final e getDayBinder() {
        return this.f14600Y0;
    }

    public final C0873a getDaySize() {
        return this.f14618s1;
    }

    public final int getDayViewResource() {
        return this.f14601a1;
    }

    public final boolean getHasBoundaries() {
        return this.f14610j1;
    }

    public final C0461c getInDateStyle() {
        return this.f14607g1;
    }

    public final int getMaxRowCount() {
        return this.f14609i1;
    }

    public final d5.h getMonthFooterBinder() {
        return null;
    }

    public final int getMonthFooterResource() {
        return this.f14603c1;
    }

    public final d5.h getMonthHeaderBinder() {
        return null;
    }

    public final int getMonthHeaderResource() {
        return this.f14602b1;
    }

    public final int getMonthMarginBottom() {
        return 0;
    }

    public final int getMonthMarginEnd() {
        return 0;
    }

    public final int getMonthMarginStart() {
        return 0;
    }

    public final int getMonthMarginTop() {
        return 0;
    }

    public final int getMonthPaddingBottom() {
        return 0;
    }

    public final int getMonthPaddingEnd() {
        return 0;
    }

    public final int getMonthPaddingStart() {
        return 0;
    }

    public final int getMonthPaddingTop() {
        return 0;
    }

    public final l getMonthScrollListener() {
        return this.Z0;
    }

    public final String getMonthViewClass() {
        return this.f14604d1;
    }

    public final int getOrientation() {
        return this.f14605e1;
    }

    public final h getOutDateStyle() {
        return this.f14608h1;
    }

    public final i getScrollMode() {
        return this.f14606f1;
    }

    public final int getWrappedPageHeightAnimationDuration() {
        return this.f14611k1;
    }

    public final void onMeasure(int i6, int i9) {
        if (this.f14615p1 && !isInEditMode()) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i9);
            if (mode == 0 && mode2 == 0) {
                throw new UnsupportedOperationException("Cannot calculate the values for day Width/Height with the current configuration.");
            }
            int i10 = (int) (((double) (((float) size) / 7.0f)) + 0.5d);
            int i11 = this.f14616q1;
            if (i11 == Integer.MIN_VALUE) {
                i11 = i10;
            }
            this.f14618s1.getClass();
            C0873a aVar = new C0873a(i10, i11);
            if (!k.a(this.f14618s1, aVar)) {
                this.f14617r1 = true;
                setDaySize(aVar);
                this.f14617r1 = false;
                p0();
            }
        }
        super.onMeasure(i6, i9);
    }

    public final void p0() {
        Parcelable parcelable;
        if (getAdapter() != null && getLayoutManager() != null) {
            Y layoutManager = getLayoutManager();
            if (layoutManager != null) {
                parcelable = layoutManager.f0();
            } else {
                parcelable = null;
            }
            setAdapter(getAdapter());
            Y layoutManager2 = getLayoutManager();
            if (layoutManager2 != null) {
                layoutManager2.e0(parcelable);
            }
            post(new C0407a(this, 1));
        }
    }

    public final void r0(YearMonth yearMonth) {
        CalendarLayoutManager calendarLayoutManager = getCalendarLayoutManager();
        calendarLayoutManager.getClass();
        CalendarView calendarView = calendarLayoutManager.f14620E;
        O adapter = calendarView.getAdapter();
        k.d(adapter, "null cannot be cast to non-null type com.kizitonwose.calendarview.ui.CalendarAdapter");
        int j = ((C0850c) adapter).j(yearMonth);
        if (j != -1) {
            calendarLayoutManager.x = j;
            calendarLayoutManager.f7708y = 0;
            E e9 = calendarLayoutManager.f7709z;
            if (e9 != null) {
                e9.f1550a = -1;
            }
            calendarLayoutManager.m0();
            calendarView.post(new u((Object) calendarLayoutManager, 22));
        }
    }

    public final void s0(YearMonth yearMonth, YearMonth yearMonth2, DayOfWeek dayOfWeek) {
        this.f14613m1 = yearMonth;
        this.n1 = yearMonth2;
        this.f14614o1 = dayOfWeek;
        Z c9 = C0966w.c();
        h hVar = this.f14608h1;
        C0461c cVar = this.f14607g1;
        int i6 = this.f14609i1;
        YearMonth yearMonth3 = this.f14613m1;
        if (yearMonth3 != null) {
            YearMonth yearMonth4 = this.n1;
            if (yearMonth4 != null) {
                DayOfWeek dayOfWeek2 = this.f14614o1;
                if (dayOfWeek2 != null) {
                    g gVar = new g(hVar, cVar, i6, yearMonth3, yearMonth4, dayOfWeek2, this.f14610j1, c9);
                    ArrayList arrayList = this.f7785x0;
                    A6.h hVar2 = this.f14619t1;
                    if (arrayList != null) {
                        arrayList.remove(hVar2);
                    }
                    j(hVar2);
                    setLayoutManager(new CalendarLayoutManager(this, this.f14605e1));
                    setAdapter(new C0850c(this, new j(this.f14604d1, this.f14601a1, this.f14602b1, this.f14603c1), gVar));
                    return;
                }
                throw o0("firstDayOfWeek");
            }
            throw o0("endMonth");
        }
        throw o0("startMonth");
    }

    public final void setDayBinder(e eVar) {
        this.f14600Y0 = eVar;
        p0();
    }

    public final void setDaySize(C0873a aVar) {
        boolean z9;
        k.f(aVar, "value");
        this.f14618s1 = aVar;
        if (!this.f14617r1) {
            if (aVar.equals(f14599u1) || aVar.f15877a == Integer.MIN_VALUE) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.f14615p1 = z9;
            this.f14616q1 = aVar.f15878b;
            p0();
        }
    }

    public final void setDayViewResource(int i6) {
        if (this.f14601a1 == i6) {
            return;
        }
        if (i6 != 0) {
            this.f14601a1 = i6;
            u0();
            return;
        }
        throw new IllegalArgumentException("'dayViewResource' attribute not provided.");
    }

    public final void setHasBoundaries(boolean z9) {
        if (this.f14610j1 != z9) {
            this.f14610j1 = z9;
            t0(this);
        }
    }

    public final void setInDateStyle(C0461c cVar) {
        k.f(cVar, "value");
        if (this.f14607g1 != cVar) {
            this.f14607g1 = cVar;
            t0(this);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [a8.c, a8.a] */
    public final void setMaxRowCount(int i6) {
        if (!new C0271a(1, 6, 1).a(i6)) {
            throw new IllegalArgumentException("'maxRowCount' should be between 1 to 6");
        } else if (this.f14609i1 != i6) {
            this.f14609i1 = i6;
            t0(this);
        }
    }

    public final void setMonthFooterBinder(d5.h hVar) {
        p0();
    }

    public final void setMonthFooterResource(int i6) {
        if (this.f14603c1 != i6) {
            this.f14603c1 = i6;
            u0();
        }
    }

    public final void setMonthHeaderBinder(d5.h hVar) {
        p0();
    }

    public final void setMonthHeaderResource(int i6) {
        if (this.f14602b1 != i6) {
            this.f14602b1 = i6;
            u0();
        }
    }

    public final void setMonthScrollListener(l lVar) {
        this.Z0 = lVar;
    }

    public final void setMonthViewClass(String str) {
        if (!k.a(this.f14604d1, str)) {
            this.f14604d1 = str;
            u0();
        }
    }

    public final void setOrientation(int i6) {
        CalendarLayoutManager calendarLayoutManager;
        if (this.f14605e1 != i6) {
            this.f14605e1 = i6;
            Y layoutManager = getLayoutManager();
            if (layoutManager instanceof CalendarLayoutManager) {
                calendarLayoutManager = (CalendarLayoutManager) layoutManager;
            } else {
                calendarLayoutManager = null;
            }
            if (calendarLayoutManager != null) {
                calendarLayoutManager.b1(i6);
            }
        }
    }

    public final void setOutDateStyle(h hVar) {
        k.f(hVar, "value");
        if (this.f14608h1 != hVar) {
            this.f14608h1 = hVar;
            t0(this);
        }
    }

    public final void setScrollMode(i iVar) {
        CalendarView calendarView;
        k.f(iVar, "value");
        if (this.f14606f1 != iVar) {
            this.f14606f1 = iVar;
            if (iVar == i.f9136b) {
                calendarView = this;
            } else {
                calendarView = null;
            }
            this.f14612l1.a(calendarView);
        }
    }

    public final void setWrappedPageHeightAnimationDuration(int i6) {
        this.f14611k1 = i6;
    }

    public final void u0() {
        if (getAdapter() != null) {
            C0850c calendarAdapter = getCalendarAdapter();
            j jVar = new j(this.f14604d1, this.f14601a1, this.f14602b1, this.f14603c1);
            calendarAdapter.getClass();
            calendarAdapter.f15703e = jVar;
            p0();
        }
    }
}
