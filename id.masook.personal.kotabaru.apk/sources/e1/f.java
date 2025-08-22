package E1;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

public final class f extends ByteArrayOutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f930a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(g gVar, int i6) {
        super(i6);
        this.f930a = gVar;
    }

    public final String toString() {
        int i6 = this.count;
        if (i6 > 0 && this.buf[i6 - 1] == 13) {
            i6--;
        }
        try {
            return new String(this.buf, 0, i6, this.f930a.f932b.name());
        } catch (UnsupportedEncodingException e9) {
            throw new AssertionError(e9);
        }
    }
}
