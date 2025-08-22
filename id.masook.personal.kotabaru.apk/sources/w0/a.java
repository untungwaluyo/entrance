package W0;

import android.os.Trace;

public abstract class a {
    public static void a(int i6, String str) {
        Trace.beginAsyncSection(str, i6);
    }

    public static void b(int i6, String str) {
        Trace.endAsyncSection(str, i6);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }
}
