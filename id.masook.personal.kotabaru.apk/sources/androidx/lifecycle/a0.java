package androidx.lifecycle;

import java.util.LinkedHashMap;

public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f7613a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.f7613a;
        for (X b9 : linkedHashMap.values()) {
            b9.b();
        }
        linkedHashMap.clear();
    }
}
