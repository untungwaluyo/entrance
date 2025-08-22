package j6;

import V7.l;
import id.masook.masookpersonal.ui.MainActivity;

/* renamed from: j6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1296a implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19704a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity f19705b;

    public /* synthetic */ C1296a(MainActivity mainActivity, int i6) {
        this.f19704a = i6;
        this.f19705b = mainActivity;
    }

    /* JADX WARNING: type inference failed for: r3v16, types: [java.lang.Object, com.facetec.sdk.FaceTecSDK$InitializeCallback] */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0221, code lost:
        if (r11.f17640J != false) goto L_0x0226;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r25) {
        /*
            r24 = this;
            r1 = r24
            java.lang.String r0 = "now"
            r2 = 2
            java.lang.String r3 = "getString(...)"
            java.lang.String r4 = "appUpdateManager"
            r5 = 3
            java.lang.String r6 = ""
            java.lang.String r7 = "getApplicationContext(...)"
            java.lang.String r8 = "it"
            r9 = 0
            H7.r r10 = H7.r.f2055a
            id.masook.masookpersonal.ui.MainActivity r11 = r1.f19705b
            int r12 = r1.f19704a
            switch(r12) {
                case 0: goto L_0x0273;
                case 1: goto L_0x0266;
                case 2: goto L_0x0259;
                case 3: goto L_0x0219;
                case 4: goto L_0x01f2;
                case 5: goto L_0x0186;
                case 6: goto L_0x0173;
                case 7: goto L_0x0144;
                case 8: goto L_0x0123;
                case 9: goto L_0x00fb;
                case 10: goto L_0x00dc;
                case 11: goto L_0x00c9;
                case 12: goto L_0x0094;
                case 13: goto L_0x0076;
                case 14: goto L_0x0069;
                case 15: goto L_0x0058;
                case 16: goto L_0x0041;
                default: goto L_0x001a;
            }
        L_0x001a:
            r0 = r25
            java.lang.String r0 = (java.lang.String) r0
            int r0 = id.masook.masookpersonal.ui.MainActivity.f17631U
            M5.b r0 = r11.u()
            android.content.SharedPreferences r0 = r0.f4130c
            java.lang.String r2 = "licenseText"
            java.lang.String r0 = r0.getString(r2, r6)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            id.masook.masookpersonal.util.security.Security r2 = id.masook.masookpersonal.util.security.Security.f17954a
            java.lang.String r2 = r2.getFacetecLicenseKeyIdNative()
            j6.c r3 = new j6.c
            r3.<init>()
            java.lang.String r4 = "-----BEGIN PUBLIC KEY-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA5PxZ3DLj+zP6T6HFgzzk\nM77LdzP3fojBoLasw7EfzvLMnJNUlyRb5m8e5QyyJxI+wRjsALHvFgLzGwxM8ehz\nDqqBZed+f4w33GgQXFZOS4AOvyPbALgCYoLehigLAbbCNTkeY5RDcmmSI/sbp+s6\nmAiAKKvCdIqe17bltZ/rfEoL3gPKEfLXeN549LTj3XBp0hvG4loQ6eC1E1tRzSkf\nGJD4GIVvR+j12gXAaftj3ahfYxioBH7F7HQxzmWkwDyn3bqU54eaiB7f0ftsPpWM\nceUaqkL2DZUvgN0efEJjnWy5y1/Gkq5GGWCROI9XG/SwXJ30BbVUehTbVcD70+ZF\n8QIDAQAB\n-----END PUBLIC KEY-----"
            com.facetec.sdk.FaceTecSDK.initializeInProductionMode(r11, r0, r2, r4, r3)
            return r10
        L_0x0041:
            r0 = r25
            O3.a r0 = (O3.a) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            int r2 = r0.f4482a
            if (r2 != r5) goto L_0x0057
            O3.e r2 = r11.f17648S
            if (r2 == 0) goto L_0x0053
            O3.e.b(r0, r11)
            goto L_0x0057
        L_0x0053:
            kotlin.jvm.internal.k.m(r4)
            throw r9
        L_0x0057:
            return r10
        L_0x0058:
            r0 = r25
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            kotlin.jvm.internal.k.f(r0, r8)
            M5.b r0 = r11.u()
            r0.m()
            return r10
        L_0x0069:
            r0 = r25
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            kotlin.jvm.internal.k.f(r0, r8)
            r11.finish()
            return r10
        L_0x0076:
            r0 = r25
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            kotlin.jvm.internal.k.f(r0, r8)
            f.g r0 = r11.f17647R
            if (r0 == 0) goto L_0x008e
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "android.settings.DATE_SETTINGS"
            r2.<init>(r3)
            r0.V(r2)
            return r10
        L_0x008e:
            java.lang.String r0 = "resultLauncher"
            kotlin.jvm.internal.k.m(r0)
            throw r9
        L_0x0094:
            r0 = r25
            B5.c r0 = (B5.c) r0
            int r4 = id.masook.masookpersonal.ui.MainActivity.f17631U
            java.lang.String r4 = "$this$alert"
            kotlin.jvm.internal.k.f(r0, r4)
            r4 = 2131821319(0x7f110307, float:1.9275378E38)
            java.lang.String r4 = r11.getString(r4)
            kotlin.jvm.internal.k.e(r4, r3)
            j6.a r5 = new j6.a
            r5.<init>(r11, r2)
            r0.c(r4, r5)
            r2 = 2131821280(0x7f1102e0, float:1.9275299E38)
            java.lang.String r2 = r11.getString(r2)
            kotlin.jvm.internal.k.e(r2, r3)
            S6.e r3 = new S6.e
            r4 = 16
            r3.<init>(r4)
            r0.a(r2, r3)
            r0.d()
            return r10
        L_0x00c9:
            r0 = r25
            L5.f r0 = (L5.f) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            if (r0 == 0) goto L_0x00db
            android.content.Context r2 = r11.getApplicationContext()
            kotlin.jvm.internal.k.e(r2, r7)
            a.C0252a.A(r2, r0)
        L_0x00db:
            return r10
        L_0x00dc:
            r0 = r25
            L5.f r0 = (L5.f) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            if (r0 == 0) goto L_0x00ef
            android.content.Context r2 = r11.getApplicationContext()
            kotlin.jvm.internal.k.e(r2, r7)
            a.C0252a.A(r2, r0)
            goto L_0x00fa
        L_0x00ef:
            H7.j r0 = r11.f17636F
            java.lang.Object r0 = r0.getValue()
            P6.l r0 = (P6.l) r0
            r0.f()
        L_0x00fa:
            return r10
        L_0x00fb:
            r0 = r25
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            kotlin.jvm.internal.k.c(r0)
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x0122
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x011e }
        L_0x010e:
            boolean r2 = r0.hasNext()     // Catch:{ Exception -> 0x011e }
            if (r2 == 0) goto L_0x0122
            java.lang.Object r2 = r0.next()     // Catch:{ Exception -> 0x011e }
            id.masook.masookpersonal.data.remote.models.HistoryPresensi r2 = (id.masook.masookpersonal.data.remote.models.HistoryPresensi) r2     // Catch:{ Exception -> 0x011e }
            r11.C(r2)     // Catch:{ Exception -> 0x011e }
            goto L_0x010e
        L_0x011e:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0122:
            return r10
        L_0x0123:
            r0 = r25
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0143
            android.content.Context r0 = r11.getApplicationContext()
            kotlin.jvm.internal.k.e(r0, r7)
            r2 = 2131821251(0x7f1102c3, float:1.927524E38)
            java.lang.String r2 = r11.getString(r2)
            kotlin.jvm.internal.k.e(r2, r3)
            W6.a.j(r0, r2)
        L_0x0143:
            return r10
        L_0x0144:
            r0 = r25
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            if (r0 != 0) goto L_0x014d
            goto L_0x015c
        L_0x014d:
            int r2 = r0.intValue()
            r3 = 470(0x1d6, float:6.59E-43)
            if (r2 != r3) goto L_0x015c
            M5.b r2 = r11.u()
            r2.m()
        L_0x015c:
            if (r0 != 0) goto L_0x015f
            goto L_0x0172
        L_0x015f:
            int r0 = r0.intValue()
            r2 = 200(0xc8, float:2.8E-43)
            if (r0 != r2) goto L_0x0172
            y1.e r0 = U8.a.f5785a
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.getClass()
            y1.C1868e.g(r2)
        L_0x0172:
            return r10
        L_0x0173:
            r0 = r25
            java.lang.String r0 = (java.lang.String) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            kotlin.jvm.internal.k.c(r0)
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x0185
            W6.a.g(r11, r0)
        L_0x0185:
            return r10
        L_0x0186:
            r0 = r25
            L5.f r0 = (L5.f) r0
            r11.Q = r0
            M5.b r0 = r11.u()
            L5.f r2 = r11.Q
            if (r2 == 0) goto L_0x019c
            java.lang.String r3 = r2.f3745d
            if (r3 != 0) goto L_0x0199
            goto L_0x019c
        L_0x0199:
            r19 = r3
            goto L_0x019e
        L_0x019c:
            r19 = r6
        L_0x019e:
            if (r2 == 0) goto L_0x01aa
            java.lang.Long r2 = r2.f3743b
            if (r2 == 0) goto L_0x01aa
            long r2 = r2.longValue()
        L_0x01a8:
            r13 = r2
            goto L_0x01ad
        L_0x01aa:
            r2 = 0
            goto L_0x01a8
        L_0x01ad:
            N5.e r2 = new N5.e
            r22 = 0
            r23 = 0
            java.lang.String r15 = "00:00:00"
            java.lang.String r16 = "00:00:00"
            java.lang.String r17 = "00:00:00"
            java.lang.String r18 = "00:00:00"
            r20 = 0
            r21 = 0
            r12 = r2
            r12.<init>(r13, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r0.r(r2)
            M5.b r0 = r11.u()
            id.masook.masookpersonal.data.remote.models.User r0 = r0.i()
            if (r0 == 0) goto L_0x01f1
            java.lang.Integer r0 = r0.getUserId()
            if (r0 == 0) goto L_0x01f1
            int r0 = r0.intValue()
            H7.j r2 = r11.f17637G
            java.lang.Object r2 = r2.getValue()
            I6.y r2 = (I6.y) r2
            r2.getClass()
            x0.a r3 = androidx.lifecycle.Q.g(r2)
            I6.v r4 = new I6.v
            r4.<init>(r2, r0, r9)
            f8.C0966w.q(r3, r9, r9, r4, r5)
        L_0x01f1:
            return r10
        L_0x01f2:
            r2 = r25
            id.masook.masookpersonal.data.remote.responses.DataResponse r2 = (id.masook.masookpersonal.data.remote.responses.DataResponse) r2
            int r3 = id.masook.masookpersonal.ui.MainActivity.f17631U
            java.util.ArrayList r3 = r2.getJadwal()
            if (r3 == 0) goto L_0x0215
            n6.r r4 = r11.s()
            java.lang.String r5 = r11.f17639I
            kotlin.jvm.internal.k.e(r5, r0)
            java.lang.Integer r0 = r2.isJadwalDisable()
            kotlin.jvm.internal.k.c(r0)
            int r0 = r0.intValue()
            r4.h(r5, r0, r3)
        L_0x0215:
            r11.D()
            return r10
        L_0x0219:
            r2 = r25
            L5.f r2 = (L5.f) r2
            if (r2 == 0) goto L_0x0224
            boolean r2 = r11.f17640J
            if (r2 == 0) goto L_0x0258
            goto L_0x0226
        L_0x0224:
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
        L_0x0226:
            n6.r r2 = r11.s()
            M5.b r3 = r11.u()
            id.masook.masookpersonal.data.remote.models.Organisasi r3 = r3.h()
            if (r3 == 0) goto L_0x0239
            java.lang.String r3 = r3.getOrganisasiKode()
            goto L_0x023a
        L_0x0239:
            r3 = r9
        L_0x023a:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = r11.f17639I
            kotlin.jvm.internal.k.e(r4, r0)
            M5.b r0 = r11.u()
            id.masook.masookpersonal.data.remote.models.User r0 = r0.i()
            if (r0 == 0) goto L_0x0251
            java.lang.Integer r9 = r0.getUserId()
        L_0x0251:
            java.lang.String r0 = java.lang.String.valueOf(r9)
            r2.e(r3, r4, r0)
        L_0x0258:
            return r10
        L_0x0259:
            r0 = r25
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            kotlin.jvm.internal.k.f(r0, r8)
            r11.finish()
            return r10
        L_0x0266:
            r0 = r25
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            int r2 = id.masook.masookpersonal.ui.MainActivity.f17631U
            r0.getClass()
            r11.getClass()
            return r10
        L_0x0273:
            r0 = r25
            O3.a r0 = (O3.a) r0
            int r3 = id.masook.masookpersonal.ui.MainActivity.f17631U
            int r3 = r0.f4482a
            if (r3 != r2) goto L_0x0294
            O3.k.a()
            android.app.PendingIntent r2 = r0.f4483b
            if (r2 == 0) goto L_0x0285
            goto L_0x0286
        L_0x0285:
            r2 = r9
        L_0x0286:
            if (r2 == 0) goto L_0x0294
            O3.e r2 = r11.f17648S
            if (r2 == 0) goto L_0x0290
            O3.e.b(r0, r11)
            goto L_0x0294
        L_0x0290:
            kotlin.jvm.internal.k.m(r4)
            throw r9
        L_0x0294:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: j6.C1296a.invoke(java.lang.Object):java.lang.Object");
    }
}
