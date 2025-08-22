package I4;

import D8.a;
import K4.b;
import V3.g;
import android.content.Context;
import b4.d;
import b4.p;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
import z4.c;

public final /* synthetic */ class q implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2667a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p f2668b;

    public /* synthetic */ q(p pVar, int i6) {
        this.f2667a = i6;
        this.f2668b = pVar;
    }

    public final Object h(a aVar) {
        switch (this.f2667a) {
            case 0:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(this.f2668b, aVar);
            default:
                return new c((Context) aVar.a(Context.class), ((g) aVar.a(g.class)).d(), aVar.x(z4.d.class), aVar.c(b.class), (Executor) aVar.e(this.f2668b));
        }
    }
}
