package O3;

import android.content.Context;
import java.io.File;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4504a;

    public j(Context context) {
        this.f4504a = context;
    }

    public static long a(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles != null) {
            for (File a3 : listFiles) {
                j += a(a3);
            }
        }
        return j;
    }
}
