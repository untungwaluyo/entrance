package M5;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.k;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f4133a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences.Editor f4134b;

    public c(Context context) {
        k.f(context, "_context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("masookPTokenHolder", 0);
        this.f4133a = sharedPreferences;
        this.f4134b = sharedPreferences.edit();
    }

    public final String a() {
        return this.f4133a.getString("access_token", "");
    }

    public final void b(String str, String str2, String str3, String str4) {
        SharedPreferences.Editor editor = this.f4134b;
        editor.putString("token_type", str);
        editor.putString("expires_in", str2);
        editor.putString("access_token", str3);
        editor.putString("refresh_token", str4);
        editor.putString("fcm_token", str4);
        editor.commit();
    }
}
