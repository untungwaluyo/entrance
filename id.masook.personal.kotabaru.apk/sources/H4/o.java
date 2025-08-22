package h4;

import B1.j;
import V2.n;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import e4.C0872d;
import g6.C1000p;
import g6.C1006w;
import g6.V;
import i4.C1120d;
import io.sentry.C1219j1;
import io.sentry.I;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.NavigableSet;
import java.util.concurrent.Callable;
import k8.u;
import m1.g;
import n4.C1443a;
import n4.C1444b;
import org.json.JSONObject;
import p1.l;
import p4.C1588c;

public final /* synthetic */ class o implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16983a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f16984b;

    public /* synthetic */ o(Object obj, int i6) {
        this.f16983a = i6;
        this.f16984b = obj;
    }

    /* JADX INFO: finally extract failed */
    public final Object call() {
        String str;
        switch (this.f16983a) {
            case 0:
                m mVar = ((r) this.f16984b).f16996g;
                mVar.getClass();
                C1120d.a();
                n nVar = mVar.f16966c;
                C1444b bVar = (C1444b) nVar.f5931c;
                bVar.getClass();
                boolean z9 = true;
                if (!new File((File) bVar.f20837c, (String) nVar.f5930b).exists()) {
                    NavigableSet c9 = ((C1443a) mVar.f16975m.f2500b).c();
                    if (!c9.isEmpty()) {
                        str = (String) c9.first();
                    } else {
                        str = null;
                    }
                    if (str == null || !mVar.j.c(str)) {
                        z9 = false;
                    }
                } else {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    bVar.getClass();
                    new File((File) bVar.f20837c, (String) nVar.f5930b).delete();
                }
                return Boolean.valueOf(z9);
            case 1:
                I i6 = (I) this.f16984b;
                i6.getClass();
                try {
                    i6.f18085e.getClass();
                    i6.f18082b = InetAddress.getLocalHost().getCanonicalHostName();
                    i6.f18083c = System.currentTimeMillis() + i6.f18081a;
                    i6.f18084d.set(false);
                    return null;
                } catch (Throwable th) {
                    i6.f18084d.set(false);
                    throw th;
                }
            case 2:
                return Integer.valueOf(g.a((WorkDatabase) ((C1006w) this.f16984b).f16763a, "next_alarm_manager_id"));
            case 3:
                return l.d((ByteArrayInputStream) this.f16984b, (String) null);
            default:
                C1000p pVar = (C1000p) ((C1219j1) this.f16984b).f19016c;
                C1588c cVar = (C1588c) pVar.f16681b;
                u uVar = (u) pVar.f16685f;
                uVar.getClass();
                C1120d.b();
                try {
                    HashMap d9 = u.d(cVar);
                    V v9 = new V(uVar.f20309b, d9);
                    HashMap hashMap = (HashMap) v9.f16484d;
                    hashMap.put("User-Agent", "Crashlytics Android SDK/19.4.4");
                    hashMap.put("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    u.b(v9, cVar);
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    d9.toString();
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    j O9 = v9.O();
                    C0872d dVar = C0872d.f15875a;
                    dVar.b(2);
                    int i9 = O9.f359a;
                    if (!(i9 == 200 || i9 == 201 || i9 == 202)) {
                        if (i9 != 203) {
                            dVar.b(6);
                            return null;
                        }
                    }
                    try {
                        return new JSONObject((String) O9.f360b);
                    } catch (Exception unused) {
                        dVar.b(5);
                        dVar.b(5);
                        return null;
                    }
                } catch (IOException unused2) {
                    return null;
                }
        }
    }
}
