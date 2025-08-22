package q7;

import B7.b;
import android.view.OrientationEventListener;
import dagger.android.support.DaggerAppCompatActivity;
import kotlin.jvm.internal.k;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public b f22375a;

    /* renamed from: b  reason: collision with root package name */
    public f f22376b;

    /* renamed from: c  reason: collision with root package name */
    public final g f22377c;

    /* renamed from: d  reason: collision with root package name */
    public final o7.e f22378d;

    /* JADX WARNING: type inference failed for: r0v1, types: [q7.g, android.view.OrientationEventListener] */
    public e(DaggerAppCompatActivity daggerAppCompatActivity, o7.e eVar) {
        k.g(eVar, "device");
        ? orientationEventListener = new OrientationEventListener(daggerAppCompatActivity);
        this.f22377c = orientationEventListener;
        this.f22378d = eVar;
        b bVar = new b(this, 9);
        this.f22376b = new f(c.f22372c, eVar.b());
        orientationEventListener.f22381a = bVar;
    }
}
