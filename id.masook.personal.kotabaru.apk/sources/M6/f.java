package M6;

import B5.a;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import g6.C1002s;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import u6.C1777c;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4142a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PresensiRebuildActivity f4143b;

    public /* synthetic */ f(PresensiRebuildActivity presensiRebuildActivity, int i6) {
        this.f4142a = i6;
        this.f4143b = presensiRebuildActivity;
    }

    public final void onClick(View view) {
        User i6;
        User i9;
        Integer isAktif;
        PresensiRebuildActivity presensiRebuildActivity = this.f4143b;
        switch (this.f4142a) {
            case 0:
                Class<C1777c> cls = C1777c.class;
                if (!presensiRebuildActivity.f17837L) {
                    User i10 = presensiRebuildActivity.x().i();
                    if (i10 == null || (isAktif = i10.isAktif()) == null || isAktif.intValue() != 1) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(presensiRebuildActivity);
                        builder.setTitle("Peringatan!");
                        builder.setMessage("Akun Anda telah dinonaktifkan Admin. Silakan konfirmasi kepada Admin, jika Anda ingin presensi");
                        builder.setPositiveButton(17039370, new a(new d(presensiRebuildActivity, 6), 0));
                        builder.setCancelable(false);
                        k.e(builder.show(), "show(...)");
                        return;
                    }
                    User i11 = presensiRebuildActivity.x().i();
                    if (i11 != null && i11.getOpsiTipePresensi()) {
                        User i12 = presensiRebuildActivity.x().i();
                        if (i12 == null || !i12.getPresensiBiometrik()) {
                            String valueOf = String.valueOf(presensiRebuildActivity.t().f6268a);
                            String valueOf2 = String.valueOf(presensiRebuildActivity.t().f6269b);
                            k.f(valueOf, "latitude");
                            k.f(valueOf2, "longitude");
                            C1777c cVar = new C1777c();
                            Bundle bundle = new Bundle();
                            bundle.putString("pilihTipePresensiRef", "metodePresensiNonBiometrik");
                            bundle.putString("latitude", valueOf);
                            bundle.putString("longitude", valueOf2);
                            cVar.V(bundle);
                            cVar.f0(presensiRebuildActivity.n(), cls.getSimpleName());
                            return;
                        }
                        String valueOf3 = String.valueOf(presensiRebuildActivity.t().f6268a);
                        String valueOf4 = String.valueOf(presensiRebuildActivity.t().f6269b);
                        k.f(valueOf3, "latitude");
                        k.f(valueOf4, "longitude");
                        C1777c cVar2 = new C1777c();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("pilihTipePresensiRef", "metodePresensiSwafoto");
                        bundle2.putString("latitude", valueOf3);
                        bundle2.putString("longitude", valueOf4);
                        cVar2.V(bundle2);
                        cVar2.f0(presensiRebuildActivity.n(), cls.getSimpleName());
                        return;
                    }
                    return;
                }
                User i13 = presensiRebuildActivity.x().i();
                if (i13 == null || !i13.getPresensiBiometrik() || (i9 = presensiRebuildActivity.x().i()) == null || !i9.getOpsiTipePresensi()) {
                    User i14 = presensiRebuildActivity.x().i();
                    if (i14 != null && !i14.getPresensiBiometrik() && (i6 = presensiRebuildActivity.x().i()) != null && i6.getOpsiTipePresensi()) {
                        String valueOf5 = String.valueOf(presensiRebuildActivity.t().f6268a);
                        String valueOf6 = String.valueOf(presensiRebuildActivity.t().f6269b);
                        k.f(valueOf5, "latitude");
                        k.f(valueOf6, "longitude");
                        C1777c cVar3 = new C1777c();
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("pilihTipePresensiRef", "metodePresensiNonBiometrik");
                        bundle3.putString("latitude", valueOf5);
                        bundle3.putString("longitude", valueOf6);
                        cVar3.V(bundle3);
                        cVar3.f0(presensiRebuildActivity.n(), cls.getSimpleName());
                        return;
                    }
                    return;
                }
                String valueOf7 = String.valueOf(presensiRebuildActivity.t().f6268a);
                String valueOf8 = String.valueOf(presensiRebuildActivity.t().f6269b);
                k.f(valueOf7, "latitude");
                k.f(valueOf8, "longitude");
                C1777c cVar4 = new C1777c();
                Bundle bundle4 = new Bundle();
                bundle4.putString("pilihTipePresensiRef", "metodePresensiBiometrik");
                bundle4.putString("latitude", valueOf7);
                bundle4.putString("longitude", valueOf8);
                cVar4.V(bundle4);
                cVar4.f0(presensiRebuildActivity.n(), cls.getSimpleName());
                return;
            case 1:
                int i15 = PresensiRebuildActivity.f17826Z;
                presensiRebuildActivity.finish();
                presensiRebuildActivity.overridePendingTransition(R.anim.slide_down_enter, R.anim.slide_down_exit);
                return;
            case 2:
                int i16 = PresensiRebuildActivity.f17826Z;
                try {
                    C1002s sVar = presensiRebuildActivity.f17828C;
                    if (sVar != null) {
                        sVar.f16731i.setVisibility(0);
                        presensiRebuildActivity.t().b(presensiRebuildActivity);
                        presensiRebuildActivity.B();
                        return;
                    }
                    k.m("binding");
                    throw null;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            case 3:
                int i17 = PresensiRebuildActivity.f17826Z;
                presensiRebuildActivity.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                Dialog dialog = presensiRebuildActivity.f17835J;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                } else {
                    k.m("dialogGps");
                    throw null;
                }
            case 4:
                Dialog dialog2 = presensiRebuildActivity.f17835J;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                } else {
                    k.m("dialogGps");
                    throw null;
                }
            case 5:
                int i18 = PresensiRebuildActivity.f17826Z;
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", presensiRebuildActivity.getPackageName(), (String) null));
                presensiRebuildActivity.startActivity(intent);
                return;
            default:
                Dialog dialog3 = presensiRebuildActivity.f17835J;
                if (dialog3 != null) {
                    dialog3.dismiss();
                    presensiRebuildActivity.finish();
                    return;
                }
                k.m("dialogGps");
                throw null;
        }
    }
}
