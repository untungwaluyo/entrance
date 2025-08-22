package j6;

import W6.a;
import W6.e;
import android.content.Context;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19716a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity f19717b;

    public /* synthetic */ h(MainActivity mainActivity, int i6) {
        this.f19716a = i6;
        this.f19717b = mainActivity;
    }

    public final void run() {
        switch (this.f19716a) {
            case 0:
                MainActivity mainActivity = this.f19717b;
                e.n(mainActivity.t(), mainActivity.u().j());
                return;
            default:
                MainActivity mainActivity2 = this.f19717b;
                Context applicationContext = mainActivity2.getApplicationContext();
                k.e(applicationContext, "getApplicationContext(...)");
                String string = mainActivity2.getString(R.string.sinkronDataBerhasil);
                k.e(string, "getString(...)");
                a.j(applicationContext, string);
                mainActivity2.G();
                return;
        }
    }
}
