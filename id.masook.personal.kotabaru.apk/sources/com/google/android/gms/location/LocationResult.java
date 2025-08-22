package com.google.android.gms.location;

import J2.a;
import K.c;
import K5.e;
import V2.r;
import Y2.i;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class LocationResult extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationResult> CREATOR = new N5.a(13);

    /* renamed from: b  reason: collision with root package name */
    public static final List f13751b = Collections.emptyList();

    /* renamed from: a  reason: collision with root package name */
    public final List f13752a;

    public LocationResult(List list) {
        this.f13752a = list;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.google.android.gms.location.LocationResult
            r1 = 0
            if (r0 == 0) goto L_0x0088
            com.google.android.gms.location.LocationResult r10 = (com.google.android.gms.location.LocationResult) r10
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            java.util.List r3 = r9.f13752a
            if (r0 < r2) goto L_0x0016
            java.util.List r10 = r10.f13752a
            boolean r10 = r3.equals(r10)
            return r10
        L_0x0016:
            int r0 = r3.size()
            java.util.List r2 = r10.f13752a
            int r2 = r2.size()
            if (r0 == r2) goto L_0x0023
            return r1
        L_0x0023:
            java.util.Iterator r0 = r3.iterator()
            java.util.List r10 = r10.f13752a
            java.util.Iterator r10 = r10.iterator()
        L_0x002d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0086
            java.lang.Object r2 = r0.next()
            android.location.Location r2 = (android.location.Location) r2
            java.lang.Object r3 = r10.next()
            android.location.Location r3 = (android.location.Location) r3
            double r4 = r2.getLatitude()
            double r6 = r3.getLatitude()
            int r4 = java.lang.Double.compare(r4, r6)
            if (r4 == 0) goto L_0x004e
            return r1
        L_0x004e:
            double r4 = r2.getLongitude()
            double r6 = r3.getLongitude()
            int r4 = java.lang.Double.compare(r4, r6)
            if (r4 == 0) goto L_0x005d
            return r1
        L_0x005d:
            long r4 = r2.getTime()
            long r6 = r3.getTime()
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x006a
            return r1
        L_0x006a:
            long r4 = r2.getElapsedRealtimeNanos()
            long r6 = r3.getElapsedRealtimeNanos()
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x0077
            return r1
        L_0x0077:
            java.lang.String r2 = r2.getProvider()
            java.lang.String r3 = r3.getProvider()
            boolean r2 = I2.D.j(r2, r3)
            if (r2 != 0) goto L_0x002d
            return r1
        L_0x0086:
            r10 = 1
            return r10
        L_0x0088:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.location.LocationResult.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13752a});
    }

    public final String toString() {
        boolean z9;
        String str;
        String str2;
        boolean z10;
        boolean z11;
        float f9;
        boolean z12;
        float f10;
        StringBuilder sb = new StringBuilder("LocationResult");
        DecimalFormat decimalFormat = i.f6490a;
        List<Location> list = this.f13752a;
        int i6 = 100;
        sb.ensureCapacity(list.size() * 100);
        sb.append("[");
        boolean z13 = false;
        for (Location location : list) {
            sb.ensureCapacity(i6);
            String str3 = null;
            if (location == null) {
                sb.append((String) null);
            } else {
                sb.append("{");
                sb.append(location.getProvider());
                sb.append(", ");
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 31) {
                    z9 = P.a.b(location);
                } else {
                    z9 = location.isFromMockProvider();
                }
                if (z9) {
                    sb.append("mock, ");
                }
                DecimalFormat decimalFormat2 = i.f6490a;
                sb.append(decimalFormat2.format(location.getLatitude()));
                sb.append(",");
                sb.append(decimalFormat2.format(location.getLongitude()));
                boolean hasAccuracy = location.hasAccuracy();
                DecimalFormat decimalFormat3 = i.f6491b;
                if (hasAccuracy) {
                    sb.append("±");
                    sb.append(decimalFormat3.format((double) location.getAccuracy()));
                    sb.append("m");
                }
                float f11 = 0.0f;
                if (location.hasAltitude()) {
                    sb.append(", alt=");
                    sb.append(decimalFormat3.format(location.getAltitude()));
                    if (i9 >= 26) {
                        z12 = c.i(location);
                    } else {
                        Bundle extras = location.getExtras();
                        if (extras == null || !extras.containsKey("verticalAccuracy")) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                    }
                    if (z12) {
                        sb.append("±");
                        if (i9 >= 26) {
                            f10 = c.f(location);
                        } else {
                            Bundle extras2 = location.getExtras();
                            if (extras2 == null) {
                                f10 = 0.0f;
                            } else {
                                f10 = extras2.getFloat("verticalAccuracy", 0.0f);
                            }
                        }
                        sb.append(decimalFormat3.format((double) f10));
                    }
                    sb.append("m");
                }
                if (location.hasSpeed()) {
                    sb.append(", spd=");
                    sb.append(decimalFormat3.format((double) location.getSpeed()));
                    if (i9 >= 26) {
                        z11 = c.h(location);
                    } else {
                        Bundle extras3 = location.getExtras();
                        if (extras3 == null || !extras3.containsKey("speedAccuracy")) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                    }
                    if (z11) {
                        sb.append("±");
                        if (i9 >= 26) {
                            f9 = c.e(location);
                        } else {
                            Bundle extras4 = location.getExtras();
                            if (extras4 == null) {
                                f9 = 0.0f;
                            } else {
                                f9 = extras4.getFloat("speedAccuracy", 0.0f);
                            }
                        }
                        sb.append(decimalFormat3.format((double) f9));
                    }
                    sb.append("m/s");
                }
                if (location.hasBearing()) {
                    sb.append(", brg=");
                    sb.append(decimalFormat3.format((double) location.getBearing()));
                    if (i9 >= 26) {
                        z10 = c.g(location);
                    } else {
                        Bundle extras5 = location.getExtras();
                        if (extras5 == null || !extras5.containsKey("bearingAccuracy")) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        sb.append("±");
                        if (i9 >= 26) {
                            f11 = c.b(location);
                        } else {
                            Bundle extras6 = location.getExtras();
                            if (extras6 != null) {
                                f11 = extras6.getFloat("bearingAccuracy", 0.0f);
                            }
                        }
                        sb.append(decimalFormat3.format((double) f11));
                    }
                    sb.append("°");
                }
                Bundle extras7 = location.getExtras();
                if (extras7 != null) {
                    str = extras7.getString("floorLabel");
                } else {
                    str = null;
                }
                if (str != null) {
                    sb.append(", fl=");
                    sb.append(str);
                }
                Bundle extras8 = location.getExtras();
                if (extras8 != null) {
                    str3 = extras8.getString("levelId");
                }
                if (str3 != null) {
                    sb.append(", lv=");
                    sb.append(str3);
                }
                long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                sb.append(", ert=");
                long millis = TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos()) + currentTimeMillis;
                if (millis >= 0) {
                    str2 = r.f5945a.format(new Date(millis));
                } else {
                    SimpleDateFormat simpleDateFormat = r.f5945a;
                    str2 = Long.toString(millis);
                }
                sb.append(str2);
                sb.append('}');
            }
            sb.append(", ");
            i6 = 100;
            z13 = true;
        }
        if (z13) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("]");
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.D(parcel, 1, this.f13752a);
        e.F(parcel, E9);
    }
}
