package M4;

import O2.a;
import android.os.Message;
import java.util.Comparator;

public final class b0 implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return a.b(Long.valueOf(((Message) obj).getWhen()), Long.valueOf(((Message) obj2).getWhen()));
    }
}
