package d8;

import G6.c;
import I7.C0099a;
import I7.l;
import V.C0211v;
import V3.b;
import a8.C0273c;
import c8.i;
import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class g extends C0099a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f15794a;

    public g(h hVar) {
        this.f15794a = hVar;
    }

    public final int a() {
        return this.f15794a.f15795a.groupCount() + 1;
    }

    public final e b(int i6) {
        h hVar = this.f15794a;
        Matcher matcher = hVar.f15795a;
        C0273c x = C1393f.x(matcher.start(i6), matcher.end(i6));
        if (x.f6748a < 0) {
            return null;
        }
        String group = hVar.f15795a.group(i6);
        k.e(group, "group(...)");
        return new e(group, x);
    }

    public final /* bridge */ boolean contains(Object obj) {
        boolean z9;
        if (obj == null) {
            z9 = true;
        } else {
            z9 = obj instanceof e;
        }
        if (!z9) {
            return false;
        }
        return super.contains((e) obj);
    }

    public final boolean isEmpty() {
        return false;
    }

    public final Iterator iterator() {
        return new C0211v(new i(new l(b.o(this), 1), new c(this, 11)));
    }
}
