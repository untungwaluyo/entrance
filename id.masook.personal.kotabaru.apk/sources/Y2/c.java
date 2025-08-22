package Y2;

import I2.D;
import V2.m;
import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final int f6466a = 102;

    /* renamed from: b  reason: collision with root package name */
    public final long f6467b;

    /* renamed from: c  reason: collision with root package name */
    public long f6468c = -1;

    /* renamed from: d  reason: collision with root package name */
    public long f6469d = 0;

    /* renamed from: e  reason: collision with root package name */
    public long f6470e = Long.MAX_VALUE;

    /* renamed from: f  reason: collision with root package name */
    public int f6471f = Integer.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    public float f6472g = 0.0f;

    /* renamed from: h  reason: collision with root package name */
    public boolean f6473h;

    /* renamed from: i  reason: collision with root package name */
    public long f6474i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f6475k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f6476l;

    /* renamed from: m  reason: collision with root package name */
    public WorkSource f6477m;

    public c(int i6, long j5) {
        boolean z9 = true;
        this.f6473h = true;
        this.f6474i = -1;
        this.j = 0;
        this.f6475k = 0;
        this.f6476l = false;
        this.f6477m = null;
        D.a("intervalMillis must be greater than or equal to 0", j5 < 0 ? false : z9);
        this.f6467b = j5;
        b.b(i6);
        this.f6466a = i6;
    }

    public final LocationRequest a() {
        long j5;
        int i6 = this.f6466a;
        long j9 = this.f6467b;
        long j10 = this.f6468c;
        if (j10 == -1) {
            j10 = j9;
        } else if (i6 != 105) {
            j10 = Math.min(j10, j9);
        }
        long max = Math.max(this.f6469d, this.f6467b);
        long j11 = this.f6470e;
        int i9 = this.f6471f;
        float f9 = this.f6472g;
        boolean z9 = this.f6473h;
        long j12 = this.f6474i;
        if (j12 == -1) {
            j5 = this.f6467b;
        } else {
            j5 = j12;
        }
        int i10 = this.j;
        int i11 = this.f6475k;
        boolean z10 = this.f6476l;
        WorkSource workSource = r7;
        WorkSource workSource2 = new WorkSource(this.f6477m);
        return new LocationRequest(i6, j9, j10, max, Long.MAX_VALUE, j11, i9, f9, z9, j5, i10, i11, z10, workSource, (m) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(int r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L_0x000e
            if (r5 == r1) goto L_0x000e
            r2 = 2
            if (r5 != r2) goto L_0x000b
        L_0x0009:
            r3 = 1
            goto L_0x0010
        L_0x000b:
            r2 = r5
            r3 = 0
            goto L_0x0010
        L_0x000e:
            r2 = r5
            goto L_0x0009
        L_0x0010:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r2
            if (r3 == 0) goto L_0x001d
            r4.j = r5
            return
        L_0x001d:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "granularity %d must be a Granularity.GRANULARITY_* constant"
            java.lang.String r0 = java.lang.String.format(r0, r1)
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Y2.c.b(int):void");
    }

    public final void c(long j5) {
        boolean z9 = true;
        if (j5 != -1 && j5 < 0) {
            z9 = false;
        }
        D.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z9);
        this.f6474i = j5;
    }

    public final void d(long j5) {
        boolean z9 = true;
        if (j5 != -1 && j5 < 0) {
            z9 = false;
        }
        D.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", z9);
        this.f6468c = j5;
    }
}
