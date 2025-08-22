package s0;

import U.a;
import android.content.Intent;
import android.content.res.Configuration;
import androidx.fragment.app.FragmentActivity;

public final /* synthetic */ class r implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23113a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f23114b;

    public /* synthetic */ r(FragmentActivity fragmentActivity, int i6) {
        this.f23113a = i6;
        this.f23114b = fragmentActivity;
    }

    public final void a(Object obj) {
        switch (this.f23113a) {
            case 0:
                Configuration configuration = (Configuration) obj;
                this.f23114b.f7541t.g();
                return;
            default:
                Intent intent = (Intent) obj;
                this.f23114b.f7541t.g();
                return;
        }
    }
}
