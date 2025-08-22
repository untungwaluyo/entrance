package S4;

import V4.C0231m;
import V4.f0;
import a5.b;
import java.io.IOException;
import java.io.StringWriter;

public abstract class q {
    public String a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            b bVar = new b(stringWriter);
            bVar.f6721h = 1;
            f0.f6040z.getClass();
            C0231m.e(bVar, this);
            return stringWriter.toString();
        } catch (IOException e9) {
            throw new AssertionError(e9);
        }
    }
}
