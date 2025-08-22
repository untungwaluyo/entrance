package org.joda.time.tz;

import java.io.DataInput;
import java.io.IOException;
import org.joda.time.DateTimeZone;

public abstract class d {
    public static DateTimeZone a(DataInput dataInput, String str) {
        int readUnsignedByte = dataInput.readUnsignedByte();
        if (readUnsignedByte == 67) {
            DateTimeZoneBuilder$PrecalculatedZone v9 = DateTimeZoneBuilder$PrecalculatedZone.v(dataInput, str);
            int i6 = CachedDateTimeZone.f21617f;
            return new CachedDateTimeZone(v9);
        } else if (readUnsignedByte == 70) {
            FixedDateTimeZone fixedDateTimeZone = new FixedDateTimeZone(str, dataInput.readUTF(), (int) b(dataInput), (int) b(dataInput));
            DateTimeZone dateTimeZone = DateTimeZone.f21387a;
            if (fixedDateTimeZone.equals(dateTimeZone)) {
                return dateTimeZone;
            }
            return fixedDateTimeZone;
        } else if (readUnsignedByte == 80) {
            return DateTimeZoneBuilder$PrecalculatedZone.v(dataInput, str);
        } else {
            throw new IOException("Invalid encoding");
        }
    }

    public static long b(DataInput dataInput) {
        long readUnsignedByte;
        long j;
        int readUnsignedByte2 = dataInput.readUnsignedByte();
        int i6 = readUnsignedByte2 >> 6;
        if (i6 == 1) {
            readUnsignedByte = (long) (dataInput.readUnsignedByte() | ((readUnsignedByte2 << 26) >> 2) | (dataInput.readUnsignedByte() << 16) | (dataInput.readUnsignedByte() << 8));
            j = 60000;
        } else if (i6 == 2) {
            readUnsignedByte = ((((long) readUnsignedByte2) << 58) >> 26) | ((long) (dataInput.readUnsignedByte() << 24)) | ((long) (dataInput.readUnsignedByte() << 16)) | ((long) (dataInput.readUnsignedByte() << 8)) | ((long) dataInput.readUnsignedByte());
            j = 1000;
        } else if (i6 == 3) {
            return dataInput.readLong();
        } else {
            readUnsignedByte = (long) ((readUnsignedByte2 << 26) >> 26);
            j = 1800000;
        }
        return readUnsignedByte * j;
    }
}
