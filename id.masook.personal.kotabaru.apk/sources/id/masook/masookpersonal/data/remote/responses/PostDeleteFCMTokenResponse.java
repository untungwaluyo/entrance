package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class PostDeleteFCMTokenResponse implements Parcelable {
    public static final Parcelable.Creator<PostDeleteFCMTokenResponse> CREATOR = new Creator();
    @b("code")
    private Integer code;
    @b("data")
    private boolean data;
    @b("message")
    private String message;
    @b("status")
    private boolean status;

    public static final class Creator implements Parcelable.Creator<PostDeleteFCMTokenResponse> {
        public final PostDeleteFCMTokenResponse createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            boolean z9 = false;
            boolean z10 = parcel.readInt() != 0;
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                z9 = true;
            }
            return new PostDeleteFCMTokenResponse(valueOf, z10, readString, z9);
        }

        public final PostDeleteFCMTokenResponse[] newArray(int i6) {
            return new PostDeleteFCMTokenResponse[i6];
        }
    }

    public PostDeleteFCMTokenResponse(Integer num, boolean z9, String str, boolean z10) {
        this.code = num;
        this.status = z9;
        this.message = str;
        this.data = z10;
    }

    public final int describeContents() {
        return 0;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final boolean getData() {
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

    public final void setData(boolean z9) {
        this.data = z9;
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
        parcel.writeInt(this.data ? 1 : 0);
    }
}
