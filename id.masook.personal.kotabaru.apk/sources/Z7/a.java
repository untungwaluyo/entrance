package Z7;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.k;

public final class a extends Y7.a {
    public final int c(int i6, int i9) {
        return ThreadLocalRandom.current().nextInt(i6, i9);
    }

    public final Random d() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        k.e(current, "current(...)");
        return current;
    }
}
