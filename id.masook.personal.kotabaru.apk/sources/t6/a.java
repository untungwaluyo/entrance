package T6;

import H7.r;
import V7.l;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import id.masook.masookpersonal.ui.splashscreen.SplashScreenActivity;
import kotlin.jvm.internal.k;

public final /* synthetic */ class a implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5501a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SplashScreenActivity f5502b;

    public /* synthetic */ a(SplashScreenActivity splashScreenActivity, int i6) {
        this.f5501a = i6;
        this.f5502b = splashScreenActivity;
    }

    public final Object invoke(Object obj) {
        r rVar = r.f2055a;
        SplashScreenActivity splashScreenActivity = this.f5502b;
        switch (this.f5501a) {
            case 0:
                Integer num = (Integer) obj;
                int i6 = SplashScreenActivity.f17929H;
                if ((num != null && num.intValue() == -1) || num.intValue() <= 21) {
                    splashScreenActivity.r();
                } else {
                    AlertDialog.Builder builder = new AlertDialog.Builder(splashScreenActivity);
                    builder.setTitle("Update Aplikasi");
                    builder.setMessage("Saat ini tersedia update terbaru aplikasi Masook, silahkan klik OK untuk melakukan update \nTerima kasih.");
                    builder.setPositiveButton(17039370, new B5.a(new a(splashScreenActivity, 2), 0));
                    k.e(builder.show(), "show(...)");
                }
                return rVar;
            case 1:
                String str = (String) obj;
                int i9 = SplashScreenActivity.f17929H;
                Context applicationContext = splashScreenActivity.getApplicationContext();
                k.e(applicationContext, "getApplicationContext(...)");
                k.c(str);
                W6.a.h(applicationContext, str);
                splashScreenActivity.r();
                return rVar;
            default:
                int i10 = SplashScreenActivity.f17929H;
                k.f((DialogInterface) obj, "it");
                try {
                    String packageName = splashScreenActivity.getPackageName();
                    splashScreenActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
                } catch (ActivityNotFoundException e9) {
                    String packageName2 = splashScreenActivity.getPackageName();
                    splashScreenActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName2)));
                    e9.printStackTrace();
                } catch (Throwable th) {
                    splashScreenActivity.finish();
                    throw th;
                }
                splashScreenActivity.finish();
                return rVar;
        }
    }
}
