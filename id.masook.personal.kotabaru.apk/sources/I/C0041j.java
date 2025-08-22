package I;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import d4.C0846b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: I.j  reason: case insensitive filesystem */
public final class C0041j extends C0846b {

    /* renamed from: q  reason: collision with root package name */
    public static HandlerThread f2098q;

    /* renamed from: r  reason: collision with root package name */
    public static Handler f2099r;

    /* renamed from: m  reason: collision with root package name */
    public final int f2100m;

    /* renamed from: n  reason: collision with root package name */
    public SparseIntArray[] f2101n = new SparseIntArray[9];

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList f2102o = new ArrayList();

    /* renamed from: p  reason: collision with root package name */
    public final C0040i f2103p = new C0040i(this);

    public C0041j(int i6) {
        super(4);
        this.f2100m = i6;
    }

    public static void r(SparseIntArray sparseIntArray, long j) {
        if (sparseIntArray != null) {
            int i6 = (int) ((500000 + j) / 1000000);
            if (j >= 0) {
                sparseIntArray.put(i6, sparseIntArray.get(i6) + 1);
            }
        }
    }

    public final void f(Activity activity) {
        if (f2098q == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            f2098q = handlerThread;
            handlerThread.start();
            f2099r = new Handler(f2098q.getLooper());
        }
        for (int i6 = 0; i6 <= 8; i6++) {
            SparseIntArray[] sparseIntArrayArr = this.f2101n;
            if (sparseIntArrayArr[i6] == null && (this.f2100m & (1 << i6)) != 0) {
                sparseIntArrayArr[i6] = new SparseIntArray();
            }
        }
        activity.getWindow().addOnFrameMetricsAvailableListener(this.f2103p, f2099r);
        this.f2102o.add(new WeakReference(activity));
    }

    public final SparseIntArray[] l() {
        return this.f2101n;
    }

    public final SparseIntArray[] m(Activity activity) {
        ArrayList arrayList = this.f2102o;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == activity) {
                arrayList.remove(weakReference);
                break;
            }
        }
        activity.getWindow().removeOnFrameMetricsAvailableListener(this.f2103p);
        return this.f2101n;
    }

    public final SparseIntArray[] p() {
        SparseIntArray[] sparseIntArrayArr = this.f2101n;
        this.f2101n = new SparseIntArray[9];
        return sparseIntArrayArr;
    }

    public final SparseIntArray[] q() {
        ArrayList arrayList = this.f2102o;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            WeakReference weakReference = (WeakReference) arrayList.get(size);
            Activity activity = (Activity) weakReference.get();
            if (weakReference.get() != null) {
                activity.getWindow().removeOnFrameMetricsAvailableListener(this.f2103p);
                arrayList.remove(size);
            }
        }
        return this.f2101n;
    }
}
