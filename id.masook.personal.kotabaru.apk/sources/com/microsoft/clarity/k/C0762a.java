package com.microsoft.clarity.k;

import H7.r;
import V7.a;
import com.facebook.stetho.websocket.CloseCodes;
import com.microsoft.clarity.i.C0751c;
import com.microsoft.clarity.models.observers.NetworkConnectedEvent;
import com.microsoft.clarity.models.observers.NetworkDisconnectedEvent;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.k.a  reason: case insensitive filesystem */
public final class C0762a extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0765d f15086a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0762a(C0765d dVar) {
        super(0);
        this.f15086a = dVar;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r5v2, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public final Object invoke() {
        boolean z9;
        boolean z10;
        C0764c cVar;
        boolean z11;
        C0765d dVar = this.f15086a;
        synchronized (dVar.f15097i) {
            try {
                if (!dVar.f15091c) {
                    LinkedHashMap linkedHashMap = ((n) dVar.f15089a).f15116c;
                    if (!linkedHashMap.isEmpty()) {
                        Iterator it = linkedHashMap.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((Map.Entry) it.next()).getValue() == C0768g.ON_RESUME) {
                                    z9 = true;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                }
                if (dVar.f15094f == null) {
                    dVar.f15094f = Long.valueOf(System.currentTimeMillis());
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    Long l5 = dVar.f15094f;
                    k.c(l5);
                    if (currentTimeMillis - l5.longValue() > dVar.j) {
                        C0763b bVar = dVar.f15096h;
                        if (bVar != null) {
                            bVar.cancel();
                        }
                        dVar.f15096h = null;
                        dVar.f15095g = false;
                    }
                }
                z9 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z9) {
            C0765d dVar2 = this.f15086a;
            int i6 = dVar2.f15092d;
            if (1 <= i6) {
                int i9 = 1;
                while (true) {
                    ? obj = new Object();
                    try {
                        URLConnection openConnection = new URL("http://www.microsoft.com/").openConnection();
                        k.d(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                        obj.f20330a = httpURLConnection;
                        httpURLConnection.setConnectTimeout(CloseCodes.NORMAL_CLOSURE);
                        ((HttpURLConnection) obj.f20330a).connect();
                        if (((HttpURLConnection) obj.f20330a).getResponseCode() == 200) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        cVar = new C0764c(obj);
                    } catch (Exception unused) {
                        cVar = new C0764c(obj);
                        z11 = false;
                    } catch (Throwable th2) {
                        try {
                            new C0764c(obj).invoke();
                        } catch (Exception unused2) {
                        }
                        throw th2;
                    }
                    try {
                        cVar.invoke();
                    } catch (Exception unused3) {
                    }
                    if (!z11) {
                        if (i9 == i6) {
                            break;
                        }
                        i9++;
                    } else {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (!dVar2.f15091c) {
                Iterator it2 = dVar2.f15090b.iterator();
                while (it2.hasNext()) {
                    C0751c cVar2 = (C0751c) it2.next();
                    if (z10) {
                        new NetworkConnectedEvent(System.currentTimeMillis());
                        cVar2.getClass();
                        cVar2.f14979a.f15025i.f14819h = true;
                    } else {
                        NetworkDisconnectedEvent networkDisconnectedEvent = new NetworkDisconnectedEvent(System.currentTimeMillis());
                        cVar2.getClass();
                        cVar2.f14979a.f15030o.add(networkDisconnectedEvent);
                        cVar2.f14979a.f15025i.f14819h = false;
                    }
                }
            }
        }
        return r.f2055a;
    }
}
