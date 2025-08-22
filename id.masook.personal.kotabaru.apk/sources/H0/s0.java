package H0;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

public final class s0 {

    /* renamed from: a  reason: collision with root package name */
    public int f1778a;

    /* renamed from: b  reason: collision with root package name */
    public int f1779b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1780c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1781d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1782e;

    /* renamed from: f  reason: collision with root package name */
    public int[] f1783f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f1784g;

    public s0(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f1784g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f1778a = -1;
        this.f1779b = Integer.MIN_VALUE;
        this.f1780c = false;
        this.f1781d = false;
        this.f1782e = false;
        int[] iArr = this.f1783f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
