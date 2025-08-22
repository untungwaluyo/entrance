package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class Users implements Parcelable {
    public static final Parcelable.Creator<Users> CREATOR = new Creator();
    @b("email")
    private String email;
    @b("email_verified_at")
    private String emailVerifiedAt;
    @b("gender")
    private String gender;
    @b("hp_verified_at")
    private String hpVerifiedAt;
    @b("is_face_verified")
    private Integer isFaceVerified;
    @b("kode")
    private String kode;
    @b("konfigurasi_jadwal_id")
    private Integer konfigurasiJadwalId;
    @b("nama")
    private String nama;
    @b("no_hp")
    private String noHp;
    @b("role")
    private String role;
    @b("user_id")
    private Integer userId;

    public static final class Creator implements Parcelable.Creator<Users> {
        public final Users createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new Users(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
        }

        public final Users[] newArray(int i6) {
            return new Users[i6];
        }
    }

    public Users() {
        this((Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (String) null, 2047, (e) null);
    }

    public static /* synthetic */ Users copy$default(Users users, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Integer num2, String str7, Integer num3, String str8, int i6, Object obj) {
        Users users2 = users;
        int i9 = i6;
        return users.copy((i9 & 1) != 0 ? users2.userId : num, (i9 & 2) != 0 ? users2.nama : str, (i9 & 4) != 0 ? users2.email : str2, (i9 & 8) != 0 ? users2.noHp : str3, (i9 & 16) != 0 ? users2.emailVerifiedAt : str4, (i9 & 32) != 0 ? users2.hpVerifiedAt : str5, (i9 & 64) != 0 ? users2.gender : str6, (i9 & 128) != 0 ? users2.isFaceVerified : num2, (i9 & 256) != 0 ? users2.kode : str7, (i9 & 512) != 0 ? users2.konfigurasiJadwalId : num3, (i9 & 1024) != 0 ? users2.role : str8);
    }

    public final Integer component1() {
        return this.userId;
    }

    public final Integer component10() {
        return this.konfigurasiJadwalId;
    }

    public final String component11() {
        return this.role;
    }

    public final String component2() {
        return this.nama;
    }

    public final String component3() {
        return this.email;
    }

    public final String component4() {
        return this.noHp;
    }

    public final String component5() {
        return this.emailVerifiedAt;
    }

    public final String component6() {
        return this.hpVerifiedAt;
    }

    public final String component7() {
        return this.gender;
    }

    public final Integer component8() {
        return this.isFaceVerified;
    }

    public final String component9() {
        return this.kode;
    }

    public final Users copy(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Integer num2, String str7, Integer num3, String str8) {
        return new Users(num, str, str2, str3, str4, str5, str6, num2, str7, num3, str8);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Users)) {
            return false;
        }
        Users users = (Users) obj;
        return k.a(this.userId, users.userId) && k.a(this.nama, users.nama) && k.a(this.email, users.email) && k.a(this.noHp, users.noHp) && k.a(this.emailVerifiedAt, users.emailVerifiedAt) && k.a(this.hpVerifiedAt, users.hpVerifiedAt) && k.a(this.gender, users.gender) && k.a(this.isFaceVerified, users.isFaceVerified) && k.a(this.kode, users.kode) && k.a(this.konfigurasiJadwalId, users.konfigurasiJadwalId) && k.a(this.role, users.role);
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getEmailVerifiedAt() {
        return this.emailVerifiedAt;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getHpVerifiedAt() {
        return this.hpVerifiedAt;
    }

    public final String getKode() {
        return this.kode;
    }

    public final Integer getKonfigurasiJadwalId() {
        return this.konfigurasiJadwalId;
    }

    public final String getNama() {
        return this.nama;
    }

    public final String getNoHp() {
        return this.noHp;
    }

    public final String getRole() {
        return this.role;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public int hashCode() {
        Integer num = this.userId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.nama;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.email;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.noHp;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.emailVerifiedAt;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.hpVerifiedAt;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.gender;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.isFaceVerified;
        int hashCode8 = (hashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str7 = this.kode;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num3 = this.konfigurasiJadwalId;
        int hashCode10 = (hashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str8 = this.role;
        if (str8 != null) {
            i6 = str8.hashCode();
        }
        return hashCode10 + i6;
    }

    public final Integer isFaceVerified() {
        return this.isFaceVerified;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setEmailVerifiedAt(String str) {
        this.emailVerifiedAt = str;
    }

    public final void setFaceVerified(Integer num) {
        this.isFaceVerified = num;
    }

    public final void setGender(String str) {
        this.gender = str;
    }

    public final void setHpVerifiedAt(String str) {
        this.hpVerifiedAt = str;
    }

    public final void setKode(String str) {
        this.kode = str;
    }

    public final void setKonfigurasiJadwalId(Integer num) {
        this.konfigurasiJadwalId = num;
    }

    public final void setNama(String str) {
        this.nama = str;
    }

    public final void setNoHp(String str) {
        this.noHp = str;
    }

    public final void setRole(String str) {
        this.role = str;
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public String toString() {
        Integer num = this.userId;
        String str = this.nama;
        String str2 = this.email;
        String str3 = this.noHp;
        String str4 = this.emailVerifiedAt;
        String str5 = this.hpVerifiedAt;
        String str6 = this.gender;
        Integer num2 = this.isFaceVerified;
        String str7 = this.kode;
        Integer num3 = this.konfigurasiJadwalId;
        String str8 = this.role;
        StringBuilder sb = new StringBuilder("Users(userId=");
        sb.append(num);
        sb.append(", nama=");
        sb.append(str);
        sb.append(", email=");
        c.p(sb, str2, ", noHp=", str3, ", emailVerifiedAt=");
        c.p(sb, str4, ", hpVerifiedAt=", str5, ", gender=");
        sb.append(str6);
        sb.append(", isFaceVerified=");
        sb.append(num2);
        sb.append(", kode=");
        sb.append(str7);
        sb.append(", konfigurasiJadwalId=");
        sb.append(num3);
        sb.append(", role=");
        return c.n(sb, str8, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.userId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.nama);
        parcel.writeString(this.email);
        parcel.writeString(this.noHp);
        parcel.writeString(this.emailVerifiedAt);
        parcel.writeString(this.hpVerifiedAt);
        parcel.writeString(this.gender);
        Integer num2 = this.isFaceVerified;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        parcel.writeString(this.kode);
        Integer num3 = this.konfigurasiJadwalId;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num3);
        }
        parcel.writeString(this.role);
    }

    public Users(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Integer num2, String str7, Integer num3, String str8) {
        this.userId = num;
        this.nama = str;
        this.email = str2;
        this.noHp = str3;
        this.emailVerifiedAt = str4;
        this.hpVerifiedAt = str5;
        this.gender = str6;
        this.isFaceVerified = num2;
        this.kode = str7;
        this.konfigurasiJadwalId = num3;
        this.role = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Users(java.lang.Integer r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.Integer r20, java.lang.String r21, java.lang.Integer r22, java.lang.String r23, int r24, kotlin.jvm.internal.e r25) {
        /*
            r12 = this;
            r0 = r24
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r13
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r14
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r15
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x0020
        L_0x001e:
            r5 = r16
        L_0x0020:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0026
            r6 = r2
            goto L_0x0028
        L_0x0026:
            r6 = r17
        L_0x0028:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002e
            r7 = r2
            goto L_0x0030
        L_0x002e:
            r7 = r18
        L_0x0030:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0036
            r8 = r2
            goto L_0x0038
        L_0x0036:
            r8 = r19
        L_0x0038:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003e
            r9 = r2
            goto L_0x0040
        L_0x003e:
            r9 = r20
        L_0x0040:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0046
            r10 = r2
            goto L_0x0048
        L_0x0046:
            r10 = r21
        L_0x0048:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x004e
            r11 = r2
            goto L_0x0050
        L_0x004e:
            r11 = r22
        L_0x0050:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r2 = r23
        L_0x0057:
            r13 = r12
            r14 = r1
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r2
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.Users.<init>(java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.e):void");
    }
}
