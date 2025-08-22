package I;

import android.content.ComponentName;
import android.os.PowerManager;
import androidx.core.app.JobIntentService;

/* renamed from: I.l  reason: case insensitive filesystem */
public final class C0043l {

    /* renamed from: a  reason: collision with root package name */
    public final PowerManager.WakeLock f2105a;

    /* renamed from: b  reason: collision with root package name */
    public final PowerManager.WakeLock f2106b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2107c;

    public C0043l(JobIntentService jobIntentService, ComponentName componentName) {
        jobIntentService.getApplicationContext();
        PowerManager powerManager = (PowerManager) jobIntentService.getSystemService("power");
        PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f2105a = newWakeLock;
        newWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f2106b = newWakeLock2;
        newWakeLock2.setReferenceCounted(false);
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.f2107c) {
                    this.f2107c = false;
                    this.f2106b.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this) {
        }
    }
}
