package n6;

import L5.g;
import android.app.Dialog;
import android.content.Intent;
import android.view.View;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import java.util.ArrayList;

/* renamed from: n6.d  reason: case insensitive filesystem */
public final /* synthetic */ class C1451d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20854a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1454g f20855b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f20856c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Dialog f20857d;

    public /* synthetic */ C1451d(C1454g gVar, Dialog dialog, ArrayList arrayList) {
        this.f20855b = gVar;
        this.f20857d = dialog;
        this.f20856c = arrayList;
    }

    public final void onClick(View view) {
        switch (this.f20854a) {
            case 0:
                C1454g gVar = this.f20855b;
                gVar.f20876r0++;
                this.f20857d.dismiss();
                gVar.k0(this.f20856c);
                return;
            default:
                C1454g gVar2 = this.f20855b;
                gVar2.g0().v("dialogListKuesionerComponent");
                gVar2.g0().u((g) this.f20856c.get(gVar2.f20876r0));
                gVar2.Y(new Intent(gVar2.P(), WebviewActivity.class));
                this.f20857d.dismiss();
                return;
        }
    }

    public /* synthetic */ C1451d(C1454g gVar, ArrayList arrayList, Dialog dialog) {
        this.f20855b = gVar;
        this.f20856c = arrayList;
        this.f20857d = dialog;
    }
}
