package f1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import c1.G;
import java.util.Objects;

/* renamed from: f1.c  reason: case insensitive filesystem */
public abstract class C0921c extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f16116a = 0;

    static {
        G.c("ConstraintProxy");
    }

    public final void onReceive(Context context, Intent intent) {
        G b9 = G.b();
        Objects.toString(intent);
        b9.getClass();
        int i6 = C0920b.f16110f;
        Intent intent2 = new Intent(context, SystemAlarmService.class);
        intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
        context.startService(intent2);
    }
}
