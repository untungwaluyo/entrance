package I0;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;
import kotlin.jvm.internal.k;

/* renamed from: I0.x  reason: case insensitive filesystem */
public final class C0066x extends RemoteCallbackList {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f2415a;

    public C0066x(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f2415a = multiInstanceInvalidationService;
    }

    public final void onCallbackDied(IInterface iInterface, Object obj) {
        k.f((C0047d) iInterface, "callback");
        k.f(obj, "cookie");
        this.f2415a.f7811b.remove((Integer) obj);
    }
}
