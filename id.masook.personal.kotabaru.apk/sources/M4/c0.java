package M4;

import H7.r;
import I4.w;
import I7.n;
import L7.d;
import M7.a;
import N7.j;
import V3.b;
import V7.p;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.bumptech.glide.c;
import f8.C0964u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;

public final class c0 extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4033e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ w f4034f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ ArrayList f4035g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c0(w wVar, ArrayList arrayList, d dVar) {
        super(2, dVar);
        this.f4034f = wVar;
        this.f4035g = arrayList;
    }

    public final d d(d dVar, Object obj) {
        return new c0(this.f4034f, this.f4035g, dVar);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, java.util.Comparator] */
    public final Object g(Object obj) {
        Object obj2 = a.f4149a;
        int i6 = this.f4033e;
        if (i6 == 0) {
            c.p(obj);
            N4.c cVar = N4.c.f4282a;
            this.f4033e = 1;
            obj = cVar.b(this);
            if (obj == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Map map = (Map) obj;
        if (!map.isEmpty()) {
            Collection values = map.values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                Iterator it = values.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((h4.j) it.next()).f16953a.n()) {
                        ArrayList arrayList = this.f4035g;
                        w wVar = this.f4034f;
                        for (Message message : n.l0(n.X(b.H(w.a(wVar, arrayList, 2), w.a(wVar, arrayList, 1))), new Object())) {
                            Messenger messenger = (Messenger) wVar.f2684c;
                            LinkedBlockingDeque linkedBlockingDeque = (LinkedBlockingDeque) wVar.f2685d;
                            if (messenger != null) {
                                try {
                                    int i9 = message.what;
                                    messenger.send(message);
                                } catch (RemoteException unused) {
                                    int i10 = message.what;
                                    if (linkedBlockingDeque.offer(message)) {
                                        linkedBlockingDeque.size();
                                    }
                                }
                            } else if (linkedBlockingDeque.offer(message)) {
                                int i11 = message.what;
                                linkedBlockingDeque.size();
                            } else {
                                int i12 = message.what;
                            }
                        }
                    }
                }
            }
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c0) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
