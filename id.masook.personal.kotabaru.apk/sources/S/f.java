package S;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

public final class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5238a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f5239b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f5240c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5241d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f5242e;

    public /* synthetic */ f(String str, Context context, Object obj, int i6, int i9) {
        this.f5238a = i9;
        this.f5239b = str;
        this.f5240c = context;
        this.f5242e = obj;
        this.f5241d = i6;
    }

    public final Object call() {
        int i6 = this.f5241d;
        Object obj = this.f5242e;
        Context context = this.f5240c;
        String str = this.f5239b;
        switch (this.f5238a) {
            case 0:
                Object[] objArr = {(e) obj};
                ArrayList arrayList = new ArrayList(1);
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
                return i.b(str, context, Collections.unmodifiableList(arrayList), i6);
            default:
                try {
                    return i.b(str, context, (List) obj, i6);
                } catch (Throwable unused) {
                    return new h(-3);
                }
        }
    }
}
