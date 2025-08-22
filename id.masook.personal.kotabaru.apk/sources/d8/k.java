package d8;

import S7.g;
import android.support.v4.media.session.h;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class k implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Pattern f15803a;

    public k(String str) {
        Pattern compile = Pattern.compile(str);
        kotlin.jvm.internal.k.e(compile, "compile(...)");
        this.f15803a = compile;
    }

    public static g b(k kVar, String str) {
        kVar.getClass();
        kotlin.jvm.internal.k.f(str, "input");
        if (str.length() >= 0) {
            return new g(new i(kVar, str, 0), j.f15802a, 2);
        }
        StringBuilder r7 = h.r(0, "Start index out of bounds: ", ", input length: ");
        r7.append(str.length());
        throw new IndexOutOfBoundsException(r7.toString());
    }

    public final h a(String str) {
        kotlin.jvm.internal.k.f(str, "input");
        Matcher matcher = this.f15803a.matcher(str);
        kotlin.jvm.internal.k.e(matcher, "matcher(...)");
        if (!matcher.find(0)) {
            return null;
        }
        return new h(matcher, str);
    }

    public final h c(int i6, String str) {
        kotlin.jvm.internal.k.f(str, "input");
        Matcher region = this.f15803a.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i6, str.length());
        if (region.lookingAt()) {
            return new h(region, str);
        }
        return null;
    }

    public final String d(StringBuilder sb) {
        String replaceAll = this.f15803a.matcher(sb).replaceAll("");
        kotlin.jvm.internal.k.e(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    public final String toString() {
        String pattern = this.f15803a.toString();
        kotlin.jvm.internal.k.e(pattern, "toString(...)");
        return pattern;
    }
}
