package dagger.android;

import V3.b;
import android.app.Service;

public abstract class DaggerService extends Service {
    public final void onCreate() {
        b.B(this);
        super.onCreate();
    }
}
