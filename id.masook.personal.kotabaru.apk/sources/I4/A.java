package I4;

import A1.c;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.jvm.internal.j;

public final class A {

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f2574d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* renamed from: a  reason: collision with root package name */
    public final String f2575a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2576b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2577c;

    public A(String str, String str2) {
        String str3;
        if (str2 == null || !str2.startsWith("/topics/")) {
            str3 = str2;
        } else {
            str3 = str2.substring(8);
        }
        if (str3 == null || !f2574d.matcher(str3).matches()) {
            throw new IllegalArgumentException(c.k("Invalid topic name: ", str3, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
        }
        this.f2575a = str3;
        this.f2576b = str;
        this.f2577c = j.g(str, "!", str2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        if (!this.f2575a.equals(a3.f2575a) || !this.f2576b.equals(a3.f2576b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2576b, this.f2575a});
    }
}
