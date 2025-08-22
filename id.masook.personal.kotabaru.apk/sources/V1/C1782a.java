package v1;

import I.y;
import java.util.List;
import s1.e;
import s1.f;
import s1.j;
import s1.n;

/* renamed from: v1.a  reason: case insensitive filesystem */
public final class C1782a extends y {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f23614c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1782a(int i6, List list) {
        super(list);
        this.f23614c = i6;
    }

    public final e f() {
        switch (this.f23614c) {
            case 0:
                return new f(0, (List) this.f2148b);
            case 1:
                return new j(0, (List) this.f2148b);
            case 2:
                return new f(1, (List) this.f2148b);
            case 3:
                return new j(1, (List) this.f2148b);
            case 4:
                return new j(2, (List) this.f2148b);
            case 5:
                return new n((List) this.f2148b);
            default:
                return new f(2, (List) this.f2148b);
        }
    }
}
