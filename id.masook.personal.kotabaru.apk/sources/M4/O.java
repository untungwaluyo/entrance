package M4;

public final class O {

    /* renamed from: a  reason: collision with root package name */
    public final Y f3968a;

    /* renamed from: b  reason: collision with root package name */
    public final C0120b f3969b;

    public O(Y y8, C0120b bVar) {
        this.f3968a = y8;
        this.f3969b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o5 = (O) obj;
        o5.getClass();
        if (this.f3968a.equals(o5.f3968a) && this.f3969b.equals(o5.f3969b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f3968a.hashCode();
        return this.f3969b.hashCode() + ((hashCode + (C0132n.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + C0132n.SESSION_START + ", sessionData=" + this.f3968a + ", applicationInfo=" + this.f3969b + ')';
    }
}
