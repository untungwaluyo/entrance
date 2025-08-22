package org.joda.time;

import z.e;

public class IllegalFieldValueException extends IllegalArgumentException {
    private static final long serialVersionUID = 6305711765985447737L;
    private final DateTimeFieldType iDateTimeFieldType;
    private final DurationFieldType iDurationFieldType;
    private final String iFieldName;
    private final Number iLowerBound;
    private String iMessage;
    private final Number iNumberValue;
    private final String iStringValue;
    private final Number iUpperBound;

    public IllegalFieldValueException(DateTimeFieldType dateTimeFieldType, Integer num, Integer num2, Integer num3) {
        super(a(dateTimeFieldType.c(), num, num2, (String) null, num3));
        this.iDateTimeFieldType = dateTimeFieldType;
        this.iDurationFieldType = null;
        this.iFieldName = dateTimeFieldType.c();
        this.iNumberValue = num;
        this.iStringValue = null;
        this.iLowerBound = num2;
        this.iUpperBound = num3;
        this.iMessage = super.getMessage();
    }

    public static String a(String str, Integer num, Integer num2, String str2, Integer num3) {
        StringBuilder sb = new StringBuilder("Value ");
        sb.append(num);
        sb.append(" for ");
        sb.append(str);
        sb.append(' ');
        if (num2 == null) {
            if (num3 == null) {
                sb.append("is not supported");
            } else {
                sb.append("must not be larger than ");
                sb.append(num3);
            }
        } else if (num3 == null) {
            sb.append("must not be smaller than ");
            sb.append(num2);
        } else {
            sb.append("must be in the range [");
            sb.append(num2);
            sb.append(',');
            sb.append(num3);
            sb.append(']');
        }
        if (str2 != null) {
            sb.append(": ");
            sb.append(str2);
        }
        return sb.toString();
    }

    public final void b(String str) {
        if (this.iMessage == null) {
            this.iMessage = str;
        } else if (str != null) {
            StringBuilder c9 = e.c(str, ": ");
            c9.append(this.iMessage);
            this.iMessage = c9.toString();
        }
    }

    public final String getMessage() {
        return this.iMessage;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public IllegalFieldValueException(java.lang.Integer r4, java.lang.Integer r5, java.lang.String r6) {
        /*
            r3 = this;
            org.joda.time.DateTimeFieldType r0 = org.joda.time.DateTimeFieldType.f21371h
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = r0.c()
            java.lang.String r6 = a(r2, r4, r1, r6, r5)
            r3.<init>(r6)
            r3.iDateTimeFieldType = r0
            r6 = 0
            r3.iDurationFieldType = r6
            java.lang.String r0 = r0.c()
            r3.iFieldName = r0
            r3.iNumberValue = r4
            r3.iStringValue = r6
            r3.iLowerBound = r1
            r3.iUpperBound = r5
            java.lang.String r4 = super.getMessage()
            r3.iMessage = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.IllegalFieldValueException.<init>(java.lang.Integer, java.lang.Integer, java.lang.String):void");
    }

    public IllegalFieldValueException(DateTimeFieldType dateTimeFieldType, Integer num, String str) {
        super(a(dateTimeFieldType.c(), num, (Integer) null, str, (Integer) null));
        this.iDateTimeFieldType = dateTimeFieldType;
        this.iDurationFieldType = null;
        this.iFieldName = dateTimeFieldType.c();
        this.iNumberValue = num;
        this.iStringValue = null;
        this.iLowerBound = null;
        this.iUpperBound = null;
        this.iMessage = super.getMessage();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public IllegalFieldValueException(org.joda.time.DateTimeFieldType r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = r4.c()
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            java.lang.String r2 = "Value "
            r1.<init>(r2)
            if (r5 != 0) goto L_0x0013
            java.lang.String r2 = "null"
            r1.append(r2)
            goto L_0x001e
        L_0x0013:
            r2 = 34
            r1.append(r2)
            r1.append(r5)
            r1.append(r2)
        L_0x001e:
            java.lang.String r2 = " for "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = " is not supported"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r3.<init>(r0)
            r3.iDateTimeFieldType = r4
            r0 = 0
            r3.iDurationFieldType = r0
            java.lang.String r4 = r4.c()
            r3.iFieldName = r4
            r3.iStringValue = r5
            r3.iNumberValue = r0
            r3.iLowerBound = r0
            r3.iUpperBound = r0
            java.lang.String r4 = super.getMessage()
            r3.iMessage = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.IllegalFieldValueException.<init>(org.joda.time.DateTimeFieldType, java.lang.String):void");
    }
}
