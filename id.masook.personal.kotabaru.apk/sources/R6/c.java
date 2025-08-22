package R6;

import L5.h;
import android.view.View;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5059a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f5060b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5061c;

    public /* synthetic */ c(f fVar, int i6, int i9) {
        this.f5059a = i9;
        this.f5060b = fVar;
        this.f5061c = i6;
    }

    public final void onClick(View view) {
        switch (this.f5059a) {
            case 0:
                f fVar = this.f5060b;
                fVar.f5071e.c((h) fVar.f5070d.get(this.f5061c));
                return;
            default:
                f fVar2 = this.f5060b;
                fVar2.f5071e.c((h) fVar2.f5070d.get(this.f5061c));
                return;
        }
    }
}
