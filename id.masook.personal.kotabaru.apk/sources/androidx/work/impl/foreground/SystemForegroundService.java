package androidx.work.impl.foreground;

import B7.a;
import I0.Y;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleService;
import b3.C0367k1;
import c1.G;
import com.google.android.gms.internal.measurement.J1;
import d1.r;
import java.util.Objects;
import java.util.UUID;
import k1.C1320a;
import kotlin.jvm.internal.k;

public class SystemForegroundService extends LifecycleService {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f7972e = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f7973b;

    /* renamed from: c  reason: collision with root package name */
    public C1320a f7974c;

    /* renamed from: d  reason: collision with root package name */
    public NotificationManager f7975d;

    static {
        G.c("SystemFgService");
    }

    public final void b() {
        this.f7975d = (NotificationManager) getApplicationContext().getSystemService("notification");
        C1320a aVar = new C1320a(getApplicationContext());
        this.f7974c = aVar;
        if (aVar.f19874i != null) {
            G.b().getClass();
        } else {
            aVar.f19874i = this;
        }
    }

    public final void onCreate() {
        super.onCreate();
        b();
    }

    public final void onDestroy() {
        super.onDestroy();
        this.f7974c.e();
    }

    public final int onStartCommand(Intent intent, int i6, int i9) {
        super.onStartCommand(intent, i6, i9);
        if (this.f7973b) {
            G.b().getClass();
            this.f7974c.e();
            b();
            this.f7973b = false;
        }
        if (intent == null) {
            return 3;
        }
        C1320a aVar = this.f7974c;
        aVar.getClass();
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            G b9 = G.b();
            Objects.toString(intent);
            b9.getClass();
            aVar.f19867b.i(new C0367k1((Object) aVar, (Object) intent.getStringExtra("KEY_WORKSPEC_ID"), 15));
            aVar.c(intent);
            return 3;
        } else if ("ACTION_NOTIFY".equals(action)) {
            aVar.c(intent);
            return 3;
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            G b10 = G.b();
            Objects.toString(intent);
            b10.getClass();
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
                return 3;
            }
            UUID fromString = UUID.fromString(stringExtra);
            r rVar = aVar.f19866a;
            rVar.getClass();
            k.f(fromString, "id");
            G g5 = rVar.f15634d.f9013l;
            Y y8 = (Y) rVar.f15636f.f2683b;
            k.e(y8, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
            J1.l(g5, "CancelWorkById", y8, new a(rVar, fromString, 5));
            return 3;
        } else if (!"ACTION_STOP_FOREGROUND".equals(action)) {
            return 3;
        } else {
            G.b().getClass();
            SystemForegroundService systemForegroundService = aVar.f19874i;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f7973b = true;
            G.b().getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
            return 3;
        }
    }

    public final void onTimeout(int i6) {
        if (Build.VERSION.SDK_INT < 35) {
            this.f7974c.f(2048);
        }
    }

    public final void onTimeout(int i6, int i9) {
        this.f7974c.f(i9);
    }
}
