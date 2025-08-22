package M5;

import android.content.Context;
import android.content.SharedPreferences;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f4123a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4124b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4125c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f4126d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f4127e;

    public a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("masookPreferensiPengguna", 0);
        this.f4123a = sharedPreferences;
        sharedPreferences.edit();
        this.f4124b = sharedPreferences.getBoolean("isAlarmEnabled", false);
        this.f4125c = sharedPreferences.getBoolean("isAlarmScreenOn", false);
        this.f4126d = sharedPreferences.getBoolean("isAlarmVibrate", false);
        this.f4127e = sharedPreferences.getBoolean("isAlarmUseSound", false);
    }
}
