package androidx.datastore.preferences.protobuf;

public final class T {

    /* renamed from: a  reason: collision with root package name */
    public final C0296u f7386a;

    /* renamed from: b  reason: collision with root package name */
    public final String f7387b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f7388c;

    /* renamed from: d  reason: collision with root package name */
    public final int f7389d;

    public T(C0296u uVar, String str, Object[] objArr) {
        this.f7386a = uVar;
        this.f7387b = str;
        this.f7388c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f7389d = charAt;
            return;
        }
        char c9 = charAt & 8191;
        int i6 = 1;
        int i9 = 13;
        while (true) {
            int i10 = i6 + 1;
            char charAt2 = str.charAt(i6);
            if (charAt2 >= 55296) {
                c9 |= (charAt2 & 8191) << i9;
                i9 += 13;
                i6 = i10;
            } else {
                this.f7389d = c9 | (charAt2 << i9);
                return;
            }
        }
    }

    public final C0277a a() {
        return this.f7386a;
    }

    public final Object[] b() {
        return this.f7388c;
    }

    public final String c() {
        return this.f7387b;
    }

    public final int d() {
        int i6 = this.f7389d;
        if ((i6 & 1) != 0) {
            return 1;
        }
        if ((i6 & 4) == 4) {
            return 3;
        }
        return 2;
    }
}
