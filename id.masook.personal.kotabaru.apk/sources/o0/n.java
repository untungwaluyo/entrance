package O0;

import kotlin.jvm.internal.k;

public final class n implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final int f4435a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4436b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4437c;

    /* renamed from: d  reason: collision with root package name */
    public final String f4438d;

    public n(int i6, int i9, String str, String str2) {
        k.f(str, "from");
        k.f(str2, "to");
        this.f4435a = i6;
        this.f4436b = i9;
        this.f4437c = str;
        this.f4438d = str2;
    }

    public final int compareTo(Object obj) {
        n nVar = (n) obj;
        k.f(nVar, "other");
        int i6 = this.f4435a - nVar.f4435a;
        if (i6 == 0) {
            return this.f4436b - nVar.f4436b;
        }
        return i6;
    }
}
