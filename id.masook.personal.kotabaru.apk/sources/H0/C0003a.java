package H0;

import c5.C0459a;

/* renamed from: H0.a  reason: case insensitive filesystem */
public final class C0003a {

    /* renamed from: a  reason: collision with root package name */
    public int f1615a;

    /* renamed from: b  reason: collision with root package name */
    public int f1616b;

    /* renamed from: c  reason: collision with root package name */
    public C0459a f1617c;

    /* renamed from: d  reason: collision with root package name */
    public int f1618d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0003a)) {
            return false;
        }
        C0003a aVar = (C0003a) obj;
        int i6 = this.f1615a;
        if (i6 != aVar.f1615a) {
            return false;
        }
        if (i6 == 8 && Math.abs(this.f1618d - this.f1616b) == 1 && this.f1618d == aVar.f1616b && this.f1616b == aVar.f1618d) {
            return true;
        }
        if (this.f1618d != aVar.f1618d || this.f1616b != aVar.f1616b) {
            return false;
        }
        C0459a aVar2 = this.f1617c;
        if (aVar2 != null) {
            if (!aVar2.equals(aVar.f1617c)) {
                return false;
            }
        } else if (aVar.f1617c != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f1615a * 31) + this.f1616b) * 31) + this.f1618d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i6 = this.f1615a;
        if (i6 == 1) {
            str = "add";
        } else if (i6 == 2) {
            str = "rm";
        } else if (i6 == 4) {
            str = "up";
        } else if (i6 != 8) {
            str = "??";
        } else {
            str = "mv";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.f1616b);
        sb.append("c:");
        sb.append(this.f1618d);
        sb.append(",p:");
        sb.append(this.f1617c);
        sb.append("]");
        return sb.toString();
    }
}
