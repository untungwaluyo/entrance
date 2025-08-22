package b3;

import B2.a;
import B2.b;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: b3.p1  reason: case insensitive filesystem */
public final class C0382p1 extends F1 {

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f8699e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final C0354g0 f8700f;

    /* renamed from: g  reason: collision with root package name */
    public final C0354g0 f8701g;

    /* renamed from: h  reason: collision with root package name */
    public final C0354g0 f8702h;

    /* renamed from: i  reason: collision with root package name */
    public final C0354g0 f8703i;
    public final C0354g0 j;

    /* renamed from: k  reason: collision with root package name */
    public final C0354g0 f8704k;

    public C0382p1(K1 k12) {
        super(k12);
        C0357h0 h0Var = ((C0389s0) this.f2148b).f8736e;
        C0389s0.j(h0Var);
        this.f8700f = new C0354g0(h0Var, "last_delete_stale", 0);
        C0357h0 h0Var2 = ((C0389s0) this.f2148b).f8736e;
        C0389s0.j(h0Var2);
        this.f8701g = new C0354g0(h0Var2, "last_delete_stale_batch", 0);
        C0357h0 h0Var3 = ((C0389s0) this.f2148b).f8736e;
        C0389s0.j(h0Var3);
        this.f8702h = new C0354g0(h0Var3, "backoff", 0);
        C0357h0 h0Var4 = ((C0389s0) this.f2148b).f8736e;
        C0389s0.j(h0Var4);
        this.f8703i = new C0354g0(h0Var4, "last_upload", 0);
        C0357h0 h0Var5 = ((C0389s0) this.f2148b).f8736e;
        C0389s0.j(h0Var5);
        this.j = new C0354g0(h0Var5, "last_upload_attempt", 0);
        C0357h0 h0Var6 = ((C0389s0) this.f2148b).f8736e;
        C0389s0.j(h0Var6);
        this.f8704k = new C0354g0(h0Var6, "midnight_offset", 0);
    }

    public final Pair q(String str) {
        C0379o1 o1Var;
        a aVar;
        m();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        s0Var.f8741k.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.f8699e;
        C0379o1 o1Var2 = (C0379o1) hashMap.get(str);
        if (o1Var2 == null || elapsedRealtime >= o1Var2.f8686c) {
            G g5 = H.f8151b;
            C0353g gVar = s0Var.f8735d;
            long t2 = gVar.t(str, g5) + elapsedRealtime;
            try {
                aVar = b.a(s0Var.f8732a);
            } catch (PackageManager.NameNotFoundException unused) {
                if (o1Var2 != null) {
                    try {
                        if (elapsedRealtime < o1Var2.f8686c + gVar.t(str, H.f8154c)) {
                            return new Pair(o1Var2.f8684a, Boolean.valueOf(o1Var2.f8685b));
                        }
                    } catch (Exception e9) {
                        Y y8 = s0Var.f8737f;
                        C0389s0.l(y8);
                        y8.f8427n.b(e9, "Unable to get advertising id");
                        o1Var = new C0379o1("", false, t2);
                    }
                }
                aVar = null;
            }
            if (aVar == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = aVar.f396c;
            boolean z9 = aVar.f395b;
            if (str2 != null) {
                o1Var = new C0379o1(str2, z9, t2);
            } else {
                o1Var = new C0379o1("", z9, t2);
            }
            hashMap.put(str, o1Var);
            return new Pair(o1Var.f8684a, Boolean.valueOf(o1Var.f8685b));
        }
        return new Pair(o1Var2.f8684a, Boolean.valueOf(o1Var2.f8685b));
    }

    public final String r(String str, boolean z9) {
        String str2;
        m();
        if (z9) {
            str2 = (String) q(str).first;
        } else {
            str2 = "00000000-0000-0000-0000-000000000000";
        }
        MessageDigest D9 = P1.D();
        if (D9 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new Object[]{new BigInteger(1, D9.digest(str2.getBytes()))});
    }

    public final void p() {
    }
}
