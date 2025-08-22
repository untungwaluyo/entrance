package D4;

import kotlin.jvm.internal.j;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public String f624a;

    /* renamed from: b  reason: collision with root package name */
    public int f625b;

    /* renamed from: c  reason: collision with root package name */
    public String f626c;

    /* renamed from: d  reason: collision with root package name */
    public String f627d;

    /* renamed from: e  reason: collision with root package name */
    public Long f628e;

    /* renamed from: f  reason: collision with root package name */
    public Long f629f;

    /* renamed from: g  reason: collision with root package name */
    public String f630g;

    public final b a() {
        String str;
        if (this.f625b == 0) {
            str = " registrationStatus";
        } else {
            str = "";
        }
        if (this.f628e == null) {
            str = str.concat(" expiresInSecs");
        }
        if (this.f629f == null) {
            str = j.f(str, " tokenCreationEpochInSecs");
        }
        if (str.isEmpty()) {
            return new b(this.f624a, this.f625b, this.f626c, this.f627d, this.f628e.longValue(), this.f629f.longValue(), this.f630g);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }
}
