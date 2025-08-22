package F3;

import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.material.navigation.NavigationView;
import y1.C1868e;

public abstract class v {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1284a = false;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1285b = false;

    /* renamed from: c  reason: collision with root package name */
    public k f1286c;

    /* renamed from: d  reason: collision with root package name */
    public RectF f1287d = new RectF();

    /* renamed from: e  reason: collision with root package name */
    public final Path f1288e = new Path();

    public abstract void a(NavigationView navigationView);

    public abstract boolean b();

    public final void c() {
        k kVar;
        RectF rectF = this.f1287d;
        if (rectF.left <= rectF.right && rectF.top <= rectF.bottom && (kVar = this.f1286c) != null) {
            l.f1254a.a(kVar, 1.0f, rectF, (C1868e) null, this.f1288e);
        }
    }
}
