package I4;

import O2.a;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import f3.C0933j;

public final /* synthetic */ class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f2673a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f2674b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0933j f2675c;

    public /* synthetic */ t(Context context, boolean z9, C0933j jVar) {
        this.f2673a = context;
        this.f2674b = z9;
        this.f2675c = jVar;
    }

    public final void run() {
        boolean z9;
        Context context = this.f2673a;
        C0933j jVar = this.f2675c;
        try {
            if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (!z9) {
                context.getPackageName();
            } else {
                SharedPreferences.Editor edit = a.f(context).edit();
                edit.putBoolean("proxy_notification_initialized", true);
                edit.apply();
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (this.f2674b) {
                    notificationManager.setNotificationDelegate("com.google.android.gms");
                } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                    notificationManager.setNotificationDelegate((String) null);
                }
            }
        } finally {
            jVar.c((Object) null);
        }
    }
}
