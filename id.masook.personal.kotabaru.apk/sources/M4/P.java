package M4;

import M2.b;
import V3.g;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import g6.C1006w;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import w4.d;

public final class P {

    /* renamed from: a  reason: collision with root package name */
    public static final P f3970a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1006w f3971b;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, M4.P] */
    static {
        d dVar = new d();
        dVar.a(O.class, C0125g.f4056a);
        dVar.a(Y.class, C0126h.f4063a);
        dVar.a(C0129k.class, C0123e.f4043a);
        dVar.a(C0120b.class, C0122d.f4036a);
        dVar.a(C0119a.class, C0121c.f4026a);
        dVar.a(D.class, C0124f.f4050a);
        dVar.f23919d = true;
        f3971b = new C1006w((Object) dVar);
    }

    public static C0120b a(g gVar) {
        String valueOf;
        String str;
        Object obj;
        D d9;
        String str2;
        g gVar2 = gVar;
        gVar.a();
        Context context = gVar2.f5977a;
        k.e(context, "firebaseApp.applicationContext");
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str3 = valueOf;
        gVar.a();
        String str4 = gVar2.f5979c.f5992b;
        k.e(str4, "firebaseApp.options.applicationId");
        String str5 = Build.MODEL;
        k.e(str5, "MODEL");
        String str6 = Build.VERSION.RELEASE;
        k.e(str6, "RELEASE");
        k.e(packageName, "packageName");
        String str7 = packageInfo.versionName;
        if (str7 == null) {
            str = str3;
        } else {
            str = str7;
        }
        String str8 = Build.MANUFACTURER;
        k.e(str8, "MANUFACTURER");
        gVar.a();
        int myPid = Process.myPid();
        Iterator it = C0137t.a(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((D) obj).f3937b == myPid) {
                break;
            }
        }
        D d10 = (D) obj;
        if (d10 == null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 > 33) {
                str2 = Process.myProcessName();
                k.e(str2, "myProcessName()");
            } else if ((i6 < 28 || (str2 = Application.getProcessName()) == null) && (str2 = b.a()) == null) {
                str2 = "";
            }
            d9 = new D(str2, myPid, 0, false);
        } else {
            d9 = d10;
        }
        gVar.a();
        return new C0120b(str4, str5, str6, new C0119a(packageName, str, str3, str8, d9, C0137t.a(context)));
    }
}
