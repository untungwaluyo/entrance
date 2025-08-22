package G5;

import android.view.View;
import android.widget.ImageView;

public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1434a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f1435b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h f1436c;

    public /* synthetic */ b(View view, h hVar, int i6) {
        this.f1434a = i6;
        this.f1435b = view;
        this.f1436c = hVar;
    }

    public final void run() {
        switch (this.f1434a) {
            case 0:
                ((ImageView) this.f1435b).setImageDrawable(this.f1436c);
                return;
            default:
                this.f1435b.setBackground(this.f1436c);
                return;
        }
    }
}
