package q2;

import android.content.Context;
import r2.C1670b;
import w2.j;

/* renamed from: q2.e  reason: case insensitive filesystem */
public final class C1608e implements C1670b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22329a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f22330b;

    public /* synthetic */ C1608e(Object obj, int i6) {
        this.f22329a = i6;
        this.f22330b = obj;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, y2.a] */
    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Object, y2.a] */
    public final Object get() {
        switch (this.f22329a) {
            case 0:
                return new C1607d((Context) ((C1608e) this.f22330b).f22330b, new Object(), new Object());
            case 1:
                String packageName = ((Context) ((C1608e) this.f22330b).f22330b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
            case 2:
                return new j((Context) ((C1608e) this.f22330b).f22330b, "com.google.android.datatransport.events", Integer.valueOf(j.f23905d).intValue());
            default:
                return this.f22330b;
        }
    }
}
