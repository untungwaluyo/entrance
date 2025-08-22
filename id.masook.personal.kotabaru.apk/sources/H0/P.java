package H0;

import android.database.Observable;
import c5.C0459a;

public final class P extends Observable {
    public final boolean a() {
        return !this.mObservers.isEmpty();
    }

    public final void b() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((Q) this.mObservers.get(size)).a();
        }
    }

    public final void c(int i6, int i9) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((Q) this.mObservers.get(size)).e(i6, i9);
        }
    }

    public final void d(int i6, int i9, C0459a aVar) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((Q) this.mObservers.get(size)).c(i6, i9, aVar);
        }
    }

    public final void e(int i6, int i9) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((Q) this.mObservers.get(size)).d(i6, i9);
        }
    }

    public final void f(int i6, int i9) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((Q) this.mObservers.get(size)).f(i6, i9);
        }
    }
}
