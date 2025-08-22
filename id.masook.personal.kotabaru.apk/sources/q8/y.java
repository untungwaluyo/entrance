package Q8;

import java.util.ArrayList;
import java.util.List;

public final class y implements H, G {

    /* renamed from: a  reason: collision with root package name */
    public final H[] f5002a;

    /* renamed from: b  reason: collision with root package name */
    public final G[] f5003b;

    public y(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = list.size();
        for (int i6 = 0; i6 < size; i6 += 2) {
            Object obj = list.get(i6);
            if (obj instanceof H) {
                if (obj instanceof y) {
                    H[] hArr = ((y) obj).f5002a;
                    if (hArr != null) {
                        for (H add : hArr) {
                            arrayList.add(add);
                        }
                    }
                } else {
                    arrayList.add(obj);
                }
            }
            Object obj2 = list.get(i6 + 1);
            if (obj2 instanceof G) {
                if (obj2 instanceof y) {
                    G[] gArr = ((y) obj2).f5003b;
                    if (gArr != null) {
                        for (G add2 : gArr) {
                            arrayList2.add(add2);
                        }
                    }
                } else {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList.size() <= 0) {
            this.f5002a = null;
        } else {
            this.f5002a = (H[]) arrayList.toArray(new H[arrayList.size()]);
        }
        if (arrayList2.size() <= 0) {
            this.f5003b = null;
        } else {
            this.f5003b = (G[]) arrayList2.toArray(new G[arrayList2.size()]);
        }
    }
}
