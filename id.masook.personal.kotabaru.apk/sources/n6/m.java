package N6;

import A3.u;
import B6.a;
import H7.j;
import I6.v;
import I6.y;
import K4.c;
import L7.i;
import L8.d;
import M5.b;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.kizitonwose.calendarview.CalendarView;
import d0.C0829c;
import f8.C0965v;
import f8.C0966w;
import g6.T;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.WeekFields;
import java.util.Locale;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1843b;

public final class m extends C1843b {

    /* renamed from: W  reason: collision with root package name */
    public b f4339W;

    /* renamed from: X  reason: collision with root package name */
    public T f4340X;

    /* renamed from: Y  reason: collision with root package name */
    public b f4341Y;

    /* renamed from: Z  reason: collision with root package name */
    public Z f4342Z;

    /* renamed from: p0  reason: collision with root package name */
    public final j f4343p0 = new j(new j(this, 0));

    /* renamed from: q0  reason: collision with root package name */
    public final j f4344q0 = new j(new j(this, 1));

    /* renamed from: r0  reason: collision with root package name */
    public final DateTimeFormatter f4345r0 = DateTimeFormatter.ofPattern("MMMM");

    /* renamed from: s0  reason: collision with root package name */
    public final long f4346s0 = 10;

    /* renamed from: t0  reason: collision with root package name */
    public long f4347t0;

    /* renamed from: u0  reason: collision with root package name */
    public boolean f4348u0 = true;
    public LocalDate v0;

    /* renamed from: w0  reason: collision with root package name */
    public final LocalDate f4349w0 = LocalDate.now();

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        int i6 = T.f16470B;
        T t2 = (T) C0829c.b(layoutInflater, R.layout.fragment_history_aktivitas, viewGroup, false);
        this.f4340X = t2;
        k.c(t2);
        View view = t2.f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void E() {
        this.f23074E = true;
        Z().f4322i.j(s());
        Z().f4325m.j(s());
        Z().f4328p.j(s());
        Z().f4323k.j(s());
        Z().f4321h.j(s());
        Z().f4326n.j(s());
        Z().f4320g.j(s());
        Z().f4324l.j(s());
        Z().j.j(s());
        Z().f4323k.j(s());
        Z().f4327o.j(s());
        this.f4340X = null;
    }

    public final void K() {
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                a0().t(C1393f.m(P()));
                d.b().i(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void L() {
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                a0().t(C1393f.m(P()));
                d.b().k(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void M(View view, Bundle bundle) {
        long j = this.f4346s0;
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                a0().t(C1393f.m(P()));
                if (!this.f23072C) {
                    this.f23072C = true;
                    if (v() && !w()) {
                        this.f23107t.f23119e.invalidateOptionsMenu();
                    }
                }
                if (bundle == null) {
                    T t2 = this.f4340X;
                    k.c(t2);
                    t2.f16472t.post(new u((Object) this, 10));
                }
                T t4 = this.f4340X;
                k.c(t4);
                t4.f16472t.setDayBinder(new c((Object) this, 10));
                YearMonth o5 = YearMonth.now();
                YearMonth p5 = o5.minusMonths(j);
                YearMonth B9 = o5.plusMonths(j);
                DayOfWeek m4 = WeekFields.of(Locale.getDefault()).getFirstDayOfWeek();
                T t5 = this.f4340X;
                k.c(t5);
                CalendarView calendarView = t5.f16472t;
                k.c(p5);
                k.c(B9);
                k.c(m4);
                calendarView.s0(p5, B9, m4);
                T t9 = this.f4340X;
                k.c(t9);
                t9.f16472t.r0(o5);
                T t10 = this.f4340X;
                k.c(t10);
                t10.f16472t.setMonthScrollListener(new K5.d(this, o5, 9));
                T t11 = this.f4340X;
                k.c(t11);
                t11.f16477z.setOnClickListener(new i(this, o5, 0));
                T t12 = this.f4340X;
                k.c(t12);
                t12.f16476y.setOnClickListener(new i(this, o5, 1));
                T t13 = this.f4340X;
                k.c(t13);
                t13.f16475w.setOnClickListener(new a(this, 12));
                c0();
                User i6 = a0().i();
                j jVar = this.f4344q0;
                if (i6 != null) {
                    Integer userId = i6.getUserId();
                    if (userId != null) {
                        int intValue = userId.intValue();
                        y yVar = (y) jVar.getValue();
                        yVar.getClass();
                        C0966w.q(Q.g(yVar), (i) null, (C0965v) null, new v(yVar, intValue, (L7.d) null), 3);
                    }
                }
                ((y) jVar.getValue()).f2792h.d(s(), new A6.i(new k(this, 1), 8));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final h Z() {
        return (h) this.f4343p0.getValue();
    }

    public final b a0() {
        b bVar = this.f4339W;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void b0(LocalDate localDate) {
        Integer userId;
        k.f(localDate, "date");
        LocalDate localDate2 = this.v0;
        if (!k.a(localDate2, localDate)) {
            this.v0 = localDate;
        }
        if (localDate2 != null) {
            T t2 = this.f4340X;
            k.c(t2);
            CalendarView.q0(t2.f16472t, localDate2);
        }
        T t4 = this.f4340X;
        k.c(t4);
        CalendarView.q0(t4.f16472t, localDate);
        String h5 = localDate.toString();
        k.e(h5, "toString(...)");
        User i6 = a0().i();
        if (!(i6 == null || (userId = i6.getUserId()) == null)) {
            int intValue = userId.intValue();
            h Z8 = Z();
            Z8.getClass();
            C0966w.q(Q.g(Z8), (i) null, (C0965v) null, new e(Z8, intValue, h5, (L7.d) null), 3);
        }
        if (!localDate.equals(this.f4349w0)) {
            T t5 = this.f4340X;
            k.c(t5);
            t5.f16475w.setVisibility(8);
            return;
        }
        T t9 = this.f4340X;
        k.c(t9);
        t9.f16475w.setVisibility(0);
    }

    public final void c0() {
        T t2 = this.f4340X;
        k.c(t2);
        P().getApplicationContext();
        t2.f16471A.setLayoutManager(new LinearLayoutManager(1));
        T t4 = this.f4340X;
        k.c(t4);
        b bVar = this.f4341Y;
        if (bVar != null) {
            t4.f16471A.setAdapter(bVar);
            Z().f4326n.d(s(), new A6.i(new k(this, 0), 8));
            return;
        }
        k.m("aktivitasAdapter");
        throw null;
    }

    @L8.j
    public final void onInternetEvent(Y6.a aVar) {
        try {
            if (C1393f.v(P())) {
                a0().t(C1393f.m(P()));
                if (aVar != null) {
                    this.f4348u0 = aVar.f6559a;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @L8.j(sticky = true)
    public final void onTambahAktivitasEvent(o oVar) {
        k.f(oVar, "event");
        throw null;
    }
}
