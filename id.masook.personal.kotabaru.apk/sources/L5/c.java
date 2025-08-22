package L5;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class c implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        Long l5;
        Long l7;
        Integer num;
        k.f(parcel, "parcel");
        Class cls = Long.TYPE;
        Object readValue = parcel.readValue(cls.getClassLoader());
        if (readValue instanceof Long) {
            l5 = (Long) readValue;
        } else {
            l5 = null;
        }
        Object readValue2 = parcel.readValue(cls.getClassLoader());
        if (readValue2 instanceof Long) {
            l7 = (Long) readValue2;
        } else {
            l7 = null;
        }
        String readString = parcel.readString();
        String readString2 = parcel.readString();
        String readString3 = parcel.readString();
        String readString4 = parcel.readString();
        String readString5 = parcel.readString();
        String readString6 = parcel.readString();
        String readString7 = parcel.readString();
        String readString8 = parcel.readString();
        Object readValue3 = parcel.readValue(Integer.TYPE.getClassLoader());
        if (readValue3 instanceof Integer) {
            num = (Integer) readValue3;
        } else {
            num = null;
        }
        return new d(l5, l7, readString, readString2, readString3, readString4, readString5, readString6, readString7, readString8, num);
    }

    public final Object[] newArray(int i6) {
        return new d[i6];
    }
}
