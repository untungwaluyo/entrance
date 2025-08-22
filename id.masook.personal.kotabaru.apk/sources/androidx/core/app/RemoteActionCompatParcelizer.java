package androidx.core.app;

import Y0.a;
import Y0.b;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Object obj = remoteActionCompat.f7207a;
        boolean z9 = true;
        if (aVar.e(1)) {
            obj = aVar.h();
        }
        remoteActionCompat.f7207a = (IconCompat) obj;
        CharSequence charSequence = remoteActionCompat.f7208b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f6440e);
        }
        remoteActionCompat.f7208b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f7209c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f6440e);
        }
        remoteActionCompat.f7209c = charSequence2;
        remoteActionCompat.f7210d = (PendingIntent) aVar.g(remoteActionCompat.f7210d, 4);
        boolean z10 = remoteActionCompat.f7211e;
        if (aVar.e(5)) {
            if (((b) aVar).f6440e.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        remoteActionCompat.f7211e = z10;
        boolean z11 = remoteActionCompat.f7212f;
        if (aVar.e(6)) {
            if (((b) aVar).f6440e.readInt() == 0) {
                z9 = false;
            }
            z11 = z9;
        }
        remoteActionCompat.f7212f = z11;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f7207a;
        aVar.i(1);
        aVar.k(iconCompat);
        CharSequence charSequence = remoteActionCompat.f7208b;
        aVar.i(2);
        Parcel parcel = ((b) aVar).f6440e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f7209c;
        aVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f7210d;
        aVar.i(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z9 = remoteActionCompat.f7211e;
        aVar.i(5);
        parcel.writeInt(z9 ? 1 : 0);
        boolean z10 = remoteActionCompat.f7212f;
        aVar.i(6);
        parcel.writeInt(z10 ? 1 : 0);
    }
}
