package id.masook.masookpersonal.data.remote.models.cuti;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class UserDataCuti {
    @b("email")
    private final String email;
    @b("file_foto")
    private final String fileFoto;
    @b("nama")
    private final String nama;
    @b("user_id")
    private final Integer userId;

    public UserDataCuti() {
        this((String) null, (Integer) null, (String) null, (String) null, 15, (e) null);
    }

    public static /* synthetic */ UserDataCuti copy$default(UserDataCuti userDataCuti, String str, Integer num, String str2, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = userDataCuti.nama;
        }
        if ((i6 & 2) != 0) {
            num = userDataCuti.userId;
        }
        if ((i6 & 4) != 0) {
            str2 = userDataCuti.email;
        }
        if ((i6 & 8) != 0) {
            str3 = userDataCuti.fileFoto;
        }
        return userDataCuti.copy(str, num, str2, str3);
    }

    public final String component1() {
        return this.nama;
    }

    public final Integer component2() {
        return this.userId;
    }

    public final String component3() {
        return this.email;
    }

    public final String component4() {
        return this.fileFoto;
    }

    public final UserDataCuti copy(String str, Integer num, String str2, String str3) {
        return new UserDataCuti(str, num, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserDataCuti)) {
            return false;
        }
        UserDataCuti userDataCuti = (UserDataCuti) obj;
        return k.a(this.nama, userDataCuti.nama) && k.a(this.userId, userDataCuti.userId) && k.a(this.email, userDataCuti.email) && k.a(this.fileFoto, userDataCuti.fileFoto);
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFileFoto() {
        return this.fileFoto;
    }

    public final String getNama() {
        return this.nama;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.nama;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.userId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.email;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fileFoto;
        if (str3 != null) {
            i6 = str3.hashCode();
        }
        return hashCode3 + i6;
    }

    public String toString() {
        String str = this.nama;
        Integer num = this.userId;
        String str2 = this.email;
        String str3 = this.fileFoto;
        return "UserDataCuti(nama=" + str + ", userId=" + num + ", email=" + str2 + ", fileFoto=" + str3 + ")";
    }

    public UserDataCuti(String str, Integer num, String str2, String str3) {
        this.nama = str;
        this.userId = num;
        this.email = str2;
        this.fileFoto = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UserDataCuti(String str, Integer num, String str2, String str3, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : str, (i6 & 2) != 0 ? null : num, (i6 & 4) != 0 ? null : str2, (i6 & 8) != 0 ? null : str3);
    }
}
