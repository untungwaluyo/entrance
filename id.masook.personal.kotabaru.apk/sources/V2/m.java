package V2;

import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import d8.s;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.k;

public final class m extends a {
    public static final Parcelable.Creator<m> CREATOR = new N5.a(7);

    /* renamed from: a  reason: collision with root package name */
    public final int f5923a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5924b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5925c;

    /* renamed from: d  reason: collision with root package name */
    public final String f5926d;

    /* renamed from: e  reason: collision with root package name */
    public final v f5927e;

    /* renamed from: f  reason: collision with root package name */
    public final m f5928f;

    static {
        Process.myUid();
        Process.myPid();
    }

    public m(int i6, String str, String str2, String str3, ArrayList arrayList, m mVar) {
        w wVar;
        k.f(str, "packageName");
        if (mVar == null || mVar.f5928f == null) {
            this.f5923a = i6;
            this.f5924b = str;
            this.f5925c = str2;
            AbstractCollection abstractCollection = null;
            if (str3 == null) {
                if (mVar != null) {
                    str3 = mVar.f5926d;
                } else {
                    str3 = null;
                }
            }
            this.f5926d = str3;
            AbstractCollection abstractCollection2 = arrayList;
            if (arrayList == null) {
                AbstractCollection abstractCollection3 = mVar != null ? mVar.f5927e : abstractCollection;
                abstractCollection2 = abstractCollection3;
                if (abstractCollection3 == null) {
                    t tVar = v.f5954b;
                    AbstractCollection abstractCollection4 = w.f5955e;
                    k.e(abstractCollection4, "of(...)");
                    abstractCollection2 = abstractCollection4;
                }
            }
            t tVar2 = v.f5954b;
            Object[] array = abstractCollection2.toArray();
            int length = array.length;
            int i9 = 0;
            while (i9 < length) {
                if (array[i9] != null) {
                    i9++;
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 9);
                    sb.append("at index ");
                    sb.append(i9);
                    throw new NullPointerException(sb.toString());
                }
            }
            if (length == 0) {
                wVar = w.f5955e;
            } else {
                wVar = new w(length, array);
            }
            k.e(wVar, "copyOf(...)");
            this.f5927e = wVar;
            this.f5928f = mVar;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r4 = (V2.m) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof V2.m
            r1 = 0
            if (r0 == 0) goto L_0x0041
            V2.m r4 = (V2.m) r4
            int r0 = r4.f5923a
            int r2 = r3.f5923a
            if (r2 != r0) goto L_0x0041
            java.lang.String r0 = r3.f5924b
            java.lang.String r2 = r4.f5924b
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)
            if (r0 == 0) goto L_0x0041
            java.lang.String r0 = r3.f5925c
            java.lang.String r2 = r4.f5925c
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)
            if (r0 == 0) goto L_0x0041
            java.lang.String r0 = r3.f5926d
            java.lang.String r2 = r4.f5926d
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)
            if (r0 == 0) goto L_0x0041
            V2.m r0 = r3.f5928f
            V2.m r2 = r4.f5928f
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)
            if (r0 == 0) goto L_0x0041
            V2.v r0 = r3.f5927e
            V2.v r4 = r4.f5927e
            boolean r4 = kotlin.jvm.internal.k.a(r0, r4)
            if (r4 == 0) goto L_0x0041
            r4 = 1
            return r4
        L_0x0041:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: V2.m.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(this.f5923a);
        String str = this.f5926d;
        m mVar = this.f5928f;
        return Arrays.hashCode(new Object[]{valueOf, this.f5924b, this.f5925c, str, mVar});
    }

    public final String toString() {
        int i6;
        String str = this.f5924b;
        int length = str.length() + 18;
        String str2 = this.f5925c;
        if (str2 != null) {
            i6 = str2.length();
        } else {
            i6 = 0;
        }
        StringBuilder sb = new StringBuilder(length + i6);
        sb.append(this.f5923a);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (s.A(str2, str, false)) {
                sb.append(str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.f5926d;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        String sb2 = sb.toString();
        k.e(sb2, "toString(...)");
        return sb2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f5923a);
        e.B(parcel, 3, this.f5924b);
        e.B(parcel, 4, this.f5925c);
        e.B(parcel, 6, this.f5926d);
        e.A(parcel, 7, this.f5928f, i6);
        e.D(parcel, 8, this.f5927e);
        e.F(parcel, E9);
    }
}
