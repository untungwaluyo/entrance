package p;

import androidx.appcompat.widget.Toolbar;
import o.m;

public final /* synthetic */ class W0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21734a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Toolbar f21735b;

    public /* synthetic */ W0(Toolbar toolbar, int i6) {
        this.f21734a = i6;
        this.f21735b = toolbar;
    }

    public final void run() {
        m mVar;
        switch (this.f21734a) {
            case 0:
                Y0 y02 = this.f21735b.f7117M;
                if (y02 == null) {
                    mVar = null;
                } else {
                    mVar = y02.f21752b;
                }
                if (mVar != null) {
                    mVar.collapseActionView();
                    return;
                }
                return;
            default:
                this.f21735b.n();
                return;
        }
    }
}
