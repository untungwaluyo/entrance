package x8;

import android.support.v4.media.session.h;
import java.io.IOException;

public abstract class s {
    public static int a(int i6, int i9, int i10) {
        if ((i9 & 8) != 0) {
            i6--;
        }
        if (i10 <= i6) {
            return i6 - i10;
        }
        throw new IOException(h.m(i10, i6, "PROTOCOL_ERROR padding ", " > remaining length "));
    }
}
