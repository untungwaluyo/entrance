package b3;

import I2.D;
import L1.c;
import M2.b;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;

public final class V implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8391a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final int f8392b;

    /* renamed from: c  reason: collision with root package name */
    public final String f8393c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f8394d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f8395e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f8396f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f8397g;

    public V(Y y8, int i6, String str, Object obj, Object obj2, Object obj3) {
        this.f8392b = i6;
        this.f8393c = str;
        this.f8394d = obj;
        this.f8395e = obj2;
        this.f8396f = obj3;
        Objects.requireNonNull(y8);
        this.f8397g = y8;
    }

    public final void run() {
        boolean z9;
        switch (this.f8391a) {
            case 0:
                Y y8 = (Y) this.f8397g;
                C0357h0 h0Var = ((C0389s0) y8.f2148b).f8736e;
                C0389s0.j(h0Var);
                if (h0Var.f8838c) {
                    if (y8.f8418d == 0) {
                        C0353g gVar = ((C0389s0) y8.f2148b).f8735d;
                        if (gVar.f8562f == null) {
                            synchronized (gVar) {
                                try {
                                    if (gVar.f8562f == null) {
                                        C0389s0 s0Var = (C0389s0) gVar.f2148b;
                                        ApplicationInfo applicationInfo = s0Var.f8732a.getApplicationInfo();
                                        String a3 = b.a();
                                        if (applicationInfo != null) {
                                            String str = applicationInfo.processName;
                                            if (str == null || !str.equals(a3)) {
                                                z9 = false;
                                            } else {
                                                z9 = true;
                                            }
                                            gVar.f8562f = Boolean.valueOf(z9);
                                        }
                                        if (gVar.f8562f == null) {
                                            gVar.f8562f = Boolean.TRUE;
                                            Y y9 = s0Var.f8737f;
                                            C0389s0.l(y9);
                                            y9.f8421g.a("My process not in the list of running processes");
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (gVar.f8562f.booleanValue()) {
                            y8.f8418d = 'C';
                        } else {
                            y8.f8418d = 'c';
                        }
                    }
                    if (y8.f8419e < 0) {
                        ((C0389s0) y8.f2148b).f8735d.r();
                        y8.f8419e = 130000;
                    }
                    int i6 = this.f8392b;
                    char c9 = y8.f8418d;
                    long j = y8.f8419e;
                    String str2 = this.f8393c;
                    Object obj = this.f8394d;
                    Object obj2 = this.f8395e;
                    Object obj3 = this.f8396f;
                    char charAt = "01VDIWEA?".charAt(i6);
                    String x = Y.x(true, str2, obj, obj2, obj3);
                    int length = String.valueOf(charAt).length();
                    StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(c9).length() + String.valueOf(j).length() + 1 + x.length());
                    sb.append("2");
                    sb.append(charAt);
                    sb.append(c9);
                    sb.append(j);
                    sb.append(":");
                    sb.append(x);
                    String sb2 = sb.toString();
                    if (sb2.length() > 1024) {
                        sb2 = str2.substring(0, 1024);
                    }
                    c cVar = h0Var.f8586f;
                    if (cVar != null) {
                        C0357h0 h0Var2 = (C0357h0) cVar.f3692e;
                        h0Var2.m();
                        if (((C0357h0) cVar.f3692e).q().getLong((String) cVar.f3689b, 0) == 0) {
                            cVar.e();
                        }
                        if (sb2 == null) {
                            sb2 = "";
                        }
                        SharedPreferences q5 = h0Var2.q();
                        String str3 = (String) cVar.f3690c;
                        long j5 = q5.getLong(str3, 0);
                        String str4 = (String) cVar.f3691d;
                        if (j5 <= 0) {
                            SharedPreferences.Editor edit = h0Var2.q().edit();
                            edit.putString(str4, sb2);
                            edit.putLong(str3, 1);
                            edit.apply();
                            return;
                        }
                        P1 p12 = ((C0389s0) h0Var2.f2148b).f8740i;
                        C0389s0.j(p12);
                        long j9 = j5 + 1;
                        SharedPreferences.Editor edit2 = h0Var2.q().edit();
                        if ((p12.k0().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j9) {
                            edit2.putString(str4, sb2);
                        }
                        edit2.putLong(str3, j9);
                        edit2.apply();
                        return;
                    }
                    return;
                }
                Log.println(6, y8.w(), "Persisted config not initialized. Not logging error/warn");
                return;
            default:
                ((C0336a0) this.f8394d).f(this.f8393c, this.f8392b, (IOException) this.f8395e, (byte[]) this.f8396f, (Map) this.f8397g);
                return;
        }
    }

    public /* synthetic */ V(String str, C0336a0 a0Var, int i6, IOException iOException, byte[] bArr, Map map) {
        D.g(a0Var);
        this.f8394d = a0Var;
        this.f8392b = i6;
        this.f8395e = iOException;
        this.f8396f = bArr;
        this.f8393c = str;
        this.f8397g = map;
    }
}
