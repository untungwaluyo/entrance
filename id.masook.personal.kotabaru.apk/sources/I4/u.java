package I4;

import O2.a;
import android.content.Context;
import android.content.SharedPreferences;
import f3.C0929f;

public final /* synthetic */ class u implements C0929f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f2676a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f2677b;

    public /* synthetic */ u(Context context, boolean z9) {
        this.f2676a = context;
        this.f2677b = z9;
    }

    public final void i(Object obj) {
        Void voidR = (Void) obj;
        SharedPreferences.Editor edit = a.f(this.f2676a).edit();
        edit.putBoolean("proxy_retention", this.f2677b);
        edit.apply();
    }
}
