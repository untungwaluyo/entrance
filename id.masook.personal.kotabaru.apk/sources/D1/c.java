package D1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.microsoft.clarity.g.A;
import java.util.List;

public final class c extends a {

    /* renamed from: a  reason: collision with root package name */
    public int f608a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Context f609b;

    /* renamed from: c  reason: collision with root package name */
    public A2.c f610c;

    /* renamed from: d  reason: collision with root package name */
    public b f611d;

    public c(Context context) {
        this.f609b = context.getApplicationContext();
    }

    public final void a(A a3) {
        boolean z9;
        ServiceInfo serviceInfo;
        int i6 = this.f608a;
        if (i6 != 2 || this.f610c == null || this.f611d == null) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (z9) {
            Log.isLoggable("InstallReferrerClient", 2);
            a3.onInstallReferrerSetupFinished(0);
        } else if (i6 == 1) {
            Log.isLoggable("InstallReferrerClient", 5);
            a3.onInstallReferrerSetupFinished(3);
        } else if (i6 == 3) {
            Log.isLoggable("InstallReferrerClient", 5);
            a3.onInstallReferrerSetupFinished(3);
        } else {
            Log.isLoggable("InstallReferrerClient", 2);
            Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
            intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
            Context context = this.f609b;
            List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
                this.f608a = 0;
                Log.isLoggable("InstallReferrerClient", 2);
                a3.onInstallReferrerSetupFinished(2);
                return;
            }
            String str = serviceInfo.packageName;
            String str2 = serviceInfo.name;
            if ("com.android.vending".equals(str) && str2 != null) {
                try {
                    if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                        Intent intent2 = new Intent(intent);
                        b bVar = new b(this, a3);
                        this.f611d = bVar;
                        try {
                            if (context.bindService(intent2, bVar, 1)) {
                                Log.isLoggable("InstallReferrerClient", 2);
                                return;
                            }
                            Log.isLoggable("InstallReferrerClient", 5);
                            this.f608a = 0;
                            a3.onInstallReferrerSetupFinished(1);
                            return;
                        } catch (SecurityException unused) {
                            Log.isLoggable("InstallReferrerClient", 5);
                            this.f608a = 0;
                            a3.onInstallReferrerSetupFinished(4);
                            return;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            }
            Log.isLoggable("InstallReferrerClient", 5);
            this.f608a = 0;
            a3.onInstallReferrerSetupFinished(2);
        }
    }
}
