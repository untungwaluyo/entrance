package com.google.android.gms.internal.measurement;

import T3.f;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.measurement.b  reason: case insensitive filesystem */
public final class C0522b {

    /* renamed from: d  reason: collision with root package name */
    public static final f f13416d = f.i(3, "_syn", "_err", "_el");

    /* renamed from: a  reason: collision with root package name */
    public String f13417a;

    /* renamed from: b  reason: collision with root package name */
    public final long f13418b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f13419c;

    public C0522b(String str, long j, HashMap hashMap) {
        this.f13417a = str;
        this.f13418b = j;
        HashMap hashMap2 = new HashMap();
        this.f13419c = hashMap2;
        if (hashMap != null) {
            hashMap2.putAll(hashMap);
        }
    }

    public static Object b(Object obj, Object obj2, String str) {
        if (f13416d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    /* renamed from: a */
    public final C0522b clone() {
        return new C0522b(this.f13417a, this.f13418b, new HashMap(this.f13419c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0522b)) {
            return false;
        }
        C0522b bVar = (C0522b) obj;
        if (this.f13418b == bVar.f13418b && this.f13417a.equals(bVar.f13417a)) {
            return this.f13419c.equals(bVar.f13419c);
        }
        return false;
    }

    public final int hashCode() {
        HashMap hashMap = this.f13419c;
        long j = this.f13418b;
        return hashMap.hashCode() + (((this.f13417a.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f13417a;
        String obj = this.f13419c.toString();
        int length = String.valueOf(str).length();
        long j = this.f13418b;
        StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(j).length() + 9 + obj.length() + 1);
        sb.append("Event{name='");
        sb.append(str);
        sb.append("', timestamp=");
        sb.append(j);
        sb.append(", params=");
        sb.append(obj);
        sb.append("}");
        return sb.toString();
    }
}
