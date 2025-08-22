package I;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f2117a;

    /* renamed from: b  reason: collision with root package name */
    public IconCompat f2118b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2119c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2120d = true;

    /* renamed from: e  reason: collision with root package name */
    public final int f2121e;

    /* renamed from: f  reason: collision with root package name */
    public final CharSequence f2122f;

    /* renamed from: g  reason: collision with root package name */
    public final PendingIntent f2123g;

    public r(String str, PendingIntent pendingIntent) {
        IconCompat b9 = IconCompat.b(2131165431);
        Bundle bundle = new Bundle();
        this.f2118b = b9;
        if (b9.e() == 2) {
            this.f2121e = b9.d();
        }
        this.f2122f = x.b(str);
        this.f2123g = pendingIntent;
        this.f2117a = bundle;
        this.f2119c = true;
        this.f2120d = true;
    }
}
