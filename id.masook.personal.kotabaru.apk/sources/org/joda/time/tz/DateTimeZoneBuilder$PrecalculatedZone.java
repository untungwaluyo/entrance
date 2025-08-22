package org.joda.time.tz;

import java.io.DataInput;
import java.io.IOException;
import java.util.Arrays;
import org.joda.time.DateTimeZone;

final class DateTimeZoneBuilder$PrecalculatedZone extends DateTimeZone {
    private static final long serialVersionUID = 7811976468055766265L;
    private final String[] iNameKeys;
    private final int[] iStandardOffsets;
    private final DateTimeZoneBuilder$DSTZone iTailZone;
    private final long[] iTransitions;
    private final int[] iWallOffsets;

    public DateTimeZoneBuilder$PrecalculatedZone(String str, long[] jArr, int[] iArr, int[] iArr2, String[] strArr, DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone) {
        super(str);
        this.iTransitions = jArr;
        this.iWallOffsets = iArr;
        this.iStandardOffsets = iArr2;
        this.iNameKeys = strArr;
        this.iTailZone = dateTimeZoneBuilder$DSTZone;
    }

    public static DateTimeZoneBuilder$PrecalculatedZone v(DataInput dataInput, String str) {
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone;
        int i6;
        int readUnsignedShort = dataInput.readUnsignedShort();
        String[] strArr = new String[readUnsignedShort];
        for (int i9 = 0; i9 < readUnsignedShort; i9++) {
            strArr[i9] = dataInput.readUTF();
        }
        int readInt = dataInput.readInt();
        long[] jArr = new long[readInt];
        int[] iArr = new int[readInt];
        int[] iArr2 = new int[readInt];
        String[] strArr2 = new String[readInt];
        for (int i10 = 0; i10 < readInt; i10++) {
            jArr[i10] = d.b(dataInput);
            iArr[i10] = (int) d.b(dataInput);
            iArr2[i10] = (int) d.b(dataInput);
            if (readUnsignedShort < 256) {
                try {
                    i6 = dataInput.readUnsignedByte();
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw new IOException("Invalid encoding");
                }
            } else {
                i6 = dataInput.readUnsignedShort();
            }
            strArr2[i10] = strArr[i6];
        }
        if (dataInput.readBoolean()) {
            dateTimeZoneBuilder$DSTZone = new DateTimeZoneBuilder$DSTZone(str, (int) d.b(dataInput), c.c(dataInput), c.c(dataInput));
        } else {
            dateTimeZoneBuilder$DSTZone = null;
        }
        return new DateTimeZoneBuilder$PrecalculatedZone(str, jArr, iArr, iArr2, strArr2, dateTimeZoneBuilder$DSTZone);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DateTimeZoneBuilder$PrecalculatedZone)) {
            return false;
        }
        DateTimeZoneBuilder$PrecalculatedZone dateTimeZoneBuilder$PrecalculatedZone = (DateTimeZoneBuilder$PrecalculatedZone) obj;
        if (g().equals(dateTimeZoneBuilder$PrecalculatedZone.g()) && Arrays.equals(this.iTransitions, dateTimeZoneBuilder$PrecalculatedZone.iTransitions) && Arrays.equals(this.iNameKeys, dateTimeZoneBuilder$PrecalculatedZone.iNameKeys) && Arrays.equals(this.iWallOffsets, dateTimeZoneBuilder$PrecalculatedZone.iWallOffsets) && Arrays.equals(this.iStandardOffsets, dateTimeZoneBuilder$PrecalculatedZone.iStandardOffsets)) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone2 = dateTimeZoneBuilder$PrecalculatedZone.iTailZone;
            if (dateTimeZoneBuilder$DSTZone == null) {
                if (dateTimeZoneBuilder$DSTZone2 == null) {
                    return true;
                }
            } else if (dateTimeZoneBuilder$DSTZone.equals(dateTimeZoneBuilder$DSTZone2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return g().hashCode();
    }

    public final String j(long j) {
        long[] jArr = this.iTransitions;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch >= 0) {
            return this.iNameKeys[binarySearch];
        }
        int i6 = ~binarySearch;
        if (i6 >= jArr.length) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
            if (dateTimeZoneBuilder$DSTZone == null) {
                return this.iNameKeys[i6 - 1];
            }
            return dateTimeZoneBuilder$DSTZone.v(j).f21632b;
        } else if (i6 > 0) {
            return this.iNameKeys[i6 - 1];
        } else {
            return "UTC";
        }
    }

    public final int l(long j) {
        long[] jArr = this.iTransitions;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch >= 0) {
            return this.iWallOffsets[binarySearch];
        }
        int i6 = ~binarySearch;
        if (i6 >= jArr.length) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
            if (dateTimeZoneBuilder$DSTZone == null) {
                return this.iWallOffsets[i6 - 1];
            }
            return dateTimeZoneBuilder$DSTZone.l(j);
        } else if (i6 > 0) {
            return this.iWallOffsets[i6 - 1];
        } else {
            return 0;
        }
    }

    public final int p(long j) {
        long[] jArr = this.iTransitions;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch >= 0) {
            return this.iStandardOffsets[binarySearch];
        }
        int i6 = ~binarySearch;
        if (i6 >= jArr.length) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
            if (dateTimeZoneBuilder$DSTZone == null) {
                return this.iStandardOffsets[i6 - 1];
            }
            return dateTimeZoneBuilder$DSTZone.iStandardOffset;
        } else if (i6 > 0) {
            return this.iStandardOffsets[i6 - 1];
        } else {
            return 0;
        }
    }

    public final boolean q() {
        return false;
    }

    public final long r(long j) {
        int i6;
        long[] jArr = this.iTransitions;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch >= 0) {
            i6 = binarySearch + 1;
        } else {
            i6 = ~binarySearch;
        }
        if (i6 < jArr.length) {
            return jArr[i6];
        }
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
        if (dateTimeZoneBuilder$DSTZone == null) {
            return j;
        }
        long j5 = jArr[jArr.length - 1];
        if (j < j5) {
            j = j5;
        }
        return dateTimeZoneBuilder$DSTZone.r(j);
    }

    public final long s(long j) {
        long[] jArr = this.iTransitions;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch < 0) {
            int i6 = ~binarySearch;
            if (i6 < jArr.length) {
                if (i6 > 0) {
                    long j5 = jArr[i6 - 1];
                    if (j5 > Long.MIN_VALUE) {
                        return j5 - 1;
                    }
                }
                return j;
            }
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
            if (dateTimeZoneBuilder$DSTZone != null) {
                long s3 = dateTimeZoneBuilder$DSTZone.s(j);
                if (s3 < j) {
                    return s3;
                }
            }
            long j9 = jArr[i6 - 1];
            if (j9 > Long.MIN_VALUE) {
                return j9 - 1;
            }
            return j;
        } else if (j > Long.MIN_VALUE) {
            return j - 1;
        } else {
            return j;
        }
    }
}
