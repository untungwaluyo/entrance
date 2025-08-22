package I0;

import I7.u;
import java.util.Collections;
import java.util.Set;
import kotlin.jvm.internal.k;

public final class A {

    /* renamed from: a  reason: collision with root package name */
    public final C0051h f2149a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f2150b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f2151c;

    /* renamed from: d  reason: collision with root package name */
    public final Set f2152d;

    public A(C0051h hVar, int[] iArr, String[] strArr) {
        Set set;
        k.f(hVar, "observer");
        k.f(iArr, "tableIds");
        k.f(strArr, "tableNames");
        this.f2149a = hVar;
        this.f2150b = iArr;
        this.f2151c = strArr;
        if (iArr.length == strArr.length) {
            if (strArr.length == 0) {
                set = u.f2838a;
            } else {
                set = Collections.singleton(strArr[0]);
                k.e(set, "singleton(...)");
            }
            this.f2152d = set;
            return;
        }
        throw new IllegalStateException("Check failed.");
    }
}
