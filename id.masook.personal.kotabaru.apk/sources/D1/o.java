package d1;

import S0.b;
import S0.c;
import S0.d;
import S0.e;
import T0.h;
import android.content.Context;
import kotlin.jvm.internal.k;

public final /* synthetic */ class o implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f15627a;

    public /* synthetic */ o(Context context) {
        this.f15627a = context;
    }

    public e j(c cVar) {
        Context context = this.f15627a;
        b bVar = (b) cVar.f5262e;
        k.f(bVar, "callback");
        String str = (String) cVar.f5261d;
        if (str != null && str.length() != 0) {
            return new h(context, str, bVar, true, true);
        }
        throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
    }
}
