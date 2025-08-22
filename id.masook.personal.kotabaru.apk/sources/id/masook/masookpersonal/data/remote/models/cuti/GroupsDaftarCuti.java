package id.masook.masookpersonal.data.remote.models.cuti;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class GroupsDaftarCuti {
    @b("group_id")
    private final Integer groupId;
    @b("nama")
    private final String nama;

    public GroupsDaftarCuti() {
        this((String) null, (Integer) null, 3, (e) null);
    }

    public static /* synthetic */ GroupsDaftarCuti copy$default(GroupsDaftarCuti groupsDaftarCuti, String str, Integer num, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = groupsDaftarCuti.nama;
        }
        if ((i6 & 2) != 0) {
            num = groupsDaftarCuti.groupId;
        }
        return groupsDaftarCuti.copy(str, num);
    }

    public final String component1() {
        return this.nama;
    }

    public final Integer component2() {
        return this.groupId;
    }

    public final GroupsDaftarCuti copy(String str, Integer num) {
        return new GroupsDaftarCuti(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupsDaftarCuti)) {
            return false;
        }
        GroupsDaftarCuti groupsDaftarCuti = (GroupsDaftarCuti) obj;
        return k.a(this.nama, groupsDaftarCuti.nama) && k.a(this.groupId, groupsDaftarCuti.groupId);
    }

    public final Integer getGroupId() {
        return this.groupId;
    }

    public final String getNama() {
        return this.nama;
    }

    public int hashCode() {
        String str = this.nama;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.groupId;
        if (num != null) {
            i6 = num.hashCode();
        }
        return hashCode + i6;
    }

    public String toString() {
        String str = this.nama;
        Integer num = this.groupId;
        return "GroupsDaftarCuti(nama=" + str + ", groupId=" + num + ")";
    }

    public GroupsDaftarCuti(String str, Integer num) {
        this.nama = str;
        this.groupId = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GroupsDaftarCuti(String str, Integer num, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : str, (i6 & 2) != 0 ? null : num);
    }
}
