package K7;

import java.util.Comparator;
import kotlin.jvm.internal.k;

public final class a implements Comparator {

    /* renamed from: b  reason: collision with root package name */
    public static final a f3607b = new a(0);

    /* renamed from: c  reason: collision with root package name */
    public static final a f3608c = new a(1);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3609a;

    public /* synthetic */ a(int i6) {
        this.f3609a = i6;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.f3609a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                k.f(comparable, "a");
                k.f(comparable2, "b");
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                k.f(comparable3, "a");
                k.f(comparable4, "b");
                return comparable4.compareTo(comparable3);
        }
    }

    public final Comparator reversed() {
        switch (this.f3609a) {
            case 0:
                return f3608c;
            default:
                return f3607b;
        }
    }
}
