package b3;

import E2.e;
import I2.D;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: b3.e0  reason: case insensitive filesystem */
public final class C0348e0 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final K1 f8548a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f8549b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f8550c;

    public C0348e0(K1 k12) {
        D.g(k12);
        this.f8548a = k12;
    }

    public final void a() {
        K1 k12 = this.f8548a;
        k12.k0();
        k12.c().m();
        k12.c().m();
        if (this.f8549b) {
            k12.a().f8428o.a("Unregistering connectivity change receiver");
            this.f8549b = false;
            this.f8550c = false;
            try {
                k12.f8246l.f8732a.unregisterReceiver(this);
            } catch (IllegalArgumentException e9) {
                k12.a().f8421g.b(e9, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    public final void onReceive(Context context, Intent intent) {
        K1 k12 = this.f8548a;
        k12.k0();
        String action = intent.getAction();
        k12.a().f8428o.b(action, "NetworkBroadcastReceiver received action");
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            C0342c0 c0Var = k12.f8237b;
            K1.S(c0Var);
            boolean G9 = c0Var.G();
            if (this.f8550c != G9) {
                this.f8550c = G9;
                k12.c().v(new e(this, G9));
                return;
            }
            return;
        }
        k12.a().j.b(action, "NetworkBroadcastReceiver received unknown action");
    }
}
