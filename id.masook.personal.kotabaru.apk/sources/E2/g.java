package E2;

import android.os.Build;
import android.util.Log;
import java.util.Objects;

public final class g extends ClassLoader {
    public final Class loadClass(String str, boolean z9) {
        if (!Objects.equals(str, "com.google.android.gms.iid.MessengerCompat")) {
            return super.loadClass(str, z9);
        }
        if (Log.isLoggable("CloudMessengerCompat", 3) || Build.VERSION.SDK_INT != 23) {
            return h.class;
        }
        Log.isLoggable("CloudMessengerCompat", 3);
        return h.class;
    }
}
