package d8;

import com.facebook.stetho.common.Utf8Charset;
import java.nio.charset.Charset;
import kotlin.jvm.internal.k;

/* renamed from: d8.a  reason: case insensitive filesystem */
public abstract class C0857a {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f15772a;

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f15773b;

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f15774c;

    /* renamed from: d  reason: collision with root package name */
    public static volatile Charset f15775d;

    /* renamed from: e  reason: collision with root package name */
    public static volatile Charset f15776e;

    static {
        Charset forName = Charset.forName(Utf8Charset.NAME);
        k.e(forName, "forName(...)");
        f15772a = forName;
        k.e(Charset.forName("UTF-16"), "forName(...)");
        Charset forName2 = Charset.forName("UTF-16BE");
        k.e(forName2, "forName(...)");
        f15773b = forName2;
        Charset forName3 = Charset.forName("UTF-16LE");
        k.e(forName3, "forName(...)");
        f15774c = forName3;
        k.e(Charset.forName("US-ASCII"), "forName(...)");
        k.e(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
