package q8;

import H7.g;
import I8.k;
import I8.l;
import android.support.v4.media.session.h;
import com.bumptech.glide.d;
import d8.C0857a;
import java.nio.charset.Charset;

/* renamed from: q8.O  reason: case insensitive filesystem */
public final class C1631O {
    public static C1630N a(k kVar, C1659y yVar, long j) {
        kotlin.jvm.internal.k.f(kVar, "<this>");
        return new C1630N(kVar, yVar, j);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [I8.i, java.lang.Object, I8.k] */
    public static C1630N b(l lVar, C1659y yVar) {
        kotlin.jvm.internal.k.f(lVar, "<this>");
        ? obj = new Object();
        obj.F0(lVar);
        return a(obj, yVar, (long) lVar.d());
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [I8.i, java.lang.Object, I8.k] */
    public static C1630N c(String str, C1659y yVar) {
        kotlin.jvm.internal.k.f(str, "<this>");
        g f9 = d.f(yVar);
        Charset charset = (Charset) f9.f2047a;
        C1659y yVar2 = (C1659y) f9.f2048b;
        ? obj = new Object();
        kotlin.jvm.internal.k.f(charset, "charset");
        int length = str.length();
        kotlin.jvm.internal.k.f(str, "string");
        kotlin.jvm.internal.k.f(charset, "charset");
        if (length < 0) {
            throw new IllegalArgumentException(h.m(length, 0, "endIndex < beginIndex: ", " < ").toString());
        } else if (length <= str.length()) {
            if (charset.equals(C0857a.f15772a)) {
                obj.M0(str, 0, length);
            } else {
                String substring = str.substring(0, length);
                kotlin.jvm.internal.k.e(substring, "substring(...)");
                byte[] bytes = substring.getBytes(charset);
                kotlin.jvm.internal.k.e(bytes, "getBytes(...)");
                obj.G0(bytes, 0, bytes.length);
            }
            return a(obj, yVar2, obj.f2893b);
        } else {
            StringBuilder r7 = h.r(length, "endIndex > string.length: ", " > ");
            r7.append(str.length());
            throw new IllegalArgumentException(r7.toString().toString());
        }
    }
}
