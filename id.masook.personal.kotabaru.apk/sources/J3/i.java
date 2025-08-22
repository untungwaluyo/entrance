package J3;

import a1.f;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

public final class i implements f {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f3123a;

    /* renamed from: b  reason: collision with root package name */
    public int f3124b;

    /* renamed from: c  reason: collision with root package name */
    public int f3125c;

    public i(TabLayout tabLayout) {
        this.f3123a = new WeakReference(tabLayout);
    }

    public final void a(int i6) {
        this.f3124b = this.f3125c;
        this.f3125c = i6;
        TabLayout tabLayout = (TabLayout) this.f3123a.get();
        if (tabLayout != null) {
            tabLayout.f14157T = this.f3125c;
        }
    }

    public final void b(int i6) {
        boolean z9;
        h hVar;
        TabLayout tabLayout = (TabLayout) this.f3123a.get();
        if (tabLayout != null && tabLayout.getSelectedTabPosition() != i6 && i6 < tabLayout.getTabCount()) {
            int i9 = this.f3125c;
            if (i9 == 0 || (i9 == 2 && this.f3124b == 0)) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (i6 < 0 || i6 >= tabLayout.getTabCount()) {
                hVar = null;
            } else {
                hVar = (h) tabLayout.f14160b.get(i6);
            }
            tabLayout.f(hVar, z9);
        }
    }

    public final void c(float f9, int i6, int i9) {
        boolean z9;
        boolean z10;
        TabLayout tabLayout = (TabLayout) this.f3123a.get();
        if (tabLayout != null) {
            int i10 = this.f3125c;
            if (i10 != 2 || this.f3124b == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (i10 == 2 && this.f3124b == 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            tabLayout.h(i6, f9, z9, z10, false);
        }
    }
}
