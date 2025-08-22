package com.google.protobuf;

public final class U implements E0 {

    /* renamed from: b  reason: collision with root package name */
    public static final U f14448b = new U(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14449a;

    public /* synthetic */ U(int i6) {
        this.f14449a = i6;
    }

    public final Y0 a(Class cls) {
        switch (this.f14449a) {
            case 0:
                Class cls2 = C0656b0.class;
                if (cls2.isAssignableFrom(cls)) {
                    try {
                        return (Y0) C0656b0.getDefaultInstance(cls.asSubclass(cls2)).buildMessageInfo();
                    } catch (Exception e9) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
                    }
                } else {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    public final boolean b(Class cls) {
        switch (this.f14449a) {
            case 0:
                return C0656b0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
