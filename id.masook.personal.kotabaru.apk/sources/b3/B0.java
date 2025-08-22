package b3;

public enum B0 {
    UNINITIALIZED("uninitialized"),
    POLICY("eu_consent_policy"),
    DENIED("denied"),
    GRANTED("granted");
    

    /* renamed from: a  reason: collision with root package name */
    public final String f8029a;

    /* access modifiers changed from: public */
    B0(String str) {
        this.f8029a = str;
    }

    public final String toString() {
        return this.f8029a;
    }
}
