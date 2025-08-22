package g6;

import C.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import d0.g;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.g  reason: case insensitive filesystem */
public final class C0991g extends C0990f {

    /* renamed from: u  reason: collision with root package name */
    public static final SparseIntArray f16588u;

    /* renamed from: t  reason: collision with root package name */
    public long f16589t = -1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16588u = sparseIntArray;
        sparseIntArray.put(R.id.progressBar, 1);
        sparseIntArray.put(R.id.infoText, 2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0991g(View view) {
        super((Object) null, view, 0);
        Object[] C2 = g.C(view, 3, (c) null, f16588u);
        TextView textView = (TextView) C2[2];
        ProgressBar progressBar = (ProgressBar) C2[1];
        ((ConstraintLayout) C2[0]).setTag((Object) null);
        F(view);
        A();
    }

    public final void A() {
        synchronized (this) {
            this.f16589t = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16589t = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16589t != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
