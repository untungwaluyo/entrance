package com.facetec.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import org.json.JSONObject;

final class bs {

    /* renamed from: r  reason: collision with root package name */
    public static int f10224r;

    /* renamed from: s  reason: collision with root package name */
    public static int f10225s;

    /* renamed from: a  reason: collision with root package name */
    JSONObject f10226a;

    /* renamed from: b  reason: collision with root package name */
    int f10227b;

    /* renamed from: c  reason: collision with root package name */
    boolean f10228c;

    /* renamed from: d  reason: collision with root package name */
    boolean f10229d;

    /* renamed from: e  reason: collision with root package name */
    JSONObject f10230e;

    /* renamed from: f  reason: collision with root package name */
    boolean f10231f;

    /* renamed from: g  reason: collision with root package name */
    boolean f10232g;

    /* renamed from: h  reason: collision with root package name */
    boolean f10233h;

    /* renamed from: i  reason: collision with root package name */
    boolean f10234i;
    boolean j;

    /* renamed from: k  reason: collision with root package name */
    boolean f10235k;

    /* renamed from: l  reason: collision with root package name */
    boolean f10236l;

    /* renamed from: m  reason: collision with root package name */
    boolean f10237m;

    /* renamed from: n  reason: collision with root package name */
    boolean f10238n;

    /* renamed from: o  reason: collision with root package name */
    boolean f10239o;

    /* renamed from: p  reason: collision with root package name */
    boolean f10240p;

    /* renamed from: q  reason: collision with root package name */
    final boolean f10241q;

    /* renamed from: t  reason: collision with root package name */
    private final String f10242t = "enforceNFC";

    public bs(Context context, String str, int i6) {
        boolean z9 = false;
        this.f10229d = false;
        this.f10226a = null;
        this.f10230e = null;
        this.f10227b = 0;
        this.f10228c = false;
        this.f10232g = false;
        this.f10234i = false;
        this.f10231f = false;
        this.f10233h = false;
        this.j = false;
        this.f10239o = false;
        this.f10235k = false;
        this.f10238n = false;
        this.f10236l = false;
        this.f10237m = false;
        this.f10240p = false;
        JSONObject jSONObject = new JSONObject(str);
        JSONObject optJSONObject = jSONObject.optJSONObject("data");
        this.f10226a = optJSONObject;
        if (optJSONObject != null) {
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("flags");
            this.f10230e = optJSONObject2;
            if (optJSONObject2 != null) {
                this.f10227b = optJSONObject2.optInt("nextStep");
                this.f10228c = this.f10230e.optBoolean("isPassport", false);
                this.f10241q = this.f10230e.optBoolean("useNFCCompatMode", false);
                this.f10232g = jSONObject.optBoolean("success");
                JSONObject optJSONObject3 = this.f10226a.optJSONObject("resultsFlags");
                if (optJSONObject3 != null) {
                    this.f10234i = optJSONObject3.optBoolean("matchedHighlyEnough");
                    this.f10231f = optJSONObject3.optBoolean("wasFullID");
                    this.f10233h = optJSONObject3.optBoolean("idTypeNotSupported");
                    this.j = optJSONObject3.optBoolean("overzoomedDocument");
                    this.f10235k = optJSONObject3.optBoolean("retryDueToBarcode");
                    this.f10236l = optJSONObject3.optBoolean("wasLikelyRealID");
                    this.f10237m = optJSONObject3.optBoolean("userScannedFront");
                    SharedPreferences.Editor edit = bh.j(context).edit();
                    if (!FaceTecSDK.f9398a.f9359g.disableAdditionalReviewScreen) {
                        this.f10239o = optJSONObject3.optBoolean("additionalReviewRequired");
                    }
                    this.f10229d = optJSONObject3.optBoolean("enforceNFC");
                    boolean optBoolean = optJSONObject3.optBoolean("unexpectedMediaEncounteredAtLeastOnce");
                    this.f10238n = optBoolean;
                    edit.putBoolean(as.aa, optBoolean);
                    edit.apply();
                }
                this.f10240p = (i6 == 1 || i6 == 2) ? true : z9;
                return;
            }
            throw new Exception();
        }
        throw new Exception();
    }

    public static int e() {
        int i6 = f10225s;
        int i9 = i6 % 6889712;
        f10225s = i6 + 1;
        if (i9 != 0) {
            return f10224r;
        }
        int myPid = Process.myPid();
        f10224r = myPid;
        return myPid;
    }
}
