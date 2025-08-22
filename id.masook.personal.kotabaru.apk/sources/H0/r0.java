package H0;

import androidx.recyclerview.widget.RecyclerView;

public final class r0 extends b0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1772a = false;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L f1773b;

    public r0(L l5) {
        this.f1773b = l5;
    }

    public final void a(RecyclerView recyclerView, int i6) {
        if (i6 == 0 && this.f1772a) {
            this.f1772a = false;
            this.f1773b.g();
        }
    }

    public final void b(RecyclerView recyclerView, int i6, int i9) {
        if (i6 != 0 || i9 != 0) {
            this.f1772a = true;
        }
    }
}
