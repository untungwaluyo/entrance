package I4;

import D8.a;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

public final class B {

    /* renamed from: d  reason: collision with root package name */
    public static WeakReference f2578d;

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f2579a;

    /* renamed from: b  reason: collision with root package name */
    public a f2580b;

    /* renamed from: c  reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f2581c;

    public B(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f2581c = scheduledThreadPoolExecutor;
        this.f2579a = sharedPreferences;
    }

    public final synchronized A a() {
        A a3;
        String q5 = this.f2580b.q();
        Pattern pattern = A.f2574d;
        a3 = null;
        if (!TextUtils.isEmpty(q5)) {
            String[] split = q5.split("!", -1);
            if (split.length == 2) {
                a3 = new A(split[0], split[1]);
            }
        }
        return a3;
    }

    public final synchronized void b() {
        this.f2580b = a.j(this.f2579a, this.f2581c);
    }

    public final synchronized void c(A a3) {
        this.f2580b.s(a3.f2577c);
    }
}
