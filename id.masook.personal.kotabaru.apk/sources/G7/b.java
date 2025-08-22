package g7;

import V7.l;
import b8.C0416d;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.u;
import s7.C1723a;
import v7.C1806a;

public final class b extends h implements l {

    /* renamed from: a  reason: collision with root package name */
    public static final b f16796a = new h(1, kotlin.jvm.internal.b.NO_RECEIVER, (Class) null, (String) null, (String) null, 0);

    public final String getName() {
        return "toAntiBandingMode";
    }

    public final C0416d getOwner() {
        u.f20331a.getClass();
        return new n(C1806a.class, "fotoapparat_release");
    }

    public final String getSignature() {
        return "toAntiBandingMode(Ljava/lang/String;)Lio/fotoapparat/parameter/AntiBandingMode;";
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        k.g(str, "p1");
        switch (str.hashCode()) {
            case 109935:
                if (str.equals("off")) {
                    return C1723a.f23232e;
                }
                break;
            case 1628397:
                if (str.equals("50hz")) {
                    return C1723a.f23230c;
                }
                break;
            case 1658188:
                if (str.equals("60hz")) {
                    return C1723a.f23231d;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    return C1723a.f23229b;
                }
                break;
        }
        return null;
    }
}
