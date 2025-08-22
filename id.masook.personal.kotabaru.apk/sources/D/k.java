package d;

import B5.d;
import H7.r;
import V7.a;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.U;
import kotlin.jvm.internal.l;

public final class k extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f15495h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f15496i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(ComponentActivity componentActivity, int i6) {
        super(0);
        this.f15495h = i6;
        this.f15496i = componentActivity;
    }

    public final Object invoke() {
        Bundle bundle;
        ComponentActivity componentActivity = this.f15496i;
        switch (this.f15495h) {
            case 0:
                Application application = componentActivity.getApplication();
                if (componentActivity.getIntent() != null) {
                    bundle = componentActivity.getIntent().getExtras();
                } else {
                    bundle = null;
                }
                return new U(application, componentActivity, bundle);
            case 1:
                componentActivity.reportFullyDrawn();
                return r.f2055a;
            case 2:
                return new m(componentActivity.f6829f, new k(componentActivity, 1));
            default:
                y yVar = new y(new c(componentActivity, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (!kotlin.jvm.internal.k.a(Looper.myLooper(), Looper.getMainLooper())) {
                        new Handler(Looper.getMainLooper()).post(new d((Object) componentActivity, (Object) yVar, 14));
                    } else {
                        int i6 = ComponentActivity.f6824s;
                        componentActivity.f7199a.a(new g(yVar, componentActivity));
                    }
                }
                return yVar;
        }
    }
}
