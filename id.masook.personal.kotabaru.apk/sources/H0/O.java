package H0;

import android.database.Observable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public abstract class O {

    /* renamed from: a  reason: collision with root package name */
    public final P f1582a = new Observable();

    /* renamed from: b  reason: collision with root package name */
    public boolean f1583b = false;

    /* renamed from: c  reason: collision with root package name */
    public final int f1584c = 1;

    public abstract int a();

    public long b(int i6) {
        return -1;
    }

    public int c(int i6) {
        return 0;
    }

    public abstract void e(o0 o0Var, int i6);

    public void f(o0 o0Var, int i6, List list) {
        e(o0Var, i6);
    }

    public abstract o0 g(ViewGroup viewGroup, int i6);

    public final void i() {
        if (!this.f1582a.a()) {
            this.f1583b = true;
            return;
        }
        throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
    }

    public void d(RecyclerView recyclerView) {
    }

    public void h(o0 o0Var) {
    }
}
