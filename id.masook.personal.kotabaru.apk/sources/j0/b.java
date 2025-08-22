package j0;

import H7.g;
import I7.n;
import I7.o;
import I7.w;
import i.C1096w;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f19578a;

    /* renamed from: b  reason: collision with root package name */
    public final C1096w f19579b;

    public b(LinkedHashMap linkedHashMap, boolean z9) {
        this.f19578a = linkedHashMap;
        this.f19579b = new C1096w(z9);
    }

    public final Map a() {
        g gVar;
        Set<Map.Entry> entrySet = this.f19578a.entrySet();
        int H8 = w.H(o.L(entrySet));
        if (H8 < 16) {
            H8 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(H8);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                k.e(copyOf, "copyOf(this, size)");
                gVar = new g(key, copyOf);
            } else {
                gVar = new g(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(gVar.f2047a, gVar.f2048b);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        k.e(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.f19579b.f17359b).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(f fVar) {
        k.f(fVar, "key");
        Object obj = this.f19578a.get(fVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        k.e(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final void d(f fVar, Object obj) {
        k.f(fVar, "key");
        b();
        LinkedHashMap linkedHashMap = this.f19578a;
        if (obj == null) {
            b();
            linkedHashMap.remove(fVar);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = Collections.unmodifiableSet(n.s0((Set) obj));
            k.e(unmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(fVar, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            k.e(copyOf, "copyOf(this, size)");
            linkedHashMap.put(fVar, copyOf);
        } else {
            linkedHashMap.put(fVar, obj);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0063 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof j0.b
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            j0.b r7 = (j0.b) r7
            java.util.LinkedHashMap r0 = r7.f19578a
            java.util.LinkedHashMap r2 = r6.f19578a
            r3 = 1
            if (r0 != r2) goto L_0x0010
            return r3
        L_0x0010:
            int r0 = r0.size()
            int r4 = r2.size()
            if (r0 == r4) goto L_0x001b
            return r1
        L_0x001b:
            java.util.LinkedHashMap r7 = r7.f19578a
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L_0x0025
        L_0x0023:
            r1 = 1
            goto L_0x0063
        L_0x0025:
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x002d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0023
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r4 = r2.get(r4)
            if (r4 == 0) goto L_0x0060
            java.lang.Object r0 = r0.getValue()
            boolean r5 = r0 instanceof byte[]
            if (r5 == 0) goto L_0x005b
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto L_0x0060
            byte[] r0 = (byte[]) r0
            byte[] r4 = (byte[]) r4
            boolean r0 = java.util.Arrays.equals(r0, r4)
            if (r0 == 0) goto L_0x0060
            r0 = 1
            goto L_0x0061
        L_0x005b:
            boolean r0 = kotlin.jvm.internal.k.a(r0, r4)
            goto L_0x0061
        L_0x0060:
            r0 = 0
        L_0x0061:
            if (r0 != 0) goto L_0x002d
        L_0x0063:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.b.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        for (Map.Entry value : this.f19578a.entrySet()) {
            Object value2 = value.getValue();
            if (value2 instanceof byte[]) {
                i6 = Arrays.hashCode((byte[]) value2);
            } else {
                i6 = value2.hashCode();
            }
            i9 += i6;
        }
        return i9;
    }

    public final String toString() {
        return n.b0(this.f19578a.entrySet(), ",\n", "{\n", "\n}", C1274a.f19577h, 24);
    }

    public /* synthetic */ b(boolean z9) {
        this(new LinkedHashMap(), z9);
    }
}
