package u1;

import A1.c;
import android.graphics.PointF;
import z.e;

/* renamed from: u1.b  reason: case insensitive filesystem */
public final class C1752b {

    /* renamed from: a  reason: collision with root package name */
    public String f23420a;

    /* renamed from: b  reason: collision with root package name */
    public String f23421b;

    /* renamed from: c  reason: collision with root package name */
    public float f23422c;

    /* renamed from: d  reason: collision with root package name */
    public int f23423d;

    /* renamed from: e  reason: collision with root package name */
    public int f23424e;

    /* renamed from: f  reason: collision with root package name */
    public float f23425f;

    /* renamed from: g  reason: collision with root package name */
    public float f23426g;

    /* renamed from: h  reason: collision with root package name */
    public int f23427h;

    /* renamed from: i  reason: collision with root package name */
    public int f23428i;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f23429k;

    /* renamed from: l  reason: collision with root package name */
    public PointF f23430l;

    /* renamed from: m  reason: collision with root package name */
    public PointF f23431m;

    public final int hashCode() {
        String str = this.f23421b;
        int d9 = ((e.d(this.f23423d) + (((int) (((float) c.d(str, this.f23420a.hashCode() * 31, 31)) + this.f23422c)) * 31)) * 31) + this.f23424e;
        long floatToRawIntBits = (long) Float.floatToRawIntBits(this.f23425f);
        return (((d9 * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.f23427h;
    }
}
