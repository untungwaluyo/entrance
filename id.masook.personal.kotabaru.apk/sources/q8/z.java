package Q8;

import java.util.HashSet;

public final class z extends B {

    /* renamed from: b  reason: collision with root package name */
    public final E f5004b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f5005c;

    public z(B b9, E e9) {
        this.f5004b = e9;
        HashSet hashSet = new HashSet();
        for (String str : b9.a()) {
            hashSet.add(str + new String[]{this.f5004b.f4887b}[0]);
        }
        this.f5005c = (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public final String[] a() {
        return (String[]) this.f5005c.clone();
    }
}
