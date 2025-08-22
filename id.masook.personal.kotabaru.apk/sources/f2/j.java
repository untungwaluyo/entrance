package F2;

import S2.e;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Message;
import java.util.concurrent.atomic.AtomicBoolean;

public final class j extends e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1156a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f1157b;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public j(F2.e r2, android.content.Context r3) {
        /*
            r1 = this;
            r1.f1157b = r2
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 != 0) goto L_0x000d
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            goto L_0x0011
        L_0x000d:
            android.os.Looper r2 = android.os.Looper.myLooper()
        L_0x0011:
            r0 = 0
            r1.<init>(r2, r0)
            android.content.Context r2 = r3.getApplicationContext()
            r1.f1156a = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.j.<init>(F2.e, android.content.Context):void");
    }

    public final void handleMessage(Message message) {
        PendingIntent pendingIntent;
        int i6;
        if (message.what == 1) {
            int i9 = f.f1143a;
            e eVar = this.f1157b;
            Context context = this.f1156a;
            int b9 = eVar.b(context, i9);
            AtomicBoolean atomicBoolean = g.f1145a;
            if (b9 == 1 || b9 == 2 || b9 == 3 || b9 == 9) {
                Intent a3 = eVar.a(context, "n", b9);
                if (a3 == null) {
                    pendingIntent = null;
                } else {
                    if (Build.VERSION.SDK_INT >= 23) {
                        i6 = 201326592;
                    } else {
                        i6 = 134217728;
                    }
                    pendingIntent = PendingIntent.getActivity(context, 0, a3, i6);
                }
                eVar.f(context, b9, pendingIntent);
            }
        }
    }
}
