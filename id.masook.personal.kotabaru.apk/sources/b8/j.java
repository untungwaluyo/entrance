package B8;

import org.conscrypt.Conscrypt;

public abstract class j {
    public static boolean a() {
        Conscrypt.Version version = Conscrypt.version();
        if (version == null) {
            return false;
        }
        if (version.major() != 2) {
            if (version.major() > 2) {
                return true;
            }
            return false;
        } else if (version.minor() != 1) {
            if (version.minor() > 1) {
                return true;
            }
            return false;
        } else if (version.patch() >= 0) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean b() {
        return k.f449b;
    }
}
