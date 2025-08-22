package K6;

import H7.g;
import H7.r;
import I2.C0075g;
import L7.i;
import S4.n;
import V7.l;
import W6.a;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.text.Html;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import f8.C0965v;
import f8.C0966w;
import f8.F;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.personal.kotabaru.R;
import java.util.List;
import kotlin.jvm.internal.k;
import l1.C1393f;
import m8.d;
import m8.e;

public final /* synthetic */ class b implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3582a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f3583b;

    public /* synthetic */ b(f fVar, int i6) {
        this.f3582a = i6;
        this.f3583b = fVar;
    }

    public final Object invoke(Object obj) {
        r rVar = r.f2055a;
        f fVar = this.f3583b;
        switch (this.f3582a) {
            case 0:
                List list = (List) obj;
                try {
                    if (C1393f.v(fVar.P())) {
                        fVar.g0().t(C1393f.m(fVar.P()));
                        k.c(list);
                        if (!list.isEmpty()) {
                            fVar.f3596H0 = list;
                            if (list.size() >= 2) {
                                fVar.i0(fVar.f3596H0);
                            } else {
                                C0075g gVar = fVar.f3592D0;
                                k.c(gVar);
                                String organisasiNama = ((Organisasi) fVar.f3596H0.get(0)).getOrganisasiNama();
                                ((AppCompatTextView) gVar.f2503e).setText(Html.fromHtml("Anda hanya tergabung dalam 1 Organisasi, yaitu <b>" + organisasiNama + "</b>"));
                                C0075g gVar2 = fVar.f3592D0;
                                k.c(gVar2);
                                ((AppCompatButton) gVar2.f2500b).setText("Tutup");
                                fVar.f3597I0 = (Organisasi) fVar.f3596H0.get(0);
                            }
                        } else {
                            Context R4 = fVar.R();
                            String r7 = fVar.r(R.string.organisasiTidakDitemukan);
                            k.e(r7, "getString(...)");
                            Toast.makeText(R4, r7, 1).show();
                        }
                    }
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
                return rVar;
            case 1:
                String str = (String) obj;
                try {
                    if (C1393f.v(fVar.P())) {
                        fVar.g0().t(C1393f.m(fVar.P()));
                        if (str != null) {
                            if (str.length() != 0) {
                                a.g(fVar.R(), str);
                            }
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return rVar;
            case 2:
                User user = (User) obj;
                if (user != null) {
                    Integer isAktif = user.isAktif();
                    if (isAktif != null && isAktif.intValue() == 1) {
                        M5.b g0 = fVar.g0();
                        String f9 = new n().f(user);
                        SharedPreferences.Editor edit = g0.f4130c.edit();
                        edit.putString("user", f9);
                        edit.apply();
                        e eVar = F.f16199a;
                        C0966w.q(C0966w.b(d.f20640c), (i) null, (C0965v) null, new d(fVar, user, (L7.d) null), 3);
                        fVar.Y(V3.b.f(fVar.P(), MainActivity.class, new g[]{new g("internetAvailability", Boolean.valueOf(fVar.Q().getBoolean("isInternetAvailable")))}));
                        FragmentActivity l5 = fVar.l();
                        if (l5 != null) {
                            l5.finish();
                        }
                        Dialog dialog = fVar.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    } else {
                        AlertDialog.Builder builder = new AlertDialog.Builder(fVar.R());
                        builder.setTitle("Peringatan!");
                        builder.setMessage("Akun Anda telah dinonaktifkan. Silakan konfirmasi Admin jika ingin login");
                        builder.setPositiveButton(17039370, new B5.a(new b(fVar, 3), 0));
                        builder.setCancelable(false);
                        k.e(builder.show(), "show(...)");
                    }
                }
                return rVar;
            default:
                k.f((DialogInterface) obj, "it");
                fVar.g0().m();
                return rVar;
        }
    }
}
