package com.google.android.gms.common.api;

import A3.m;
import F2.b;
import I2.C0083o;
import J2.a;
import K5.e;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import kotlin.jvm.internal.j;

public final class Status extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new m(8);

    /* renamed from: a  reason: collision with root package name */
    public final int f13187a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13188b;

    /* renamed from: c  reason: collision with root package name */
    public final PendingIntent f13189c;

    /* renamed from: d  reason: collision with root package name */
    public final b f13190d;

    public Status(int i6, String str, PendingIntent pendingIntent, b bVar) {
        this.f13187a = i6;
        this.f13188b = str;
        this.f13189c = pendingIntent;
        this.f13190d = bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r4 = (com.google.android.gms.common.api.Status) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.google.android.gms.common.api.Status
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            com.google.android.gms.common.api.Status r4 = (com.google.android.gms.common.api.Status) r4
            int r0 = r4.f13187a
            int r2 = r3.f13187a
            if (r2 != r0) goto L_0x002e
            java.lang.String r0 = r3.f13188b
            java.lang.String r2 = r4.f13188b
            boolean r0 = I2.D.j(r0, r2)
            if (r0 == 0) goto L_0x002e
            android.app.PendingIntent r0 = r3.f13189c
            android.app.PendingIntent r2 = r4.f13189c
            boolean r0 = I2.D.j(r0, r2)
            if (r0 == 0) goto L_0x002e
            F2.b r0 = r3.f13190d
            F2.b r4 = r4.f13190d
            boolean r4 = I2.D.j(r0, r4)
            if (r4 == 0) goto L_0x002e
            r4 = 1
            return r4
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.Status.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(this.f13187a);
        PendingIntent pendingIntent = this.f13189c;
        b bVar = this.f13190d;
        return Arrays.hashCode(new Object[]{valueOf, this.f13188b, pendingIntent, bVar});
    }

    public final String toString() {
        C0083o oVar = new C0083o(this);
        String str = this.f13188b;
        if (str == null) {
            int i6 = this.f13187a;
            switch (i6) {
                case -1:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case 6:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case 10:
                    str = "DEVELOPER_ERROR";
                    break;
                case 13:
                    str = "ERROR";
                    break;
                case 14:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case 16:
                    str = "CANCELED";
                    break;
                case 17:
                    str = "API_NOT_CONNECTED";
                    break;
                case 18:
                    str = "DEAD_CLIENT";
                    break;
                case 19:
                    str = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    str = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    str = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    str = "RECONNECTION_TIMED_OUT";
                    break;
                default:
                    str = j.e(i6, "unknown status code: ");
                    break;
            }
        }
        oVar.a(str, "statusCode");
        oVar.a(this.f13189c, "resolution");
        return oVar.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f13187a);
        e.B(parcel, 2, this.f13188b);
        e.A(parcel, 3, this.f13189c, i6);
        e.A(parcel, 4, this.f13190d, i6);
        e.F(parcel, E9);
    }
}
