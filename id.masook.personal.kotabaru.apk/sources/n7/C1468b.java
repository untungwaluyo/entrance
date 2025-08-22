package n7;

import java.util.Collection;
import kotlin.jvm.internal.k;
import s7.C1730h;

/* renamed from: n7.b  reason: case insensitive filesystem */
public final class C1468b extends C1467a {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1468b(Class cls, Collection collection) {
        super((RuntimeException) null, cls.getSimpleName() + " configuration selector couldn't select a value. Supported parameters: " + collection);
        k.g(collection, "supportedParameters");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1468b(C1730h hVar, Class cls, Collection collection) {
        super((RuntimeException) null, cls.getSimpleName() + " configuration selector selected value " + hVar + ". However it's not in the supported set of values. Supported parameters: " + collection);
        k.g(collection, "supportedParameters");
    }
}
