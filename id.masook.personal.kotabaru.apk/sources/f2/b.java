package F2;

import A1.c;
import A3.m;
import I2.C0083o;
import J2.a;
import K5.e;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class b extends a {
    public static final Parcelable.Creator<b> CREATOR = new m(3);

    /* renamed from: e  reason: collision with root package name */
    public static final b f1130e = new b(0);

    /* renamed from: a  reason: collision with root package name */
    public final int f1131a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1132b;

    /* renamed from: c  reason: collision with root package name */
    public final PendingIntent f1133c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1134d;

    public b(int i6, int i9, PendingIntent pendingIntent, String str) {
        this.f1131a = i6;
        this.f1132b = i9;
        this.f1133c = pendingIntent;
        this.f1134d = str;
    }

    public static String a(int i6) {
        if (i6 == 99) {
            return "UNFINISHED";
        }
        if (i6 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i6) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i6) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        return c.g(i6, "UNKNOWN_ERROR_CODE(", ")");
                }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (F2.b) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof F2.b
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            F2.b r5 = (F2.b) r5
            int r1 = r5.f1132b
            int r3 = r4.f1132b
            if (r3 != r1) goto L_0x0027
            android.app.PendingIntent r1 = r4.f1133c
            android.app.PendingIntent r3 = r5.f1133c
            boolean r1 = I2.D.j(r1, r3)
            if (r1 == 0) goto L_0x0027
            java.lang.String r1 = r4.f1134d
            java.lang.String r5 = r5.f1134d
            boolean r5 = I2.D.j(r1, r5)
            if (r5 == 0) goto L_0x0027
            return r0
        L_0x0027:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.b.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1132b), this.f1133c, this.f1134d});
    }

    public final String toString() {
        C0083o oVar = new C0083o(this);
        oVar.a(a(this.f1132b), "statusCode");
        oVar.a(this.f1133c, "resolution");
        oVar.a(this.f1134d, "message");
        return oVar.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f1131a);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f1132b);
        e.A(parcel, 3, this.f1133c, i6);
        e.B(parcel, 4, this.f1134d);
        e.F(parcel, E9);
    }

    public b(int i6) {
        this(1, i6, (PendingIntent) null, (String) null);
    }

    public b(int i6, PendingIntent pendingIntent) {
        this(1, i6, pendingIntent, (String) null);
    }
}
