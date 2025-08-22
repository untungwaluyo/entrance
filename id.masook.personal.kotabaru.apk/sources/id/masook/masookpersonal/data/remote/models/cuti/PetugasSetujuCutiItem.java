package id.masook.masookpersonal.data.remote.models.cuti;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class PetugasSetujuCutiItem {
    @b("alasan")
    private final String alasan;
    @b("cuti_id")
    private final Integer cutiId;
    @b("cuti_setuju_id")
    private final Integer cutiSetujuId;
    @b("group_id")
    private final Integer groupId;
    @b("groups")
    private final GroupsDaftarCuti groups;
    @b("k_status")
    private final Integer kStatus;
    @b("m_status")
    private final MStatusDaftarCuti mStatus;
    @b("tingkat")
    private final Integer tingkat;
    @b("user_id")
    private final Integer userId;
    @b("users")
    private final UserDataCuti users;
    @b("wkt_proses")
    private final String wktProses;

    public PetugasSetujuCutiItem() {
        this((Integer) null, (Integer) null, (String) null, (Integer) null, (GroupsDaftarCuti) null, (MStatusDaftarCuti) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (UserDataCuti) null, 2047, (e) null);
    }

    public static /* synthetic */ PetugasSetujuCutiItem copy$default(PetugasSetujuCutiItem petugasSetujuCutiItem, Integer num, Integer num2, String str, Integer num3, GroupsDaftarCuti groupsDaftarCuti, MStatusDaftarCuti mStatusDaftarCuti, Integer num4, String str2, Integer num5, Integer num6, UserDataCuti userDataCuti, int i6, Object obj) {
        PetugasSetujuCutiItem petugasSetujuCutiItem2 = petugasSetujuCutiItem;
        int i9 = i6;
        return petugasSetujuCutiItem.copy((i9 & 1) != 0 ? petugasSetujuCutiItem2.cutiId : num, (i9 & 2) != 0 ? petugasSetujuCutiItem2.userId : num2, (i9 & 4) != 0 ? petugasSetujuCutiItem2.alasan : str, (i9 & 8) != 0 ? petugasSetujuCutiItem2.groupId : num3, (i9 & 16) != 0 ? petugasSetujuCutiItem2.groups : groupsDaftarCuti, (i9 & 32) != 0 ? petugasSetujuCutiItem2.mStatus : mStatusDaftarCuti, (i9 & 64) != 0 ? petugasSetujuCutiItem2.cutiSetujuId : num4, (i9 & 128) != 0 ? petugasSetujuCutiItem2.wktProses : str2, (i9 & 256) != 0 ? petugasSetujuCutiItem2.kStatus : num5, (i9 & 512) != 0 ? petugasSetujuCutiItem2.tingkat : num6, (i9 & 1024) != 0 ? petugasSetujuCutiItem2.users : userDataCuti);
    }

    public final Integer component1() {
        return this.cutiId;
    }

    public final Integer component10() {
        return this.tingkat;
    }

    public final UserDataCuti component11() {
        return this.users;
    }

    public final Integer component2() {
        return this.userId;
    }

    public final String component3() {
        return this.alasan;
    }

    public final Integer component4() {
        return this.groupId;
    }

    public final GroupsDaftarCuti component5() {
        return this.groups;
    }

    public final MStatusDaftarCuti component6() {
        return this.mStatus;
    }

    public final Integer component7() {
        return this.cutiSetujuId;
    }

    public final String component8() {
        return this.wktProses;
    }

    public final Integer component9() {
        return this.kStatus;
    }

    public final PetugasSetujuCutiItem copy(Integer num, Integer num2, String str, Integer num3, GroupsDaftarCuti groupsDaftarCuti, MStatusDaftarCuti mStatusDaftarCuti, Integer num4, String str2, Integer num5, Integer num6, UserDataCuti userDataCuti) {
        return new PetugasSetujuCutiItem(num, num2, str, num3, groupsDaftarCuti, mStatusDaftarCuti, num4, str2, num5, num6, userDataCuti);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PetugasSetujuCutiItem)) {
            return false;
        }
        PetugasSetujuCutiItem petugasSetujuCutiItem = (PetugasSetujuCutiItem) obj;
        return k.a(this.cutiId, petugasSetujuCutiItem.cutiId) && k.a(this.userId, petugasSetujuCutiItem.userId) && k.a(this.alasan, petugasSetujuCutiItem.alasan) && k.a(this.groupId, petugasSetujuCutiItem.groupId) && k.a(this.groups, petugasSetujuCutiItem.groups) && k.a(this.mStatus, petugasSetujuCutiItem.mStatus) && k.a(this.cutiSetujuId, petugasSetujuCutiItem.cutiSetujuId) && k.a(this.wktProses, petugasSetujuCutiItem.wktProses) && k.a(this.kStatus, petugasSetujuCutiItem.kStatus) && k.a(this.tingkat, petugasSetujuCutiItem.tingkat) && k.a(this.users, petugasSetujuCutiItem.users);
    }

    public final String getAlasan() {
        return this.alasan;
    }

    public final Integer getCutiId() {
        return this.cutiId;
    }

    public final Integer getCutiSetujuId() {
        return this.cutiSetujuId;
    }

    public final Integer getGroupId() {
        return this.groupId;
    }

    public final GroupsDaftarCuti getGroups() {
        return this.groups;
    }

    public final Integer getKStatus() {
        return this.kStatus;
    }

    public final MStatusDaftarCuti getMStatus() {
        return this.mStatus;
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

    public final String getWktProses() {
        return this.wktProses;
    }

    public int hashCode() {
        Integer num = this.cutiId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.userId;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.alasan;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.groupId;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        GroupsDaftarCuti groupsDaftarCuti = this.groups;
        int hashCode5 = (hashCode4 + (groupsDaftarCuti == null ? 0 : groupsDaftarCuti.hashCode())) * 31;
        MStatusDaftarCuti mStatusDaftarCuti = this.mStatus;
        int hashCode6 = (hashCode5 + (mStatusDaftarCuti == null ? 0 : mStatusDaftarCuti.hashCode())) * 31;
        Integer num4 = this.cutiSetujuId;
        int hashCode7 = (hashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.wktProses;
        int hashCode8 = (hashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num5 = this.kStatus;
        int hashCode9 = (hashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.tingkat;
        int hashCode10 = (hashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        UserDataCuti userDataCuti = this.users;
        if (userDataCuti != null) {
            i6 = userDataCuti.hashCode();
        }
        return hashCode10 + i6;
    }

    public String toString() {
        Integer num = this.cutiId;
        Integer num2 = this.userId;
        String str = this.alasan;
        Integer num3 = this.groupId;
        GroupsDaftarCuti groupsDaftarCuti = this.groups;
        MStatusDaftarCuti mStatusDaftarCuti = this.mStatus;
        Integer num4 = this.cutiSetujuId;
        String str2 = this.wktProses;
        Integer num5 = this.kStatus;
        Integer num6 = this.tingkat;
        UserDataCuti userDataCuti = this.users;
        return "PetugasSetujuCutiItem(cutiId=" + num + ", userId=" + num2 + ", alasan=" + str + ", groupId=" + num3 + ", groups=" + groupsDaftarCuti + ", mStatus=" + mStatusDaftarCuti + ", cutiSetujuId=" + num4 + ", wktProses=" + str2 + ", kStatus=" + num5 + ", tingkat=" + num6 + ", users=" + userDataCuti + ")";
    }

    public PetugasSetujuCutiItem(Integer num, Integer num2, String str, Integer num3, GroupsDaftarCuti groupsDaftarCuti, MStatusDaftarCuti mStatusDaftarCuti, Integer num4, String str2, Integer num5, Integer num6, UserDataCuti userDataCuti) {
        this.cutiId = num;
        this.userId = num2;
        this.alasan = str;
        this.groupId = num3;
        this.groups = groupsDaftarCuti;
        this.mStatus = mStatusDaftarCuti;
        this.cutiSetujuId = num4;
        this.wktProses = str2;
        this.kStatus = num5;
        this.tingkat = num6;
        this.users = userDataCuti;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PetugasSetujuCutiItem(java.lang.Integer r13, java.lang.Integer r14, java.lang.String r15, java.lang.Integer r16, id.masook.masookpersonal.data.remote.models.cuti.GroupsDaftarCuti r17, id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti r18, java.lang.Integer r19, java.lang.String r20, java.lang.Integer r21, java.lang.Integer r22, id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti r23, int r24, kotlin.jvm.internal.e r25) {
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
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.cuti.PetugasSetujuCutiItem.<init>(java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, id.masook.masookpersonal.data.remote.models.cuti.GroupsDaftarCuti, id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Integer, id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti, int, kotlin.jvm.internal.e):void");
    }
}
