package S2;

import android.os.Handler;
import android.os.Looper;

public class e extends Handler {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(Looper looper, int i6) {
        super(looper);
        switch (i6) {
            case 2:
                super(looper);
                Looper.getMainLooper();
                return;
            case 4:
                super(looper);
                Looper.getMainLooper();
                return;
            default:
                Looper.getMainLooper();
                return;
        }
    }
}
