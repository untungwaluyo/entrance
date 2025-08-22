package x6;

import U8.a;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.view.MenuInflater;
import android.view.View;
import android.widget.PopupMenu;
import d8.l;
import g6.C0989e;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import v6.o;
import y1.C1868e;

/* renamed from: x6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1844a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24165a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DetailCutiActivity f24166b;

    public /* synthetic */ C1844a(DetailCutiActivity detailCutiActivity, int i6) {
        this.f24165a = i6;
        this.f24166b = detailCutiActivity;
    }

    public final void onClick(View view) {
        String str;
        String str2;
        String str3;
        DetailCutiActivity detailCutiActivity = this.f24166b;
        switch (this.f24165a) {
            case 0:
                int i6 = DetailCutiActivity.f17704R;
                detailCutiActivity.r(5);
                return;
            case 1:
                int i9 = DetailCutiActivity.f17704R;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(detailCutiActivity.f17713J));
                detailCutiActivity.startActivity(intent);
                return;
            case 2:
                int i10 = DetailCutiActivity.f17704R;
                o s3 = detailCutiActivity.s();
                Organisasi h5 = detailCutiActivity.t().h();
                if (h5 != null) {
                    str = h5.getOrganisasiKode();
                } else {
                    str = null;
                }
                String valueOf = String.valueOf(str);
                String str4 = detailCutiActivity.f17709F;
                C0989e eVar = detailCutiActivity.f17708E;
                if (eVar != null) {
                    s3.i(valueOf, str4, "5", l.e0(String.valueOf(eVar.f16562b.getText())).toString());
                    C1868e eVar2 = a.f5785a;
                    C0989e eVar3 = detailCutiActivity.f17708E;
                    if (eVar3 != null) {
                        l.e0(String.valueOf(eVar3.f16562b.getText())).toString();
                        eVar2.getClass();
                        C1868e.j(new Object[0]);
                        return;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            case 3:
                detailCutiActivity.f17715L = true;
                o s9 = detailCutiActivity.s();
                Organisasi h9 = detailCutiActivity.t().h();
                if (h9 != null) {
                    str2 = h9.getOrganisasiKode();
                } else {
                    str2 = null;
                }
                String valueOf2 = String.valueOf(str2);
                String str5 = detailCutiActivity.f17709F;
                C0989e eVar4 = detailCutiActivity.f17708E;
                if (eVar4 != null) {
                    s9.i(valueOf2, str5, "4", l.e0(String.valueOf(eVar4.f16562b.getText())).toString());
                    C1868e eVar5 = a.f5785a;
                    C0989e eVar6 = detailCutiActivity.f17708E;
                    if (eVar6 != null) {
                        l.e0(String.valueOf(eVar6.f16562b.getText())).toString();
                        eVar5.getClass();
                        C1868e.j(new Object[0]);
                        return;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            case 4:
                int i11 = DetailCutiActivity.f17704R;
                o s10 = detailCutiActivity.s();
                Organisasi h10 = detailCutiActivity.t().h();
                if (h10 != null) {
                    str3 = h10.getOrganisasiKode();
                } else {
                    str3 = null;
                }
                String valueOf3 = String.valueOf(str3);
                String str6 = detailCutiActivity.f17709F;
                C0989e eVar7 = detailCutiActivity.f17708E;
                if (eVar7 != null) {
                    s10.i(valueOf3, str6, "6", l.e0(String.valueOf(eVar7.f16562b.getText())).toString());
                    a.f5785a.getClass();
                    C1868e.j(new Object[0]);
                    return;
                }
                k.m("binding");
                throw null;
            case 5:
                Dialog dialog = detailCutiActivity.f17718O;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                } else {
                    k.m("dialogQuestion");
                    throw null;
                }
            case 6:
                int i12 = DetailCutiActivity.f17704R;
                detailCutiActivity.onBackPressed();
                return;
            case 7:
                int i13 = DetailCutiActivity.f17704R;
                k.c(view);
                detailCutiActivity.getClass();
                PopupMenu popupMenu = new PopupMenu(detailCutiActivity, view);
                MenuInflater menuInflater = popupMenu.getMenuInflater();
                String str7 = detailCutiActivity.f17710G;
                if (k.a(str7, "1")) {
                    menuInflater.inflate(R.menu.pop_menu_approv, popupMenu.getMenu());
                    popupMenu.setOnMenuItemClickListener(new b(detailCutiActivity, 0));
                } else if (k.a(str7, "2")) {
                    menuInflater.inflate(R.menu.pop_menu_done_approv, popupMenu.getMenu());
                    popupMenu.setOnMenuItemClickListener(new b(detailCutiActivity, 1));
                } else {
                    a.f5785a.getClass();
                    C1868e.j(new Object[0]);
                    if (detailCutiActivity.f17719P) {
                        menuInflater.inflate(R.menu.pop_menu_cuti_approved, popupMenu.getMenu());
                        popupMenu.setOnMenuItemClickListener(new b(detailCutiActivity, 2));
                    } else {
                        menuInflater.inflate(R.menu.pop_menu_cuti, popupMenu.getMenu());
                        popupMenu.setOnMenuItemClickListener(new b(detailCutiActivity, 3));
                    }
                }
                popupMenu.show();
                return;
            default:
                int i14 = DetailCutiActivity.f17704R;
                detailCutiActivity.r(6);
                return;
        }
    }
}
