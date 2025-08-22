package o2;

public enum z {
    ;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: o2.z[]} */
    /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.Enum, java.lang.Object, o2.z] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 1
            r1 = 0
            o2.z r2 = new o2.z
            java.lang.String r3 = "NOT_SET"
            r2.<init>(r3, r1)
            o2.z r3 = new o2.z
            java.lang.String r4 = "EVENT_OVERRIDE"
            r3.<init>(r4, r0)
            f21259a = r3
            r4 = 2
            o2.z[] r4 = new o2.z[r4]
            r4[r1] = r2
            r4[r0] = r3
            f21260b = r4
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r0.put(r1, r2)
            r1 = 5
            r0.put(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.z.<clinit>():void");
    }
}
