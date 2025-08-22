package E2;

import C.c;
import T2.a;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import f3.C0933j;
import f3.C0939p;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import u.i;

public final class b {

    /* renamed from: h  reason: collision with root package name */
    public static int f938h;

    /* renamed from: i  reason: collision with root package name */
    public static PendingIntent f939i;
    public static final Pattern j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: a  reason: collision with root package name */
    public final i f940a = new i(0);

    /* renamed from: b  reason: collision with root package name */
    public final Context f941b;

    /* renamed from: c  reason: collision with root package name */
    public final r f942c;

    /* renamed from: d  reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f943d;

    /* renamed from: e  reason: collision with root package name */
    public final Messenger f944e;

    /* renamed from: f  reason: collision with root package name */
    public Messenger f945f;

    /* renamed from: g  reason: collision with root package name */
    public h f946g;

    public b(Context context) {
        this.f941b = context;
        this.f942c = new r(context);
        this.f944e = new Messenger(new f(this, Looper.getMainLooper()));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f943d = scheduledThreadPoolExecutor;
    }

    public static synchronized String b() {
        String num;
        synchronized (b.class) {
            int i6 = f938h;
            f938h = i6 + 1;
            num = Integer.toString(i6);
        }
        return num;
    }

    public static synchronized void c(Context context, Intent intent) {
        synchronized (b.class) {
            try {
                if (f939i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f939i = PendingIntent.getBroadcast(context, 0, intent2, a.f5449a);
                }
                intent.putExtra("app", f939i);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final C0939p a(Bundle bundle) {
        String b9 = b();
        C0933j jVar = new C0933j();
        synchronized (this.f940a) {
            this.f940a.put(b9, jVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f942c.c() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        c(this.f941b, intent);
        intent.putExtra("kid", "|ID|" + b9 + "|");
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.f944e);
        if (!(this.f945f == null && this.f946g == null)) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f945f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    Messenger messenger2 = this.f946g.f955a;
                    messenger2.getClass();
                    messenger2.send(obtain);
                }
            } catch (RemoteException unused) {
                Log.isLoggable("Rpc", 3);
            }
            jVar.f16151a.b(i.f957c, new c(this, b9, this.f943d.schedule(new e((Object) jVar, 0), 30, TimeUnit.SECONDS), 1));
            return jVar.f16151a;
        }
        if (this.f942c.c() == 2) {
            this.f941b.sendBroadcast(intent);
        } else {
            this.f941b.startService(intent);
        }
        jVar.f16151a.b(i.f957c, new c(this, b9, this.f943d.schedule(new e((Object) jVar, 0), 30, TimeUnit.SECONDS), 1));
        return jVar.f16151a;
    }

    public final void d(String str, Bundle bundle) {
        synchronized (this.f940a) {
            try {
                C0933j jVar = (C0933j) this.f940a.remove(str);
                if (jVar != null) {
                    jVar.a(bundle);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
