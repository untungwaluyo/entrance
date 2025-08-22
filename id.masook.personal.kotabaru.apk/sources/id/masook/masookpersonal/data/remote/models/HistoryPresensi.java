package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class HistoryPresensi implements Parcelable {
    public static final Parcelable.Creator<HistoryPresensi> CREATOR = new Creator();
    @b("alamat")
    private String alamat;
    @b("is_manual")
    private Integer isManual;
    @b("jadwal_detail_id")
    private Integer jadwalDetailId;
    @b("keterangan")
    private String keterangan;
    @b("kode")
    private String kode;
    @b("label")
    private String label;
    @b("latitude")
    private String latitude;
    @b("longitude")
    private String longitude;
    @b("nama_lokasi")
    private String namaLokasi;
    @b("nama_perangkat")
    private String namaPerangkat;
    @b("organisasi_id")
    private Integer organisasiId;
    @b("presensi_id")
    private Integer presensiId;
    @b("tipe")
    private String tipe;
    @b("user_id")
    private Integer userId;
    @b("waktu_scan")
    private String waktuScan;

    public static final class Creator implements Parcelable.Creator<HistoryPresensi> {
        public final HistoryPresensi createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new HistoryPresensi(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        public final HistoryPresensi[] newArray(int i6) {
            return new HistoryPresensi[i6];
        }
    }

    public HistoryPresensi() {
        this((Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 32767, (e) null);
    }

    public static /* synthetic */ HistoryPresensi copy$default(HistoryPresensi historyPresensi, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num2, Integer num3, Integer num4, Integer num5, int i6, Object obj) {
        HistoryPresensi historyPresensi2 = historyPresensi;
        int i9 = i6;
        return historyPresensi.copy((i9 & 1) != 0 ? historyPresensi2.presensiId : num, (i9 & 2) != 0 ? historyPresensi2.waktuScan : str, (i9 & 4) != 0 ? historyPresensi2.kode : str2, (i9 & 8) != 0 ? historyPresensi2.tipe : str3, (i9 & 16) != 0 ? historyPresensi2.keterangan : str4, (i9 & 32) != 0 ? historyPresensi2.label : str5, (i9 & 64) != 0 ? historyPresensi2.latitude : str6, (i9 & 128) != 0 ? historyPresensi2.longitude : str7, (i9 & 256) != 0 ? historyPresensi2.namaPerangkat : str8, (i9 & 512) != 0 ? historyPresensi2.namaLokasi : str9, (i9 & 1024) != 0 ? historyPresensi2.alamat : str10, (i9 & 2048) != 0 ? historyPresensi2.isManual : num2, (i9 & 4096) != 0 ? historyPresensi2.userId : num3, (i9 & 8192) != 0 ? historyPresensi2.organisasiId : num4, (i9 & 16384) != 0 ? historyPresensi2.jadwalDetailId : num5);
    }

    public final Integer component1() {
        return this.presensiId;
    }

    public final String component10() {
        return this.namaLokasi;
    }

    public final String component11() {
        return this.alamat;
    }

    public final Integer component12() {
        return this.isManual;
    }

    public final Integer component13() {
        return this.userId;
    }

    public final Integer component14() {
        return this.organisasiId;
    }

    public final Integer component15() {
        return this.jadwalDetailId;
    }

    public final String component2() {
        return this.waktuScan;
    }

    public final String component3() {
        return this.kode;
    }

    public final String component4() {
        return this.tipe;
    }

    public final String component5() {
        return this.keterangan;
    }

    public final String component6() {
        return this.label;
    }

    public final String component7() {
        return this.latitude;
    }

    public final String component8() {
        return this.longitude;
    }

    public final String component9() {
        return this.namaPerangkat;
    }

    public final HistoryPresensi copy(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num2, Integer num3, Integer num4, Integer num5) {
        return new HistoryPresensi(num, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, num2, num3, num4, num5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryPresensi)) {
            return false;
        }
        HistoryPresensi historyPresensi = (HistoryPresensi) obj;
        return k.a(this.presensiId, historyPresensi.presensiId) && k.a(this.waktuScan, historyPresensi.waktuScan) && k.a(this.kode, historyPresensi.kode) && k.a(this.tipe, historyPresensi.tipe) && k.a(this.keterangan, historyPresensi.keterangan) && k.a(this.label, historyPresensi.label) && k.a(this.latitude, historyPresensi.latitude) && k.a(this.longitude, historyPresensi.longitude) && k.a(this.namaPerangkat, historyPresensi.namaPerangkat) && k.a(this.namaLokasi, historyPresensi.namaLokasi) && k.a(this.alamat, historyPresensi.alamat) && k.a(this.isManual, historyPresensi.isManual) && k.a(this.userId, historyPresensi.userId) && k.a(this.organisasiId, historyPresensi.organisasiId) && k.a(this.jadwalDetailId, historyPresensi.jadwalDetailId);
    }

    public final String getAlamat() {
        return this.alamat;
    }

    public final Integer getJadwalDetailId() {
        return this.jadwalDetailId;
    }

    public final String getKeterangan() {
        return this.keterangan;
    }

    public final String getKode() {
        return this.kode;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final String getNamaLokasi() {
        return this.namaLokasi;
    }

    public final String getNamaPerangkat() {
        return this.namaPerangkat;
    }

    public final Integer getOrganisasiId() {
        return this.organisasiId;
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

    public final String getWaktuScan() {
        return this.waktuScan;
    }

    public int hashCode() {
        Integer num = this.presensiId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.waktuScan;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.kode;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tipe;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.keterangan;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.label;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.latitude;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.longitude;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.namaPerangkat;
        int hashCode9 = (hashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.namaLokasi;
        int hashCode10 = (hashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.alamat;
        int hashCode11 = (hashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.isManual;
        int hashCode12 = (hashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.userId;
        int hashCode13 = (hashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.organisasiId;
        int hashCode14 = (hashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.jadwalDetailId;
        if (num5 != null) {
            i6 = num5.hashCode();
        }
        return hashCode14 + i6;
    }

    public final Integer isManual() {
        return this.isManual;
    }

    public final void setAlamat(String str) {
        this.alamat = str;
    }

    public final void setJadwalDetailId(Integer num) {
        this.jadwalDetailId = num;
    }

    public final void setKeterangan(String str) {
        this.keterangan = str;
    }

    public final void setKode(String str) {
        this.kode = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLatitude(String str) {
        this.latitude = str;
    }

    public final void setLongitude(String str) {
        this.longitude = str;
    }

    public final void setManual(Integer num) {
        this.isManual = num;
    }

    public final void setNamaLokasi(String str) {
        this.namaLokasi = str;
    }

    public final void setNamaPerangkat(String str) {
        this.namaPerangkat = str;
    }

    public final void setOrganisasiId(Integer num) {
        this.organisasiId = num;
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

    public final void setWaktuScan(String str) {
        this.waktuScan = str;
    }

    public String toString() {
        Integer num = this.presensiId;
        String str = this.waktuScan;
        String str2 = this.kode;
        String str3 = this.tipe;
        String str4 = this.keterangan;
        String str5 = this.label;
        String str6 = this.latitude;
        String str7 = this.longitude;
        String str8 = this.namaPerangkat;
        String str9 = this.namaLokasi;
        String str10 = this.alamat;
        Integer num2 = this.isManual;
        Integer num3 = this.userId;
        Integer num4 = this.organisasiId;
        StringBuilder sb = new StringBuilder("HistoryPresensi(presensiId=");
        sb.append(num);
        sb.append(", waktuScan=");
        sb.append(str);
        sb.append(", kode=");
        c.p(sb, str2, ", tipe=", str3, ", keterangan=");
        c.p(sb, str4, ", label=", str5, ", latitude=");
        c.p(sb, str6, ", longitude=", str7, ", namaPerangkat=");
        c.p(sb, str8, ", namaLokasi=", str9, ", alamat=");
        sb.append(str10);
        sb.append(", isManual=");
        sb.append(num2);
        sb.append(", userId=");
        sb.append(num3);
        sb.append(", organisasiId=");
        sb.append(num4);
        sb.append(", jadwalDetailId=");
        sb.append(this.jadwalDetailId);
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
        parcel.writeString(this.kode);
        parcel.writeString(this.tipe);
        parcel.writeString(this.keterangan);
        parcel.writeString(this.label);
        parcel.writeString(this.latitude);
        parcel.writeString(this.longitude);
        parcel.writeString(this.namaPerangkat);
        parcel.writeString(this.namaLokasi);
        parcel.writeString(this.alamat);
        Integer num2 = this.isManual;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        Integer num3 = this.userId;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num3);
        }
        Integer num4 = this.organisasiId;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num4);
        }
        Integer num5 = this.jadwalDetailId;
        if (num5 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num5);
        }
    }

    public HistoryPresensi(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.presensiId = num;
        this.waktuScan = str;
        this.kode = str2;
        this.tipe = str3;
        this.keterangan = str4;
        this.label = str5;
        this.latitude = str6;
        this.longitude = str7;
        this.namaPerangkat = str8;
        this.namaLokasi = str9;
        this.alamat = str10;
        this.isManual = num2;
        this.userId = num3;
        this.organisasiId = num4;
        this.jadwalDetailId = num5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ HistoryPresensi(java.lang.Integer r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.Integer r28, java.lang.Integer r29, java.lang.Integer r30, java.lang.Integer r31, int r32, kotlin.jvm.internal.e r33) {
        /*
            r16 = this;
            r0 = r32
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r17
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r18
        L_0x0013:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r19
        L_0x001b:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0021
            r5 = r2
            goto L_0x0023
        L_0x0021:
            r5 = r20
        L_0x0023:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            r6 = r2
            goto L_0x002b
        L_0x0029:
            r6 = r21
        L_0x002b:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0031
            r7 = r2
            goto L_0x0033
        L_0x0031:
            r7 = r22
        L_0x0033:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0039
            r8 = r2
            goto L_0x003b
        L_0x0039:
            r8 = r23
        L_0x003b:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0041
            r9 = r2
            goto L_0x0043
        L_0x0041:
            r9 = r24
        L_0x0043:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0049
            r10 = r2
            goto L_0x004b
        L_0x0049:
            r10 = r25
        L_0x004b:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0051
            r11 = r2
            goto L_0x0053
        L_0x0051:
            r11 = r26
        L_0x0053:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0059
            r12 = r2
            goto L_0x005b
        L_0x0059:
            r12 = r27
        L_0x005b:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0061
            r13 = r2
            goto L_0x0063
        L_0x0061:
            r13 = r28
        L_0x0063:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0069
            r14 = r2
            goto L_0x006b
        L_0x0069:
            r14 = r29
        L_0x006b:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0071
            r15 = r2
            goto L_0x0073
        L_0x0071:
            r15 = r30
        L_0x0073:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x0078
            goto L_0x007a
        L_0x0078:
            r2 = r31
        L_0x007a:
            r17 = r16
            r18 = r1
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r15
            r32 = r2
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.HistoryPresensi.<init>(java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.e):void");
    }
}
