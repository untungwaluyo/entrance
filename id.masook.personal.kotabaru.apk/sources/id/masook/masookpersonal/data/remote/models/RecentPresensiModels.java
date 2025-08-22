package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class RecentPresensiModels implements Parcelable {
    public static final Parcelable.Creator<RecentPresensiModels> CREATOR = new Creator();
    @b("keterangan")
    private String keterangan;
    @b("latitude")
    private String latitude;
    @b("longitude")
    private String longitude;
    @b("presensi_id")
    private Integer presensiId;
    @b("tipe")
    private String tipe;
    @b("user_id")
    private Integer userId;
    @b("users")
    private Users users;
    @b("waktu_scan")
    private String waktuScan;

    public static final class Creator implements Parcelable.Creator<RecentPresensiModels> {
        public final RecentPresensiModels createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            Users users = null;
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            Integer valueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                users = Users.CREATOR.createFromParcel(parcel);
            }
            return new RecentPresensiModels(valueOf, readString, readString2, readString3, readString4, readString5, valueOf2, users);
        }

        public final RecentPresensiModels[] newArray(int i6) {
            return new RecentPresensiModels[i6];
        }
    }

    public RecentPresensiModels() {
        this((Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Users) null, 255, (e) null);
    }

    public static /* synthetic */ RecentPresensiModels copy$default(RecentPresensiModels recentPresensiModels, Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, Users users2, int i6, Object obj) {
        RecentPresensiModels recentPresensiModels2 = recentPresensiModels;
        int i9 = i6;
        return recentPresensiModels.copy((i9 & 1) != 0 ? recentPresensiModels2.presensiId : num, (i9 & 2) != 0 ? recentPresensiModels2.waktuScan : str, (i9 & 4) != 0 ? recentPresensiModels2.tipe : str2, (i9 & 8) != 0 ? recentPresensiModels2.keterangan : str3, (i9 & 16) != 0 ? recentPresensiModels2.latitude : str4, (i9 & 32) != 0 ? recentPresensiModels2.longitude : str5, (i9 & 64) != 0 ? recentPresensiModels2.userId : num2, (i9 & 128) != 0 ? recentPresensiModels2.users : users2);
    }

    public final Integer component1() {
        return this.presensiId;
    }

    public final String component2() {
        return this.waktuScan;
    }

    public final String component3() {
        return this.tipe;
    }

    public final String component4() {
        return this.keterangan;
    }

    public final String component5() {
        return this.latitude;
    }

    public final String component6() {
        return this.longitude;
    }

    public final Integer component7() {
        return this.userId;
    }

    public final Users component8() {
        return this.users;
    }

    public final RecentPresensiModels copy(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, Users users2) {
        return new RecentPresensiModels(num, str, str2, str3, str4, str5, num2, users2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecentPresensiModels)) {
            return false;
        }
        RecentPresensiModels recentPresensiModels = (RecentPresensiModels) obj;
        return k.a(this.presensiId, recentPresensiModels.presensiId) && k.a(this.waktuScan, recentPresensiModels.waktuScan) && k.a(this.tipe, recentPresensiModels.tipe) && k.a(this.keterangan, recentPresensiModels.keterangan) && k.a(this.latitude, recentPresensiModels.latitude) && k.a(this.longitude, recentPresensiModels.longitude) && k.a(this.userId, recentPresensiModels.userId) && k.a(this.users, recentPresensiModels.users);
    }

    public final String getKeterangan() {
        return this.keterangan;
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final Integer getPresensiId() {
        return this.presensiId;
    }

    public final String getTipe() {
        return this.tipe;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public final Users getUsers() {
        return this.users;
    }

    public final String getWaktuScan() {
        return this.waktuScan;
    }

    public int hashCode() {
        Integer num = this.presensiId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.waktuScan;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tipe;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.keterangan;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.latitude;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.longitude;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.userId;
        int hashCode7 = (hashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Users users2 = this.users;
        if (users2 != null) {
            i6 = users2.hashCode();
        }
        return hashCode7 + i6;
    }

    public final void setKeterangan(String str) {
        this.keterangan = str;
    }

    public final void setLatitude(String str) {
        this.latitude = str;
    }

    public final void setLongitude(String str) {
        this.longitude = str;
    }

    public final void setPresensiId(Integer num) {
        this.presensiId = num;
    }

    public final void setTipe(String str) {
        this.tipe = str;
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public final void setUsers(Users users2) {
        this.users = users2;
    }

    public final void setWaktuScan(String str) {
        this.waktuScan = str;
    }

    public String toString() {
        Integer num = this.presensiId;
        String str = this.waktuScan;
        String str2 = this.tipe;
        String str3 = this.keterangan;
        String str4 = this.latitude;
        String str5 = this.longitude;
        Integer num2 = this.userId;
        Users users2 = this.users;
        StringBuilder sb = new StringBuilder("RecentPresensiModels(presensiId=");
        sb.append(num);
        sb.append(", waktuScan=");
        sb.append(str);
        sb.append(", tipe=");
        c.p(sb, str2, ", keterangan=", str3, ", latitude=");
        c.p(sb, str4, ", longitude=", str5, ", userId=");
        sb.append(num2);
        sb.append(", users=");
        sb.append(users2);
        sb.append(")");
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.presensiId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.waktuScan);
        parcel.writeString(this.tipe);
        parcel.writeString(this.keterangan);
        parcel.writeString(this.latitude);
        parcel.writeString(this.longitude);
        Integer num2 = this.userId;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        Users users2 = this.users;
        if (users2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        users2.writeToParcel(parcel, i6);
    }

    public RecentPresensiModels(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, Users users2) {
        this.presensiId = num;
        this.waktuScan = str;
        this.tipe = str2;
        this.keterangan = str3;
        this.latitude = str4;
        this.longitude = str5;
        this.userId = num2;
        this.users = users2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RecentPresensiModels(java.lang.Integer r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.Integer r16, id.masook.masookpersonal.data.remote.models.Users r17, int r18, kotlin.jvm.internal.e r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.RecentPresensiModels.<init>(java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, id.masook.masookpersonal.data.remote.models.Users, int, kotlin.jvm.internal.e):void");
    }
}
