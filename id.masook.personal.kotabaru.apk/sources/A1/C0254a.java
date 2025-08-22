package a1;

import android.database.DataSetObservable;
import androidx.viewpager.widget.ViewPager;
import s0.C1709q;

/* renamed from: a1.a  reason: case insensitive filesystem */
public abstract class C0254a {

    /* renamed from: a  reason: collision with root package name */
    public final DataSetObservable f6675a = new DataSetObservable();

    public abstract void a(C1709q qVar);

    public abstract void b();

    public final void c() {
        synchronized (this) {
        }
    }

    public abstract void d(ViewPager viewPager);
}
