package Y4;

import V4.C0225g;
import java.sql.Timestamp;
import java.util.Date;

public final class e extends C0225g {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6509c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i6, Class cls) {
        super(cls);
        this.f6509c = i6;
    }

    public final Date a(Date date) {
        switch (this.f6509c) {
            case 0:
                return new java.sql.Date(date.getTime());
            default:
                return new Timestamp(date.getTime());
        }
    }
}
