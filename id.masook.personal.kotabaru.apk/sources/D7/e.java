package d7;

import I4.w;
import U8.a;
import com.facetec.sdk.FaceTecCustomization;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.json.JSONException;
import org.json.JSONObject;
import y1.C1868e;

public final class e extends C1393f {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f15764c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w f15765d;

    public /* synthetic */ e(w wVar, int i6) {
        this.f15764c = i6;
        this.f15765d = wVar;
    }

    public final void B(JSONObject jSONObject) {
        C0856c cVar = C0856c.INTERNAL_UNSUCCESS;
        C0856c cVar2 = C0856c.COMPLETED_SUCCESSFULLY;
        w wVar = this.f15765d;
        switch (this.f15764c) {
            case 0:
                wVar.getClass();
                FaceTecCustomization.overrideResultScreenSuccessMessage = "Autentikasi Wajah Berhasil";
                try {
                    boolean has = jSONObject.has("status");
                    d dVar = (d) wVar.f2684c;
                    if (has) {
                        if (jSONObject.getBoolean("status")) {
                            dVar.getClass();
                            dVar.f15762e = cVar2;
                            dVar.f15763f = jSONObject.toString();
                            FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = (FaceTecFaceScanResultCallback) wVar.f2686e;
                            k.c(faceTecFaceScanResultCallback);
                            faceTecFaceScanResultCallback.succeed();
                            wVar.f2686e = null;
                            return;
                        }
                    }
                    if (!jSONObject.has("status") || jSONObject.getBoolean("status")) {
                        if (!jSONObject.has("meta") || jSONObject.getJSONObject("meta").getInt("code") == 200 || !jSONObject.getJSONObject("meta").has("message")) {
                            dVar.getClass();
                            dVar.f15762e = cVar;
                        } else {
                            C0856c cVar3 = C0856c.CHECK_LATEST_FACETEC_API_RESPONSE_STRING;
                            dVar.getClass();
                            dVar.f15762e = cVar3;
                            dVar.f15763f = jSONObject.getJSONObject("meta").getString("message");
                        }
                        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback2 = (FaceTecFaceScanResultCallback) wVar.f2686e;
                        k.c(faceTecFaceScanResultCallback2);
                        faceTecFaceScanResultCallback2.cancel();
                        wVar.f2686e = null;
                        return;
                    }
                    C0856c cVar4 = C0856c.AUTHENTICATE_FAILED;
                    dVar.getClass();
                    dVar.f15762e = cVar4;
                    dVar.f15763f = jSONObject.toString();
                    FaceTecFaceScanResultCallback faceTecFaceScanResultCallback3 = (FaceTecFaceScanResultCallback) wVar.f2686e;
                    k.c(faceTecFaceScanResultCallback3);
                    faceTecFaceScanResultCallback3.cancel();
                    wVar.f2686e = null;
                    return;
                } catch (JSONException e9) {
                    e9.printStackTrace();
                    a.f5785a.getClass();
                    C1868e.g("Error while parsing JSON result.");
                    FaceTecFaceScanResultCallback faceTecFaceScanResultCallback4 = (FaceTecFaceScanResultCallback) wVar.f2686e;
                    k.c(faceTecFaceScanResultCallback4);
                    faceTecFaceScanResultCallback4.cancel();
                    wVar.f2686e = null;
                    return;
                }
            default:
                wVar.getClass();
                FaceTecCustomization.overrideResultScreenSuccessMessage = "Proses Enrollment berhasil";
                try {
                    boolean has2 = jSONObject.has("status");
                    d dVar2 = (d) wVar.f2684c;
                    if (has2) {
                        if (jSONObject.getBoolean("status")) {
                            dVar2.getClass();
                            dVar2.f15762e = cVar2;
                            dVar2.f15763f = jSONObject.toString();
                            FaceTecFaceScanResultCallback faceTecFaceScanResultCallback5 = (FaceTecFaceScanResultCallback) wVar.f2686e;
                            k.c(faceTecFaceScanResultCallback5);
                            faceTecFaceScanResultCallback5.succeed();
                            wVar.f2686e = null;
                            return;
                        }
                    }
                    if (!jSONObject.has("status") || jSONObject.getBoolean("status")) {
                        dVar2.getClass();
                        dVar2.f15762e = cVar;
                        C1868e eVar = a.f5785a;
                        Object[] objArr = {jSONObject.getJSONObject("data").toString()};
                        eVar.getClass();
                        C1868e.j(objArr);
                        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback6 = (FaceTecFaceScanResultCallback) wVar.f2686e;
                        k.c(faceTecFaceScanResultCallback6);
                        faceTecFaceScanResultCallback6.cancel();
                    } else {
                        C0856c cVar5 = C0856c.ENROLL_FAILED;
                        dVar2.getClass();
                        dVar2.f15762e = cVar5;
                        dVar2.f15763f = jSONObject.toString();
                        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback7 = (FaceTecFaceScanResultCallback) wVar.f2686e;
                        k.c(faceTecFaceScanResultCallback7);
                        faceTecFaceScanResultCallback7.cancel();
                    }
                    wVar.f2686e = null;
                    return;
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    a.f5785a.getClass();
                    C1868e.g("Error while parsing JSON result.");
                    FaceTecFaceScanResultCallback faceTecFaceScanResultCallback8 = (FaceTecFaceScanResultCallback) wVar.f2686e;
                    k.c(faceTecFaceScanResultCallback8);
                    faceTecFaceScanResultCallback8.cancel();
                    wVar.f2686e = null;
                    return;
                }
        }
    }
}
