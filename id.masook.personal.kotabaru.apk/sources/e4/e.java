package E4;

import C4.l;
import d4.C0846b;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public final class e {

    /* renamed from: d  reason: collision with root package name */
    public static final long f1020d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e  reason: collision with root package name */
    public static final long f1021e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a  reason: collision with root package name */
    public final l f1022a;

    /* renamed from: b  reason: collision with root package name */
    public long f1023b;

    /* renamed from: c  reason: collision with root package name */
    public int f1024c;

    public e() {
        if (C0846b.f15688b == null) {
            Pattern pattern = l.f586c;
            C0846b.f15688b = new C0846b(3);
        }
        C0846b bVar = C0846b.f15688b;
        if (l.f587d == null) {
            l.f587d = new l(bVar);
        }
        this.f1022a = l.f587d;
    }

    public final synchronized long a(int i6) {
        boolean z9;
        if (i6 == 429 || (i6 >= 500 && i6 < 600)) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9) {
            return f1020d;
        }
        double pow = Math.pow(2.0d, (double) this.f1024c);
        this.f1022a.getClass();
        return (long) Math.min(pow + ((double) ((long) (Math.random() * 1000.0d))), (double) f1021e);
    }

    public final synchronized boolean b() {
        boolean z9;
        if (this.f1024c != 0) {
            this.f1022a.f588a.getClass();
            if (System.currentTimeMillis() <= this.f1023b) {
                z9 = false;
            }
        }
        z9 = true;
        return z9;
    }

    public final synchronized void c() {
        this.f1024c = 0;
    }

    public final synchronized void d(int i6) {
        if ((i6 >= 200 && i6 < 300) || i6 == 401 || i6 == 404) {
            c();
            return;
        }
        this.f1024c++;
        long a3 = a(i6);
        this.f1022a.f588a.getClass();
        this.f1023b = System.currentTimeMillis() + a3;
    }
}
