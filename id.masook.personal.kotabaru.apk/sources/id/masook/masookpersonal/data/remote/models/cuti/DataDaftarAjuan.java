package id.masook.masookpersonal.data.remote.models.cuti;

import A1.c;
import T4.b;
import java.util.ArrayList;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DataDaftarAjuan {
    @b("created_at")
    private final String created_at;
    @b("cuti_id")
    private final Integer cutiId;
    @b("file_lampiran")
    private final Object fileLampiran;
    @b("k_status")
    private final Integer kStatus;
    @b("keterangan")
    private final String keterangan;
    @b("lampiran")
    private final Object lampiran;
    @b("m_status")
    private MStatusDaftarCuti mStatus;
    @b("nama")
    private final String nama;
    @b("petugas_setujus")
    private final ArrayList<PetugasSetujuCutiItem> petugasSetujus;
    @b("tgl_akhir")
    private final String tglAkhir;
    @b("tgl_awal")
    private final String tglAwal;
    @b("tingkat")
    private final Integer tingkat;
    @b("user_id")
    private final Integer userId;
    @b("users")
    private final UserDataCuti users;
    @b("wkt_proses")
    private final String wkt_proses;

    public DataDaftarAjuan() {
        this((String) null, (String) null, (ArrayList) null, (Integer) null, (UserDataCuti) null, (Integer) null, (Object) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Object) null, (MStatusDaftarCuti) null, (Integer) null, 32767, (e) null);
    }

    public static /* synthetic */ DataDaftarAjuan copy$default(DataDaftarAjuan dataDaftarAjuan, String str, String str2, ArrayList arrayList, Integer num, UserDataCuti userDataCuti, Integer num2, Object obj, String str3, Integer num3, String str4, String str5, String str6, Object obj2, MStatusDaftarCuti mStatusDaftarCuti, Integer num4, int i6, Object obj3) {
        DataDaftarAjuan dataDaftarAjuan2 = dataDaftarAjuan;
        int i9 = i6;
        return dataDaftarAjuan.copy((i9 & 1) != 0 ? dataDaftarAjuan2.tglAkhir : str, (i9 & 2) != 0 ? dataDaftarAjuan2.keterangan : str2, (i9 & 4) != 0 ? dataDaftarAjuan2.petugasSetujus : arrayList, (i9 & 8) != 0 ? dataDaftarAjuan2.tingkat : num, (i9 & 16) != 0 ? dataDaftarAjuan2.users : userDataCuti, (i9 & 32) != 0 ? dataDaftarAjuan2.cutiId : num2, (i9 & 64) != 0 ? dataDaftarAjuan2.fileLampiran : obj, (i9 & 128) != 0 ? dataDaftarAjuan2.nama : str3, (i9 & 256) != 0 ? dataDaftarAjuan2.userId : num3, (i9 & 512) != 0 ? dataDaftarAjuan2.tglAwal : str4, (i9 & 1024) != 0 ? dataDaftarAjuan2.wkt_proses : str5, (i9 & 2048) != 0 ? dataDaftarAjuan2.created_at : str6, (i9 & 4096) != 0 ? dataDaftarAjuan2.lampiran : obj2, (i9 & 8192) != 0 ? dataDaftarAjuan2.mStatus : mStatusDaftarCuti, (i9 & 16384) != 0 ? dataDaftarAjuan2.kStatus : num4);
    }

    public final String component1() {
        return this.tglAkhir;
    }

    public final String component10() {
        return this.tglAwal;
    }

    public final String component11() {
        return this.wkt_proses;
    }

    public final String component12() {
        return this.created_at;
    }

    public final Object component13() {
        return this.lampiran;
    }

    public final MStatusDaftarCuti component14() {
        return this.mStatus;
    }

    public final Integer component15() {
        return this.kStatus;
    }

    public final String component2() {
        return this.keterangan;
    }

    public final ArrayList<PetugasSetujuCutiItem> component3() {
        return this.petugasSetujus;
    }

    public final Integer component4() {
        return this.tingkat;
    }

    public final UserDataCuti component5() {
        return this.users;
    }

    public final Integer component6() {
        return this.cutiId;
    }

    public final Object component7() {
        return this.fileLampiran;
    }

    public final String component8() {
        return this.nama;
    }

    public final Integer component9() {
        return this.userId;
    }

    public final DataDaftarAjuan copy(String str, String str2, ArrayList<PetugasSetujuCutiItem> arrayList, Integer num, UserDataCuti userDataCuti, Integer num2, Object obj, String str3, Integer num3, String str4, String str5, String str6, Object obj2, MStatusDaftarCuti mStatusDaftarCuti, Integer num4) {
        return new DataDaftarAjuan(str, str2, arrayList, num, userDataCuti, num2, obj, str3, num3, str4, str5, str6, obj2, mStatusDaftarCuti, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataDaftarAjuan)) {
            return false;
        }
        DataDaftarAjuan dataDaftarAjuan = (DataDaftarAjuan) obj;
        return k.a(this.tglAkhir, dataDaftarAjuan.tglAkhir) && k.a(this.keterangan, dataDaftarAjuan.keterangan) && k.a(this.petugasSetujus, dataDaftarAjuan.petugasSetujus) && k.a(this.tingkat, dataDaftarAjuan.tingkat) && k.a(this.users, dataDaftarAjuan.users) && k.a(this.cutiId, dataDaftarAjuan.cutiId) && k.a(this.fileLampiran, dataDaftarAjuan.fileLampiran) && k.a(this.nama, dataDaftarAjuan.nama) && k.a(this.userId, dataDaftarAjuan.userId) && k.a(this.tglAwal, dataDaftarAjuan.tglAwal) && k.a(this.wkt_proses, dataDaftarAjuan.wkt_proses) && k.a(this.created_at, dataDaftarAjuan.created_at) && k.a(this.lampiran, dataDaftarAjuan.lampiran) && k.a(this.mStatus, dataDaftarAjuan.mStatus) && k.a(this.kStatus, dataDaftarAjuan.kStatus);
    }

    public final String getCreated_at() {
        return this.created_at;
    }

    public final Integer getCutiId() {
        return this.cutiId;
    }

    public final Object getFileLampiran() {
        return this.fileLampiran;
    }

    public final Integer getKStatus() {
        return this.kStatus;
    }

    public final String getKeterangan() {
        return this.keterangan;
    }

    public final Object getLampiran() {
        return this.lampiran;
    }

    public final MStatusDaftarCuti getMStatus() {
        return this.mStatus;
    }

    public final String getNama() {
        return this.nama;
    }

    public final ArrayList<PetugasSetujuCutiItem> getPetugasSetujus() {
        return this.petugasSetujus;
    }

    public final String getTglAkhir() {
        return this.tglAkhir;
    }

    public final String getTglAwal() {
        return this.tglAwal;
    }

    public final Integer getTingkat() {
        return this.tingkat;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public final UserDataCuti getUsers() {
        return this.users;
    }

    public final String getWkt_proses() {
        return this.wkt_proses;
    }

    public int hashCode() {
        String str = this.tglAkhir;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.keterangan;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<PetugasSetujuCutiItem> arrayList = this.petugasSetujus;
        int hashCode3 = (hashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Integer num = this.tingkat;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        UserDataCuti userDataCuti = this.users;
        int hashCode5 = (hashCode4 + (userDataCuti == null ? 0 : userDataCuti.hashCode())) * 31;
        Integer num2 = this.cutiId;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Object obj = this.fileLampiran;
        int hashCode7 = (hashCode6 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str3 = this.nama;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.userId;
        int hashCode9 = (hashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.tglAwal;
        int hashCode10 = (hashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.wkt_proses;
        int hashCode11 = (hashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.created_at;
        int hashCode12 = (hashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Object obj2 = this.lampiran;
        int hashCode13 = (hashCode12 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        MStatusDaftarCuti mStatusDaftarCuti = this.mStatus;
        int hashCode14 = (hashCode13 + (mStatusDaftarCuti == null ? 0 : mStatusDaftarCuti.hashCode())) * 31;
        Integer num4 = this.kStatus;
        if (num4 != null) {
            i6 = num4.hashCode();
        }
        return hashCode14 + i6;
    }

    public final void setMStatus(MStatusDaftarCuti mStatusDaftarCuti) {
        this.mStatus = mStatusDaftarCuti;
    }

    public String toString() {
        String str = this.tglAkhir;
        String str2 = this.keterangan;
        ArrayList<PetugasSetujuCutiItem> arrayList = this.petugasSetujus;
        Integer num = this.tingkat;
        UserDataCuti userDataCuti = this.users;
        Integer num2 = this.cutiId;
        Object obj = this.fileLampiran;
        String str3 = this.nama;
        Integer num3 = this.userId;
        String str4 = this.tglAwal;
        String str5 = this.wkt_proses;
        String str6 = this.created_at;
        Object obj2 = this.lampiran;
        MStatusDaftarCuti mStatusDaftarCuti = this.mStatus;
        StringBuilder sb = new StringBuilder("DataDaftarAjuan(tglAkhir=");
        sb.append(str);
        sb.append(", keterangan=");
        sb.append(str2);
        sb.append(", petugasSetujus=");
        sb.append(arrayList);
        sb.append(", tingkat=");
        sb.append(num);
        sb.append(", users=");
        sb.append(userDataCuti);
        sb.append(", cutiId=");
        sb.append(num2);
        sb.append(", fileLampiran=");
        sb.append(obj);
        sb.append(", nama=");
        sb.append(str3);
        sb.append(", userId=");
        sb.append(num3);
        sb.append(", tglAwal=");
        sb.append(str4);
        sb.append(", wkt_proses=");
        c.p(sb, str5, ", created_at=", str6, ", lampiran=");
        sb.append(obj2);
        sb.append(", mStatus=");
        sb.append(mStatusDaftarCuti);
        sb.append(", kStatus=");
        sb.append(this.kStatus);
        sb.append(")");
        return sb.toString();
    }

    public DataDaftarAjuan(String str, String str2, ArrayList<PetugasSetujuCutiItem> arrayList, Integer num, UserDataCuti userDataCuti, Integer num2, Object obj, String str3, Integer num3, String str4, String str5, String str6, Object obj2, MStatusDaftarCuti mStatusDaftarCuti, Integer num4) {
        this.tglAkhir = str;
        this.keterangan = str2;
        this.petugasSetujus = arrayList;
        this.tingkat = num;
        this.users = userDataCuti;
        this.cutiId = num2;
        this.fileLampiran = obj;
        this.nama = str3;
        this.userId = num3;
        this.tglAwal = str4;
        this.wkt_proses = str5;
        this.created_at = str6;
        this.lampiran = obj2;
        this.mStatus = mStatusDaftarCuti;
        this.kStatus = num4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DataDaftarAjuan(java.lang.String r17, java.lang.String r18, java.util.ArrayList r19, java.lang.Integer r20, id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti r21, java.lang.Integer r22, java.lang.Object r23, java.lang.String r24, java.lang.Integer r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.Object r29, id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti r30, java.lang.Integer r31, int r32, kotlin.jvm.internal.e r33) {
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
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan.<init>(java.lang.String, java.lang.String, java.util.ArrayList, java.lang.Integer, id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti, java.lang.Integer, java.lang.Object, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Object, id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti, java.lang.Integer, int, kotlin.jvm.internal.e):void");
    }
}
