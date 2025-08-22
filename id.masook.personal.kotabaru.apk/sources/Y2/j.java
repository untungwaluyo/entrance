package Y2;

import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class j extends a {
    public static final Parcelable.Creator<j> CREATOR = new N5.a(17);

    /* renamed from: a  reason: collision with root package name */
    public final int f6492a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6493b;

    /* renamed from: c  reason: collision with root package name */
    public final long f6494c;

    /* renamed from: d  reason: collision with root package name */
    public final long f6495d;

    public j(int i6, int i9, long j, long j5) {
        this.f6492a = i6;
        this.f6493b = i9;
        this.f6494c = j;
        this.f6495d = j5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r7 = (Y2.j) r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof Y2.j
            r1 = 0
            if (r0 == 0) goto L_0x0025
            Y2.j r7 = (Y2.j) r7
            int r0 = r7.f6492a
            int r2 = r6.f6492a
            if (r2 != r0) goto L_0x0025
            int r0 = r6.f6493b
            int r2 = r7.f6493b
            if (r0 != r2) goto L_0x0025
            long r2 = r6.f6494c
            long r4 = r7.f6494c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0025
            long r2 = r6.f6495d
            long r4 = r7.f6495d
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L_0x0025
            r7 = 1
            return r7
        L_0x0025:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y2.j.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6493b), Integer.valueOf(this.f6492a), Long.valueOf(this.f6495d), Long.valueOf(this.f6494c)});
    }

    public final String toString() {
        int i6 = this.f6492a;
        int length = String.valueOf(i6).length();
        int i9 = this.f6493b;
        int length2 = String.valueOf(i9).length();
        long j = this.f6495d;
        int length3 = String.valueOf(j).length();
        long j5 = this.f6494c;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j5).length());
        sb.append("NetworkLocationStatus: Wifi status: ");
        sb.append(i6);
        sb.append(" Cell status: ");
        sb.append(i9);
        sb.append(" elapsed time NS: ");
        sb.append(j);
        sb.append(" system time ms: ");
        sb.append(j5);
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f6492a);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f6493b);
        e.G(parcel, 3, 8);
        parcel.writeLong(this.f6494c);
        e.G(parcel, 4, 8);
        parcel.writeLong(this.f6495d);
        e.F(parcel, E9);
    }
}
