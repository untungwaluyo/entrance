package H3;

import J1.z;
import android.os.Handler;
import android.os.Message;
import kotlin.jvm.internal.j;

public final class a implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1980a;

    public /* synthetic */ a(int i6) {
        this.f1980a = i6;
    }

    public final boolean handleMessage(Message message) {
        switch (this.f1980a) {
            case 0:
                int i6 = message.what;
                if (i6 == 0) {
                    throw j.d(message.obj);
                } else if (i6 != 1) {
                    return false;
                } else {
                    throw j.d(message.obj);
                }
            default:
                if (message.what != 1) {
                    return false;
                }
                ((z) message.obj).e();
                return true;
        }
    }
}
