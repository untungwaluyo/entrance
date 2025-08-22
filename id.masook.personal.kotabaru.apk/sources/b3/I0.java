package b3;

import E1.c;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import java.util.Objects;

public final /* synthetic */ class I0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8212a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ R0 f8213b;

    public /* synthetic */ I0(R0 r02, int i6) {
        this.f8212a = i6;
        this.f8213b = r02;
    }

    public final void run() {
        String str;
        switch (this.f8212a) {
            case 0:
                this.f8213b.I();
                return;
            case 1:
                C0386r0 r0Var = this.f8213b.f8342s;
                C0389s0 s0Var = r0Var.f8716a;
                C0381p0 p0Var = s0Var.f8738g;
                C0389s0.l(p0Var);
                p0Var.m();
                if (r0Var.d()) {
                    boolean b9 = r0Var.b();
                    R0 r02 = s0Var.f8743m;
                    C0357h0 h0Var = s0Var.f8736e;
                    if (b9) {
                        C0389s0.j(h0Var);
                        h0Var.x.s((String) null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1);
                        C0389s0.k(r02);
                        r02.t("auto", "_cmpx", bundle);
                    } else {
                        C0389s0.j(h0Var);
                        c cVar = h0Var.x;
                        String r7 = cVar.r();
                        if (TextUtils.isEmpty(r7)) {
                            Y y8 = s0Var.f8737f;
                            C0389s0.l(y8);
                            y8.f8422h.a("Cache still valid but referrer not found");
                        } else {
                            long a3 = h0Var.f8603y.a() / 3600000;
                            Uri parse = Uri.parse(r7);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(parse.getPath(), bundle2);
                            for (String next : parse.getQueryParameterNames()) {
                                bundle2.putString(next, parse.getQueryParameter(next));
                            }
                            ((Bundle) pair.second).putLong("_cc", (a3 - 1) * 3600000);
                            Object obj = pair.first;
                            if (obj == null) {
                                str = "app";
                            } else {
                                str = (String) obj;
                            }
                            C0389s0.k(r02);
                            r02.t(str, "_cmp", (Bundle) pair.second);
                        }
                        cVar.s((String) null);
                    }
                    C0389s0.j(h0Var);
                    h0Var.f8603y.b(0);
                    return;
                }
                return;
            case 2:
                R0 r03 = this.f8213b;
                r03.m();
                C0389s0 s0Var2 = (C0389s0) r03.f2148b;
                C0357h0 h0Var2 = s0Var2.f8736e;
                C0389s0.j(h0Var2);
                boolean a7 = h0Var2.f8600u.a();
                Y y9 = s0Var2.f8737f;
                if (!a7) {
                    C0357h0 h0Var3 = s0Var2.f8736e;
                    C0389s0.j(h0Var3);
                    C0354g0 g0Var = h0Var3.f8601v;
                    long a9 = g0Var.a();
                    g0Var.b(1 + a9);
                    if (a9 >= 5) {
                        C0389s0.l(y9);
                        y9.j.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        h0Var3.f8600u.b(true);
                        return;
                    }
                    if (r03.f8344u == null) {
                        r03.f8344u = new J0(r03, s0Var2, 3);
                    }
                    r03.f8344u.b(0);
                    return;
                }
                C0389s0.l(y9);
                y9.f8427n.a("Deferred Deep Link already retrieved. Not fetching again.");
                return;
            default:
                this.f8213b.I();
                return;
        }
    }

    public I0(R0 r02) {
        this.f8212a = 1;
        Objects.requireNonNull(r02);
        this.f8213b = r02;
    }
}
