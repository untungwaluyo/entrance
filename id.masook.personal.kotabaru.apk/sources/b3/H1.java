package b3;

import android.net.Uri;
import android.text.TextUtils;

public final class H1 extends B1 {
    public static final boolean p(String str) {
        String str2 = (String) H.f8194t.a((Object) null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String trim : str2.split(",")) {
            if (str.equalsIgnoreCase(trim.trim())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008e, code lost:
        if (java.lang.Math.abs(r5.hashCode() % 100) < r8.E().p()) goto L_0x0092;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final b3.G1 n(java.lang.String r14) {
        /*
            r13 = this;
            b3.K1 r0 = r13.f8030c
            b3.o r1 = r0.f8238c
            b3.K1.S(r1)
            b3.d0 r1 = r1.q0(r14)
            b3.X0 r2 = b3.X0.GOOGLE_ANALYTICS
            r3 = 0
            if (r1 == 0) goto L_0x01db
            boolean r4 = r1.y()
            if (r4 != 0) goto L_0x0018
            goto L_0x01db
        L_0x0018:
            com.google.android.gms.internal.measurement.q1 r4 = com.google.android.gms.internal.measurement.C0603r1.q()
            r4.b()
            com.google.android.gms.internal.measurement.h2 r5 = r4.f13543b
            com.google.android.gms.internal.measurement.r1 r5 = (com.google.android.gms.internal.measurement.C0603r1) r5
            r6 = 2
            r5.v(r6)
            int r5 = r1.t()
            int r5 = android.support.v4.media.session.h.d(r5)
            if (r5 == 0) goto L_0x01d3
            r4.h(r5)
            java.lang.String r5 = r1.E()
            b3.l0 r7 = r0.f8236a
            b3.K1.S(r7)
            com.google.android.gms.internal.measurement.G0 r8 = r7.y(r14)
            r9 = 3
            if (r8 != 0) goto L_0x0046
            goto L_0x01b5
        L_0x0046:
            b3.o r0 = r0.f8238c
            b3.K1.S(r0)
            b3.d0 r0 = r0.q0(r14)
            if (r0 == 0) goto L_0x01b5
            boolean r10 = r8.D()
            r11 = 100
            java.lang.Object r12 = r13.f2148b
            b3.s0 r12 = (b3.C0389s0) r12
            if (r10 == 0) goto L_0x0067
            com.google.android.gms.internal.measurement.L0 r10 = r8.E()
            int r10 = r10.p()
            if (r10 == r11) goto L_0x0092
        L_0x0067:
            b3.P1 r10 = r12.f8740i
            b3.C0389s0.j(r10)
            java.lang.String r0 = r0.C()
            boolean r0 = r10.N(r14, r0)
            if (r0 == 0) goto L_0x0077
            goto L_0x0092
        L_0x0077:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L_0x01b5
            int r0 = r5.hashCode()
            int r0 = r0 % r11
            int r0 = java.lang.Math.abs(r0)
            com.google.android.gms.internal.measurement.L0 r5 = r8.E()
            int r5 = r5.p()
            if (r0 < r5) goto L_0x0092
            goto L_0x01b5
        L_0x0092:
            java.lang.String r0 = r1.D()
            r4.b()
            com.google.android.gms.internal.measurement.h2 r5 = r4.f13543b
            com.google.android.gms.internal.measurement.r1 r5 = (com.google.android.gms.internal.measurement.C0603r1) r5
            r5.v(r6)
            b3.K1.S(r7)
            java.lang.String r5 = r1.D()
            com.google.android.gms.internal.measurement.G0 r5 = r7.y(r5)
            if (r5 == 0) goto L_0x0187
            boolean r7 = r5.D()
            if (r7 != 0) goto L_0x00b5
            goto L_0x0187
        L_0x00b5:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r8 = r1.C()
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L_0x00cd
            java.lang.String r8 = r1.C()
            java.lang.String r10 = "x-gtm-server-preview"
            r7.put(r10, r8)
        L_0x00cd:
            com.google.android.gms.internal.measurement.L0 r8 = r5.E()
            java.lang.String r8 = r8.q()
            int r10 = r1.t()
            int r10 = android.support.v4.media.session.h.d(r10)
            if (r10 == 0) goto L_0x00e5
            if (r10 == r6) goto L_0x00e5
            r4.h(r10)
            goto L_0x0100
        L_0x00e5:
            java.lang.String r10 = r1.D()
            boolean r10 = p(r10)
            if (r10 == 0) goto L_0x00f5
            r9 = 11
            r4.h(r9)
            goto L_0x0100
        L_0x00f5:
            boolean r10 = android.text.TextUtils.isEmpty(r8)
            if (r10 == 0) goto L_0x0160
            r9 = 12
            r4.h(r9)
        L_0x0100:
            com.google.android.gms.internal.measurement.L0 r9 = r5.E()
            r9.getClass()
            com.google.android.gms.internal.measurement.L0 r5 = r5.E()
            r5.getClass()
            r12.getClass()
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            b3.Y r9 = r12.f8737f
            if (r5 != 0) goto L_0x0146
            b3.C0389s0.l(r9)
            java.lang.String r1 = "[sgtm] Eligible for local service direct upload. appId"
            b3.W r3 = r9.f8428o
            r3.b(r0, r1)
            r4.b()
            com.google.android.gms.internal.measurement.h2 r0 = r4.f13543b
            com.google.android.gms.internal.measurement.r1 r0 = (com.google.android.gms.internal.measurement.C0603r1) r0
            r1 = 5
            r0.v(r1)
            r4.b()
            com.google.android.gms.internal.measurement.h2 r0 = r4.f13543b
            com.google.android.gms.internal.measurement.r1 r0 = (com.google.android.gms.internal.measurement.C0603r1) r0
            r0.w(r6)
            b3.G1 r3 = new b3.G1
            b3.X0 r0 = b3.X0.SGTM
            com.google.android.gms.internal.measurement.h2 r1 = r4.e()
            com.google.android.gms.internal.measurement.r1 r1 = (com.google.android.gms.internal.measurement.C0603r1) r1
            r3.<init>(r8, r7, r0, r1)
            goto L_0x019e
        L_0x0146:
            r4.b()
            com.google.android.gms.internal.measurement.h2 r0 = r4.f13543b
            com.google.android.gms.internal.measurement.r1 r0 = (com.google.android.gms.internal.measurement.C0603r1) r0
            r5 = 6
            r0.w(r5)
            b3.C0389s0.l(r9)
            java.lang.String r0 = r1.D()
            java.lang.String r1 = "[sgtm] Local service, missing sgtm_server_url"
            b3.W r5 = r9.f8428o
            r5.b(r0, r1)
            goto L_0x019e
        L_0x0160:
            b3.Y r1 = r12.f8737f
            b3.C0389s0.l(r1)
            java.lang.String r3 = "[sgtm] Eligible for client side upload. appId"
            b3.W r1 = r1.f8428o
            r1.b(r0, r3)
            r4.b()
            com.google.android.gms.internal.measurement.h2 r0 = r4.f13543b
            com.google.android.gms.internal.measurement.r1 r0 = (com.google.android.gms.internal.measurement.C0603r1) r0
            r0.v(r9)
            r4.h(r6)
            b3.G1 r3 = new b3.G1
            b3.X0 r0 = b3.X0.SGTM_CLIENT
            com.google.android.gms.internal.measurement.h2 r1 = r4.e()
            com.google.android.gms.internal.measurement.r1 r1 = (com.google.android.gms.internal.measurement.C0603r1) r1
            r3.<init>(r8, r7, r0, r1)
            goto L_0x019e
        L_0x0187:
            b3.Y r1 = r12.f8737f
            b3.C0389s0.l(r1)
            java.lang.String r5 = "[sgtm] Missing sgtm_setting in remote config. appId"
            b3.W r1 = r1.f8428o
            r1.b(r0, r5)
            r4.b()
            com.google.android.gms.internal.measurement.h2 r0 = r4.f13543b
            com.google.android.gms.internal.measurement.r1 r0 = (com.google.android.gms.internal.measurement.C0603r1) r0
            r1 = 4
            r0.w(r1)
        L_0x019e:
            if (r3 == 0) goto L_0x01a1
            return r3
        L_0x01a1:
            b3.G1 r0 = new b3.G1
            java.lang.String r14 = r13.o(r14)
            java.util.Map r1 = java.util.Collections.emptyMap()
            com.google.android.gms.internal.measurement.h2 r3 = r4.e()
            com.google.android.gms.internal.measurement.r1 r3 = (com.google.android.gms.internal.measurement.C0603r1) r3
            r0.<init>(r14, r1, r2, r3)
            return r0
        L_0x01b5:
            r4.b()
            com.google.android.gms.internal.measurement.h2 r0 = r4.f13543b
            com.google.android.gms.internal.measurement.r1 r0 = (com.google.android.gms.internal.measurement.C0603r1) r0
            r0.w(r9)
            b3.G1 r0 = new b3.G1
            java.lang.String r14 = r13.o(r14)
            java.util.Map r1 = java.util.Collections.emptyMap()
            com.google.android.gms.internal.measurement.h2 r3 = r4.e()
            com.google.android.gms.internal.measurement.r1 r3 = (com.google.android.gms.internal.measurement.C0603r1) r3
            r0.<init>(r14, r1, r2, r3)
            return r0
        L_0x01d3:
            java.lang.NullPointerException r14 = new java.lang.NullPointerException
            java.lang.String r0 = "null reference"
            r14.<init>(r0)
            throw r14
        L_0x01db:
            b3.G1 r0 = new b3.G1
            java.lang.String r14 = r13.o(r14)
            java.util.Map r1 = java.util.Collections.emptyMap()
            r0.<init>(r14, r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.H1.n(java.lang.String):b3.G1");
    }

    public final String o(String str) {
        C0369l0 l0Var = this.f8030c.f8236a;
        K1.S(l0Var);
        String z9 = l0Var.z(str);
        if (TextUtils.isEmpty(z9)) {
            return (String) H.f8190r.a((Object) null);
        }
        Uri parse = Uri.parse((String) H.f8190r.a((Object) null));
        Uri.Builder buildUpon = parse.buildUpon();
        String authority = parse.getAuthority();
        StringBuilder sb = new StringBuilder(String.valueOf(z9).length() + 1 + String.valueOf(authority).length());
        sb.append(z9);
        sb.append(".");
        sb.append(authority);
        buildUpon.authority(sb.toString());
        return buildUpon.build().toString();
    }
}
