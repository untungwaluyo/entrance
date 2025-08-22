package n6;

import A6.f;
import H7.j;
import I6.x;
import L7.d;
import L7.i;
import M5.b;
import W6.e;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import f8.C0965v;
import f8.C0966w;
import g6.C0986c0;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.joda.time.base.BaseDateTime;
import x5.C1842a;

public final class y extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f20952B0;

    /* renamed from: C0  reason: collision with root package name */
    public C0986c0 f20953C0;

    /* renamed from: D0  reason: collision with root package name */
    public Z f20954D0;

    /* renamed from: E0  reason: collision with root package name */
    public final j f20955E0 = new j(new f(this, 19));

    /* renamed from: F0  reason: collision with root package name */
    public User f20956F0;

    /* JADX WARNING: type inference failed for: r8v14, types: [android.os.Parcelable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View C(android.view.LayoutInflater r8, android.view.ViewGroup r9) {
        /*
            r7 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.k.f(r8, r0)
            int r0 = g6.C0986c0.f16547D
            r0 = 2131427448(0x7f0b0078, float:1.8476513E38)
            r1 = 0
            d0.g r8 = d0.C0829c.b(r8, r0, r9, r1)
            g6.c0 r8 = (g6.C0986c0) r8
            android.os.Bundle r9 = r7.f23095g
            r0 = 0
            if (r9 == 0) goto L_0x001f
            java.lang.String r2 = "user"
            android.os.Parcelable r9 = r9.getParcelable(r2)
            id.masook.masookpersonal.data.remote.models.User r9 = (id.masook.masookpersonal.data.remote.models.User) r9
            goto L_0x0020
        L_0x001f:
            r9 = r0
        L_0x0020:
            r2 = r8
            g6.d0 r2 = (g6.C0988d0) r2
            r2.f16549B = r9
            monitor-enter(r2)
            long r3 = r2.f16560E     // Catch:{ all -> 0x0095 }
            r5 = 1
            long r3 = r3 | r5
            r2.f16560E = r3     // Catch:{ all -> 0x0095 }
            monitor-exit(r2)     // Catch:{ all -> 0x0095 }
            r2.o()
            r2.D()
            M5.b r9 = r7.f20952B0
            if (r9 == 0) goto L_0x008f
            r8.G(r9)
            r8.E(r7)
            r7.f20953C0 = r8
            android.app.Dialog r8 = r7.v0
            if (r8 == 0) goto L_0x004e
            android.view.Window r8 = r8.getWindow()
            if (r8 == 0) goto L_0x004e
            r9 = 1
            r8.requestFeature(r9)
        L_0x004e:
            android.app.Dialog r8 = r7.v0
            if (r8 == 0) goto L_0x0055
            r8.setCanceledOnTouchOutside(r1)
        L_0x0055:
            android.app.Dialog r8 = r7.v0
            if (r8 == 0) goto L_0x0067
            android.view.Window r8 = r8.getWindow()
            if (r8 == 0) goto L_0x0067
            android.graphics.drawable.ColorDrawable r9 = new android.graphics.drawable.ColorDrawable
            r9.<init>(r1)
            r8.setBackgroundDrawable(r9)
        L_0x0067:
            android.os.Bundle r8 = r7.f23095g
            if (r8 == 0) goto L_0x0074
            java.lang.String r9 = "user"
            android.os.Parcelable r8 = r8.getParcelable(r9)
            r0 = r8
            id.masook.masookpersonal.data.remote.models.User r0 = (id.masook.masookpersonal.data.remote.models.User) r0
        L_0x0074:
            r7.f20956F0 = r0
            android.os.Bundle r8 = r7.f23095g
            if (r8 == 0) goto L_0x0082
            java.lang.String r9 = "jadwal"
            android.os.Parcelable r8 = r8.getParcelable(r9)
            L5.f r8 = (L5.f) r8
        L_0x0082:
            g6.c0 r8 = r7.f20953C0
            kotlin.jvm.internal.k.c(r8)
            android.view.View r8 = r8.f15545i
            java.lang.String r9 = "getRoot(...)"
            kotlin.jvm.internal.k.e(r8, r9)
            return r8
        L_0x008f:
            java.lang.String r8 = "sessionManager"
            kotlin.jvm.internal.k.m(r8)
            throw r0
        L_0x0095:
            r8 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0095 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: n6.y.C(android.view.LayoutInflater, android.view.ViewGroup):android.view.View");
    }

    public final void E() {
        super.E();
        g0().f2788d.j(s());
        g0().f2795l.j(s());
        g0().f2796m.j(s());
        g0().f2797n.j(s());
        this.f20953C0 = null;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                b bVar = this.f20952B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    Dialog dialog = this.v0;
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setLayout(-1, -2);
                        return;
                    }
                    return;
                }
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void M(View view, Bundle bundle) {
        Integer num;
        Integer num2;
        k.f(view, "view");
        C0986c0 c0Var = this.f20953C0;
        k.c(c0Var);
        c0Var.f16553v.setOnClickListener(new w(this, 0));
        BaseDateTime baseDateTime = new BaseDateTime((Object) e.d((String) null, "Asia/Jakarta"));
        User user = this.f20956F0;
        if (!(user == null || user.getUserId() == null)) {
            I6.y g0 = g0();
            b bVar = this.f20952B0;
            if (bVar != null) {
                User i6 = bVar.i();
                if (i6 != null) {
                    num = i6.getUserId();
                } else {
                    num = null;
                }
                String valueOf = String.valueOf(num);
                b bVar2 = this.f20952B0;
                if (bVar2 != null) {
                    Organisasi h5 = bVar2.h();
                    if (h5 != null) {
                        num2 = h5.getOrganisasiId();
                    } else {
                        num2 = null;
                    }
                    String valueOf2 = String.valueOf(num2);
                    String g5 = baseDateTime.g("yyyy-MM-dd");
                    k.e(g5, "toString(...)");
                    g0.getClass();
                    C0966w.q(Q.g(g0), (i) null, (C0965v) null, new x(g0, valueOf, valueOf2, g5, (d) null), 3);
                } else {
                    k.m("sessionManager");
                    throw null;
                }
            } else {
                k.m("sessionManager");
                throw null;
            }
        }
        g0().f2788d.d(s(), new A6.i(new x(this, 0), 25));
        g0().f2796m.d(s(), new A6.i(new x(this, 1), 25));
        g0().f2795l.d(s(), new A6.i(new x(this, 2), 25));
        g0().f2797n.d(s(), new A6.i(new x(this, 3), 25));
        C0986c0 c0Var2 = this.f20953C0;
        k.c(c0Var2);
        c0Var2.f16551t.setOnClickListener(new w(this, 1));
    }

    public final I6.y g0() {
        return (I6.y) this.f20955E0.getValue();
    }
}
