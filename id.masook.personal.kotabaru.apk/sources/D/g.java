package d;

import R.a;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0320t;
import androidx.lifecycle.C0322v;

public final /* synthetic */ class g implements C0320t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f15480a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f15481b;

    public /* synthetic */ g(y yVar, ComponentActivity componentActivity) {
        this.f15480a = yVar;
        this.f15481b = componentActivity;
    }

    public final void a(C0322v vVar, C0315n nVar) {
        int i6 = ComponentActivity.f6824s;
        if (nVar == C0315n.ON_CREATE) {
            OnBackInvokedDispatcher a3 = a.a(this.f15481b);
            y yVar = this.f15480a;
            yVar.f15531e = a3;
            yVar.d(yVar.f15533g);
        }
    }
}
