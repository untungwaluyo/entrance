package com.google.protobuf;

import z.e;

public enum Q {
    DOUBLE_LIST_PACKED(35, 3, r7),
    SINT64_LIST_PACKED(48, 3, r18);
    

    /* renamed from: d  reason: collision with root package name */
    public static final Q[] f14436d = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f14438a;

    static {
        int i6;
        Q[] values = values();
        f14436d = new Q[values.length];
        for (Q q5 : values) {
            f14436d[q5.f14438a] = q5;
        }
    }

    /* access modifiers changed from: public */
    Q(int i6, int i9, C0696q0 q0Var) {
        this.f14438a = i6;
        int d9 = e.d(i9);
        if (d9 == 1) {
            q0Var.getClass();
        } else if (d9 == 3) {
            q0Var.getClass();
        }
        if (i9 == 1) {
            q0Var.ordinal();
        }
    }

    public final int a() {
        return this.f14438a;
    }
}
