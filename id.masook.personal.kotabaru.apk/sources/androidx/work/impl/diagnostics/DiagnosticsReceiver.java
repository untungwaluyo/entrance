package androidx.work.impl.diagnostics;

import V3.b;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import c1.G;
import c1.y;
import c1.z;
import d1.n;
import d1.r;
import java.util.List;
import kotlin.jvm.internal.k;

public class DiagnosticsReceiver extends BroadcastReceiver {
    static {
        G.c("DiagnosticsRcvr");
    }

    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            G.b().getClass();
            try {
                k.f(context, "context");
                r F4 = r.F(context);
                List F9 = b.F((z) new y(DiagnosticsWorker.class).b());
                if (!F9.isEmpty()) {
                    new n(F4, (String) null, 2, F9).L();
                    return;
                }
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            } catch (IllegalStateException unused) {
                G.b().getClass();
            }
        }
    }
}
