package r1;

import B1.g;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.support.v4.media.session.h;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.List;
import p1.u;
import p1.y;
import s1.C1710a;
import s1.e;
import s1.i;
import u1.C1755e;
import w1.C1816h;
import x1.b;

public final class n implements m, C1710a, k {

    /* renamed from: a  reason: collision with root package name */
    public final Path f22738a = new Path();

    /* renamed from: b  reason: collision with root package name */
    public final Path f22739b = new Path();

    /* renamed from: c  reason: collision with root package name */
    public final PathMeasure f22740c = new PathMeasure();

    /* renamed from: d  reason: collision with root package name */
    public final float[] f22741d = new float[2];

    /* renamed from: e  reason: collision with root package name */
    public final String f22742e;

    /* renamed from: f  reason: collision with root package name */
    public final u f22743f;

    /* renamed from: g  reason: collision with root package name */
    public final int f22744g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f22745h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f22746i;
    public final i j;

    /* renamed from: k  reason: collision with root package name */
    public final e f22747k;

    /* renamed from: l  reason: collision with root package name */
    public final i f22748l;

    /* renamed from: m  reason: collision with root package name */
    public final i f22749m;

    /* renamed from: n  reason: collision with root package name */
    public final i f22750n;

    /* renamed from: o  reason: collision with root package name */
    public final i f22751o;

    /* renamed from: p  reason: collision with root package name */
    public final i f22752p;

    /* renamed from: q  reason: collision with root package name */
    public final h1.n f22753q = new h1.n();

    /* renamed from: r  reason: collision with root package name */
    public boolean f22754r;

    public n(u uVar, b bVar, C1816h hVar) {
        this.f22743f = uVar;
        this.f22742e = hVar.f23837a;
        int i6 = hVar.f23838b;
        this.f22744g = i6;
        this.f22745h = hVar.j;
        this.f22746i = hVar.f23846k;
        i n5 = hVar.f23839c.f();
        this.j = n5;
        e f9 = hVar.f23840d.f();
        this.f22747k = f9;
        i n9 = hVar.f23841e.f();
        this.f22748l = n9;
        i n10 = hVar.f23843g.f();
        this.f22750n = n10;
        i n11 = hVar.f23845i.f();
        this.f22752p = n11;
        if (i6 == 1) {
            this.f22749m = hVar.f23842f.f();
            this.f22751o = hVar.f23844h.f();
        } else {
            this.f22749m = null;
            this.f22751o = null;
        }
        bVar.d(n5);
        bVar.d(f9);
        bVar.d(n9);
        bVar.d(n10);
        bVar.d(n11);
        if (i6 == 1) {
            bVar.d(this.f22749m);
            bVar.d(this.f22751o);
        }
        n5.a(this);
        f9.a(this);
        n9.a(this);
        n10.a(this);
        n11.a(this);
        if (i6 == 1) {
            this.f22749m.a(this);
            this.f22751o.a(this);
        }
    }

    public final void b() {
        this.f22754r = false;
        this.f22743f.invalidateSelf();
    }

