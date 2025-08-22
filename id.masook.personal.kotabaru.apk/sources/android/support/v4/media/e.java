package android.support.v4.media;

import I2.C0075g;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.util.Log;

public final class e {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f6788b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final b f6789a;

    static {
        Log.isLoggable("MediaBrowserCompat", 3);
    }

    public e(Context context, ComponentName componentName, C0075g gVar) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            this.f6789a = new b(context, componentName, gVar);
        } else if (i6 >= 23) {
            this.f6789a = new b(context, componentName, gVar);
        } else {
            this.f6789a = new b(context, componentName, gVar);
        }
    }
}
