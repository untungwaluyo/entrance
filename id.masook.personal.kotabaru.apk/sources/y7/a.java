package Y7;

import java.util.Random;

public abstract class a extends d {
    public final int a(int i6) {
        return ((-i6) >> 31) & (d().nextInt() >>> (32 - i6));
    }

    public final int b() {
        return d().nextInt();
    }

    public abstract Random d();
}
