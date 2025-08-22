package b3;

import I2.D;
import K4.c;
import android.os.Bundle;
import com.facebook.stetho.server.http.HttpStatus;
import java.util.Iterator;
import java.util.Objects;
import java.util.TreeSet;

public final class N0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8287a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bundle f8288b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ R0 f8289c;

    public N0(R0 r02, Bundle bundle, int i6) {
        this.f8287a = i6;
        switch (i6) {
            case 1:
                this.f8288b = bundle;
                Objects.requireNonNull(r02);
                this.f8289c = r02;
                return;
            case 2:
                this.f8289c = r02;
                this.f8288b = bundle;
                return;
            default:
                this.f8288b = bundle;
                Objects.requireNonNull(r02);
                this.f8289c = r02;
                return;
        }
    }

    public final void run() {
        Bundle bundle;
        int i6;
        switch (this.f8287a) {
            case 0:
                R0 r02 = this.f8289c;
                r02.m();
                r02.n();
                Bundle bundle2 = this.f8288b;
                String string = bundle2.getString("name");
                String string2 = bundle2.getString("origin");
                D.d(string);
                D.d(string2);
                D.g(bundle2.get("value"));
                C0389s0 s0Var = (C0389s0) r02.f2148b;
                if (!s0Var.b()) {
                    Y y8 = s0Var.f8737f;
                    C0389s0.l(y8);
                    y8.f8428o.a("Conditional property not set since app measurement is disabled");
                    return;
                }
                M1 m12 = new M1(bundle2.getLong("triggered_timestamp"), bundle2.get("value"), string, string2);
                try {
                    P1 p12 = s0Var.f8740i;
                    C0389s0.j(p12);
                    bundle2.getString("app_id");
                    C0397w P9 = p12.P(bundle2.getString("triggered_event_name"), bundle2.getBundle("triggered_event_params"), string2, 0, true);
                    C0389s0.j(p12);
                    bundle2.getString("app_id");
                    C0397w P10 = p12.P(bundle2.getString("timed_out_event_name"), bundle2.getBundle("timed_out_event_params"), string2, 0, true);
                    bundle2.getString("app_id");
                    C0397w P11 = p12.P(bundle2.getString("expired_event_name"), bundle2.getBundle("expired_event_params"), string2, 0, true);
                    String str = string2;
                    M1 m13 = m12;
                    s0Var.o().F(new C0347e(bundle2.getString("app_id"), str, m13, bundle2.getLong("creation_timestamp"), false, bundle2.getString("trigger_event_name"), P10, bundle2.getLong("trigger_timeout"), P9, bundle2.getLong("time_to_live"), P11));
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case 1:
                R0 r03 = this.f8289c;
                r03.m();
                r03.n();
                Bundle bundle3 = this.f8288b;
                String string3 = bundle3.getString("name");
                D.d(string3);
                C0389s0 s0Var2 = (C0389s0) r03.f2148b;
                if (!s0Var2.b()) {
                    Y y9 = s0Var2.f8737f;
                    C0389s0.l(y9);
                    y9.f8428o.a("Conditional property not cleared since app measurement is disabled");
                    return;
                }
                M1 m14 = new M1(0, (Object) null, string3, "");
                try {
                    P1 p13 = s0Var2.f8740i;
                    C0389s0.j(p13);
                    bundle3.getString("app_id");
                    C0347e eVar = r4;
                    C0347e eVar2 = new C0347e(bundle3.getString("app_id"), "", m14, bundle3.getLong("creation_timestamp"), bundle3.getBoolean("active"), bundle3.getString("trigger_event_name"), (C0397w) null, bundle3.getLong("trigger_timeout"), (C0397w) null, bundle3.getLong("time_to_live"), p13.P(bundle3.getString("expired_event_name"), bundle3.getBundle("expired_event_params"), "", bundle3.getLong("creation_timestamp"), true));
                    s0Var2.o().F(eVar);
                    return;
                } catch (IllegalArgumentException unused2) {
                    return;
                }
            default:
                R0 r04 = this.f8289c;
                r04.getClass();
                Bundle bundle4 = this.f8288b;
                boolean isEmpty = bundle4.isEmpty();
                C0389s0 s0Var3 = (C0389s0) r04.f2148b;
                if (isEmpty) {
                    bundle = bundle4;
                } else {
                    C0357h0 h0Var = s0Var3.f8736e;
                    C0389s0.j(h0Var);
                    bundle = new Bundle(h0Var.f8604z.y());
                    Iterator<String> it = bundle4.keySet().iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        c cVar = r04.x;
                        C0353g gVar = s0Var3.f8735d;
                        Y y10 = s0Var3.f8737f;
                        P1 p14 = s0Var3.f8740i;
                        if (hasNext) {
                            String next = it.next();
                            Object obj = bundle4.get(next);
                            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                                C0389s0.j(p14);
                                if (P1.v0(obj)) {
                                    P1.C(cVar, (String) null, 27, (String) null, (String) null, 0);
                                }
                                C0389s0.l(y10);
                                y10.f8425l.c(next, obj, "Invalid default event parameter type. Name, value");
                            } else if (P1.L(next)) {
                                C0389s0.l(y10);
                                y10.f8425l.b(next, "Invalid default event parameter name. Name");
                            } else if (obj == null) {
                                bundle.remove(next);
                            } else {
                                C0389s0.j(p14);
                                gVar.getClass();
                                if (p14.w0("param", next, HttpStatus.HTTP_INTERNAL_SERVER_ERROR, obj)) {
                                    p14.B(bundle, next, obj);
                                }
                            }
                        } else {
                            C0389s0.j(p14);
                            P1 p15 = ((C0389s0) gVar.f2148b).f8740i;
                            C0389s0.j(p15);
                            if (p15.S(201500000)) {
                                i6 = 100;
                            } else {
                                i6 = 25;
                            }
                            if (bundle.size() > i6) {
                                Iterator it2 = new TreeSet(bundle.keySet()).iterator();
                                int i9 = 0;
                                while (it2.hasNext()) {
                                    String str2 = (String) it2.next();
                                    i9++;
                                    if (i9 > i6) {
                                        bundle.remove(str2);
                                    }
                                }
                                C0389s0.j(p14);
                                P1.C(cVar, (String) null, 26, (String) null, (String) null, 0);
                                C0389s0.l(y10);
                                y10.f8425l.a("Too many default event parameters set. Discarding beyond event parameter limit");
                            }
                        }
                    }
                }
                C0357h0 h0Var2 = s0Var3.f8736e;
                C0389s0.j(h0Var2);
                h0Var2.f8604z.C(bundle);
                if (bundle4.isEmpty()) {
                    if (!s0Var3.f8735d.w((String) null, H.f8144X0)) {
                        return;
                    }
                }
                s0Var3.o().r(bundle);
                return;
        }
    }
}
