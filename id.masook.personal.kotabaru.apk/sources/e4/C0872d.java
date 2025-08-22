package e4;

import I7.n;
import I7.o;
import I7.s;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k4.C1326a0;
import k4.D0;
import kotlin.jvm.internal.k;

/* renamed from: e4.d  reason: case insensitive filesystem */
public final class C0872d {

    /* renamed from: a  reason: collision with root package name */
    public static final C0872d f15875a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C0872d f15876b = new Object();

    /* JADX WARNING: type inference failed for: r1v2, types: [k4.Z, java.lang.Object] */
    public static C1326a0 a(C0872d dVar, String str, int i6, int i9, int i10) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        dVar.getClass();
        k.f(str, "processName");
        ? obj = new Object();
        obj.f20027a = str;
        obj.f20028b = i6;
        obj.f20029c = i9;
        obj.f20030d = false;
        obj.f20031e = (byte) (((byte) (((byte) (obj.f20031e | 1)) | 2)) | 4);
        return obj.a();
    }

    /* JADX WARNING: type inference failed for: r3v4, types: [k4.Z, java.lang.Object] */
    public static ArrayList c(Context context) {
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
            ? obj = new Object();
            String str2 = runningAppProcessInfo.processName;
            if (str2 != null) {
                obj.f20027a = str2;
                obj.f20028b = runningAppProcessInfo.pid;
                obj.f20029c = runningAppProcessInfo.importance;
                obj.f20031e = (byte) (((byte) (obj.f20031e | 1)) | 2);
                obj.f20030d = k.a(str2, str);
                obj.f20031e = (byte) (obj.f20031e | 4);
                arrayList2.add(obj.a());
            } else {
                throw new NullPointerException("Null processName");
            }
        }
        return arrayList2;
    }

    public void b(int i6) {
        if (4 > i6) {
            Log.isLoggable("FirebaseCrashlytics", i6);
        }
    }

    public D0 d(Context context) {
        Object obj;
        String str;
        k.f(context, "context");
        int myPid = Process.myPid();
        Iterator it = c(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C1326a0) ((D0) obj)).f20037b == myPid) {
                break;
            }
        }
        D0 d02 = (D0) obj;
        if (d02 != null) {
            return d02;
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 > 33) {
            str = Process.myProcessName();
            k.e(str, "{\n      Process.myProcessName()\n    }");
        } else if (i6 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        return a(this, str, myPid, 0, 12);
    }
}
