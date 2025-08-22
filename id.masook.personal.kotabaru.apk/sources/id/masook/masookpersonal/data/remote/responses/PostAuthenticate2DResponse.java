package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class PostAuthenticate2DResponse implements Parcelable {
    public static final Parcelable.Creator<PostAuthenticate2DResponse> CREATOR = new Creator();
    @b("code")
    private Integer code;
    @b("data")
    private DataAuthenticate2D data;
    @b("message")
    private String message;
    @b("status")
    private boolean status;

    public static final class Creator implements Parcelable.Creator<PostAuthenticate2DResponse> {
        public final PostAuthenticate2DResponse createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            DataAuthenticate2D dataAuthenticate2D = null;
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            boolean z9 = parcel.readInt() != 0;
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                dataAuthenticate2D = DataAuthenticate2D.CREATOR.createFromParcel(parcel);
            }
            return new PostAuthenticate2DResponse(valueOf, z9, readString, dataAuthenticate2D);
        }

        public final PostAuthenticate2DResponse[] newArray(int i6) {
            return new PostAuthenticate2DResponse[i6];
        }
    }

    public PostAuthenticate2DResponse(Integer num, boolean z9, String str, DataAuthenticate2D dataAuthenticate2D) {
        this.code = num;
        this.status = z9;
        this.message = str;
        this.data = dataAuthenticate2D;
    }

    public static /* synthetic */ PostAuthenticate2DResponse copy$default(PostAuthenticate2DResponse postAuthenticate2DResponse, Integer num, boolean z9, String str, DataAuthenticate2D dataAuthenticate2D, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = postAuthenticate2DResponse.code;
        }
        if ((i6 & 2) != 0) {
            z9 = postAuthenticate2DResponse.status;
        }
        if ((i6 & 4) != 0) {
            str = postAuthenticate2DResponse.message;
        }
        if ((i6 & 8) != 0) {
            dataAuthenticate2D = postAuthenticate2DResponse.data;
        }
        return postAuthenticate2DResponse.copy(num, z9, str, dataAuthenticate2D);
    }

    public final Integer component1() {
        return this.code;
    }

    public final boolean component2() {
        return this.status;
    }

    public final String component3() {
        return this.message;
    }

    public final DataAuthenticate2D component4() {
        return this.data;
    }

    public final PostAuthenticate2DResponse copy(Integer num, boolean z9, String str, DataAuthenticate2D dataAuthenticate2D) {
        return new PostAuthenticate2DResponse(num, z9, str, dataAuthenticate2D);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostAuthenticate2DResponse)) {
            return false;
        }
        PostAuthenticate2DResponse postAuthenticate2DResponse = (PostAuthenticate2DResponse) obj;
        return k.a(this.code, postAuthenticate2DResponse.code) && this.status == postAuthenticate2DResponse.status && k.a(this.message, postAuthenticate2DResponse.message) && k.a(this.data, postAuthenticate2DResponse.data);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataAuthenticate2D getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        int i6;
        int i9;
        int i10;
        Integer num = this.code;
        int i11 = 0;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        int i12 = i6 * 31;
        if (this.status) {
            i9 = 1231;
        } else {
            i9 = 1237;
        }
        int i13 = (i12 + i9) * 31;
        String str = this.message;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        int i14 = (i13 + i10) * 31;
        DataAuthenticate2D dataAuthenticate2D = this.data;
        if (dataAuthenticate2D != null) {
            i11 = dataAuthenticate2D.hashCode();
        }
        return i14 + i11;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(DataAuthenticate2D dataAuthenticate2D) {
        this.data = dataAuthenticate2D;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(boolean z9) {
        this.status = z9;
    }

    public String toString() {
        Integer num = this.code;
        boolean z9 = this.status;
        String str = this.message;
        DataAuthenticate2D dataAuthenticate2D = this.data;
        return "PostAuthenticate2DResponse(code=" + num + ", status=" + z9 + ", message=" + str + ", data=" + dataAuthenticate2D + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.code;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeInt(this.status ? 1 : 0);
        parcel.writeString(this.message);
        DataAuthenticate2D dataAuthenticate2D = this.data;
        if (dataAuthenticate2D == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        dataAuthenticate2D.writeToParcel(parcel, i6);
    }
}
