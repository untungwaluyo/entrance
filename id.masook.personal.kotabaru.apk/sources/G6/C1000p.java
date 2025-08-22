package g6;

import android.util.Log;
import b3.B;
import b3.C;
import b3.C0334A;
import io.sentry.C1261v1;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p4.C1586a;
import p4.C1587b;
import z.e;

/* renamed from: g6.p  reason: case insensitive filesystem */
public final class C1000p {

    /* renamed from: a  reason: collision with root package name */
    public Object f16680a;

    /* renamed from: b  reason: collision with root package name */
    public Object f16681b;

    /* renamed from: c  reason: collision with root package name */
    public Object f16682c;

    /* renamed from: d  reason: collision with root package name */
    public Object f16683d;

    /* renamed from: e  reason: collision with root package name */
    public Object f16684e;

    /* renamed from: f  reason: collision with root package name */
    public Object f16685f;

    /* renamed from: g  reason: collision with root package name */
    public Object f16686g;

    /* renamed from: h  reason: collision with root package name */
    public Object f16687h;

    /* renamed from: i  reason: collision with root package name */
    public Object f16688i;

    public C1586a a(int i6) {
        C1587b bVar;
        try {
            if (e.a(2, i6)) {
                return null;
            }
            JSONObject k2 = ((C1261v1) this.f16684e).k();
            if (k2 != null) {
                C1006w wVar = (C1006w) this.f16682c;
                wVar.getClass();
                if (k2.getInt("settings_version") != 3) {
                    bVar = new C0334A(27);
                } else {
                    bVar = new B(27);
                }
                C1586a f9 = bVar.f((C) wVar.f16763a, k2);
                k2.toString();
                Log.isLoggable("FirebaseCrashlytics", 3);
                ((C) this.f16683d).getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (e.a(3, i6) || f9.f22192c >= currentTimeMillis) {
                    try {
                        Log.isLoggable("FirebaseCrashlytics", 2);
                    } catch (Exception unused) {
                    }
                    return f9;
                }
                Log.isLoggable("FirebaseCrashlytics", 2);
                return null;
            }
            Log.isLoggable("FirebaseCrashlytics", 3);
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    public C1586a b() {
        return (C1586a) ((AtomicReference) this.f16687h).get();
    }
}
