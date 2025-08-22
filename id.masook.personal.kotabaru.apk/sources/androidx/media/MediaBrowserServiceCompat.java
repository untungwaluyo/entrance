package androidx.media;

import I4.w;
import M4.a0;
import O2.a;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import u.e;
import u.i;

public abstract class MediaBrowserServiceCompat extends Service {

    /* renamed from: a  reason: collision with root package name */
    public w f7658a;

    /* renamed from: b  reason: collision with root package name */
    public final e f7659b = new i(0);

    /* renamed from: c  reason: collision with root package name */
    public final a0 f7660c = new a0(this);

    static {
        Log.isLoggable("MBServiceCompat", 3);
    }

    public abstract a a();

    public abstract void b();

    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public final IBinder onBind(Intent intent) {
        return ((i) this.f7658a.f2684c).onBind(intent);
    }

    public final void onCreate() {
        super.onCreate();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            this.f7658a = new c(this);
        } else if (i6 >= 26) {
            this.f7658a = new c(this);
        } else if (i6 >= 23) {
            this.f7658a = new b(this);
        } else {
            this.f7658a = new w(this);
        }
        this.f7658a.q();
    }
}
