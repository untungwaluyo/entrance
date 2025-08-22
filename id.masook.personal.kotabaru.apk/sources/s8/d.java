package s8;

import I8.G;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import r8.C1681c;

public final class d implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final String f23291a;

    /* renamed from: b  reason: collision with root package name */
    public final long f23292b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f23293c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ g f23294d;

    public d(g gVar, String str, long j, ArrayList arrayList, long[] jArr) {
        k.f(str, "key");
        k.f(jArr, "lengths");
        this.f23294d = gVar;
        this.f23291a = str;
        this.f23292b = j;
        this.f23293c = arrayList;
    }

    public final void close() {
        Iterator it = this.f23293c.iterator();
        while (it.hasNext()) {
            C1681c.b((G) it.next());
        }
    }
}
