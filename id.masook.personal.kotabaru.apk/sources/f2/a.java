package F2;

import I2.D;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class a implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1128a = false;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedBlockingQueue f1129b = new LinkedBlockingQueue();

    public final IBinder a(TimeUnit timeUnit) {
        D.f("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (!this.f1128a) {
            this.f1128a = true;
            IBinder iBinder = (IBinder) this.f1129b.poll(10000, timeUnit);
            if (iBinder != null) {
                return iBinder;
            }
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f1129b.add(iBinder);
    }

    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
