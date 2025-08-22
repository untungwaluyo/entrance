package i8;

import L7.d;
import f8.C0952h;
import j8.C1304b;
import j8.C1306d;

/* renamed from: i8.D  reason: case insensitive filesystem */
public final class C1125D extends C1306d {

    /* renamed from: a  reason: collision with root package name */
    public long f17467a;

    /* renamed from: b  reason: collision with root package name */
    public C0952h f17468b;

    public final boolean a(C1304b bVar) {
        C1123B b9 = (C1123B) bVar;
        if (this.f17467a >= 0) {
            return false;
        }
        long j = b9.f17460f;
        if (j < b9.f17461g) {
            b9.f17461g = j;
        }
        this.f17467a = j;
        return true;
    }

    public final d[] b(C1304b bVar) {
        long j = this.f17467a;
        this.f17467a = -1;
        this.f17468b = null;
        return ((C1123B) bVar).t(j);
    }
}
