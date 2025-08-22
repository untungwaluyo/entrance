package m0;

import V3.b;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import android.view.ViewGroup;
import d0.e;
import g6.V;
import java.util.ArrayList;

public final class d {

    /* renamed from: l  reason: collision with root package name */
    public static final b f20481l = new b(1);

    /* renamed from: m  reason: collision with root package name */
    public static final b f20482m = new b(2);

    /* renamed from: n  reason: collision with root package name */
    public static final b f20483n = new b(3);

    /* renamed from: o  reason: collision with root package name */
    public static final b f20484o = new b(4);

    /* renamed from: p  reason: collision with root package name */
    public static final b f20485p = new b(5);

    /* renamed from: q  reason: collision with root package name */
    public static final b f20486q = new b(6);

    /* renamed from: r  reason: collision with root package name */
    public static final b f20487r = new b(0);

    /* renamed from: a  reason: collision with root package name */
    public float f20488a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public float f20489b = Float.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public final ViewGroup f20490c;

    /* renamed from: d  reason: collision with root package name */
    public final b f20491d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f20492e = false;

    /* renamed from: f  reason: collision with root package name */
    public long f20493f = 0;

    /* renamed from: g  reason: collision with root package name */
    public final float f20494g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f20495h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f20496i = new ArrayList();
    public e j;

    /* renamed from: k  reason: collision with root package name */
    public float f20497k;

    public d(ViewGroup viewGroup, b bVar) {
        this.f20490c = viewGroup;
        this.f20491d = bVar;
        if (bVar == f20484o || bVar == f20485p || bVar == f20486q) {
            this.f20494g = 0.1f;
        } else if (bVar == f20487r) {
            this.f20494g = 0.00390625f;
        } else if (bVar == f20482m || bVar == f20483n) {
            this.f20494g = 0.00390625f;
        } else {
            this.f20494g = 1.0f;
        }
        this.j = null;
        this.f20497k = Float.MAX_VALUE;
    }

    public final void a(float f9) {
        if (this.f20492e) {
            this.f20497k = f9;
            return;
        }
        if (this.j == null) {
            this.j = new e(f9);
        }
        e eVar = this.j;
        double d9 = (double) f9;
        eVar.f20506i = d9;
        double d10 = (double) ((float) d9);
        if (d10 > ((double) Float.MAX_VALUE)) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        } else if (d10 >= ((double) -3.4028235E38f)) {
            double abs = Math.abs((double) (this.f20494g * 0.75f));
            eVar.f20501d = abs;
            eVar.f20502e = abs * 62.5d;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                boolean z9 = this.f20492e;
                if (!z9 && !z9) {
                    this.f20492e = true;
                    float y8 = this.f20491d.y(this.f20490c);
                    this.f20489b = y8;
                    if (y8 > Float.MAX_VALUE || y8 < -3.4028235E38f) {
                        throw new IllegalArgumentException("Starting value need to be in between min value and max value");
                    }
                    ThreadLocal threadLocal = C1401a.f20472f;
                    if (threadLocal.get() == null) {
                        threadLocal.set(new C1401a());
                    }
                    C1401a aVar = (C1401a) threadLocal.get();
                    ArrayList arrayList = aVar.f20474b;
                    if (arrayList.size() == 0) {
                        if (aVar.f20476d == null) {
                            aVar.f20476d = new V(aVar.f20475c);
                        }
                        V v9 = aVar.f20476d;
                        ((Choreographer) v9.f16483c).postFrameCallback((e) v9.f16484d);
                    }
                    if (!arrayList.contains(this)) {
                        arrayList.add(this);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        } else {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    public final void b(float f9) {
        this.f20491d.J(this.f20490c, f9);
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f20496i;
            if (i6 >= arrayList.size()) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                return;
            } else if (arrayList.get(i6) == null) {
                i6++;
            } else {
                arrayList.get(i6).getClass();
                throw new ClassCastException();
            }
        }
    }
}
