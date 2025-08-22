package D2;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

public final class a {

    /* renamed from: c  reason: collision with root package name */
    public static final ReentrantLock f612c = new ReentrantLock();

    /* renamed from: d  reason: collision with root package name */
    public static a f613d;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f614a = new ReentrantLock();

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f615b;

    public a(Context context) {
        this.f615b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public final String a(String str) {
        ReentrantLock reentrantLock = this.f614a;
        reentrantLock.lock();
        try {
            return this.f615b.getString(str, (String) null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
