package d7;

import I4.w;
import U8.a;
import android.content.Context;
import android.content.Intent;
import b3.C;
import com.facetec.sdk.FaceTecFaceScanProcessor;
import com.facetec.sdk.FaceTecSessionActivity;
import k4.u0;
import kotlin.jvm.internal.k;
import q8.C1619C;
import y1.C1868e;

public final class d {

    /* renamed from: g  reason: collision with root package name */
    public static final C f15756g = new C(20);

    /* renamed from: h  reason: collision with root package name */
    public static C1619C f15757h;

    /* renamed from: a  reason: collision with root package name */
    public final u0 f15758a;

    /* renamed from: b  reason: collision with root package name */
    public final String f15759b;

    /* renamed from: c  reason: collision with root package name */
    public final String f15760c;

    /* renamed from: d  reason: collision with root package name */
    public final C0854a f15761d;

    /* renamed from: e  reason: collision with root package name */
    public C0856c f15762e = C0856c.NEVER_STARTED;

    /* renamed from: f  reason: collision with root package name */
    public String f15763f;

    public d(u0 u0Var, Context context, String str, String str2, String str3, C0854a aVar, String str4, String str5) {
        k.f(u0Var, "zoomManagedSessionCallback");
        k.f(str2, "deviceLicenseKeyIdentifier");
        k.f(str3, "zoomServerBaseURL");
        this.f15758a = u0Var;
        this.f15761d = aVar;
        this.f15759b = str2;
        this.f15760c = str3;
        w wVar = new w(this, String.valueOf(str4), String.valueOf(str5));
        a.f5785a.getClass();
        C1868e.g(new Object[0]);
        FaceTecSessionActivity.createAndLaunchSession(context, (FaceTecFaceScanProcessor) wVar, str);
    }

    public final void a(Intent intent, int i6) {
        C0855b bVar = C0855b.UNSUCCESS_CHECK_SUBCODE;
        u0 u0Var = this.f15758a;
        if (i6 != -1) {
            try {
                this.f15762e = C0856c.INTERNAL_UNSUCCESS;
                u0Var.r(bVar);
            } catch (Exception e9) {
                e9.printStackTrace();
                return;
            }
        }
        if (intent != null) {
            FaceTecSessionActivity.getSessionResultFromActivityResult(intent);
        }
        if (intent != null) {
            FaceTecSessionActivity.getIDScanResultFromActivityResult(intent);
        }
        C1868e eVar = a.f5785a;
        this.f15762e.name();
        eVar.getClass();
        C1868e.g(new Object[0]);
        if (this.f15762e == C0856c.COMPLETED_SUCCESSFULLY) {
            u0Var.r(C0855b.SUCCESS);
        } else {
            u0Var.r(bVar);
            throw new Exception("Sesi proses scan gagal.");
        }
    }
}
