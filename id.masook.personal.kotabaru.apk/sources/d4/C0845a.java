package d4;

import F3.e;
import H2.i;
import I4.w;
import L8.h;
import V2.n;
import android.os.Bundle;
import android.util.Log;
import f4.a;
import g4.C0976a;
import g4.b;
import h4.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import y1.C1867d;

/* renamed from: d4.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0845a implements C0976a, a, B4.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f15687a;

    public /* synthetic */ C0845a(i iVar) {
        this.f15687a = iVar;
    }

    public void d(p pVar) {
        i iVar = this.f15687a;
        synchronized (iVar) {
            if (((C0976a) iVar.f1922b) instanceof b) {
                ((ArrayList) iVar.f1923c).add(pVar);
            }
            ((C0976a) iVar.f1922b).d(pVar);
        }
    }

    public void f(B4.b bVar) {
        i iVar = this.f15687a;
        iVar.getClass();
        Log.isLoggable("FirebaseCrashlytics", 3);
        X3.a aVar = (X3.a) bVar.get();
        C1867d dVar = new C1867d(aVar, 26);
        n nVar = new n(14, false);
        X3.b bVar2 = (X3.b) aVar;
        e b9 = bVar2.b("clx", nVar);
        if (b9 == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            b9 = bVar2.b("crash", nVar);
        }
        if (b9 != null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            h hVar = new h((byte) 0, 29);
            w wVar = new w(dVar, TimeUnit.MILLISECONDS);
            synchronized (iVar) {
                try {
                    Iterator it = ((ArrayList) iVar.f1923c).iterator();
                    while (it.hasNext()) {
                        hVar.d((p) it.next());
                    }
                    nVar.f5931c = hVar;
                    nVar.f5930b = wVar;
                    iVar.f1922b = hVar;
                    iVar.f1921a = wVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void h(Bundle bundle) {
        ((a) this.f15687a.f1921a).h(bundle);
    }
}
