package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;

@Deprecated
public final class GestureDetectorCompat {

    /* renamed from: a  reason: collision with root package name */
    public final GestureDetector f7244a;

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, (Handler) null);
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f7244a = new GestureDetector(context, onGestureListener, handler);
    }
}
