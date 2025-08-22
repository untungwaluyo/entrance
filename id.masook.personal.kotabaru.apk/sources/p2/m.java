package p2;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;
import m2.C1409d;
import r2.C1670b;
import v2.C1786a;
import v2.C1787b;
import v2.C1789d;

public final class m implements C1670b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22171a;

    public /* synthetic */ m(int i6) {
        this.f22171a = i6;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, y2.a] */
    public final Object get() {
        switch (this.f22171a) {
            case 0:
                return new H2.m(Executors.newSingleThreadExecutor(), 5);
            default:
                ? obj = new Object();
                HashMap hashMap = new HashMap();
                C1409d dVar = C1409d.f20550a;
                Set emptySet = Collections.emptySet();
                if (emptySet != null) {
                    hashMap.put(dVar, new C1787b(30000, 86400000, emptySet));
                    C1409d dVar2 = C1409d.f20552c;
                    Set emptySet2 = Collections.emptySet();
                    if (emptySet2 != null) {
                        hashMap.put(dVar2, new C1787b(1000, 86400000, emptySet2));
                        C1409d dVar3 = C1409d.f20551b;
                        if (Collections.emptySet() != null) {
                            Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C1789d[]{C1789d.f23635b})));
                            if (unmodifiableSet != null) {
                                hashMap.put(dVar3, new C1787b(86400000, 86400000, unmodifiableSet));
                                if (hashMap.keySet().size() >= C1409d.values().length) {
                                    new HashMap();
                                    return new C1786a(obj, hashMap);
                                }
                                throw new IllegalStateException("Not all priorities have been configured");
                            }
                            throw new NullPointerException("Null flags");
                        }
                        throw new NullPointerException("Null flags");
                    }
                    throw new NullPointerException("Null flags");
                }
                throw new NullPointerException("Null flags");
        }
    }
}
