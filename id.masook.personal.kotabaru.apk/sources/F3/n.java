package F3;

import E3.a;
import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

public final class n extends t {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1266c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Matrix f1267d;

    public n(ArrayList arrayList, Matrix matrix) {
        this.f1266c = arrayList;
        this.f1267d = matrix;
    }

    public final void a(Matrix matrix, a aVar, int i6, Canvas canvas) {
        Iterator it = this.f1266c.iterator();
        while (it.hasNext()) {
            ((t) it.next()).a(this.f1267d, aVar, i6, canvas);
        }
    }
}
