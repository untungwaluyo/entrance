package androidx.core.content;

import K.i;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public abstract class UnusedAppRestrictionsBackportService extends Service {

    /* renamed from: a  reason: collision with root package name */
    public final i f7219a = new i(this);

    public abstract void a();

    public final IBinder onBind(Intent intent) {
        return this.f7219a;
    }
}
