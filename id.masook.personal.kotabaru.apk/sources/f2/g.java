package F2;

import O2.b;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicBoolean f1145a = new AtomicBoolean();

    /* renamed from: b  reason: collision with root package name */
    public static boolean f1146b = false;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f1147c = false;

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicBoolean f1148d = new AtomicBoolean();

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f1149e = 0;

    public static boolean a(Context context) {
        if (!f1147c) {
            try {
                PackageInfo b9 = b.a(context).b(64, "com.google.android.gms");
                h.b(context);
                if (b9 == null || h.f(b9, false) || !h.f(b9, true)) {
                    f1146b = false;
                } else {
                    f1146b = true;
                }
                f1147c = true;
            } catch (PackageManager.NameNotFoundException unused) {
                f1147c = true;
            } catch (Throwable th) {
                f1147c = true;
                throw th;
            }
        }
        if (f1146b || !"user".equals(Build.TYPE)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(android.content.Context r4) {
        /*
            r0 = 0
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch:{ Exception -> 0x0038 }
            android.content.pm.PackageInstaller r1 = r1.getPackageInstaller()     // Catch:{ Exception -> 0x0038 }
            java.util.List r1 = r1.getAllSessions()     // Catch:{ Exception -> 0x0038 }
            java.util.Iterator r1 = r1.iterator()
        L_0x0011:
            boolean r2 = r1.hasNext()
            java.lang.String r3 = "com.google.android.gms"
            if (r2 == 0) goto L_0x002b
            java.lang.Object r2 = r1.next()
            android.content.pm.PackageInstaller$SessionInfo r2 = (android.content.pm.PackageInstaller.SessionInfo) r2
            java.lang.String r2 = r2.getAppPackageName()
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0011
            r4 = 1
            return r4
        L_0x002b:
            android.content.pm.PackageManager r4 = r4.getPackageManager()
            r1 = 8192(0x2000, float:1.14794E-41)
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r3, r1)     // Catch:{  }
            boolean r4 = r4.enabled     // Catch:{  }
            return r4
        L_0x0038:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.g.b(android.content.Context):boolean");
    }
}
