package O3;

import L8.h;
import P3.c;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Process;
import java.util.HashSet;

public final class d implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4486a;

    /* renamed from: b  reason: collision with root package name */
    public final h f4487b;

    public /* synthetic */ d(h hVar, int i6) {
        this.f4486a = i6;
        this.f4487b = hVar;
    }

    public final Object a() {
        switch (this.f4486a) {
            case 0:
                Context context = ((f) this.f4487b.f3856b).f4490a;
                int myUid = Process.myUid();
                int myPid = Process.myPid();
                ("UID: [" + myUid + "]  PID: [" + myPid + "] ").concat("AppUpdateListenerRegistry");
                new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS");
                Object obj = new Object();
                new HashSet();
                context.getApplicationContext();
                return obj;
            default:
                return new j(((f) this.f4487b.f3856b).f4490a);
        }
    }
}
