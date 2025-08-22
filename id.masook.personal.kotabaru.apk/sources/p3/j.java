package P3;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public String f4551a;

    public j(String str) {
        int myUid = Process.myUid();
        int myPid = Process.myPid();
        this.f4551a = ("UID: [" + myUid + "]  PID: [" + myPid + "] ").concat(str);
    }

    public static String b(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                "Unable to format ".concat(str2);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return kotlin.jvm.internal.j.g(str, " : ", str2);
    }

    public void a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            b(this.f4551a, str, objArr);
        }
    }
}
