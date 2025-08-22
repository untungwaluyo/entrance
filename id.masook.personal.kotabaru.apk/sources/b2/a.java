package B2;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f394a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f395b;

    /* renamed from: c  reason: collision with root package name */
    public final String f396c;

    public /* synthetic */ a(String str, boolean z9, int i6) {
        this.f394a = i6;
        this.f396c = str;
        this.f395b = z9;
    }

    public String toString() {
        switch (this.f394a) {
            case 0:
                String str = this.f396c;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
                sb.append("{");
                sb.append(str);
                sb.append("}");
                sb.append(this.f395b);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a(boolean z9, String str, int i6) {
        this.f394a = i6;
        this.f395b = z9;
        this.f396c = str;
    }
}
