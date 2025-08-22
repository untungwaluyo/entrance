package j4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f19702a;

    /* renamed from: b  reason: collision with root package name */
    public int f19703b;

    public n() {
        this.f19702a = new ArrayList();
        this.f19703b = 128;
    }

    public synchronized List a() {
        return Collections.unmodifiableList(new ArrayList(this.f19702a));
    }

    public n(ArrayList arrayList) {
        this.f19702a = arrayList;
    }
}
