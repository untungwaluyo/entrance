package p;

import Z.b;
import android.database.Cursor;
import androidx.appcompat.widget.SearchView;

public final class H0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21684a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SearchView f21685b;

    public /* synthetic */ H0(SearchView searchView, int i6) {
        this.f21684a = i6;
        this.f21685b = searchView;
    }

    public final void run() {
        switch (this.f21684a) {
            case 0:
                this.f21685b.u();
                return;
            default:
                b bVar = this.f21685b.f7035P;
                if (bVar instanceof Q0) {
                    bVar.b((Cursor) null);
                    return;
                }
                return;
        }
    }
}
