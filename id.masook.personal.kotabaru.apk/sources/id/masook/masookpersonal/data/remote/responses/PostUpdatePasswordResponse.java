package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class PostUpdatePasswordResponse implements Parcelable {
    public static final Parcelable.Creator<PostUpdatePasswordResponse> CREATOR = new Creator();
    @b("code")
    private Integer code;
    @b("data")
    private UpdatePasswordData data;
    @b("message")
    private String message;
    @b("status")
    private boolean status;

    public static final class Creator implements Parcelable.Creator<PostUpdatePasswordResponse> {
        public final PostUpdatePasswordResponse createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new PostUpdatePasswordResponse(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0, parcel.readString(), UpdatePasswordData.CREATOR.createFromParcel(parcel));
        }

        public final PostUpdatePasswordResponse[] newArray(int i6) {
            return new PostUpdatePasswordResponse[i6];
        }
    }

    public PostUpdatePasswordResponse(Integer num, boolean z9, String str, UpdatePasswordData updatePasswordData) {
        k.f(updatePasswordData, "data");
        this.code = num;
        this.status = z9;
        this.message = str;
        this.data = updatePasswordData;
    }

    public final int describeContents() {
        return 0;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final UpdatePasswordData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(UpdatePasswordData updatePasswordData) {
        k.f(updatePasswordData, "<set-?>");
        this.data = updatePasswordData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(boolean z9) {
        this.status = z9;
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
        this.data.writeToParcel(parcel, i6);
    }
}
