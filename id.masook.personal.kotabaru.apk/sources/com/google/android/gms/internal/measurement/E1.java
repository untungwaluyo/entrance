package com.google.android.gms.internal.measurement;

import A1.c;
import S3.d;
import android.content.Context;

public final class E1 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13223a;

    /* renamed from: b  reason: collision with root package name */
    public final d f13224b;

    public E1(Context context, d dVar) {
        this.f13223a = context;
        this.f13224b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof E1) {
            E1 e12 = (E1) obj;
            if (this.f13223a.equals(e12.f13223a)) {
                d dVar = e12.f13224b;
                d dVar2 = this.f13224b;
                if (dVar2 != null ? dVar2.equals(dVar) : dVar == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f13223a.hashCode() ^ 1000003;
        d dVar = this.f13224b;
        if (dVar == null) {
            i6 = 0;
        } else {
            i6 = dVar.hashCode();
        }
        return (hashCode * 1000003) ^ i6;
    }

    public final String toString() {
        String obj = this.f13223a.toString();
        int length = obj.length();
        String valueOf = String.valueOf(this.f13224b);
        StringBuilder sb = new StringBuilder(length + 45 + valueOf.length() + 1);
        c.p(sb, "FlagsContext{context=", obj, ", hermeticFileOverrides=", valueOf);
        sb.append("}");
        return sb.toString();
    }
}
