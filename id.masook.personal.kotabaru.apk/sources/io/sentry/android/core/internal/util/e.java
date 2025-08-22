package io.sentry.android.core.internal.util;

import com.bumptech.glide.d;
import io.sentry.C1245q;
import io.sentry.util.a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

public final class e {

    /* renamed from: c  reason: collision with root package name */
    public static final e f18508c = new e();

    /* renamed from: a  reason: collision with root package name */
    public final a f18509a = new ReentrantLock();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f18510b = new ArrayList();

    public final ArrayList a() {
        C1245q a3 = this.f18509a.a();
        ArrayList arrayList = this.f18510b;
        try {
            if (!arrayList.isEmpty()) {
                a3.close();
                return arrayList;
            }
            File[] listFiles = new File("/sys/devices/system/cpu").listFiles();
            if (listFiles == null) {
                ArrayList arrayList2 = new ArrayList();
                a3.close();
                return arrayList2;
            }
            for (File file : listFiles) {
                if (file.getName().matches("cpu[0-9]+")) {
                    File file2 = new File(file, "cpufreq/cpuinfo_max_freq");
                    if (file2.exists() && file2.canRead()) {
                        try {
                            String z9 = d.z(file2);
                            if (z9 != null) {
                                arrayList.add(Integer.valueOf((int) (Long.parseLong(z9.trim()) / 1000)));
                            }
                        } catch (IOException | NumberFormatException unused) {
                        }
                    }
                }
            }
            a3.close();
            return arrayList;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
