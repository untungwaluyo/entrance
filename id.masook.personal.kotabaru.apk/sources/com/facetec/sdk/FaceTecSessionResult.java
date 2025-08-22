package com.facetec.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;

public final class FaceTecSessionResult implements Parcelable {
    public static final Parcelable.Creator<FaceTecSessionResult> CREATOR = new Parcelable.Creator<FaceTecSessionResult>() {
        public final /* synthetic */ Object createFromParcel(Parcel parcel) {
            return new FaceTecSessionResult(parcel);
        }

        public final /* bridge */ /* synthetic */ Object[] newArray(int i6) {
            return new FaceTecSessionResult[i6];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private final byte[][] f9419a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f9420b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[][] f9421c;

    /* renamed from: d  reason: collision with root package name */
    private final FaceTecSessionStatus f9422d;

    /* renamed from: e  reason: collision with root package name */
    private String f9423e;

    public FaceTecSessionResult(Parcel parcel) {
        this.f9422d = FaceTecSessionStatus.valueOf(parcel.readString());
        this.f9423e = parcel.readString();
        this.f9421c = (byte[][]) cj.c(parcel);
        this.f9419a = (byte[][]) cj.c(parcel);
        this.f9420b = (byte[]) cj.c(parcel);
    }

    public final void b(String str) {
        this.f9423e = str;
    }

    public final int describeContents() {
        return 0;
    }

    public final String[] getAuditTrailCompressedBase64() {
        byte[][] bArr = this.f9421c;
        int i6 = 0;
        if (bArr == null) {
            return new String[0];
        }
        String[] strArr = new String[bArr.length];
        while (true) {
            byte[][] bArr2 = this.f9421c;
            if (i6 >= bArr2.length) {
                return strArr;
            }
            strArr[i6] = Base64.encodeToString(bArr2[i6], 2);
            i6++;
        }
    }

    public final byte[] getFaceScan() {
        byte[] bArr = new byte[0];
        byte[] bArr2 = this.f9420b;
        if (bArr2 != null) {
            return bArr2;
        }
        return bArr;
    }

    public final String getFaceScanBase64() {
        byte[] bArr = new byte[0];
        byte[] bArr2 = this.f9420b;
        if (bArr2 != null) {
            bArr = bArr2;
        }
        return Base64.encodeToString(bArr, 2);
    }

    public final String[] getLowQualityAuditTrailCompressedBase64() {
        byte[][] bArr = this.f9419a;
        int i6 = 0;
        if (bArr == null) {
            return new String[0];
        }
        String[] strArr = new String[bArr.length];
        while (true) {
            byte[][] bArr2 = this.f9419a;
            if (i6 >= bArr2.length) {
                return strArr;
            }
            strArr[i6] = Base64.encodeToString(bArr2[i6], 2);
            i6++;
        }
    }

    public final String getSessionId() {
        return this.f9423e;
    }

    public final FaceTecSessionStatus getStatus() {
        return this.f9422d;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f9422d.name());
        parcel.writeString(this.f9423e);
        cj.a(this.f9421c, parcel);
        cj.a(this.f9419a, parcel);
        cj.a(this.f9420b, parcel);
    }

    public FaceTecSessionResult(FaceTecSessionStatus faceTecSessionStatus, byte[][] bArr, byte[][] bArr2, byte[] bArr3) {
        this.f9422d = faceTecSessionStatus;
        this.f9421c = bArr;
        this.f9419a = bArr2;
        this.f9420b = bArr3;
    }
}
