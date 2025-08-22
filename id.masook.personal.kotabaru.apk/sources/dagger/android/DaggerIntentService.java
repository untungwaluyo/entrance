package dagger.android;

import V3.b;
import android.app.IntentService;

public abstract class DaggerIntentService extends IntentService {
    public final void onCreate() {
        b.B(this);
        super.onCreate();
    }
}
