package com.google.android.gms.internal.measurement;

import A1.c;

public final class C {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f13208b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f13209a;

    public C(int i6) {
        this.f13209a = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c9 = (C) obj;
        c9.getClass();
        int i6 = this.f13209a;
        if (i6 == 0) {
            throw null;
        } else if (i6 == c9.f13209a) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int i6 = this.f13209a;
        if (i6 != 0) {
            return ((i6 ^ -485106924) * 583896283) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        String str;
        int i6 = this.f13209a;
        if (i6 == 1) {
            str = "ALL_CHECKS";
        } else if (i6 == 2) {
            str = "SKIP_COMPLIANCE_CHECK";
        } else if (i6 == 3) {
            str = "SKIP_SECURITY_CHECK";
        } else if (i6 != 4) {
            str = "null";
        } else {
            str = "NO_CHECKS";
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder("READ_AND_WRITE".length() + length + "".length() + 73 + 91 + 1);
        c.p(sb, "FileComplianceOptions{fileOwner=, hasDifferentDmaOwner=false, fileChecks=", str, ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=", "READ_AND_WRITE");
        sb.append("}");
        return sb.toString();
    }
}
