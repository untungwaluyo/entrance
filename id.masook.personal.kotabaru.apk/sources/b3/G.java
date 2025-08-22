package b3;

public final class G {

    /* renamed from: f  reason: collision with root package name */
    public static final Object f8088f = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final String f8089a;

    /* renamed from: b  reason: collision with root package name */
    public final C0399x f8090b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f8091c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f8092d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public volatile Object f8093e = null;

    public /* synthetic */ G(String str, Object obj, C0399x xVar) {
        this.f8089a = str;
        this.f8091c = obj;
        this.f8090b = xVar;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processHandlersOutBlocks(RegionMaker.java:1008)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:978)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    /* JADX WARNING: Missing exception handler attribute for start block: B:36:0x0049 */
    public final java.lang.Object a(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f8092d
            monitor-enter(r0)
            monitor-exit(r0)     // Catch:{ all -> 0x0069 }
            if (r4 == 0) goto L_0x0007
            return r4
        L_0x0007:
            F3.e r4 = b3.F0.f8086k
            if (r4 != 0) goto L_0x000e
            java.lang.Object r4 = r3.f8091c
            return r4
        L_0x000e:
            java.lang.Object r4 = f8088f
            monitor-enter(r4)
            boolean r0 = F3.e.s()     // Catch:{ all -> 0x001e }
            if (r0 == 0) goto L_0x0024
            java.lang.Object r0 = r3.f8093e     // Catch:{ all -> 0x001e }
            if (r0 != 0) goto L_0x0020
            java.lang.Object r0 = r3.f8091c     // Catch:{ all -> 0x001e }
            goto L_0x0022
        L_0x001e:
            r0 = move-exception
            goto L_0x0067
        L_0x0020:
            java.lang.Object r0 = r3.f8093e     // Catch:{ all -> 0x001e }
        L_0x0022:
            monitor-exit(r4)     // Catch:{ all -> 0x001e }
            goto L_0x0066
        L_0x0024:
            monitor-exit(r4)     // Catch:{ all -> 0x001e }
            java.util.List r4 = b3.H.f8148a     // Catch:{ SecurityException -> 0x0047 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ SecurityException -> 0x0047 }
        L_0x002b:
            boolean r0 = r4.hasNext()     // Catch:{ SecurityException -> 0x0047 }
            if (r0 == 0) goto L_0x005b
            java.lang.Object r0 = r4.next()     // Catch:{ SecurityException -> 0x0047 }
            b3.G r0 = (b3.G) r0     // Catch:{ SecurityException -> 0x0047 }
            boolean r1 = F3.e.s()     // Catch:{ SecurityException -> 0x0047 }
            if (r1 != 0) goto L_0x0053
            r1 = 0
            b3.x r2 = r0.f8090b     // Catch:{ IllegalStateException -> 0x0049 }
            if (r2 == 0) goto L_0x0049
            java.lang.Object r1 = r2.a()     // Catch:{ IllegalStateException -> 0x0049 }
            goto L_0x0049
        L_0x0047:
            goto L_0x005b
        L_0x0049:
            java.lang.Object r2 = f8088f     // Catch:{ SecurityException -> 0x0047 }
            monitor-enter(r2)     // Catch:{ SecurityException -> 0x0047 }
            r0.f8093e = r1     // Catch:{ all -> 0x0050 }
            monitor-exit(r2)     // Catch:{ all -> 0x0050 }
            goto L_0x002b
        L_0x0050:
            r4 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0050 }
            throw r4     // Catch:{ SecurityException -> 0x0047 }
        L_0x0053:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ SecurityException -> 0x0047 }
            java.lang.String r0 = "Refreshing flag cache must be done on a worker thread."
            r4.<init>(r0)     // Catch:{ SecurityException -> 0x0047 }
            throw r4     // Catch:{ SecurityException -> 0x0047 }
        L_0x005b:
            b3.x r4 = r3.f8090b
            if (r4 != 0) goto L_0x0062
        L_0x005f:
            java.lang.Object r0 = r3.f8091c
            goto L_0x0066
        L_0x0062:
            java.lang.Object r0 = r4.a()     // Catch:{ IllegalStateException | SecurityException -> 0x005f }
        L_0x0066:
            return r0
        L_0x0067:
            monitor-exit(r4)     // Catch:{ all -> 0x001e }
            throw r0
        L_0x0069:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0069 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.G.a(java.lang.Object):java.lang.Object");
    }
}
