package b3;

import I2.D;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.support.v4.media.session.h;
import com.google.android.gms.internal.measurement.C0576l3;
import com.google.android.gms.internal.measurement.C0581m3;
import com.google.android.gms.internal.measurement.G0;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: b3.u0  reason: case insensitive filesystem */
public final class C0394u0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8775a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ R1 f8776b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0402y0 f8777c;

    public /* synthetic */ C0394u0(C0402y0 y0Var, R1 r12, int i6, boolean z9) {
        this.f8775a = i6;
        this.f8777c = y0Var;
        this.f8776b = r12;
    }

    public final void run() {
        switch (this.f8775a) {
            case 0:
                C0402y0 y0Var = this.f8777c;
                y0Var.f8814g.A();
                y0Var.f8814g.W(this.f8776b);
                return;
            case 1:
                C0402y0 y0Var2 = this.f8777c;
                y0Var2.f8814g.A();
                K1 k12 = y0Var2.f8814g;
                k12.c().m();
                k12.k0();
                R1 r12 = this.f8776b;
                D.g(r12);
                String str = r12.f8352a;
                D.d(str);
                int i6 = 0;
                if (k12.d0().w((String) null, H.f8099A0)) {
                    k12.e().getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    int u9 = k12.d0().u((String) null, H.f8173j0);
                    k12.d0();
                    long longValue = currentTimeMillis - ((Long) H.f8160e.a((Object) null)).longValue();
                    while (i6 < u9 && k12.G(longValue, (String) null)) {
                        i6++;
                    }
                } else {
                    k12.d0();
                    long intValue = (long) ((Integer) H.f8178l.a((Object) null)).intValue();
                    while (((long) i6) < intValue && k12.G(0, str)) {
                        i6++;
                    }
                }
                if (k12.d0().w((String) null, H.f8101B0)) {
                    k12.c().m();
                    k12.F();
                }
                int d9 = h.d(r12.f8351E);
                H1 h12 = k12.j;
                h12.m();
                if (d9 == 2 && !H1.p(str)) {
                    C0369l0 l0Var = h12.f8030c.f8236a;
                    K1.S(l0Var);
                    G0 y8 = l0Var.y(str);
                    if (y8 != null && y8.D() && !y8.E().q().isEmpty()) {
                        k12.a().f8428o.b(str, "[sgtm] Going background, trigger client side upload. appId");
                        k12.e().getClass();
                        k12.r(System.currentTimeMillis(), str);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                C0402y0 y0Var3 = this.f8777c;
                y0Var3.f8814g.A();
                K1 k13 = y0Var3.f8814g;
                k13.c().m();
                k13.k0();
                R1 r13 = this.f8776b;
                D.d(r13.f8352a);
                k13.a0(r13);
                return;
            case 3:
                C0402y0 y0Var4 = this.f8777c;
                y0Var4.f8814g.A();
                K1 k14 = y0Var4.f8814g;
                if (k14.f8258y != null) {
                    ArrayList arrayList = new ArrayList();
                    k14.f8259z = arrayList;
                    arrayList.addAll(k14.f8258y);
                }
                C0377o oVar = k14.f8238c;
                K1.S(oVar);
                C0389s0 s0Var = (C0389s0) oVar.f2148b;
                R1 r14 = this.f8776b;
                String str2 = r14.f8352a;
                D.g(str2);
                D.d(str2);
                oVar.m();
                oVar.n();
                try {
                    SQLiteDatabase d02 = oVar.d0();
                    String[] strArr = {str2};
                    int delete = d02.delete("apps", "app_id=?", strArr) + d02.delete("events", "app_id=?", strArr) + d02.delete("events_snapshot", "app_id=?", strArr) + d02.delete("user_attributes", "app_id=?", strArr) + d02.delete("conditional_properties", "app_id=?", strArr) + d02.delete("raw_events", "app_id=?", strArr) + d02.delete("raw_events_metadata", "app_id=?", strArr) + d02.delete("queue", "app_id=?", strArr) + d02.delete("audience_filter_values", "app_id=?", strArr) + d02.delete("main_event_params", "app_id=?", strArr) + d02.delete("default_event_params", "app_id=?", strArr) + d02.delete("trigger_uris", "app_id=?", strArr) + d02.delete("upload_queue", "app_id=?", strArr);
                    C0581m3 m3Var = (C0581m3) C0576l3.f13581b.f13582a.f5284a;
                    if (s0Var.f8735d.w((String) null, H.f8174j1)) {
                        delete += d02.delete("no_data_mode_events", "app_id=?", strArr);
                    }
                    if (delete > 0) {
                        Y y9 = s0Var.f8737f;
                        C0389s0.l(y9);
                        y9.f8428o.c(str2, Integer.valueOf(delete), "Reset analytics data. app, records");
                    }
                } catch (SQLiteException e9) {
                    Y y10 = s0Var.f8737f;
                    C0389s0.l(y10);
                    y10.f8421g.c(Y.u(str2), e9, "Error resetting analytics data. appId, error");
                }
                if (r14.f8359h) {
                    k14.W(r14);
                    return;
                }
                return;
            case 4:
                C0402y0 y0Var5 = this.f8777c;
                y0Var5.f8814g.A();
                K1 k15 = y0Var5.f8814g;
                k15.c().m();
                k15.k0();
                R1 r15 = this.f8776b;
                D.d(r15.f8352a);
                k15.l0(r15);
                k15.m0(r15);
                return;
            case 5:
                K1 k16 = this.f8777c.f8814g;
                k16.A();
                k16.m0(this.f8776b);
                return;
            default:
                K1 k17 = this.f8777c.f8814g;
                k17.A();
                k17.l0(this.f8776b);
                return;
        }
    }

    public C0394u0(C0402y0 y0Var, R1 r12, int i6) {
        this.f8775a = i6;
        switch (i6) {
            case 1:
                this.f8776b = r12;
                Objects.requireNonNull(y0Var);
                this.f8777c = y0Var;
                return;
            case 2:
                this.f8776b = r12;
                Objects.requireNonNull(y0Var);
                this.f8777c = y0Var;
                return;
            case 3:
                this.f8776b = r12;
                Objects.requireNonNull(y0Var);
                this.f8777c = y0Var;
                return;
            case 4:
                this.f8776b = r12;
                Objects.requireNonNull(y0Var);
                this.f8777c = y0Var;
                return;
            default:
                this.f8776b = r12;
                Objects.requireNonNull(y0Var);
                this.f8777c = y0Var;
                return;
        }
    }
}
