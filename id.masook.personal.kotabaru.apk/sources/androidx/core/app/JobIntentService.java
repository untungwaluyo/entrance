package androidx.core.app;

import I.C0042k;
import I.C0043l;
import I.m;
import I.p;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;

@Deprecated
public abstract class JobIntentService extends Service {

    /* renamed from: f  reason: collision with root package name */
    public static final HashMap f7201f = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public p f7202a;

    /* renamed from: b  reason: collision with root package name */
    public C0043l f7203b;

    /* renamed from: c  reason: collision with root package name */
    public C0042k f7204c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7205d = false;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f7206e;

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f7206e = null;
        } else {
            this.f7206e = new ArrayList();
        }
    }

    public final void a(boolean z9) {
        if (this.f7204c == null) {
            this.f7204c = new C0042k(this);
            C0043l lVar = this.f7203b;
            if (lVar != null && z9) {
                synchronized (lVar) {
                    try {
                        if (!lVar.f2107c) {
                            lVar.f2107c = true;
                            lVar.f2106b.acquire(600000);
                            lVar.f2105a.release();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f7204c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public abstract void b();

    public final void c() {
        ArrayList arrayList = this.f7206e;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f7204c = null;
                    ArrayList arrayList2 = this.f7206e;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        a(false);
                    } else if (!this.f7205d) {
                        this.f7203b.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final IBinder onBind(Intent intent) {
        p pVar = this.f7202a;
        if (pVar != null) {
            return pVar.getBinder();
        }
        return null;
    }

    public final void onCreate() {
        super.onCreate();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            this.f7202a = new p(this);
            this.f7203b = null;
            return;
        }
        this.f7202a = null;
        ComponentName componentName = new ComponentName(this, getClass());
        HashMap hashMap = f7201f;
        C0043l lVar = (C0043l) hashMap.get(componentName);
        if (lVar == null) {
            if (i6 < 26) {
                lVar = new C0043l(this, componentName);
                hashMap.put(componentName, lVar);
            } else {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
        }
        this.f7203b = lVar;
    }

    public final void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f7206e;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f7205d = true;
                this.f7203b.a();
            }
        }
    }

    public final int onStartCommand(Intent intent, int i6, int i9) {
        if (this.f7206e == null) {
            return 2;
        }
        this.f7203b.b();
        synchronized (this.f7206e) {
            ArrayList arrayList = this.f7206e;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new m(this, intent, i9));
            a(true);
        }
        return 3;
    }
}
