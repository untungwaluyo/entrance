package L1;

import I2.D;
import M2.b;
import O2.a;
import android.app.Service;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3693a;

    public /* synthetic */ d(Context context) {
        this.f3693a = context;
    }

    public ApplicationInfo a(int i6, String str) {
        return this.f3693a.getPackageManager().getApplicationInfo(str, i6);
    }

    public PackageInfo b(int i6, String str) {
        return this.f3693a.getPackageManager().getPackageInfo(str, i6);
    }

    public boolean c() {
        String nameForUid;
        int callingUid = Binder.getCallingUid();
        int myUid = Process.myUid();
        Context context = this.f3693a;
        if (callingUid == myUid) {
            return a.h(context);
        }
        if (!b.b() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return context.getPackageManager().isInstantApp(nameForUid);
    }

    public d(Service service) {
        D.g(service);
        Context applicationContext = service.getApplicationContext();
        D.g(applicationContext);
        this.f3693a = applicationContext;
    }
}