    public final void c(List list, List list2) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i6 < arrayList.size()) {
                c cVar = (c) arrayList.get(i6);
                if (cVar instanceof t) {
                    t tVar = (t) cVar;
                    if (tVar.f22791c == 1) {
                        this.f22753q.f16896a.add(tVar);
                        tVar.d(this);
                    }
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final Path e() {
        float f9;
        float f10;
        float f11;
        double d9;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        double d10;
        float f29;
        int i6;
        boolean z9 = this.f22754r;
        Path path = this.f22738a;
        if (z9) {
            return path;
        }
        path.reset();
        if (this.f22745h) {
            this.f22754r = true;
            return path;
        }
        int d11 = z.e.d(this.f22744g);
        e eVar = this.f22747k;
        i iVar = this.f22750n;
        i iVar2 = this.f22752p;
        double d12 = 0.0d;
        i iVar3 = this.f22748l;
        i iVar4 = this.j;
        if (d11 == 0) {
            e eVar2 = eVar;
            float floatValue = ((Float) iVar4.e()).floatValue();
            if (iVar3 != null) {
                d12 = (double) ((Float) iVar3.e()).floatValue();
            }
            double radians = Math.toRadians(d12 - 90.0d);
            double d13 = (double) floatValue;
            float f30 = (float) (6.283185307179586d / d13);
            if (this.f22746i) {
                f30 *= -1.0f;
            }
            float f31 = f30;
            float f32 = 2.0f;
            float f33 = f31 / 2.0f;
            float f34 = floatValue - ((float) ((int) floatValue));
            int i9 = (f34 > 0.0f ? 1 : (f34 == 0.0f ? 0 : -1));
            if (i9 != 0) {
                radians += (double) ((1.0f - f34) * f33);
            }
            float floatValue2 = ((Float) iVar.e()).floatValue();
            float floatValue3 = ((Float) this.f22749m.e()).floatValue();
            i iVar5 = this.f22751o;
            if (iVar5 != null) {
                f9 = ((Float) iVar5.e()).floatValue() / 100.0f;
            } else {
                f9 = 0.0f;
            }
            if (iVar2 != null) {
                f10 = ((Float) iVar2.e()).floatValue() / 100.0f;
            } else {
                f10 = 0.0f;
            }
            if (i9 != 0) {
                float g5 = h.g(floatValue2, floatValue3, f34, floatValue3);
                double d14 = (double) g5;
                f11 = g5;
                f13 = (float) (Math.cos(radians) * d14);
                f12 = (float) (Math.sin(radians) * d14);
                path.moveTo(f13, f12);
                d9 = radians + ((double) ((f31 * f34) / 2.0f));
            } else {
                double d15 = (double) floatValue2;
                float cos = (float) (Math.cos(radians) * d15);
                float sin = (float) (d15 * Math.sin(radians));
                path.moveTo(cos, sin);
                d9 = radians + ((double) f33);
                f13 = cos;
                f12 = sin;
                f11 = 0.0f;
            }
            double ceil = Math.ceil(d13);
            double d16 = 2.0d;
            double d17 = ceil * 2.0d;
            double d18 = d9;
            int i10 = 0;
            boolean z10 = false;
            while (true) {
                double d19 = (double) i10;
                if (d19 >= d17) {
                    break;
                }
                if (z10) {
                    f14 = floatValue2;
                } else {
                    f14 = floatValue3;
                }
                int i11 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
                if (i11 == 0 || d19 != d17 - d16) {
                    f15 = f33;
                } else {
                    f15 = (f31 * f34) / f32;
                }
                if (i11 == 0 || d19 != d17 - 1.0d) {
                    f16 = floatValue3;
                    f17 = floatValue2;
                } else {
                    f16 = floatValue3;
                    f17 = floatValue2;
                    f14 = f11;
                }
                double d20 = (double) f14;
                float f35 = f17;
                float f36 = f31;
                float cos2 = (float) (Math.cos(d18) * d20);
                float sin2 = (float) (d20 * Math.sin(d18));
                if (f9 == 0.0f && f10 == 0.0f) {
                    path.lineTo(cos2, sin2);
                    f19 = f36;
                    f18 = sin2;
                    f24 = f16;
                    f22 = f35;
                    f20 = f33;
                    f23 = f15;
                    f21 = f34;
                } else {
                    f19 = f36;
                    float f37 = f15;
                    double atan2 = (double) ((float) (Math.atan2((double) f12, (double) f13) - 1.5707963267948966d));
                    float cos3 = (float) Math.cos(atan2);
                    float sin3 = (float) Math.sin(atan2);
                    float f38 = f33;
                    f18 = sin2;
                    double atan22 = (double) ((float) (Math.atan2((double) sin2, (double) cos2) - 1.5707963267948966d));
                    float cos4 = (float) Math.cos(atan22);
                    float sin4 = (float) Math.sin(atan22);
                    if (z10) {
                        f25 = f9;
                    } else {
                        f25 = f10;
                    }
                    if (z10) {
                        f26 = f10;
                    } else {
                        f26 = f9;
                    }
                    if (z10) {
                        f27 = f16;
                    } else {
                        f27 = f35;
                    }
                    if (z10) {
                        f28 = f35;
                    } else {
                        f28 = f16;
                    }
                    float f39 = f27 * f25 * 0.47829f;
                    float f40 = cos3 * f39;
                    float f41 = f39 * sin3;
                    float f42 = f28 * f26 * 0.47829f;
                    float f43 = cos4 * f42;
                    float f44 = f42 * sin4;
                    if (i9 != 0) {
                        if (i10 == 0) {
                            f40 *= f34;
                            f41 *= f34;
                        } else {
                            if (d19 == d17 - 1.0d) {
                                f43 *= f34;
                                f44 *= f34;
                            }
                            f24 = f16;
                            f22 = f35;
                            f20 = f38;
                            f21 = f34;
                            path.cubicTo(f13 - f40, f12 - f41, cos2 + f43, f18 + f44, cos2, f18);
                            f23 = f37;
                        }
                    }
                    f24 = f16;
                    f22 = f35;
                    f20 = f38;
                    f21 = f34;
                    path.cubicTo(f13 - f40, f12 - f41, cos2 + f43, f18 + f44, cos2, f18);
                    f23 = f37;
                }
                d18 += (double) f23;
                z10 = !z10;
                i10++;
                floatValue3 = f24;
                floatValue2 = f22;
                f34 = f21;
                f13 = cos2;
                f33 = f20;
                f31 = f19;
                f12 = f18;
                d16 = 2.0d;
                f32 = 2.0f;
            }
            PointF pointF = (PointF) eVar2.e();
            path.offset(pointF.x, pointF.y);
            path.close();
        } else if (d11 == 1) {
            e eVar3 = eVar;
            int floor = (int) Math.floor((double) ((Float) iVar4.e()).floatValue());
            if (iVar3 != null) {
                d12 = (double) ((Float) iVar3.e()).floatValue();
            }
            double radians2 = Math.toRadians(d12 - 90.0d);
            double d21 = (double) floor;
            float floatValue4 = ((Float) iVar2.e()).floatValue() / 100.0f;
            float floatValue5 = ((Float) iVar.e()).floatValue();
            double d22 = (double) floatValue5;
            float cos5 = (float) (Math.cos(radians2) * d22);
            float sin5 = (float) (Math.sin(radians2) * d22);
            path.moveTo(cos5, sin5);
            double d23 = (double) ((float) (6.283185307179586d / d21));
            double ceil2 = Math.ceil(d21);
            double d24 = radians2 + d23;
            int i12 = 0;
            while (true) {
                double d25 = (double) i12;
                if (d25 >= ceil2) {
                    break;
                }
                float cos6 = (float) (Math.cos(d24) * d22);
                double d26 = d23;
                float sin6 = (float) (Math.sin(d24) * d22);
                if (floatValue4 != 0.0f) {
                    d10 = d22;
                    double atan23 = (double) ((float) (Math.atan2((double) sin5, (double) cos5) - 1.5707963267948966d));
                    i6 = i12;
                    float f45 = cos5;
                    double d27 = d25;
                    double atan24 = (double) ((float) (Math.atan2((double) sin6, (double) cos6) - 1.5707963267948966d));
                    float f46 = floatValue5 * floatValue4 * 0.25f;
                    float cos7 = ((float) Math.cos(atan23)) * f46;
                    float sin7 = ((float) Math.sin(atan23)) * f46;
                    float cos8 = ((float) Math.cos(atan24)) * f46;
                    float sin8 = f46 * ((float) Math.sin(atan24));
                    if (d27 == ceil2 - 1.0d) {
                        Path path2 = this.f22739b;
                        path2.reset();
                        path2.moveTo(f45, sin5);
                        float f47 = f45 - cos7;
                        float f48 = sin5 - sin7;
                        float f49 = cos8 + cos6;
                        float f50 = sin6 + sin8;
                        path2.cubicTo(f47, f48, f49, f50, cos6, sin6);
                        PathMeasure pathMeasure = this.f22740c;
                        pathMeasure.setPath(path2, false);
                        f29 = floatValue5;
                        float[] fArr = this.f22741d;
                        pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, fArr, (float[]) null);
                        path.cubicTo(f47, f48, f49, f50, fArr[0], fArr[1]);
                    } else {
                        f29 = floatValue5;
                        path.cubicTo(f45 - cos7, sin5 - sin7, cos6 + cos8, sin6 + sin8, cos6, sin6);
                    }
                } else {
                    i6 = i12;
                    d10 = d22;
                    f29 = floatValue5;
                    if (d25 == ceil2 - 1.0d) {
                        i12 = i6 + 1;
                        cos5 = cos6;
                        sin5 = sin6;
                        floatValue5 = f29;
                        d22 = d10;
                        d23 = d26;
                    } else {
                        path.lineTo(cos6, sin6);
                    }
                }
                d24 += d26;
                i12 = i6 + 1;
                cos5 = cos6;
                sin5 = sin6;
                floatValue5 = f29;
                d22 = d10;
                d23 = d26;
            }
            PointF pointF2 = (PointF) eVar3.e();
            path.offset(pointF2.x, pointF2.y);
            path.close();
        }
        path.close();
        this.f22753q.a(path);
        this.f22754r = true;
        return path;
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        i iVar;
        i iVar2;
        if (colorFilter == y.f22126r) {
            this.j.j(cVar);
        } else if (colorFilter == y.f22127s) {
            this.f22748l.j(cVar);
        } else if (colorFilter == y.f22118i) {
            this.f22747k.j(cVar);
        } else if (colorFilter == y.f22128t && (iVar2 = this.f22749m) != null) {
            iVar2.j(cVar);
        } else if (colorFilter == y.f22129u) {
            this.f22750n.j(cVar);
        } else if (colorFilter == y.f22130v && (iVar = this.f22751o) != null) {
            iVar.j(cVar);
        } else if (colorFilter == y.f22131w) {
            this.f22752p.j(cVar);
        }
    }

    public final String getName() {
        return this.f22742e;
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        g.g(eVar, i6, arrayList, eVar2, this);
    }
}
