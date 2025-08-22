package d;

import androidx.activity.ComponentActivity;
import kotlin.jvm.internal.k;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15472a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f15473b;

    public /* synthetic */ c(ComponentActivity componentActivity, int i6) {
        this.f15472a = i6;
        this.f15473b = componentActivity;
    }

    public final void run() {
        ComponentActivity componentActivity = this.f15473b;
        switch (this.f15472a) {
            case 0:
                int i6 = ComponentActivity.f6824s;
                componentActivity.invalidateOptionsMenu();
                return;
            default:
                try {
                    c.super.onBackPressed();
                    return;
                } catch (IllegalStateException e9) {
                    if (!k.a(e9.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e9;
                    }
                    return;
                } catch (NullPointerException e10) {
                    if (!k.a(e10.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e10;
                    }
                    return;
                }
        }
    }
}
