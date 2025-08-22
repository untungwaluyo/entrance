package androidx.datastore.preferences.protobuf;

import z.e;

/* renamed from: androidx.datastore.preferences.protobuf.q  reason: case insensitive filesystem */
public enum C0293q {
    DOUBLE_LIST_PACKED(35, 3, r7),
    SINT64_LIST_PACKED(48, 3, r18);
    

    /* renamed from: d  reason: collision with root package name */
    public static final C0293q[] f7479d = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f7481a;

    static {
        int i6;
        C0293q[] values = values();
        f7479d = new C0293q[values.length];
        for (C0293q qVar : values) {
            f7479d[qVar.f7481a] = qVar;
        }
    }

    /* access modifiers changed from: public */
    C0293q(int i6, int i9, C0301z zVar) {
        this.f7481a = i6;
        int d9 = e.d(i9);
        if (d9 == 1) {
            zVar.getClass();
        } else if (d9 == 3) {
            zVar.getClass();
        }
        if (i9 == 1) {
            zVar.ordinal();
        }
    }

    public final int a() {
        return this.f7481a;
    }
}
