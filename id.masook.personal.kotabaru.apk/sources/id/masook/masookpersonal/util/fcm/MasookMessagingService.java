package id.masook.masookpersonal.util.fcm;

import H7.g;
import I.E;
import I.H;
import I.I;
import I.x;
import I4.v;
import I7.c;
import L7.j;
import L8.d;
import O5.a;
import S4.n;
import S4.o;
import V3.b;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.google.android.gms.internal.measurement.A1;
import com.google.firebase.messaging.FirebaseMessagingService;
import f8.C0966w;
import h6.C1059n;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import q8.C1618B;
import q8.C1619C;
import u.e;

public final class MasookMessagingService extends FirebaseMessagingService {
    public final void d(v vVar) {
        String str;
        String str2;
        int i6;
        int i9;
        if (vVar.b() != null) {
            Context applicationContext = getApplicationContext();
            k.e(applicationContext, "getApplicationContext(...)");
            Object systemService = applicationContext.getSystemService("activity");
            k.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            boolean z9 = true;
            for (ActivityManager.RunningAppProcessInfo next : ((ActivityManager) systemService).getRunningAppProcesses()) {
                if (next.importance == 100) {
                    c d9 = w.d(next.pkgList);
                    while (d9.hasNext()) {
                        if (k.a((String) d9.next(), applicationContext.getPackageName())) {
                            z9 = false;
                        }
                    }
                }
            }
            if (!z9) {
                vVar.b();
                vVar.b();
                Map a3 = vVar.a();
                k.e(a3, "getData(...)");
                RingtoneManager.getRingtone(getApplicationContext(), RingtoneManager.getDefaultUri(2)).play();
                Object systemService2 = getSystemService("vibrator");
                k.d(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                Vibrator vibrator = (Vibrator) systemService2;
                if (Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createOneShot(1000, -1));
                } else {
                    vibrator.vibrate(1000);
                }
                Object systemService3 = getSystemService("power");
                k.d(systemService3, "null cannot be cast to non-null type android.os.PowerManager");
                PowerManager powerManager = (PowerManager) systemService3;
                if (!powerManager.isInteractive()) {
                    powerManager.newWakeLock(268435456, "MASOOK:").acquire(1000);
                }
                d b9 = d.b();
                e eVar = (e) a3;
                String.valueOf(eVar.get("CutiID"));
                String.valueOf(eVar.get("Approv"));
                b9.e(new F3.e(18));
                return;
            }
            I4.k b10 = vVar.b();
            if (b10 != null) {
                str = (String) b10.f2654a;
            } else {
                str = null;
            }
            I4.k b11 = vVar.b();
            if (b11 != null) {
                str2 = (String) b11.f2655b;
            } else {
                str2 = null;
            }
            Map a7 = vVar.a();
            k.e(a7, "getData(...)");
            e eVar2 = (e) a7;
            String str3 = (String) eVar2.get("CutiID");
            if (str3 != null) {
                i6 = Integer.parseInt(str3);
            } else {
                i6 = 0;
            }
            String str4 = (String) eVar2.get("Approv");
            if (str4 != null) {
                i9 = Integer.parseInt(str4);
            } else {
                i9 = 2;
            }
            Intent f9 = b.f(this, DetailCutiActivity.class, new g[]{new g("CutiID", Integer.valueOf(i6)), new g("Approv", Integer.valueOf(i9))});
            TaskStackBuilder create = TaskStackBuilder.create(this);
            create.addNextIntentWithParentStack(f9);
            PendingIntent pendingIntent = create.getPendingIntent(0, 201326592);
            Uri defaultUri = RingtoneManager.getDefaultUri(2);
            x xVar = new x(this, "MASOOK");
            xVar.f2143q = "MASOOK";
            xVar.f2145s.icon = R.mipmap.ic_launcher;
            xVar.f2132e = x.b(str);
            xVar.f2133f = x.b(str2);
            Notification notification = xVar.f2145s;
            notification.sound = defaultUri;
            notification.audioStreamType = -1;
            notification.audioAttributes = I.w.a(I.w.d(I.w.c(I.w.b(), 4), 5));
            xVar.f2145s.when = System.currentTimeMillis();
            xVar.f2134g = pendingIntent;
            I i10 = new I(this);
            if (K.e.a(this, "android.permission.POST_NOTIFICATIONS") == 0) {
                Notification a9 = xVar.a();
                Bundle bundle = a9.extras;
                if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
                    i10.f2077a.notify((String) null, 0, a9);
                    return;
                }
                E e9 = new E(getPackageName(), a9);
                synchronized (I.f2075e) {
                    try {
                        if (I.f2076f == null) {
                            I.f2076f = new H(getApplicationContext());
                        }
                        I.f2076f.f2069b.obtainMessage(0, e9).sendToTarget();
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                i10.f2077a.cancel((String) null, 0);
            }
        }
    }

    public final void e(String str) {
        k.f(str, "token");
        C1618B b9 = new C1618B();
        Context applicationContext = getApplicationContext();
        k.e(applicationContext, "getApplicationContext(...)");
        M5.c cVar = new M5.c(applicationContext);
        SharedPreferences.Editor edit = cVar.f4133a.edit();
        edit.putString("fcm_token", str);
        edit.apply();
        Context applicationContext2 = getApplicationContext();
        k.e(applicationContext2, "getApplicationContext(...)");
        C.c cVar2 = new C.c(cVar, new M5.b(applicationContext2, cVar));
        b9.f22392c.add(new a(cVar2, 0));
        b9.f22397h = new K4.c((Object) cVar2, 12);
        b9.f22398i = true;
        b9.j = true;
        b9.f22395f = true;
        b9.f22400l = null;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        b9.a(timeUnit);
        b9.c(timeUnit);
        b9.b(timeUnit);
        o oVar = new o();
        oVar.b(new C1059n());
        n a3 = oVar.a();
        I4.w wVar = new I4.w(7);
        wVar.c();
        ((ArrayList) wVar.f2685d).add(new S8.a(a3));
        Context applicationContext3 = getApplicationContext();
        k.e(applicationContext3, "getApplicationContext(...)");
        A1.g(applicationContext3, b9);
        wVar.f2683b = new C1619C(b9);
        Object unused = C0966w.u(j.f3822a, new Z6.a((APIServices) wVar.d().i(), str, (L7.d) null));
    }
}
