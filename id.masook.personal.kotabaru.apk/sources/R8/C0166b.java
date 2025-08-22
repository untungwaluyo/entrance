package R8;

import A8.c;
import D8.a;
import T8.w;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import q8.C1625I;
import q8.C1632P;
import y1.C1868e;

/* renamed from: R8.b  reason: case insensitive filesystem */
public final class C0166b extends C0174j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5186a;

    public /* synthetic */ C0166b(int i6) {
        this.f5186a = i6;
    }

    public C0175k a(Type type) {
        switch (this.f5186a) {
            case 0:
                if (C1625I.class.isAssignableFrom(X.h(type))) {
                    return C0165a.f5181d;
                }
                return null;
            default:
                return super.a(type);
        }
    }

    public final C0175k b(Type type, Annotation[] annotationArr, a aVar) {
        switch (this.f5186a) {
            case 0:
                if (type == C1632P.class) {
                    if (X.l(annotationArr, w.class)) {
                        return C0165a.f5182e;
                    }
                    return C0165a.f5180c;
                } else if (type == Void.class) {
                    return C0165a.f5184g;
                } else {
                    if (X.m(type)) {
                        return C0165a.f5183f;
                    }
                    return null;
                }
            default:
                if (X.h(type) != c.D()) {
                    return null;
                }
                return new C1868e(aVar.u(X.g(0, (ParameterizedType) type), annotationArr), 14);
        }
    }
}
