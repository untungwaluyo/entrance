package y0;

import androidx.lifecycle.P;
import androidx.lifecycle.X;
import u.j;

/* renamed from: y0.a  reason: case insensitive filesystem */
public class C1863a extends X {

    /* renamed from: c  reason: collision with root package name */
    public static final P f24366c = new P(3);

    /* renamed from: b  reason: collision with root package name */
    public final j f24367b = new j();

    public final void d() {
        j jVar = this.f24367b;
        int i6 = jVar.f23411c;
        if (i6 <= 0) {
            Object[] objArr = jVar.f23410b;
            for (int i9 = 0; i9 < i6; i9++) {
                objArr[i9] = null;
            }
            jVar.f23411c = 0;
            return;
        }
        throw kotlin.jvm.internal.j.d(jVar.f23410b[0]);
    }
}
