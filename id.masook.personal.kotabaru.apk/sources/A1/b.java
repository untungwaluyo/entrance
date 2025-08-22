package A1;

import java.io.IOException;
import java.util.Locale;

public final class b extends IOException {
    public /* synthetic */ b(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(long j, long j5, int i6, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat("Pos: " + j + ", limit: " + j5 + ", len: " + i6), indexOutOfBoundsException);
        Locale locale = Locale.US;
    }

    public b(String str, int i6, IOException iOException) {
        super(str + ", status code: " + i6, iOException);
    }

    public b(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }
}
