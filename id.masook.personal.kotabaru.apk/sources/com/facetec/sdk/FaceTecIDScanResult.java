package com.facetec.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;

public final class FaceTecIDScanResult implements Parcelable {
    public static final Parcelable.Creator<FaceTecIDScanResult> CREATOR = new Parcelable.Creator<FaceTecIDScanResult>() {
        public final /* synthetic */ Object createFromParcel(Parcel parcel) {
            return new FaceTecIDScanResult(parcel);
        }

        public final /* bridge */ /* synthetic */ Object[] newArray(int i6) {
            return new FaceTecIDScanResult[i6];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    ArrayList<String> f9381a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final FaceTecIDScanStatus f9382b;

    /* renamed from: c  reason: collision with root package name */
    String f9383c;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<String> f9384d = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    byte[] f9385e;

    public FaceTecIDScanResult(Parcel parcel) {
        this.f9382b = (FaceTecIDScanStatus) parcel.readSerializable();
        this.f9384d = (ArrayList) cj.c(parcel);
        this.f9381a = (ArrayList) cj.c(parcel);
        this.f9385e = (byte[]) cj.c(parcel);
        this.f9383c = (String) cj.c(parcel);
    }

    public final int describeContents() {
        return 0;
    }

    public final ArrayList<String> getBackImagesCompressedBase64() {
        return this.f9381a;
    }

    public final ArrayList<String> getFrontImagesCompressedBase64() {
        return this.f9384d;
    }

    public final byte[] getIDScan() {
        byte[] bArr = new byte[0];
        byte[] bArr2 = this.f9385e;
        if (bArr2 != null) {
            return bArr2;
        }
        return bArr;
    }

    public final String getIDScanBase64() {
        byte[] bArr = new byte[0];
        byte[] bArr2 = this.f9385e;
        if (bArr2 != null) {
            bArr = bArr2;
        }
        return Base64.encodeToString(bArr, 2);
    }

    public final String getSessionId() {
        return this.f9383c;
    }

    public final FaceTecIDScanStatus getStatus() {
        return this.f9382b;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeSerializable(this.f9382b);
        cj.a(this.f9384d, parcel);
        cj.a(this.f9381a, parcel);
        cj.a(this.f9385e, parcel);
        cj.a(this.f9383c, parcel);
    }

    public FaceTecIDScanResult(FaceTecIDScanStatus faceTecIDScanStatus) {
        this.f9382b = faceTecIDScanStatus;
    }
}
