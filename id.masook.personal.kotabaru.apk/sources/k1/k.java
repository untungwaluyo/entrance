package K1;

import android.graphics.Bitmap;
import android.os.Build;
import d2.m;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import z.e;

public final class k {

    /* renamed from: d  reason: collision with root package name */
    public static final Bitmap.Config[] f3402d;

    /* renamed from: e  reason: collision with root package name */
    public static final Bitmap.Config[] f3403e;

    /* renamed from: f  reason: collision with root package name */
    public static final Bitmap.Config[] f3404f = {Bitmap.Config.RGB_565};

    /* renamed from: g  reason: collision with root package name */
    public static final Bitmap.Config[] f3405g = {Bitmap.Config.ARGB_4444};

    /* renamed from: h  reason: collision with root package name */
    public static final Bitmap.Config[] f3406h = {Bitmap.Config.ALPHA_8};

    /* renamed from: a  reason: collision with root package name */
    public final e f3407a = new e(1);

    /* renamed from: b  reason: collision with root package name */
    public final c f3408b = new c(27);

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f3409c = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f3402d = configArr;
        f3403e = configArr;
    }

    public static String c(int i6, Bitmap.Config config) {
        return "[" + i6 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap d9 = d(bitmap.getConfig());
        Integer num2 = (Integer) d9.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(m.c(bitmap), bitmap.getConfig()) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            d9.remove(num);
        } else {
            d9.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    public final Bitmap b(int i6, int i9, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int i10 = 0;
        int d9 = m.d(config) * i6 * i9;
        e eVar = this.f3407a;
        h hVar = (h) ((ArrayDeque) eVar.f2148b).poll();
        if (hVar == null) {
            hVar = eVar.n();
        }
        j jVar = (j) hVar;
        jVar.f3400b = d9;
        jVar.f3401c = config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i11 = i.f3398a[config.ordinal()];
            if (i11 == 1) {
                configArr = f3402d;
            } else if (i11 == 2) {
                configArr = f3404f;
            } else if (i11 != 3) {
                configArr = i11 != 4 ? new Bitmap.Config[]{config} : f3406h;
            } else {
                configArr = f3405g;
            }
        } else {
            configArr = f3403e;
        }
        int length = configArr.length;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i10];
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(d9));
            if (num == null || num.intValue() > d9 * 8) {
                i10++;
            } else if (num.intValue() != d9 || (config2 != null ? !config2.equals(config) : config != null)) {
                eVar.l(jVar);
                int intValue = num.intValue();
                h hVar2 = (h) ((ArrayDeque) eVar.f2148b).poll();
                if (hVar2 == null) {
                    hVar2 = eVar.n();
                }
                jVar = (j) hVar2;
                jVar.f3400b = intValue;
                jVar.f3401c = config2;
            }
        }
        Bitmap bitmap = (Bitmap) this.f3408b.k(jVar);
        if (bitmap != null) {
            a(Integer.valueOf(jVar.f3400b), bitmap);
            bitmap.reconfigure(i6, i9, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap hashMap = this.f3409c;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int c9 = m.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        e eVar = this.f3407a;
        h hVar = (h) ((ArrayDeque) eVar.f2148b).poll();
        if (hVar == null) {
            hVar = eVar.n();
        }
        j jVar = (j) hVar;
        jVar.f3400b = c9;
        jVar.f3401c = config;
        this.f3408b.F(jVar, bitmap);
        NavigableMap d9 = d(bitmap.getConfig());
        Integer num = (Integer) d9.get(Integer.valueOf(jVar.f3400b));
        Integer valueOf = Integer.valueOf(jVar.f3400b);
        int i6 = 1;
        if (num != null) {
            i6 = 1 + num.intValue();
        }
        d9.put(valueOf, Integer.valueOf(i6));
    }

    public final String toString() {
        StringBuilder b9 = e.b("SizeConfigStrategy{groupedMap=");
        b9.append(this.f3408b);
        b9.append(", sortedSizes=(");
        HashMap hashMap = this.f3409c;
        for (Map.Entry entry : hashMap.entrySet()) {
            b9.append(entry.getKey());
            b9.append('[');
            b9.append(entry.getValue());
            b9.append("], ");
        }
        if (!hashMap.isEmpty()) {
            b9.replace(b9.length() - 2, b9.length(), "");
        }
        b9.append(")}");
        return b9.toString();
    }
}
