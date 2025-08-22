package androidx.core.graphics.drawable;

import Y0.a;
import Y0.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f7221a = aVar.f(iconCompat.f7221a, 1);
        byte[] bArr = iconCompat.f7223c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f6440e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f7223c = bArr;
        iconCompat.f7224d = aVar.g(iconCompat.f7224d, 3);
        iconCompat.f7225e = aVar.f(iconCompat.f7225e, 4);
        iconCompat.f7226f = aVar.f(iconCompat.f7226f, 5);
        iconCompat.f7227g = (ColorStateList) aVar.g(iconCompat.f7227g, 6);
        String str = iconCompat.f7229i;
        if (aVar.e(7)) {
            str = ((b) aVar).f6440e.readString();
        }
        iconCompat.f7229i = str;
        String str2 = iconCompat.j;
        if (aVar.e(8)) {
            str2 = ((b) aVar).f6440e.readString();
        }
        iconCompat.j = str2;
        iconCompat.f7228h = PorterDuff.Mode.valueOf(iconCompat.f7229i);
        switch (iconCompat.f7221a) {
            case -1:
                Parcelable parcelable = iconCompat.f7224d;
                if (parcelable != null) {
                    iconCompat.f7222b = parcelable;
                    break;
                } else {
                    throw new IllegalArgumentException("Invalid icon");
                }
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f7224d;
                if (parcelable2 == null) {
                    byte[] bArr3 = iconCompat.f7223c;
                    iconCompat.f7222b = bArr3;
                    iconCompat.f7221a = 3;
                    iconCompat.f7225e = 0;
                    iconCompat.f7226f = bArr3.length;
                    break;
                } else {
                    iconCompat.f7222b = parcelable2;
                    break;
                }
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f7223c, Charset.forName("UTF-16"));
                iconCompat.f7222b = str3;
                if (iconCompat.f7221a == 2 && iconCompat.j == null) {
                    iconCompat.j = str3.split(":", -1)[0];
                    break;
                }
            case 3:
                iconCompat.f7222b = iconCompat.f7223c;
                break;
        }
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f7229i = iconCompat.f7228h.name();
        switch (iconCompat.f7221a) {
            case -1:
                iconCompat.f7224d = (Parcelable) iconCompat.f7222b;
                break;
            case 1:
            case 5:
                iconCompat.f7224d = (Parcelable) iconCompat.f7222b;
                break;
            case 2:
                iconCompat.f7223c = ((String) iconCompat.f7222b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f7223c = (byte[]) iconCompat.f7222b;
                break;
            case 4:
            case 6:
                iconCompat.f7223c = iconCompat.f7222b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i6 = iconCompat.f7221a;
        if (-1 != i6) {
            aVar.j(i6, 1);
        }
        byte[] bArr = iconCompat.f7223c;
        if (bArr != null) {
            aVar.i(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f6440e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f7224d;
        if (parcelable != null) {
            aVar.i(3);
            ((b) aVar).f6440e.writeParcelable(parcelable, 0);
        }
        int i9 = iconCompat.f7225e;
        if (i9 != 0) {
            aVar.j(i9, 4);
        }
        int i10 = iconCompat.f7226f;
        if (i10 != 0) {
            aVar.j(i10, 5);
        }
        ColorStateList colorStateList = iconCompat.f7227g;
        if (colorStateList != null) {
            aVar.i(6);
            ((b) aVar).f6440e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f7229i;
        if (str != null) {
            aVar.i(7);
            ((b) aVar).f6440e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            aVar.i(8);
            ((b) aVar).f6440e.writeString(str2);
        }
    }
}
