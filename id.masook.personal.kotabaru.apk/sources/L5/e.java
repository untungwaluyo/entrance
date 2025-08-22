package L5;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class e implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        Long l5;
        Long l7;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Long l8;
        Integer num5;
        Long l9;
        Double d9;
        Double d10;
        Boolean bool;
        Double d11;
        Integer num6;
        Integer num7;
        Parcel parcel2 = parcel;
        k.f(parcel2, "parcel");
        Class cls = Long.TYPE;
        Object readValue = parcel2.readValue(cls.getClassLoader());
        if (readValue instanceof Long) {
            l5 = (Long) readValue;
        } else {
            l5 = null;
        }
        Object readValue2 = parcel2.readValue(cls.getClassLoader());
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
        Class cls2 = Integer.TYPE;
        Object readValue3 = parcel2.readValue(cls2.getClassLoader());
        if (readValue3 instanceof Integer) {
            num = (Integer) readValue3;
        } else {
            num = null;
        }
        Object readValue4 = parcel2.readValue(cls2.getClassLoader());
        Integer num8 = num;
        if (readValue4 instanceof Integer) {
            num2 = (Integer) readValue4;
        } else {
            num2 = null;
        }
        Object readValue5 = parcel2.readValue(cls2.getClassLoader());
        Integer num9 = num2;
        if (readValue5 instanceof Integer) {
            num3 = (Integer) readValue5;
        } else {
            num3 = null;
        }
        Object readValue6 = parcel2.readValue(cls2.getClassLoader());
        Integer num10 = num3;
        if (readValue6 instanceof Integer) {
            num4 = (Integer) readValue6;
        } else {
            num4 = null;
        }
        String readString9 = parcel.readString();
        String readString10 = parcel.readString();
        String readString11 = parcel.readString();
        String readString12 = parcel.readString();
        String readString13 = parcel.readString();
        String readString14 = parcel.readString();
        String readString15 = parcel.readString();
        String readString16 = parcel.readString();
        Object readValue7 = parcel2.readValue(cls.getClassLoader());
        if (readValue7 instanceof Long) {
            l8 = (Long) readValue7;
        } else {
            l8 = null;
        }
        Object readValue8 = parcel2.readValue(cls2.getClassLoader());
        if (readValue8 instanceof Integer) {
            num5 = (Integer) readValue8;
        } else {
            num5 = null;
        }
        Object readValue9 = parcel2.readValue(cls.getClassLoader());
        if (readValue9 instanceof Long) {
            l9 = (Long) readValue9;
        } else {
            l9 = null;
        }
        Class cls3 = Double.TYPE;
        Object readValue10 = parcel2.readValue(cls3.getClassLoader());
        if (readValue10 instanceof Double) {
            d9 = (Double) readValue10;
        } else {
            d9 = null;
        }
        Object readValue11 = parcel2.readValue(cls3.getClassLoader());
        if (readValue11 instanceof Double) {
            d10 = (Double) readValue11;
        } else {
            d10 = null;
        }
        Object readValue12 = parcel2.readValue(Boolean.TYPE.getClassLoader());
        if (readValue12 instanceof Boolean) {
            bool = (Boolean) readValue12;
        } else {
            bool = null;
        }
        Object readValue13 = parcel2.readValue(cls3.getClassLoader());
        if (readValue13 instanceof Double) {
            d11 = (Double) readValue13;
        } else {
            d11 = null;
        }
        String readString17 = parcel.readString();
        String readString18 = parcel.readString();
        Object readValue14 = parcel2.readValue(cls2.getClassLoader());
        if (readValue14 instanceof Integer) {
            num6 = (Integer) readValue14;
        } else {
            num6 = null;
        }
        Object readValue15 = parcel2.readValue(cls2.getClassLoader());
        if (readValue15 instanceof Integer) {
            num7 = (Integer) readValue15;
        } else {
            num7 = null;
        }
        return new f(l5, l7, readString, readString2, readString3, readString4, readString5, readString6, readString7, readString8, num8, num9, num10, num4, readString9, readString10, readString11, readString12, readString13, readString14, readString15, readString16, l8, num5, l9, d9, d10, bool, d11, readString17, readString18, num6, num7);
    }

    public final Object[] newArray(int i6) {
        return new f[i6];
    }
}
