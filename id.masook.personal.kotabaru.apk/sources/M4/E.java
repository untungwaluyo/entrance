package M4;

import A1.c;
import M2.b;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.util.Base64;
import d8.C0857a;
import kotlin.jvm.internal.k;

public abstract class E {

    /* renamed from: a  reason: collision with root package name */
    public static final String f3940a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f3941b;

    static {
        String str;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 > 33) {
            str = Process.myProcessName();
            k.e(str, "myProcessName()");
        } else if ((i6 < 28 || (str = Application.getProcessName()) == null) && (str = b.a()) == null) {
            str = "";
        }
        byte[] bytes = str.getBytes(C0857a.f15772a);
        k.e(bytes, "getBytes(...)");
        String encodeToString = Base64.encodeToString(bytes, 10);
        f3940a = c.k("firebase_session_", encodeToString, "_data");
        f3941b = c.k("firebase_session_", encodeToString, "_settings");
    }
}
