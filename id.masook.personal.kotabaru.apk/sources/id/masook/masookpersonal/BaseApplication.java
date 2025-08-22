package id.masook.masookpersonal;

import A0.a;
import A3.d;
import V3.g;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import b3.C0403z;
import com.bumptech.glide.f;
import com.facebook.stetho.Stetho;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.microsoft.clarity.Clarity;
import com.microsoft.clarity.ClarityConfig;
import d8.l;
import h6.C1053h;
import java.io.File;
import kotlin.jvm.internal.k;
import w5.C1829b;
import w5.C1830c;

public final class BaseApplication extends Application implements C1830c {

    /* renamed from: a  reason: collision with root package name */
    public volatile f f17612a;

    /* renamed from: b  reason: collision with root package name */
    public final C1053h f17613b = new C1053h(new C0403z(23), this);

    public final void a() {
        if (this.f17612a == null) {
            synchronized (this) {
                try {
                    if (this.f17612a == null) {
                        this.f17613b.a(this);
                        if (this.f17612a == null) {
                            throw new IllegalStateException("The AndroidInjector returned from applicationInjector() did not inject the DaggerApplication");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final C1829b b() {
        a();
        return this.f17612a;
    }

    public final void c() {
        super.onCreate();
        a();
    }

    public final void onCreate() {
        ApplicationInfo applicationInfo;
        if (!a.f3b) {
            try {
                applicationInfo = getApplicationInfo();
            } catch (RuntimeException unused) {
                applicationInfo = null;
            }
            if (applicationInfo != null) {
                try {
                    a.b(this, new File(applicationInfo.sourceDir), new File(applicationInfo.dataDir));
                } catch (Exception e9) {
                    throw new RuntimeException("MultiDex installation failed (" + e9.getMessage() + ").");
                }
            }
        }
        c();
        g.g(getApplicationContext());
        if (Z3.a.f6645a == null) {
            synchronized (Z3.a.f6646b) {
                if (Z3.a.f6645a == null) {
                    g c9 = g.c();
                    c9.a();
                    Z3.a.f6645a = FirebaseAnalytics.getInstance(c9.f5977a);
                }
            }
        }
        k.c(Z3.a.f6645a);
        if (l.D("kotabaru", "master", false)) {
            Clarity.initialize(getApplicationContext(), new ClarityConfig("n0bx3w4gv1"));
        }
        Stetho.initializeWithDefaults(this);
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = getSystemService("notification");
            k.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            d.l();
            NotificationChannel b9 = d.b();
            b9.setShowBadge(true);
            b9.enableLights(true);
            b9.enableVibration(true);
            b9.setLightColor(-65536);
            b9.setDescription("Alarm pengingat jadwal Masook Personal");
            notificationManager.createNotificationChannel(b9);
            d.l();
            NotificationChannel u9 = d.u();
            u9.setShowBadge(true);
            u9.enableLights(true);
            u9.enableVibration(true);
            u9.setLightColor(-16776961);
            u9.setDescription("Notifikasi Masook Personal");
            notificationManager.createNotificationChannel(u9);
        }
    }
}
