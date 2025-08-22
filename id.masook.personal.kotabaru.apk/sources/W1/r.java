package W1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import i.C1093t;

public final class r extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6178a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6179b;

    public /* synthetic */ r(Object obj, int i6) {
        this.f6178a = i6;
        this.f6179b = obj;
    }

    public final void onReceive(Context context, Intent intent) {
        switch (this.f6178a) {
            case 0:
                t tVar = (t) this.f6179b;
                tVar.getClass();
                t.f6182g.execute(new s(tVar, 2));
                return;
            default:
                ((C1093t) this.f6179b).h();
                return;
        }
    }
}
