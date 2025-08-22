package C4;

import I2.D;

public final class f extends Exception {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(String str) {
        super(str);
        D.e(str, "Detail message must not be empty");
    }
}
