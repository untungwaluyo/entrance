package q7;

import B7.b;
import android.view.OrientationEventListener;
import kotlin.jvm.internal.k;

public final class g extends OrientationEventListener {

    /* renamed from: a  reason: collision with root package name */
    public b f22381a;

    public final void onOrientationChanged(int i6) {
        if (canDetectOrientation()) {
            b bVar = this.f22381a;
            if (bVar != null) {
                bVar.invoke(Integer.valueOf(i6));
            } else {
                k.m("orientationChanged");
                throw null;
            }
        }
    }
}
