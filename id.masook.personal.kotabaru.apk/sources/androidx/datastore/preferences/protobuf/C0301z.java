package androidx.datastore.preferences.protobuf;

import java.io.Serializable;

/* renamed from: androidx.datastore.preferences.protobuf.z  reason: case insensitive filesystem */
public enum C0301z {
    VOID(Void.class, (int) null),
    INT(r7, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(C0283g.class, C0283g.f7426c),
    ENUM(r7, (int) null),
    MESSAGE(Object.class, (int) null);

    /* access modifiers changed from: public */
    C0301z(Class cls, Serializable serializable) {
    }
}
