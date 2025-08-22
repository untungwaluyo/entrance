package Y4;

import Y4.a;
import Y4.b;
import java.sql.Date;
import java.sql.Timestamp;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f6510a;

    /* renamed from: b  reason: collision with root package name */
    public static final e f6511b;

    /* renamed from: c  reason: collision with root package name */
    public static final e f6512c;

    /* renamed from: d  reason: collision with root package name */
    public static final a.C0000a f6513d;

    /* renamed from: e  reason: collision with root package name */
    public static final b.a f6514e;

    /* renamed from: f  reason: collision with root package name */
    public static final c f6515f;

    static {
        boolean z9;
        try {
            Class.forName("java.sql.Date");
            z9 = true;
        } catch (ClassNotFoundException unused) {
            z9 = false;
        }
        f6510a = z9;
        if (z9) {
            f6511b = new e(0, Date.class);
            f6512c = new e(1, Timestamp.class);
            f6513d = a.f6503b;
            f6514e = b.f6505b;
            f6515f = d.f6507b;
            return;
        }
        f6511b = null;
        f6512c = null;
        f6513d = null;
        f6514e = null;
        f6515f = null;
    }
}
