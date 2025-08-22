package com.microsoft.clarity.models.telemetry;

import A1.c;
import android.support.v4.media.session.h;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class AggregatedMetric {
    private final int count;
    private final double max;
    private final double min;
    private final String name;
    private final int sourcePlatform;
    private final double stdev;
    private final double sum;
    private final String version;

    public AggregatedMetric(String str, String str2, int i6, double d9, double d10, double d11, double d12, int i9) {
        k.f(str, "version");
        k.f(str2, "name");
        this.version = str;
        this.name = str2;
        this.count = i6;
        this.sum = d9;
        this.min = d10;
        this.max = d11;
        this.stdev = d12;
        this.sourcePlatform = i9;
    }

    public static /* synthetic */ AggregatedMetric copy$default(AggregatedMetric aggregatedMetric, String str, String str2, int i6, double d9, double d10, double d11, double d12, int i9, int i10, Object obj) {
        AggregatedMetric aggregatedMetric2 = aggregatedMetric;
        int i11 = i10;
        return aggregatedMetric.copy((i11 & 1) != 0 ? aggregatedMetric2.version : str, (i11 & 2) != 0 ? aggregatedMetric2.name : str2, (i11 & 4) != 0 ? aggregatedMetric2.count : i6, (i11 & 8) != 0 ? aggregatedMetric2.sum : d9, (i11 & 16) != 0 ? aggregatedMetric2.min : d10, (i11 & 32) != 0 ? aggregatedMetric2.max : d11, (i11 & 64) != 0 ? aggregatedMetric2.stdev : d12, (i11 & 128) != 0 ? aggregatedMetric2.sourcePlatform : i9);
    }

    public final String component1() {
        return this.version;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.count;
    }

    public final double component4() {
        return this.sum;
    }

    public final double component5() {
        return this.min;
    }

    public final double component6() {
        return this.max;
    }

    public final double component7() {
        return this.stdev;
    }

    public final int component8() {
        return this.sourcePlatform;
    }

    public final AggregatedMetric copy(String str, String str2, int i6, double d9, double d10, double d11, double d12, int i9) {
        k.f(str, "version");
        String str3 = str2;
        k.f(str3, "name");
        return new AggregatedMetric(str, str3, i6, d9, d10, d11, d12, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AggregatedMetric)) {
            return false;
        }
        AggregatedMetric aggregatedMetric = (AggregatedMetric) obj;
        return k.a(this.version, aggregatedMetric.version) && k.a(this.name, aggregatedMetric.name) && this.count == aggregatedMetric.count && Double.compare(this.sum, aggregatedMetric.sum) == 0 && Double.compare(this.min, aggregatedMetric.min) == 0 && Double.compare(this.max, aggregatedMetric.max) == 0 && Double.compare(this.stdev, aggregatedMetric.stdev) == 0 && this.sourcePlatform == aggregatedMetric.sourcePlatform;
    }

    public final int getCount() {
        return this.count;
    }

    public final double getMax() {
        return this.max;
    }

    public final double getMin() {
        return this.min;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSourcePlatform() {
        return this.sourcePlatform;
    }

    public final double getStdev() {
        return this.stdev;
    }

    public final double getSum() {
        return this.sum;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int d9 = c.d(this.name, this.version.hashCode() * 31, 31);
        long doubleToLongBits = Double.doubleToLongBits(this.sum);
        int i6 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
        long doubleToLongBits2 = Double.doubleToLongBits(this.min);
        int i9 = (int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32));
        long doubleToLongBits3 = Double.doubleToLongBits(this.max);
        int i10 = (int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32));
        long doubleToLongBits4 = Double.doubleToLongBits(this.stdev);
        int i11 = (int) (doubleToLongBits4 ^ (doubleToLongBits4 >>> 32));
        return this.sourcePlatform + ((i11 + ((i10 + ((i9 + ((i6 + ((this.count + d9) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toJson() {
        String jSONObject = toJsonObject().toString();
        k.e(jSONObject, "toJsonObject().toString()");
        return jSONObject;
    }

    public final JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", this.version);
        jSONObject.put("n", this.name);
        jSONObject.put("c", this.count);
        jSONObject.put("s", this.sum);
        jSONObject.put("min", this.min);
        jSONObject.put("max", this.max);
        jSONObject.put("stdev", this.stdev);
        jSONObject.put("f", this.sourcePlatform);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AggregatedMetric(version=");
        sb.append(this.version);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", sum=");
        sb.append(this.sum);
        sb.append(", min=");
        sb.append(this.min);
        sb.append(", max=");
        sb.append(this.max);
        sb.append(", stdev=");
        sb.append(this.stdev);
        sb.append(", sourcePlatform=");
        return h.o(sb, this.sourcePlatform, ')');
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AggregatedMetric(String str, String str2, int i6, double d9, double d10, double d11, double d12, int i9, int i10, e eVar) {
        this(str, str2, i6, d9, d10, d11, d12, (i10 & 128) != 0 ? 1 : i9);
    }
}
