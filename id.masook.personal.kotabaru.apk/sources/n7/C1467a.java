package n7;

import kotlin.jvm.internal.k;

/* renamed from: n7.a  reason: case insensitive filesystem */
public class C1467a extends RuntimeException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1467a(RuntimeException runtimeException, String str) {
        super(str, runtimeException);
        k.g(str, "message");
    }
}
