package org.joda.time;

import A1.c;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;

public class PeriodType implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static PeriodType f21432a = null;

    /* renamed from: b  reason: collision with root package name */
    public static PeriodType f21433b = null;

    /* renamed from: c  reason: collision with root package name */
    public static PeriodType f21434c = null;
    private static final long serialVersionUID = 2274324892792009998L;
    private final int[] iIndices;
    private final String iName;
    private final DurationFieldType[] iTypes;

    static {
        new HashMap(32);
    }

    public PeriodType(String str, DurationFieldType[] durationFieldTypeArr, int[] iArr) {
        this.iName = str;
        this.iTypes = durationFieldTypeArr;
        this.iIndices = iArr;
    }

    public static PeriodType a() {
        PeriodType periodType = f21432a;
        if (periodType != null) {
            return periodType;
        }
        PeriodType periodType2 = new PeriodType("Days", new DurationFieldType[]{DurationFieldType.f21408g}, new int[]{-1, -1, -1, 0, -1, -1, -1, -1});
        f21432a = periodType2;
        return periodType2;
    }

    public static PeriodType b() {
        PeriodType periodType = f21433b;
        if (periodType != null) {
            return periodType;
        }
        PeriodType periodType2 = new PeriodType("Hours", new DurationFieldType[]{DurationFieldType.f21410i}, new int[]{-1, -1, -1, -1, 0, -1, -1, -1});
        f21433b = periodType2;
        return periodType2;
    }

    public static PeriodType c() {
        PeriodType periodType = f21434c;
        if (periodType != null) {
            return periodType;
        }
        PeriodType periodType2 = new PeriodType("Minutes", new DurationFieldType[]{DurationFieldType.j}, new int[]{-1, -1, -1, -1, -1, 0, -1, -1});
        f21434c = periodType2;
        return periodType2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PeriodType)) {
            return false;
        }
        return Arrays.equals(this.iTypes, ((PeriodType) obj).iTypes);
    }

    public final int hashCode() {
        int i6 = 0;
        int i9 = 0;
        while (true) {
            DurationFieldType[] durationFieldTypeArr = this.iTypes;
            if (i6 >= durationFieldTypeArr.length) {
                return i9;
            }
            i9 += durationFieldTypeArr[i6].hashCode();
            i6++;
        }
    }

    public final String toString() {
        return c.n(new StringBuilder("PeriodType["), this.iName, "]");
    }
}
