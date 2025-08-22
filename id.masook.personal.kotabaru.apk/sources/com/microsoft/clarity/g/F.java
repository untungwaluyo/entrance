package com.microsoft.clarity.g;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.k;

public final class F {

    /* renamed from: a  reason: collision with root package name */
    public final Long f14742a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f14743b;

    /* renamed from: c  reason: collision with root package name */
    public final String f14744c = "NETWORK_USAGE_TRACKING_SIZE";

    /* renamed from: d  reason: collision with root package name */
    public final String f14745d = "NETWORK_USAGE_TRACKING_DATE";

    /* renamed from: e  reason: collision with root package name */
    public final SharedPreferences.Editor f14746e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f14747f;

    public F(Context context, Long l5) {
        k.f(context, "context");
        this.f14742a = l5;
        SharedPreferences sharedPreferences = context.getSharedPreferences("CLARITY_SHARED_PREFERENCES", 0);
        this.f14743b = sharedPreferences;
        this.f14746e = sharedPreferences.edit();
        this.f14747f = new Object();
    }

    public final void a(long j) {
        synchronized (this.f14747f) {
            try {
                Locale locale = Locale.UK;
                String format = DateFormat.getDateInstance(3, locale).format(new Date());
                k.e(format, "getDateInstance(DateForm…Locale.UK).format(Date())");
                if (!k.a(this.f14743b.getString(this.f14745d, ""), format)) {
                    this.f14746e.putString(this.f14745d, format).putLong(this.f14744c, j);
                } else {
                    SharedPreferences.Editor editor = this.f14746e;
                    String str = this.f14744c;
                    String string = this.f14743b.getString(this.f14745d, "");
                    String format2 = DateFormat.getDateInstance(3, locale).format(new Date());
                    k.e(format2, "getDateInstance(DateForm…Locale.UK).format(Date())");
                    boolean a3 = k.a(string, format2);
                    long j5 = 0;
                    if (a3) {
                        j5 = this.f14743b.getLong(this.f14744c, 0);
                    }
                    editor.putLong(str, j + j5);
                }
                this.f14746e.apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
