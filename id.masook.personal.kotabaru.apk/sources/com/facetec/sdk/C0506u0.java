package com.facetec.sdk;

import com.facetec.sdk.bf;
import org.json.JSONObject;

/* renamed from: com.facetec.sdk.u0  reason: case insensitive filesystem */
public final /* synthetic */ class C0506u0 implements bf.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bf f13075a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f13076b;

    public /* synthetic */ C0506u0(bf bfVar, JSONObject jSONObject) {
        this.f13075a = bfVar;
        this.f13076b = jSONObject;
    }

    public final byte[] getIdScanBytes(String str) {
        return this.f13075a.a(this.f13076b, str);
    }
}
