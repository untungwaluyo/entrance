package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.LifecycleService;
import c1.G;
import f1.h;
import java.util.LinkedHashMap;
import java.util.Map;
import m1.j;
import m1.k;

public class SystemAlarmService extends LifecycleService {

    /* renamed from: b  reason: collision with root package name */
    public h f7964b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7965c;

    static {
        G.c("SystemAlarmService");
    }

    public final void b() {
        this.f7965c = true;
        G.b().getClass();
        int i6 = j.f20523a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (k.f20524a) {
            linkedHashMap.putAll(k.f20525b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                G.b().getClass();
            }
        }
        stopSelf();
    }

    public final void onCreate() {
        super.onCreate();
        h hVar = new h(this);
        this.f7964b = hVar;
        if (hVar.f16147i != null) {
            G.b().getClass();
        } else {
            hVar.f16147i = this;
        }
        this.f7965c = false;
    }

    public final void onDestroy() {
        super.onDestroy();
        this.f7965c = true;
        h hVar = this.f7964b;
        hVar.getClass();
        G.b().getClass();
        hVar.f16142d.g(hVar);
        hVar.f16147i = null;
    }

    public final int onStartCommand(Intent intent, int i6, int i9) {
        super.onStartCommand(intent, i6, i9);
        if (this.f7965c) {
            G.b().getClass();
            h hVar = this.f7964b;
            hVar.getClass();
            G.b().getClass();
            hVar.f16142d.g(hVar);
            hVar.f16147i = null;
            h hVar2 = new h(this);
            this.f7964b = hVar2;
            if (hVar2.f16147i != null) {
                G.b().getClass();
            } else {
                hVar2.f16147i = this;
            }
            this.f7965c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f7964b.b(intent, i9);
        return 3;
    }
}
