package androidx.datastore.preferences.protobuf;

import java.util.Collections;

/* renamed from: androidx.datastore.preferences.protobuf.m  reason: case insensitive filesystem */
public final class C0289m {

    /* renamed from: a  reason: collision with root package name */
    public static volatile C0289m f7464a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0289m f7465b;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.datastore.preferences.protobuf.m, java.lang.Object] */
    static {
        ? obj = new Object();
        Collections.emptyMap();
        f7465b = obj;
    }

    public static C0289m a() {
        Q q5 = Q.f7380c;
        C0289m mVar = f7464a;
        if (mVar == null) {
            synchronized (C0289m.class) {
                try {
                    mVar = f7464a;
                    if (mVar == null) {
                        Class cls = C0288l.f7463a;
                        C0289m mVar2 = null;
                        if (cls != null) {
                            try {
                                mVar2 = (C0289m) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke((Object) null, new Object[0]);
                            } catch (Exception unused) {
                            }
                        }
                        if (mVar2 == null) {
                            mVar2 = f7465b;
                        }
                        f7464a = mVar2;
                        mVar = mVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mVar;
    }
}
