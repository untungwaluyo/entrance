package b3;

import R.j;
import android.os.Trace;
import com.google.android.gms.internal.measurement.N1;
import n0.C1438h;

public final /* synthetic */ class F implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ F f8075b = new F(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8076a;

    public /* synthetic */ F(int i6) {
        this.f8076a = i6;
    }

    public final void run() {
        boolean z9;
        switch (this.f8076a) {
            case 0:
                N1.f13297i.incrementAndGet();
                return;
            default:
                try {
                    int i6 = j.f5017a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C1438h.f20740k != null) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        C1438h.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i9 = j.f5017a;
                    Trace.endSection();
                    throw th;
                }
        }
    }
}
