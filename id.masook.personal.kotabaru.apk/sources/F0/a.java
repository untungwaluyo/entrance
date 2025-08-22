package F0;

import android.content.Intent;
import android.content.IntentSender;
import d.j;
import f.b;
import f.d;
import java.io.Serializable;
import y1.C1868e;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1041a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1042b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1043c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1044d;

    public /* synthetic */ a(int i6, int i9, Object obj, Object obj2) {
        this.f1041a = i9;
        this.f1043c = obj;
        this.f1042b = i6;
        this.f1044d = obj2;
    }

    public final void run() {
        b bVar;
        switch (this.f1041a) {
            case 0:
                ((b) this.f1043c).f1046b.d(this.f1042b, (Serializable) this.f1044d);
                return;
            case 1:
                Object obj = ((C1868e) this.f1044d).f24377b;
                j jVar = (j) this.f1043c;
                String str = (String) jVar.f15487a.get(Integer.valueOf(this.f1042b));
                if (str != null) {
                    d dVar = (d) jVar.f15491e.get(str);
                    if (dVar != null) {
                        bVar = dVar.f15920a;
                    } else {
                        bVar = null;
                    }
                    if (bVar == null) {
                        jVar.f15493g.remove(str);
                        jVar.f15492f.put(str, obj);
                        return;
                    }
                    b bVar2 = dVar.f15920a;
                    if (jVar.f15490d.remove(str)) {
                        bVar2.e(obj);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((j) this.f1043c).a(this.f1042b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f1044d));
                return;
        }
    }
}
