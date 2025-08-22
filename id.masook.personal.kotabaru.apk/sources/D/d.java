package d;

import Q0.a;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0320t;
import androidx.lifecycle.C0322v;

public final /* synthetic */ class d implements C0320t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15474a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15475b;

    public /* synthetic */ d(Object obj, int i6) {
        this.f15474a = i6;
        this.f15475b = obj;
    }

    public final void a(C0322v vVar, C0315n nVar) {
        Window window;
        View peekDecorView;
        switch (this.f15474a) {
            case 0:
                int i6 = ComponentActivity.f6824s;
                if (nVar == C0315n.ON_STOP && (window = ((ComponentActivity) this.f15475b).getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    return;
                }
                return;
            case 1:
                ComponentActivity componentActivity = (ComponentActivity) this.f15475b;
                int i9 = ComponentActivity.f6824s;
                if (nVar == C0315n.ON_DESTROY) {
                    componentActivity.f6825b.f1152b = null;
                    if (!componentActivity.isChangingConfigurations()) {
                        componentActivity.f().a();
                    }
                    i iVar = componentActivity.f6829f;
                    ComponentActivity componentActivity2 = iVar.f15486d;
                    componentActivity2.getWindow().getDecorView().removeCallbacks(iVar);
                    componentActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                    return;
                }
                return;
            default:
                C0315n nVar2 = C0315n.ON_START;
                a aVar = (a) this.f15475b;
                if (nVar == nVar2) {
                    aVar.f4673h = true;
                    return;
                } else if (nVar == C0315n.ON_STOP) {
                    aVar.f4673h = false;
                    return;
                } else {
                    return;
                }
        }
    }
}
