package H1;

import com.facebook.stetho.common.Utf8Charset;
import java.nio.charset.Charset;
import java.security.MessageDigest;

public interface e {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f1874a = Charset.forName(Utf8Charset.NAME);

    void a(MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
