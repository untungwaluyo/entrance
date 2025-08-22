package S4;

public final class i {

    /* renamed from: d  reason: collision with root package name */
    public static final i f5288d = new i("", "", false);

    /* renamed from: a  reason: collision with root package name */
    public final String f5289a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5290b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5291c;

    static {
        new i("\n", "  ", true);
    }

    public i(String str, String str2, boolean z9) {
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        } else if (str2.matches("[ \t]*")) {
            this.f5289a = str;
            this.f5290b = str2;
            this.f5291c = z9;
        } else {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
    }
}
