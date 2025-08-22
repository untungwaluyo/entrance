package I4;

import B8.g;
import E2.a;
import L8.h;
import com.google.firebase.messaging.FirebaseMessaging;
import f3.C0929f;

public final /* synthetic */ class o implements C0929f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2661a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f2662b;

    public /* synthetic */ o(FirebaseMessaging firebaseMessaging, int i6) {
        this.f2661a = i6;
        this.f2662b = firebaseMessaging;
    }

    public final void i(Object obj) {
        boolean z9;
        switch (this.f2661a) {
            case 0:
                D d9 = (D) obj;
                if (this.f2662b.f14332e.j() && d9.f2595h.a() != null) {
                    synchronized (d9) {
                        z9 = d9.f2594g;
                    }
                    if (!z9) {
                        d9.h(0);
                        return;
                    }
                    return;
                }
                return;
            default:
                a aVar = (a) obj;
                h hVar = FirebaseMessaging.f14325k;
                FirebaseMessaging firebaseMessaging = this.f2662b;
                firebaseMessaging.getClass();
                if (aVar != null) {
                    g.n(aVar.f937a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
