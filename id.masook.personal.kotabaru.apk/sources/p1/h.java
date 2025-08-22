package p1;

import B1.c;
import B1.m;
import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import u.g;
import u.j;
import u1.C1758h;
import x1.e;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final C1571C f21997a = new C1571C();

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f21998b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    public HashMap f21999c;

    /* renamed from: d  reason: collision with root package name */
    public HashMap f22000d;

    /* renamed from: e  reason: collision with root package name */
    public float f22001e;

    /* renamed from: f  reason: collision with root package name */
    public HashMap f22002f;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList f22003g;

    /* renamed from: h  reason: collision with root package name */
    public j f22004h;

    /* renamed from: i  reason: collision with root package name */
    public g f22005i;
    public ArrayList j;

    /* renamed from: k  reason: collision with root package name */
    public Rect f22006k;

    /* renamed from: l  reason: collision with root package name */
    public float f22007l;

    /* renamed from: m  reason: collision with root package name */
    public float f22008m;

    /* renamed from: n  reason: collision with root package name */
    public float f22009n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f22010o;

    /* renamed from: p  reason: collision with root package name */
    public int f22011p = 0;

    public final void a(String str) {
        c.b(str);
        this.f21998b.add(str);
    }

    public final float b() {
        return (float) ((long) (((this.f22008m - this.f22007l) / this.f22009n) * 1000.0f));
    }

    public final Map c() {
        float c9 = m.c();
        if (c9 != this.f22001e) {
            for (Map.Entry entry : this.f22000d.entrySet()) {
                HashMap hashMap = this.f22000d;
                String str = (String) entry.getKey();
                w wVar = (w) entry.getValue();
                float f9 = this.f22001e / c9;
                int i6 = (int) (((float) wVar.f22093a) * f9);
                int i9 = (int) (((float) wVar.f22094b) * f9);
                int i10 = i6;
                int i11 = i9;
                w wVar2 = new w(i10, i11, wVar.f22095c, wVar.f22096d, wVar.f22097e);
                Bitmap bitmap = wVar.f22098f;
                if (bitmap != null) {
                    wVar2.f22098f = Bitmap.createScaledBitmap(bitmap, i6, i9, true);
                }
                hashMap.put(str, wVar2);
            }
        }
        this.f22001e = c9;
        return this.f22000d;
    }

    public final C1758h d(String str) {
        int size = this.f22003g.size();
        for (int i6 = 0; i6 < size; i6++) {
            C1758h hVar = (C1758h) this.f22003g.get(i6);
            String str2 = hVar.f23446a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return hVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            sb.append(((e) it.next()).a("\t"));
        }
        return sb.toString();
    }
}
