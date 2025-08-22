package I4;

import C0.a;
import android.content.Context;
import android.content.Intent;
import e3.C0868a;
import java.util.concurrent.TimeUnit;

public abstract class G {

    /* renamed from: a  reason: collision with root package name */
    public static final long f2605a = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b  reason: collision with root package name */
    public static final Object f2606b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static C0868a f2607c;

    public static void a(Context context) {
        if (f2607c == null) {
            C0868a aVar = new C0868a(context);
            f2607c = aVar;
            synchronized (aVar.f15853a) {
                aVar.f15859g = true;
            }
        }
    }

    public static void b(Intent intent) {
        synchronized (f2606b) {
            try {
                if (f2607c != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    f2607c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(Context context, J j, Intent intent) {
        synchronized (f2606b) {
            try {
                a(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                if (!booleanExtra) {
                    f2607c.a(f2605a);
                }
                j.b(intent).a(new a(intent, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0028, code lost:
        return r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.ComponentName d(android.content.Context r4, android.content.Intent r5) {
        /*
            java.lang.Object r0 = f2606b
            monitor-enter(r0)
            a(r4)     // Catch:{ all -> 0x001c }
            java.lang.String r1 = "com.google.firebase.iid.WakeLockHolder.wakefulintent"
            r2 = 0
            boolean r1 = r5.getBooleanExtra(r1, r2)     // Catch:{ all -> 0x001c }
            java.lang.String r2 = "com.google.firebase.iid.WakeLockHolder.wakefulintent"
            r3 = 1
            r5.putExtra(r2, r3)     // Catch:{ all -> 0x001c }
            android.content.ComponentName r4 = r4.startService(r5)     // Catch:{ all -> 0x001c }
            if (r4 != 0) goto L_0x001e
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            r4 = 0
            return r4
        L_0x001c:
            r4 = move-exception
            goto L_0x0029
        L_0x001e:
            if (r1 != 0) goto L_0x0027
            e3.a r5 = f2607c     // Catch:{ all -> 0x001c }
            long r1 = f2605a     // Catch:{ all -> 0x001c }
            r5.a(r1)     // Catch:{ all -> 0x001c }
        L_0x0027:
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            return r4
        L_0x0029:
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.G.d(android.content.Context, android.content.Intent):android.content.ComponentName");
    }
}
