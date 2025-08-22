package P3;

import android.os.IBinder;
import android.os.RemoteException;
import f3.C0933j;
import java.util.Iterator;

public final /* synthetic */ class l implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f4553a;

    public /* synthetic */ l(o oVar) {
        this.f4553a = oVar;
    }

    public final void binderDied() {
        o oVar = this.f4553a;
        oVar.f4560b.a("reportBinderDeath", new Object[0]);
        if (oVar.f4567i.get() == null) {
            oVar.f4560b.a("%s : Binder has died.", oVar.f4561c);
            Iterator it = oVar.f4562d.iterator();
            while (it.hasNext()) {
                RemoteException remoteException = new RemoteException(String.valueOf(oVar.f4561c).concat(" : Binder has died."));
                C0933j jVar = ((k) it.next()).f4552a;
                if (jVar != null) {
                    jVar.b(remoteException);
                }
            }
            oVar.f4562d.clear();
            synchronized (oVar.f4564f) {
                oVar.d();
            }
            return;
        }
        throw new ClassCastException();
    }
}
