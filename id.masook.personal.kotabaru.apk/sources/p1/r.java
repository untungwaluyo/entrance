package p1;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Semaphore;
import x1.c;

public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22043a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f22044b;

    public /* synthetic */ r(u uVar, int i6) {
        this.f22043a = i6;
        this.f22044b = uVar;
    }

    public final void run() {
        switch (this.f22043a) {
            case 0:
                u uVar = this.f22044b;
                Drawable.Callback callback = uVar.getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(uVar);
                    return;
                }
                return;
            default:
                u uVar2 = this.f22044b;
                Semaphore semaphore = uVar2.f22062M;
                c cVar = uVar2.f22080o;
                if (cVar != null) {
                    try {
                        semaphore.acquire();
                        cVar.r(uVar2.f22068b.a());
                        if (u.f22047S && uVar2.f22060K) {
                            if (uVar2.f22063N == null) {
                                uVar2.f22063N = new Handler(Looper.getMainLooper());
                                uVar2.f22064O = new r(uVar2, 0);
                            }
                            uVar2.f22063N.post(uVar2.f22064O);
                        }
                    } catch (InterruptedException unused) {
                    } catch (Throwable th) {
                        semaphore.release();
                        throw th;
                    }
                    semaphore.release();
                    return;
                }
                return;
        }
    }
}
