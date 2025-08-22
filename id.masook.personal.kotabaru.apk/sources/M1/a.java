package M1;

import I8.C0102b;
import java.util.concurrent.ThreadFactory;

public final class a implements ThreadFactory {
    public final Thread newThread(Runnable runnable) {
        return new C0102b(runnable);
    }
}
