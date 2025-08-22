package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class PresensisItem {
    @b("alamat")
    private final String alamat;
    @b("deleted_at")
    private final String deletedAt;
    @b("is_manual")
    private final Integer isManual;
    @b("is_sinkron")
    private final String isSinkron;
    @b("jadwal_detail_id")
    private final Integer jadwalDetailId;
    @b("keterangan")
    private final Object keterangan;
    @b("kode")
    private final String kode;
    @b("label")
    private final String label;
    @b("latitude")
    private final String latitude;
    @b("longitude")
    private final String longitude;
    @b("nama_lokasi")
    private final String namaLokasi;
    @b("nama_perangkat")
    private final String namaPerangkat;
    @b("organisasi_id")
    private final Integer organisasiId;
    @b("percobaan_ke")
    private final Integer percobaanKe;
    @b("presensi_id")
    private final Integer presensiId;
    @b("tipe")
    private final String tipe;
    @b("user_id")
    private final Integer userId;
    @b("waktu_scan")
    private final String waktuScan;

    public PresensisItem() {
        this((Integer) null, (Object) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (String) null, (String) null, 262143, (e) null);
    }

    public static /* synthetic */ PresensisItem copy$default(PresensisItem presensisItem, Integer num, Object obj, String str, String str2, Integer num2, String str3, String str4, String str5, String str6, String str7, Integer num3, Integer num4, String str8, Integer num5, String str9, Integer num6, String str10, String str11, int i6, Object obj2) {
        PresensisItem presensisItem2 = presensisItem;
        int i9 = i6;
        return presensisItem.copy((i9 & 1) != 0 ? presensisItem2.organisasiId : num, (i9 & 2) != 0 ? presensisItem2.keterangan : obj, (i9 & 4) != 0 ? presensisItem2.waktuScan : str, (i9 & 8) != 0 ? presensisItem2.latitude : str2, (i9 & 16) != 0 ? presensisItem2.isManual : num2, (i9 & 32) != 0 ? presensisItem2.label : str3, (i9 & 64) != 0 ? presensisItem2.deletedAt : str4, (i9 & 128) != 0 ? presensisItem2.alamat : str5, (i9 & 256) != 0 ? presensisItem2.isSinkron : str6, (i9 & 512) != 0 ? presensisItem2.namaLokasi : str7, (i9 & 1024) != 0 ? presensisItem2.presensiId : num3, (i9 & 2048) != 0 ? presensisItem2.userId : num4, (i9 & 4096) != 0 ? presensisItem2.kode : str8, (i9 & 8192) != 0 ? presensisItem2.percobaanKe : num5, (i9 & 16384) != 0 ? presensisItem2.namaPerangkat : str9, (i9 & 32768) != 0 ? presensisItem2.jadwalDetailId : num6, (i9 & 65536) != 0 ? presensisItem2.tipe : str10, (i9 & 131072) != 0 ? presensisItem2.longitude : str11);
    }

    public final Integer component1() {
        return this.organisasiId;
    }

    public final String component10() {
        return this.namaLokasi;
    }

    public final Integer component11() {
        return this.presensiId;
    }

    public final Integer component12() {
        return this.userId;
    }

    public final String component13() {
        return this.kode;
    }

    public final Integer component14() {
        return this.percobaanKe;
    }

    public final String component15() {
        return this.namaPerangkat;
    }

    public final Integer component16() {
        return this.jadwalDetailId;
    }

    public final String component17() {
        return this.tipe;
    }

    public final String component18() {
        return this.longitude;
    }

    public final Object component2() {
        return this.keterangan;
    }

    public final String component3() {
        return this.waktuScan;
    }

    public final String component4() {
        return this.latitude;
    }

    public final Integer component5() {
        return this.isManual;
    }

    public final String component6() {
        return this.label;
    }

    public final String component7() {
        return this.deletedAt;
    }

    public final String component8() {
        return this.alamat;
    }

    public final String component9() {
        return this.isSinkron;
    }

    public final PresensisItem copy(Integer num, Object obj, String str, String str2, Integer num2, String str3, String str4, String str5, String str6, String str7, Integer num3, Integer num4, String str8, Integer num5, String str9, Integer num6, String str10, String str11) {
        return new PresensisItem(num, obj, str, str2, num2, str3, str4, str5, str6, str7, num3, num4, str8, num5, str9, num6, str10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PresensisItem)) {
            return false;
        }
        PresensisItem presensisItem = (PresensisItem) obj;
        return k.a(this.organisasiId, presensisItem.organisasiId) && k.a(this.keterangan, presensisItem.keterangan) && k.a(this.waktuScan, presensisItem.waktuScan) && k.a(this.latitude, presensisItem.latitude) && k.a(this.isManual, presensisItem.isManual) && k.a(this.label, presensisItem.label) && k.a(this.deletedAt, presensisItem.deletedAt) && k.a(this.alamat, presensisItem.alamat) && k.a(this.isSinkron, presensisItem.isSinkron) && k.a(this.namaLokasi, presensisItem.namaLokasi) && k.a(this.presensiId, presensisItem.presensiId) && k.a(this.userId, presensisItem.userId) && k.a(this.kode, presensisItem.kode) && k.a(this.percobaanKe, presensisItem.percobaanKe) && k.a(this.namaPerangkat, presensisItem.namaPerangkat) && k.a(this.jadwalDetailId, presensisItem.jadwalDetailId) && k.a(this.tipe, presensisItem.tipe) && k.a(this.longitude, presensisItem.longitude);
    }

    public final String getAlamat() {
        return this.alamat;
    }

    public final String getDeletedAt() {
        return this.deletedAt;
    }

    public final Integer getJadwalDetailId() {
        return this.jadwalDetailId;
    }

    public final Object getKeterangan() {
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

    public final Integer getPercobaanKe() {
        return this.percobaanKe;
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
        Integer num = this.organisasiId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Object obj = this.keterangan;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.waktuScan;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.latitude;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.isManual;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.label;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deletedAt;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.alamat;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.isSinkron;
        int hashCode9 = (hashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.namaLokasi;
        int hashCode10 = (hashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num3 = this.presensiId;
        int hashCode11 = (hashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.userId;
        int hashCode12 = (hashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str8 = this.kode;
        int hashCode13 = (hashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num5 = this.percobaanKe;
        int hashCode14 = (hashCode13 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str9 = this.namaPerangkat;
        int hashCode15 = (hashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num6 = this.jadwalDetailId;
        int hashCode16 = (hashCode15 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str10 = this.tipe;
        int hashCode17 = (hashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.longitude;
        if (str11 != null) {
            i6 = str11.hashCode();
        }
        return hashCode17 + i6;
    }

    public final Integer isManual() {
        return this.isManual;
    }

    public final String isSinkron() {
        return this.isSinkron;
    }

    public String toString() {
        Integer num = this.organisasiId;
        Object obj = this.keterangan;
        String str = this.waktuScan;
        String str2 = this.latitude;
        Integer num2 = this.isManual;
        String str3 = this.label;
        String str4 = this.deletedAt;
        String str5 = this.alamat;
        String str6 = this.isSinkron;
        String str7 = this.namaLokasi;
        Integer num3 = this.presensiId;
        Integer num4 = this.userId;
        String str8 = this.kode;
        Integer num5 = this.percobaanKe;
        String str9 = this.namaPerangkat;
        Integer num6 = this.jadwalDetailId;
        String str10 = this.tipe;
        StringBuilder sb = new StringBuilder("PresensisItem(organisasiId=");
        sb.append(num);
        sb.append(", keterangan=");
        sb.append(obj);
        sb.append(", waktuScan=");
        c.p(sb, str, ", latitude=", str2, ", isManual=");
        sb.append(num2);
        sb.append(", label=");
        sb.append(str3);
        sb.append(", deletedAt=");
        c.p(sb, str4, ", alamat=", str5, ", isSinkron=");
        c.p(sb, str6, ", namaLokasi=", str7, ", presensiId=");
        sb.append(num3);
        sb.append(", userId=");
        sb.append(num4);
        sb.append(", kode=");
        sb.append(str8);
        sb.append(", percobaanKe=");
        sb.append(num5);
        sb.append(", namaPerangkat=");
        sb.append(str9);
        sb.append(", jadwalDetailId=");
        sb.append(num6);
        sb.append(", tipe=");
        sb.append(str10);
        sb.append(", longitude=");
        sb.append(this.longitude);
        sb.append(")");
        return sb.toString();
    }

    public PresensisItem(Integer num, Object obj, String str, String str2, Integer num2, String str3, String str4, String str5, String str6, String str7, Integer num3, Integer num4, String str8, Integer num5, String str9, Integer num6, String str10, String str11) {
        this.organisasiId = num;
        this.keterangan = obj;
        this.waktuScan = str;
        this.latitude = str2;
        this.isManual = num2;
        this.label = str3;
        this.deletedAt = str4;
        this.alamat = str5;
        this.isSinkron = str6;
        this.namaLokasi = str7;
        this.presensiId = num3;
        this.userId = num4;
        this.kode = str8;
        this.percobaanKe = num5;
        this.namaPerangkat = str9;
        this.jadwalDetailId = num6;
        this.tipe = str10;
        this.longitude = str11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PresensisItem(java.lang.Integer r20, java.lang.Object r21, java.lang.String r22, java.lang.String r23, java.lang.Integer r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.Integer r30, java.lang.Integer r31, java.lang.String r32, java.lang.Integer r33, java.lang.String r34, java.lang.Integer r35, java.lang.String r36, java.lang.String r37, int r38, kotlin.jvm.internal.e r39) {
        /*
            r19 = this;
            r0 = r38
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r20
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r21
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r22
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r23
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r24
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r25
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r26
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r27
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r28
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r29
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r30
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r31
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r32
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r33
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r34
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r35
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r36
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r18
            if (r0 == 0) goto L_0x0099
            r0 = 0
            goto L_0x009b
        L_0x0099:
            r0 = r37
        L_0x009b:
            r20 = r19
            r21 = r1
            r22 = r3
            r23 = r4
            r24 = r5
            r25 = r6
            r26 = r7
            r27 = r8
            r28 = r9
            r29 = r10
            r30 = r11
            r31 = r12
            r32 = r13
            r33 = r14
            r34 = r15
            r35 = r2
            r36 = r16
            r37 = r17
            r38 = r0
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.responses.PresensisItem.<init>(java.lang.Integer, java.lang.Object, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, int, kotlin.jvm.internal.e):void");
    }
}
