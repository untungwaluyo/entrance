package com.google.android.gms.internal.measurement;

public enum R1 implements C0565j2 {
    PURPOSE_RESTRICTION_NOT_ALLOWED(0),
    PURPOSE_RESTRICTION_REQUIRE_CONSENT(1),
    PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST(2),
    PURPOSE_RESTRICTION_UNDEFINED(3),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f13333a;

    /* access modifiers changed from: public */
    R1(int i6) {
        this.f13333a = i6;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f13333a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public final String toString() {
        return Integer.toString(this.f13333a);
    }
}
