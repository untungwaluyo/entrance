package com.facetec.sdk;

import android.os.Process;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

final class ad {

    /* renamed from: a  reason: collision with root package name */
    public static int f9581a;
    public static int j;

    /* renamed from: b  reason: collision with root package name */
    int f9582b = -1;

    /* renamed from: c  reason: collision with root package name */
    int f9583c = -1;

    /* renamed from: d  reason: collision with root package name */
    byte[] f9584d = new byte[0];

    /* renamed from: e  reason: collision with root package name */
    int f9585e = -1;

    /* renamed from: f  reason: collision with root package name */
    private long f9586f = new Date().getTime();

    public static int c() {
        int i6 = f9581a;
        int i9 = i6 % 6753705;
        f9581a = i6 + 1;
        if (i9 != 0) {
            return j;
        }
        int myTid = Process.myTid();
        j = myTid;
        return myTid;
    }

    public final JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("i", this.f9585e);
            jSONObject.put("sid", this.f9582b);
            jSONObject.put("ct", this.f9586f);
            jSONObject.put("h", this.f9583c);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
