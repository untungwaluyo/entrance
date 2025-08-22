package c7;

import H7.g;
import H7.r;
import V7.l;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v4.media.session.i;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import kotlin.jvm.internal.k;

public final /* synthetic */ class b implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9174a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f9175b;

    public /* synthetic */ b(Activity activity, int i6) {
        this.f9174a = i6;
        this.f9175b = activity;
    }

    public final Object invoke(Object obj) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        switch (this.f9174a) {
            case 0:
                k.f(dialogInterface, "it");
                Activity activity = this.f9175b;
                k.f(activity, "context");
                SharedPreferences.Editor edit = activity.getSharedPreferences("masookPTokenHolder", 0).edit();
                SharedPreferences sharedPreferences = activity.getSharedPreferences("masookPLocalStorage", 0);
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                sharedPreferences.getInt("retryCount", 1);
                edit2.clear();
                edit2.commit();
                edit.clear();
                edit.commit();
                Intent f9 = V3.b.f(activity, LoginActivity.class, new g[0]);
                f9.addFlags(32768);
                f9.addFlags(268435456);
                activity.startActivity(f9);
                activity.finishAffinity();
                return r.f2055a;
            default:
                k.f(dialogInterface, "it");
                i.e(this.f9175b, "https://bantuan.masook.id/masook/user-masook-mobile2019/ch05/5-listing-alert.html");
                return r.f2055a;
        }
    }
}
