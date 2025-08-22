package m1;

import android.app.Application;
import kotlin.jvm.internal.k;

/* renamed from: m1.a  reason: case insensitive filesystem */
public abstract class C1402a {
    public static String a() {
        String processName = Application.getProcessName();
        k.e(processName, "getProcessName()");
        return processName;
    }
}
