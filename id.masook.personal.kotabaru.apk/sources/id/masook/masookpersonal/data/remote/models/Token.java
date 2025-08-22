package id.masook.masookpersonal.data.remote.models;

import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class Token implements Parcelable {
    public static final Parcelable.Creator<Token> CREATOR = new Creator();
    @b("access_token")
    private final String accessToken;
    @b("expires_in")
    private final Long expiresIn;
    @b("refresh_token")
    private final String refreshToken;
    @b("token_type")
    private final String tokenType;

    public static final class Creator implements Parcelable.Creator<Token> {
        public final Token createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new Token(parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString());
        }

        public final Token[] newArray(int i6) {
            return new Token[i6];
        }
    }

    public Token(String str, Long l5, String str2, String str3) {
        this.tokenType = str;
        this.expiresIn = l5;
        this.accessToken = str2;
        this.refreshToken = str3;
    }

    public static /* synthetic */ Token copy$default(Token token, String str, Long l5, String str2, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = token.tokenType;
        }
        if ((i6 & 2) != 0) {
            l5 = token.expiresIn;
        }
        if ((i6 & 4) != 0) {
            str2 = token.accessToken;
        }
        if ((i6 & 8) != 0) {
            str3 = token.refreshToken;
        }
        return token.copy(str, l5, str2, str3);
    }

    public final String component1() {
        return this.tokenType;
    }

    public final Long component2() {
        return this.expiresIn;
    }

    public final String component3() {
        return this.accessToken;
    }

    public final String component4() {
        return this.refreshToken;
    }

    public final Token copy(String str, Long l5, String str2, String str3) {
        return new Token(str, l5, str2, str3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Token)) {
            return false;
        }
        Token token = (Token) obj;
        return k.a(this.tokenType, token.tokenType) && k.a(this.expiresIn, token.expiresIn) && k.a(this.accessToken, token.accessToken) && k.a(this.refreshToken, token.refreshToken);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final Long getExpiresIn() {
        return this.expiresIn;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        String str = this.tokenType;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l5 = this.expiresIn;
        int hashCode2 = (hashCode + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str2 = this.accessToken;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.refreshToken;
        if (str3 != null) {
            i6 = str3.hashCode();
        }
        return hashCode3 + i6;
    }

    public String toString() {
        String str = this.tokenType;
        Long l5 = this.expiresIn;
        String str2 = this.accessToken;
        String str3 = this.refreshToken;
        return "Token(tokenType=" + str + ", expiresIn=" + l5 + ", accessToken=" + str2 + ", refreshToken=" + str3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.tokenType);
        Long l5 = this.expiresIn;
        if (l5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l5.longValue());
        }
        parcel.writeString(this.accessToken);
        parcel.writeString(this.refreshToken);
    }
}
