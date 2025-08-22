package V1;

import C1.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s1.j;
import s1.m;
import v1.e;

public final class c implements e {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5900a;

    public c(List list) {
        this.f5900a = new ArrayList(list == null ? new ArrayList(0) : list);
    }

    public synchronized a a(Class cls, Class cls2) {
        boolean z9;
        if (cls2.isAssignableFrom(cls)) {
            return d.f5901b;
        }
        Iterator it = this.f5900a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (!bVar.f5897a.isAssignableFrom(cls) || !cls2.isAssignableFrom(bVar.f5898b)) {
                z9 = false;
                continue;
            } else {
                z9 = true;
                continue;
            }
            if (z9) {
                return bVar.f5899c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized ArrayList b(Class cls, Class cls2) {
        boolean z9;
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator it = this.f5900a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (!bVar.f5897a.isAssignableFrom(cls) || !cls2.isAssignableFrom(bVar.f5898b)) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (z9 && !arrayList.contains(bVar.f5898b)) {
                arrayList.add(bVar.f5898b);
            }
        }
        return arrayList;
    }

    public s1.e f() {
        ArrayList arrayList = this.f5900a;
        if (((a) arrayList.get(0)).c()) {
            return new j(1, arrayList);
        }
        return new m(arrayList);
    }

    public List h() {
        return this.f5900a;
    }

    public boolean i() {
        ArrayList arrayList = this.f5900a;
        if (arrayList.size() != 1 || !((a) arrayList.get(0)).c()) {
            return false;
        }
        return true;
    }

    public c(int i6) {
        switch (i6) {
            case 1:
                this.f5900a = new ArrayList();
                return;
            default:
                this.f5900a = new ArrayList();
                return;
        }
    }

    public c(ArrayList arrayList) {
        this.f5900a = arrayList;
    }
}
