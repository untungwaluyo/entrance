package M5;

import H7.g;
import N5.e;
import S4.n;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import d8.l;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import id.masook.masookpersonal.data.remote.models.cuti.DataPostAjukanCuti;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import id.masook.masookpersonal.ui.splashscreen.SplashScreenActivity;
import java.util.HashMap;
import kotlin.jvm.internal.k;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4128a;

    /* renamed from: b  reason: collision with root package name */
    public final c f4129b;

    /* renamed from: c  reason: collision with root package name */
    public final SharedPreferences f4130c;

    /* renamed from: d  reason: collision with root package name */
    public final SharedPreferences.Editor f4131d;

    /* renamed from: e  reason: collision with root package name */
    public int f4132e;

    public b(Context context, c cVar) {
        k.f(context, "_context");
        k.f(cVar, "tokenHolder");
        this.f4128a = context;
        this.f4129b = cVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("masookPLocalStorage", 0);
        this.f4130c = sharedPreferences;
        this.f4131d = sharedPreferences.edit();
        this.f4132e = sharedPreferences.getInt("retryCount", 1);
    }

    public final void a() {
        if (!l()) {
            SharedPreferences.Editor editor = this.f4131d;
            editor.clear();
            editor.commit();
            SharedPreferences.Editor editor2 = this.f4129b.f4134b;
            editor2.clear();
            editor2.commit();
            Context context = this.f4128a;
            Intent f9 = V3.b.f(context, SplashScreenActivity.class, new g[0]);
            f9.addFlags(32768);
            f9.addFlags(268435456);
            context.startActivity(f9);
        }
    }

    public final DataDetailCuti b() {
        String string = this.f4130c.getString("DetailCutiUser", (String) null);
        if (string == null || l.N(string)) {
            return null;
        }
        return (DataDetailCuti) new n().b(DataDetailCuti.class, string);
    }

    public final N5.b c() {
        String string = this.f4130c.getString("SuccesAjukan", (String) null);
        if (string == null || l.N(string)) {
            return null;
        }
        return (N5.b) new n().b(N5.b.class, string);
    }

    public final e d() {
        String string = this.f4130c.getString("TampilStatAbsenUser", (String) null);
        if (string == null || l.N(string)) {
            return null;
        }
        return (e) new n().b(e.class, string);
    }

    public final DataPostAjukanCuti e() {
        String string = this.f4130c.getString("SuccesAjukan", (String) null);
        if (string == null || l.N(string)) {
            return null;
        }
        return (DataPostAjukanCuti) new n().b(DataPostAjukanCuti.class, string);
    }

    public final HashMap f() {
        String string = this.f4130c.getString("filterRiwayatCuti", (String) null);
        if (string == null || l.N(string)) {
            return new HashMap();
        }
        Object b9 = new n().b(new HashMap().getClass(), string);
        k.c(b9);
        return (HashMap) b9;
    }

    public final L5.g g() {
        String string = this.f4130c.getString("kuesionerData", (String) null);
        if (string == null || l.N(string)) {
            return null;
        }
        return (L5.g) new n().b(L5.g.class, string);
    }

    public final Organisasi h() {
        return (Organisasi) new n().b(Organisasi.class, this.f4130c.getString("organisasi", (String) null));
    }

    public final User i() {
        return (User) new n().b(User.class, this.f4130c.getString("user", (String) null));
    }

    public final String j() {
        return String.valueOf(this.f4130c.getString("userAvatar", ""));
    }

    public final void k() {
        int i6 = this.f4132e;
        if (i6 == 3) {
            this.f4132e = 1;
        } else {
            this.f4132e = i6 + 1;
        }
        SharedPreferences.Editor edit = this.f4130c.edit();
        edit.putInt("retryCount", this.f4132e);
        edit.apply();
    }

    public final boolean l() {
        return this.f4130c.getBoolean("isLoggedIn", false);
    }

    public final void m() {
        SharedPreferences.Editor editor = this.f4131d;
        editor.clear();
        editor.commit();
        SharedPreferences.Editor editor2 = this.f4129b.f4134b;
        editor2.clear();
        editor2.commit();
        Context context = this.f4128a;
        Intent f9 = V3.b.f(context, LoginActivity.class, new g[0]);
        f9.addFlags(32768);
        f9.addFlags(268435456);
        context.startActivity(f9);
    }

    public final void n(String str) {
        this.f4131d.putString("TampilKuesionerDialog", str).apply();
    }

    public final void o() {
        SharedPreferences.Editor edit = this.f4130c.edit();
        edit.putInt("retryCount", 0);
        edit.apply();
    }

    public final int p() {
        return this.f4130c.getInt("retryCount", 1);
    }

    public final void q(N5.b bVar) {
        SharedPreferences.Editor edit = this.f4130c.edit();
        edit.putString("SuccesAjukan", new n().f(bVar));
        edit.apply();
    }

    public final void r(e eVar) {
        SharedPreferences.Editor edit = this.f4130c.edit();
        edit.putString("TampilStatAbsenUser", new n().f(eVar));
        edit.apply();
    }

    public final void s(HashMap hashMap) {
        SharedPreferences.Editor edit = this.f4130c.edit();
        edit.putString("filterRiwayatCuti", new n().f(hashMap));
        edit.apply();
    }

    public final void t(boolean z9) {
        SharedPreferences.Editor edit = this.f4130c.edit();
        edit.putBoolean("keystoreStatus", z9);
        edit.apply();
    }

    public final void u(L5.g gVar) {
        String str;
        SharedPreferences.Editor edit = this.f4130c.edit();
        if (gVar != null) {
            str = new n().f(gVar);
        } else {
            str = "";
        }
        edit.putString("kuesionerData", str);
        edit.apply();
    }

    public final void v(String str) {
        SharedPreferences.Editor edit = this.f4130c.edit();
        edit.putString("kuesionerReffSource", str);
        edit.apply();
    }
}
