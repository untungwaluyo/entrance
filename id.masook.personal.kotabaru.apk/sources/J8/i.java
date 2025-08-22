package J8;

import d8.l;
import java.util.logging.Logger;

public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3265a = Logger.getLogger("okio.Okio");

    public static final boolean a(AssertionError assertionError) {
        boolean z9;
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        if (message != null) {
            z9 = l.D(message, "getsockname failed", false);
        } else {
            z9 = false;
        }
        if (z9) {
            return true;
        }
        return false;
    }
}
