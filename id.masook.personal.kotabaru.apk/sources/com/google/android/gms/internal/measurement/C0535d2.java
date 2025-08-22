package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d2  reason: case insensitive filesystem */
public enum C0535d2 {
    DOUBLE_LIST_PACKED(35, 3, r7),
    SINT64_LIST_PACKED(48, 3, r9);
    

    /* renamed from: d  reason: collision with root package name */
    public static final C0535d2[] f13511d = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f13513a;

    static {
        int i6;
        f13511d = new C0535d2[r1];
        for (C0535d2 d2Var : values()) {
            f13511d[d2Var.f13513a] = d2Var;
        }
    }

    /* access modifiers changed from: public */
    C0535d2(int i6, int i9, C0604r2 r2Var) {
        this.f13513a = i6;
        int i10 = i9 - 1;
        if (i10 == 1) {
            r2Var.getClass();
        } else if (i10 == 3) {
            r2Var.getClass();
        }
        if (i9 == 1) {
            C0604r2 r2Var2 = C0604r2.f13612a;
            r2Var.ordinal();
        }
    }

    public final int a() {
        return this.f13513a;
    }
}
