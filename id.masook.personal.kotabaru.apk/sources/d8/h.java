package d8;

import a8.C0273c;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final Matcher f15795a;

    /* renamed from: b  reason: collision with root package name */
    public final String f15796b;

    /* renamed from: c  reason: collision with root package name */
    public final g f15797c = new g(this);

    /* renamed from: d  reason: collision with root package name */
    public f f15798d;

    public h(Matcher matcher, String str) {
        k.f(str, "input");
        this.f15795a = matcher;
        this.f15796b = str;
    }

    public final List a() {
        if (this.f15798d == null) {
            this.f15798d = new f(this);
        }
        f fVar = this.f15798d;
        k.c(fVar);
        return fVar;
    }

    public final C0273c b() {
        Matcher matcher = this.f15795a;
        return C1393f.x(matcher.start(), matcher.end());
    }

    public final h c() {
        int i6;
        Matcher matcher = this.f15795a;
        int end = matcher.end();
        if (matcher.end() == matcher.start()) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        int i9 = end + i6;
        String str = this.f15796b;
        if (i9 > str.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(str);
        k.e(matcher2, "matcher(...)");
        if (!matcher2.find(i9)) {
            return null;
        }
        return new h(matcher2, str);
    }
}
