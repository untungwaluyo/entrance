package j6;

import H7.g;
import V3.b;
import W6.a;
import android.app.AlertDialog;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import g6.C0997m;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import o6.C1504a;
import o6.C1508e;
import r6.C1678d;

/* renamed from: j6.b  reason: case insensitive filesystem */
public final /* synthetic */ class C1297b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19706a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity f19707b;

    public /* synthetic */ C1297b(MainActivity mainActivity, int i6) {
        this.f19706a = i6;
        this.f19707b = mainActivity;
    }

    public final void onClick(View view) {
        Integer isAktif;
        User i6;
        User i9;
        Integer isFaceVerified;
        Integer isAktif2;
        User i10;
        User i11;
        Integer isFaceVerified2;
        MainActivity mainActivity = this.f19707b;
        switch (this.f19706a) {
            case 0:
                C0997m mVar = mainActivity.f17633C;
                if (mVar == null) {
                    k.m("binding");
                    throw null;
                } else if (mVar.f16644b.getVisibility() == 0) {
                    C0997m mVar2 = mainActivity.f17633C;
                    if (mVar2 != null) {
                        mVar2.f16644b.setVisibility(8);
                        return;
                    } else {
                        k.m("binding");
                        throw null;
                    }
                } else {
                    User i12 = mainActivity.u().i();
                    if (i12 != null && !i12.getPresensiBiometrik()) {
                        a.s(mainActivity, new C1678d());
                    }
                    C0997m mVar3 = mainActivity.f17633C;
                    if (mVar3 != null) {
                        mVar3.f16644b.setVisibility(0);
                        return;
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
            case 1:
                C0997m mVar4 = mainActivity.f17633C;
                if (mVar4 != null) {
                    ((DrawerLayout) mVar4.f16646d).r();
                    return;
                } else {
                    k.m("binding");
                    throw null;
                }
            case 2:
                Class<PresensiRebuildActivity> cls = PresensiRebuildActivity.class;
                if (mainActivity.f17638H) {
                    User i13 = mainActivity.u().i();
                    if (i13 == null || (isAktif2 = i13.isAktif()) == null || isAktif2.intValue() != 1) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(mainActivity);
                        builder.setTitle("Peringatan!");
                        builder.setMessage("Akun Anda telah dinonaktifkan Admin. Silakan konfirmasi kepada Admin, jika Anda ingin presensi");
                        builder.setPositiveButton(17039370, new B5.a(new C1296a(mainActivity, 15), 0));
                        builder.setCancelable(false);
                        k.e(builder.show(), "show(...)");
                        return;
                    } else if (!mainActivity.f17638H || !(((i10 = mainActivity.u().i()) == null || (isFaceVerified2 = i10.isFaceVerified()) == null || isFaceVerified2.intValue() != 1) && (i11 = mainActivity.u().i()) != null && i11.getPresensiBiometrik())) {
                        b.D(mainActivity, cls, new g[]{new g("internetAvailability", Boolean.valueOf(mainActivity.f17638H))});
                        mainActivity.overridePendingTransition(R.anim.slide_up_enter, R.anim.slide_up_exit);
                        return;
                    } else {
                        a.s(mainActivity, new C1504a());
                        return;
                    }
                } else {
                    User i14 = mainActivity.u().i();
                    if (i14 == null || (isAktif = i14.isAktif()) == null || isAktif.intValue() != 1) {
                        AlertDialog.Builder builder2 = new AlertDialog.Builder(mainActivity);
                        builder2.setTitle("Peringatan!");
                        builder2.setMessage("Akun Anda telah dinonaktifkan Admin. Silakan konfirmasi kepada Admin, jika Anda ingin presensi");
                        builder2.setPositiveButton(17039370, new B5.a(new C1296a(mainActivity, 15), 0));
                        builder2.setCancelable(false);
                        k.e(builder2.show(), "show(...)");
                        return;
                    } else if (!mainActivity.f17638H || !(((i6 = mainActivity.u().i()) == null || (isFaceVerified = i6.isFaceVerified()) == null || isFaceVerified.intValue() != 1) && (i9 = mainActivity.u().i()) != null && i9.getPresensiBiometrik())) {
                        b.D(mainActivity, cls, new g[]{new g("internetAvailability", Boolean.valueOf(mainActivity.f17638H))});
                        mainActivity.overridePendingTransition(R.anim.slide_up_enter, R.anim.slide_up_exit);
                        return;
                    } else {
                        a.s(mainActivity, new C1504a());
                        return;
                    }
                }
            default:
                C0997m mVar5 = mainActivity.f17633C;
                if (mVar5 != null) {
                    ((DrawerLayout) mVar5.f16646d).d(false);
                    a.s(mainActivity, new C1508e());
                    return;
                }
                k.m("binding");
                throw null;
        }
    }
}
