package M4;

import I7.n;
import I7.o;
import I7.s;
import android.app.ActivityManager;
import android.content.Context;
import j0.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;

/* renamed from: M4.t  reason: case insensitive filesystem */
public abstract class C0137t {

    /* renamed from: a  reason: collision with root package name */
    public static final C0138u f4109a = new C0138u(0);

    /* renamed from: b  reason: collision with root package name */
    public static final C0138u f4110b = new C0138u(1);

    /* renamed from: c  reason: collision with root package name */
    public static final f f4111c = new f("session_id");

    public static ArrayList a(Context context) {
        ActivityManager activityManager;
        k.f(context, "context");
        int i6 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> list = null;
        if (systemService instanceof ActivityManager) {
            activityManager = (ActivityManager) systemService;
        } else {
            activityManager = null;
        }
        if (activityManager != null) {
            list = activityManager.getRunningAppProcesses();
        }
        if (list == null) {
            list = s.f2836a;
        }
        ArrayList X2 = n.X(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = X2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((ActivityManager.RunningAppProcessInfo) next).uid == i6) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(o.L(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) it2.next();
            String str2 = runningAppProcessInfo.processName;
            k.e(str2, "runningAppProcessInfo.processName");
            arrayList2.add(new D(str2, runningAppProcessInfo.pid, runningAppProcessInfo.importance, k.a(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }
}
