package androidx.room;

import I0.C0065w;
import I0.C0066x;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;

public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: a  reason: collision with root package name */
    public int f7810a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f7811b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    public final C0066x f7812c = new C0066x(this);

    /* renamed from: d  reason: collision with root package name */
    public final C0065w f7813d = new C0065w(this);

    public final IBinder onBind(Intent intent) {
        k.f(intent, "intent");
        return this.f7813d;
    }
}
