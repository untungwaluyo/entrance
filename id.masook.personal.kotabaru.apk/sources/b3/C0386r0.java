package b3;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: b3.r0  reason: case insensitive filesystem */
public final /* synthetic */ class C0386r0 implements T0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0389s0 f8716a;

    public /* synthetic */ C0386r0(C0389s0 s0Var) {
        this.f8716a = s0Var;
    }

    public void a(String str, Bundle bundle) {
        String str2;
        C0389s0 s0Var = this.f8716a;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        if (!s0Var.b()) {
            if (bundle.isEmpty()) {
                str2 = null;
            } else {
                if (true == str.isEmpty()) {
                    str = "auto";
                }
                Uri.Builder builder = new Uri.Builder();
                builder.path(str);
                for (String next : bundle.keySet()) {
                    builder.appendQueryParameter(next, bundle.getString(next));
                }
                str2 = builder.build().toString();
            }
            if (!TextUtils.isEmpty(str2)) {
                C0357h0 h0Var = s0Var.f8736e;
                C0389s0.j(h0Var);
                h0Var.x.s(str2);
                s0Var.f8741k.getClass();
                h0Var.f8603y.b(System.currentTimeMillis());
            }
        }
    }

    public boolean b() {
        if (!d()) {
            return false;
        }
        C0389s0 s0Var = this.f8716a;
        s0Var.f8741k.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C0357h0 h0Var = s0Var.f8736e;
        C0389s0.j(h0Var);
        if (currentTimeMillis - h0Var.f8603y.a() > s0Var.f8735d.t((String) null, H.f8176k0)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(int r19, java.io.IOException r20, byte[] r21) {
        /*
            r18 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            java.lang.String r3 = "timestamp"
            java.lang.String r4 = "gad_source"
            java.lang.String r5 = "gbraid"
            java.lang.String r6 = "gclid"
            java.lang.String r7 = "deeplink"
            java.lang.String r8 = ""
            r9 = r18
            b3.s0 r10 = r9.f8716a
            b3.Y r11 = r10.f8737f
            r12 = 200(0xc8, float:2.8E-43)
            if (r0 == r12) goto L_0x0029
            r12 = 204(0xcc, float:2.86E-43)
            if (r0 == r12) goto L_0x0029
            r12 = 304(0x130, float:4.26E-43)
            if (r0 != r12) goto L_0x0025
            goto L_0x002a
        L_0x0025:
            r12 = r0
        L_0x0026:
            r3 = r11
            goto L_0x015b
        L_0x0029:
            r12 = r0
        L_0x002a:
            if (r1 != 0) goto L_0x0026
            b3.h0 r0 = r10.f8736e
            b3.C0389s0.j(r0)
            b3.f0 r0 = r0.f8600u
            r1 = 1
            r0.b(r1)
            if (r2 == 0) goto L_0x003c
            int r0 = r2.length
            if (r0 != 0) goto L_0x003f
        L_0x003c:
            r3 = r11
            goto L_0x0150
        L_0x003f:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x005f }
            r1.<init>(r0)     // Catch:{ JSONException -> 0x005f }
            java.lang.String r0 = r1.optString(r7, r8)     // Catch:{ JSONException -> 0x005f }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ JSONException -> 0x005f }
            if (r2 == 0) goto L_0x0063
            b3.C0389s0.l(r11)     // Catch:{ JSONException -> 0x005f }
            b3.W r0 = r11.f8427n     // Catch:{ JSONException -> 0x005f }
            java.lang.String r1 = "Deferred Deep Link is empty."
            r0.a(r1)     // Catch:{ JSONException -> 0x005f }
            goto L_0x0169
        L_0x005f:
            r0 = move-exception
            r3 = r11
            goto L_0x0145
        L_0x0063:
            java.lang.String r2 = r1.optString(r6, r8)     // Catch:{ JSONException -> 0x005f }
            java.lang.String r12 = r1.optString(r5, r8)     // Catch:{ JSONException -> 0x005f }
            java.lang.String r8 = r1.optString(r4, r8)     // Catch:{ JSONException -> 0x005f }
            r13 = 0
            double r13 = r1.optDouble(r3, r13)     // Catch:{ JSONException -> 0x005f }
            android.os.Bundle r1 = new android.os.Bundle     // Catch:{ JSONException -> 0x005f }
            r1.<init>()     // Catch:{ JSONException -> 0x005f }
            b3.P1 r15 = r10.f8740i     // Catch:{ JSONException -> 0x005f }
            b3.C0389s0.j(r15)     // Catch:{ JSONException -> 0x005f }
            java.lang.Object r15 = r15.f2148b
            b3.s0 r15 = (b3.C0389s0) r15
            boolean r16 = android.text.TextUtils.isEmpty(r0)     // Catch:{ JSONException -> 0x005f }
            if (r16 == 0) goto L_0x008d
            r16 = r11
            goto L_0x0137
        L_0x008d:
            android.content.Context r9 = r15.f8732a     // Catch:{ JSONException -> 0x005f }
            r16 = r11
            android.content.pm.PackageManager r11 = r9.getPackageManager()     // Catch:{ JSONException -> 0x00bd }
            r19 = r15
            android.content.Intent r15 = new android.content.Intent     // Catch:{ JSONException -> 0x00bd }
            r17 = r3
            java.lang.String r3 = "android.intent.action.VIEW"
            r20 = r13
            android.net.Uri r13 = android.net.Uri.parse(r0)     // Catch:{ JSONException -> 0x00bd }
            r15.<init>(r3, r13)     // Catch:{ JSONException -> 0x00bd }
            r3 = 0
            java.util.List r11 = r11.queryIntentActivities(r15, r3)     // Catch:{ JSONException -> 0x00bd }
            if (r11 == 0) goto L_0x0137
            boolean r11 = r11.isEmpty()     // Catch:{ JSONException -> 0x00bd }
            if (r11 != 0) goto L_0x0137
            boolean r11 = android.text.TextUtils.isEmpty(r12)     // Catch:{ JSONException -> 0x00bd }
            if (r11 != 0) goto L_0x00c2
            r1.putString(r5, r12)     // Catch:{ JSONException -> 0x00bd }
            goto L_0x00c2
        L_0x00bd:
            r0 = move-exception
            r3 = r16
            goto L_0x0145
        L_0x00c2:
            boolean r5 = android.text.TextUtils.isEmpty(r8)     // Catch:{ JSONException -> 0x00bd }
            if (r5 != 0) goto L_0x00cb
            r1.putString(r4, r8)     // Catch:{ JSONException -> 0x00bd }
        L_0x00cb:
            r1.putString(r6, r2)     // Catch:{ JSONException -> 0x00bd }
            java.lang.String r2 = "_cis"
            java.lang.String r4 = "ddp"
            r1.putString(r2, r4)     // Catch:{ JSONException -> 0x00bd }
            b3.R0 r2 = r10.f8743m     // Catch:{ JSONException -> 0x00bd }
            java.lang.String r4 = "auto"
            java.lang.String r5 = "_cmp"
            r2.t(r4, r5, r1)     // Catch:{ JSONException -> 0x00bd }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ JSONException -> 0x00bd }
            if (r1 == 0) goto L_0x00e6
            goto L_0x0169
        L_0x00e6:
            java.lang.String r1 = "google.analytics.deferred.deeplink.prefs"
            android.content.SharedPreferences r1 = r9.getSharedPreferences(r1, r3)     // Catch:{ RuntimeException -> 0x0127 }
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch:{ RuntimeException -> 0x0127 }
            r1.putString(r7, r0)     // Catch:{ RuntimeException -> 0x0127 }
            long r2 = java.lang.Double.doubleToRawLongBits(r20)     // Catch:{ RuntimeException -> 0x0127 }
            r0 = r17
            r1.putLong(r0, r2)     // Catch:{ RuntimeException -> 0x0127 }
            boolean r0 = r1.commit()     // Catch:{ RuntimeException -> 0x0127 }
            if (r0 == 0) goto L_0x0169
            android.content.Intent r0 = new android.content.Intent     // Catch:{ JSONException -> 0x00bd }
            java.lang.String r1 = "android.google.analytics.action.DEEPLINK_ACTION"
            r0.<init>(r1)     // Catch:{ JSONException -> 0x00bd }
            r15 = r19
            android.content.Context r1 = r15.f8732a     // Catch:{ JSONException -> 0x00bd }
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch:{ JSONException -> 0x00bd }
            r3 = 34
            if (r2 >= r3) goto L_0x0117
            r1.sendBroadcast(r0)     // Catch:{ JSONException -> 0x00bd }
            goto L_0x0169
        L_0x0117:
            android.app.BroadcastOptions r2 = android.app.BroadcastOptions.makeBasic()     // Catch:{ JSONException -> 0x00bd }
            android.app.BroadcastOptions r2 = r2.setShareIdentityEnabled(true)     // Catch:{ JSONException -> 0x00bd }
            android.os.Bundle r2 = r2.toBundle()     // Catch:{ JSONException -> 0x00bd }
            r1.sendBroadcast(r0, (java.lang.String) null, r2)     // Catch:{ JSONException -> 0x00bd }
            goto L_0x0169
        L_0x0127:
            r0 = move-exception
            r15 = r19
            b3.Y r1 = r15.f8737f     // Catch:{ JSONException -> 0x00bd }
            b3.C0389s0.l(r1)     // Catch:{ JSONException -> 0x00bd }
            b3.W r1 = r1.f8421g     // Catch:{ JSONException -> 0x00bd }
            java.lang.String r2 = "Failed to persist Deferred Deep Link. exception"
            r1.b(r0, r2)     // Catch:{ JSONException -> 0x00bd }
            goto L_0x0169
        L_0x0137:
            b3.C0389s0.l(r16)     // Catch:{ JSONException -> 0x00bd }
            r3 = r16
            b3.W r1 = r3.j     // Catch:{ JSONException -> 0x0144 }
            java.lang.String r4 = "Deferred Deep Link validation failed. gclid, gbraid, deep link"
            r1.d(r4, r2, r12, r0)     // Catch:{ JSONException -> 0x0144 }
            goto L_0x0169
        L_0x0144:
            r0 = move-exception
        L_0x0145:
            b3.C0389s0.l(r3)
            java.lang.String r1 = "Failed to parse the Deferred Deep Link response. exception"
            b3.W r2 = r3.f8421g
            r2.b(r0, r1)
            goto L_0x0169
        L_0x0150:
            b3.C0389s0.l(r3)
            java.lang.String r0 = "Deferred Deep Link response empty."
            b3.W r1 = r3.f8427n
            r1.a(r0)
            goto L_0x0169
        L_0x015b:
            b3.C0389s0.l(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            b3.W r2 = r3.j
            java.lang.String r3 = "Network Request for Deferred Deep Link failed. response, exception"
            r2.c(r0, r1, r3)
        L_0x0169:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0386r0.c(int, java.io.IOException, byte[]):void");
    }

    public boolean d() {
        C0357h0 h0Var = this.f8716a.f8736e;
        C0389s0.j(h0Var);
        if (h0Var.f8603y.a() > 0) {
            return true;
        }
        return false;
    }
}
