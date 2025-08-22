package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class PostEnroll2DResponse implements Parcelable {
    public static final Parcelable.Creator<PostEnroll2DResponse> CREATOR = new Creator();
    @b("code")
    private Integer code;
    @b("data")
    private DataEnroll2D data;
    @b("message")
    private String message;
    @b("status")
    private boolean status;

    public static final class Creator implements Parcelable.Creator<PostEnroll2DResponse> {
        public final PostEnroll2DResponse createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            DataEnroll2D dataEnroll2D = null;
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            boolean z9 = parcel.readInt() != 0;
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                dataEnroll2D = DataEnroll2D.CREATOR.createFromParcel(parcel);
            }
            return new PostEnroll2DResponse(valueOf, z9, readString, dataEnroll2D);
        }

        public final PostEnroll2DResponse[] newArray(int i6) {
            return new PostEnroll2DResponse[i6];
        }
    }

    public PostEnroll2DResponse(Integer num, boolean z9, String str, DataEnroll2D dataEnroll2D) {
        this.code = num;
        this.status = z9;
        this.message = str;
        this.data = dataEnroll2D;
    }

    public static /* synthetic */ PostEnroll2DResponse copy$default(PostEnroll2DResponse postEnroll2DResponse, Integer num, boolean z9, String str, DataEnroll2D dataEnroll2D, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = postEnroll2DResponse.code;
        }
        if ((i6 & 2) != 0) {
            z9 = postEnroll2DResponse.status;
        }
        if ((i6 & 4) != 0) {
            str = postEnroll2DResponse.message;
        }
        if ((i6 & 8) != 0) {
            dataEnroll2D = postEnroll2DResponse.data;
        }
        return postEnroll2DResponse.copy(num, z9, str, dataEnroll2D);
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

    public final DataEnroll2D component4() {
        return this.data;
    }

    public final PostEnroll2DResponse copy(Integer num, boolean z9, String str, DataEnroll2D dataEnroll2D) {
        return new PostEnroll2DResponse(num, z9, str, dataEnroll2D);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostEnroll2DResponse)) {
            return false;
        }
        PostEnroll2DResponse postEnroll2DResponse = (PostEnroll2DResponse) obj;
        return k.a(this.code, postEnroll2DResponse.code) && this.status == postEnroll2DResponse.status && k.a(this.message, postEnroll2DResponse.message) && k.a(this.data, postEnroll2DResponse.data);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataEnroll2D getData() {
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
        DataEnroll2D dataEnroll2D = this.data;
        if (dataEnroll2D != null) {
            i11 = dataEnroll2D.hashCode();
        }
        return i14 + i11;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(DataEnroll2D dataEnroll2D) {
        this.data = dataEnroll2D;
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
        DataEnroll2D dataEnroll2D = this.data;
        return "PostEnroll2DResponse(code=" + num + ", status=" + z9 + ", message=" + str + ", data=" + dataEnroll2D + ")";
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
        DataEnroll2D dataEnroll2D = this.data;
        if (dataEnroll2D == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        dataEnroll2D.writeToParcel(parcel, i6);
    }
}
