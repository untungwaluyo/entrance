package io.sentry.android.replay.capture;

public final class j {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v42, resolved type: io.sentry.android.replay.j} */
    /* JADX WARNING: type inference failed for: r0v8, types: [io.sentry.i1, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.Object, java.util.Comparator] */
    /* JADX WARNING: type inference failed for: r0v9, types: [io.sentry.rrweb.k, java.lang.Object, io.sentry.rrweb.b] */
    /* JADX WARNING: type inference failed for: r0v16, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v11, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v8, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x01b1 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01a8 A[LOOP:0: B:32:0x0121->B:72:0x01a8, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static io.sentry.android.replay.capture.m a(io.sentry.C1255t1 r33, io.sentry.m2 r34, long r35, java.util.Date r37, io.sentry.protocol.t r38, int r39, int r40, int r41, io.sentry.n2 r42, io.sentry.android.replay.i r43, int r44, int r45, java.lang.String r46, java.util.List r47, java.util.Deque r48) {
        /*
            r1 = r33
            r2 = r37
            r3 = r38
            r4 = r39
            r11 = r40
            r12 = r41
            r13 = r43
            r14 = r44
            r15 = r46
            java.lang.String r10 = "options"
            r9 = r34
            kotlin.jvm.internal.k.f(r9, r10)
            java.lang.String r0 = "replayId"
            kotlin.jvm.internal.k.f(r3, r0)
            if (r13 == 0) goto L_0x0424
            r5 = 300000(0x493e0, double:1.482197E-318)
            r7 = r35
            long r16 = java.lang.Math.min(r7, r5)
            long r7 = r37.getTime()
            java.io.File r6 = new java.io.File
            java.io.File r0 = r43.b()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r35 = r7
            java.lang.String r7 = ".mp4"
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r6.<init>(r0, r5)
            boolean r0 = r6.exists()
            r18 = 0
            if (r0 == 0) goto L_0x005c
            long r7 = r6.length()
            int r0 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r0 <= 0) goto L_0x005c
            r6.delete()
        L_0x005c:
            java.util.ArrayList r8 = r13.f18751h
            boolean r0 = r8.isEmpty()
            r5 = 0
            io.sentry.m2 r7 = r13.f18744a
            if (r0 == 0) goto L_0x007a
            io.sentry.ILogger r0 = r7.getLogger()
            io.sentry.S1 r6 = io.sentry.S1.DEBUG
            java.lang.String r7 = "No captured frames, skipping generating a video segment"
            r8 = 0
            java.lang.Object[] r13 = new java.lang.Object[r8]
            r0.h(r6, r7, r13)
            r4 = r5
            r25 = r10
            goto L_0x021f
        L_0x007a:
            r20 = 0
            io.sentry.util.a r15 = r13.f18747d
            io.sentry.q r12 = r15.a()
            com.google.android.material.datepicker.c r0 = new com.google.android.material.datepicker.c     // Catch:{ all -> 0x041a }
            io.sentry.android.replay.video.a r11 = new io.sentry.android.replay.video.a     // Catch:{ all -> 0x041a }
            r2 = r5
            r5 = r11
            r21 = r6
            r23 = r35
            r2 = r7
            r7 = r41
            r35 = r8
            r8 = r40
            r9 = r44
            r25 = r10
            r10 = r45
            r5.<init>(r6, r7, r8, r9, r10)     // Catch:{ all -> 0x041a }
            r0.<init>(r2, r11)     // Catch:{ all -> 0x041a }
            java.lang.Object r5 = r0.f13947e     // Catch:{ all -> 0x041a }
            java.lang.Object r5 = r5.getValue()     // Catch:{ all -> 0x041a }
            android.media.MediaFormat r5 = (android.media.MediaFormat) r5     // Catch:{ all -> 0x041a }
            java.lang.Object r6 = r0.f13946d     // Catch:{ all -> 0x041a }
            android.media.MediaCodec r6 = (android.media.MediaCodec) r6     // Catch:{ all -> 0x041a }
            r7 = 1
            r8 = 0
            r6.configure(r5, r8, r8, r7)     // Catch:{ all -> 0x041a }
            android.view.Surface r5 = r6.createInputSurface()     // Catch:{ all -> 0x041a }
            r0.f13950h = r5     // Catch:{ all -> 0x041a }
            r6.start()     // Catch:{ all -> 0x041a }
            r11 = 0
            r0.a(r11)     // Catch:{ all -> 0x041a }
            android.support.v4.media.session.i.i(r12, r8)
            r13.f18749f = r0
            r0 = 1000(0x3e8, float:1.401E-42)
            long r5 = (long) r0
            long r8 = (long) r14
            long r5 = r5 / r8
            java.lang.Object r0 = I7.n.Y(r35)
            io.sentry.android.replay.j r0 = (io.sentry.android.replay.j) r0
            r8 = r23
            long r16 = r8 + r16
            r22 = -9223372036854775808
            int r10 = (r16 > r22 ? 1 : (r16 == r22 ? 0 : -1))
            if (r10 > 0) goto L_0x00da
            a8.f r8 = a8.C0276f.f6763d
            goto L_0x00e4
        L_0x00da:
            a8.f r10 = new a8.f
            r22 = 1
            long r11 = r16 - r22
            r10.<init>(r8, r11)
            r8 = r10
        L_0x00e4:
            java.lang.String r9 = "<this>"
            kotlin.jvm.internal.k.f(r8, r9)
            int r9 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r9 <= 0) goto L_0x00ee
            goto L_0x00ef
        L_0x00ee:
            r7 = 0
        L_0x00ef:
            java.lang.Long r9 = java.lang.Long.valueOf(r5)
            l1.C1393f.d(r7, r9)
            long r9 = r8.f6758c
            int r7 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r7 <= 0) goto L_0x00fe
            r9 = r5
            goto L_0x00ff
        L_0x00fe:
            long r9 = -r5
        L_0x00ff:
            a8.d r7 = new a8.d
            long r11 = r8.f6756a
            long r3 = r8.f6757b
            r26 = r7
            r27 = r11
            r29 = r3
            r31 = r9
            r26.<init>(r27, r29, r31)
            long r3 = r7.f6757b
            int r7 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r7 <= 0) goto L_0x011a
            int r8 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r8 <= 0) goto L_0x0120
        L_0x011a:
            if (r7 >= 0) goto L_0x01b3
            int r7 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r7 > 0) goto L_0x01b3
        L_0x0120:
            r7 = 0
        L_0x0121:
            java.util.Iterator r8 = r35.iterator()
        L_0x0125:
            boolean r22 = r8.hasNext()
            if (r22 == 0) goto L_0x014f
            java.lang.Object r22 = r8.next()
            r36 = r0
            r0 = r22
            io.sentry.android.replay.j r0 = (io.sentry.android.replay.j) r0
            long r22 = r11 + r5
            r26 = r5
            long r5 = r0.f18754b
            int r28 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r28 > 0) goto L_0x0145
            int r28 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r28 > 0) goto L_0x0145
            r5 = r0
            goto L_0x0155
        L_0x0145:
            int r0 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r0 <= 0) goto L_0x014a
            goto L_0x0153
        L_0x014a:
            r0 = r36
            r5 = r26
            goto L_0x0125
        L_0x014f:
            r36 = r0
            r26 = r5
        L_0x0153:
            r5 = r36
        L_0x0155:
            if (r5 != 0) goto L_0x0158
            goto L_0x0197
        L_0x0158:
            java.io.File r0 = r5.f18753a     // Catch:{ all -> 0x0183 }
            java.lang.String r0 = r0.getAbsolutePath()     // Catch:{ all -> 0x0183 }
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeFile(r0)     // Catch:{ all -> 0x0183 }
            io.sentry.q r6 = r15.a()     // Catch:{ all -> 0x0183 }
            com.google.android.material.datepicker.c r8 = r13.f18749f     // Catch:{ all -> 0x0174 }
            if (r8 == 0) goto L_0x0172
            java.lang.String r14 = "bitmap"
            kotlin.jvm.internal.k.e(r0, r14)     // Catch:{ all -> 0x0174 }
            r8.b(r0)     // Catch:{ all -> 0x0174 }
        L_0x0172:
            r8 = 0
            goto L_0x0177
        L_0x0174:
            r0 = move-exception
            r8 = r0
            goto L_0x0185
        L_0x0177:
            android.support.v4.media.session.i.i(r6, r8)     // Catch:{ all -> 0x0183 }
            r0.recycle()     // Catch:{ all -> 0x0183 }
            int r7 = r7 + 1
        L_0x017f:
            r14 = r35
            r0 = r5
            goto L_0x01a4
        L_0x0183:
            r0 = move-exception
            goto L_0x018c
        L_0x0185:
            throw r8     // Catch:{ all -> 0x0186 }
        L_0x0186:
            r0 = move-exception
            r14 = r0
            android.support.v4.media.session.i.i(r6, r8)     // Catch:{ all -> 0x0183 }
            throw r14     // Catch:{ all -> 0x0183 }
        L_0x018c:
            io.sentry.ILogger r6 = r2.getLogger()
            io.sentry.S1 r8 = io.sentry.S1.WARNING
            java.lang.String r14 = "Unable to decode bitmap and encode it into a video, skipping frame"
            r6.q(r8, r14, r0)
        L_0x0197:
            if (r5 == 0) goto L_0x017f
            java.io.File r0 = r5.f18753a
            r13.a(r0)
            r14 = r35
            r14.remove(r5)
            r0 = 0
        L_0x01a4:
            int r5 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x01b1
            long r11 = r11 + r9
            r35 = r14
            r5 = r26
            r14 = r44
            goto L_0x0121
        L_0x01b1:
            r0 = r7
            goto L_0x01b6
        L_0x01b3:
            r14 = r35
            r0 = 0
        L_0x01b6:
            if (r0 != 0) goto L_0x01ce
            io.sentry.ILogger r0 = r2.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.DEBUG
            java.lang.String r3 = "Generated a video with no frames, not capturing a replay segment"
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r0.h(r2, r3, r5)
            r2 = r21
            r13.a(r2)
            r4 = 0
            r5 = 0
            goto L_0x021f
        L_0x01ce:
            r2 = r21
            io.sentry.q r3 = r15.a()
            com.google.android.material.datepicker.c r4 = r13.f18749f     // Catch:{ all -> 0x01dc }
            if (r4 == 0) goto L_0x01e0
            r4.c()     // Catch:{ all -> 0x01dc }
            goto L_0x01e0
        L_0x01dc:
            r0 = move-exception
            r1 = r0
            goto L_0x0411
        L_0x01e0:
            com.google.android.material.datepicker.c r4 = r13.f18749f     // Catch:{ all -> 0x01dc }
            if (r4 == 0) goto L_0x01fa
            java.lang.Object r4 = r4.f13949g     // Catch:{ all -> 0x01dc }
            io.sentry.android.replay.video.b r4 = (io.sentry.android.replay.video.b) r4     // Catch:{ all -> 0x01dc }
            int r5 = r4.f18805e     // Catch:{ all -> 0x01dc }
            if (r5 != 0) goto L_0x01ed
            goto L_0x01fa
        L_0x01ed:
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x01dc }
            long r6 = r4.f18806f     // Catch:{ all -> 0x01dc }
            long r8 = r4.f18801a     // Catch:{ all -> 0x01dc }
            long r6 = r6 + r8
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MICROSECONDS     // Catch:{ all -> 0x01dc }
            long r18 = r5.convert(r6, r4)     // Catch:{ all -> 0x01dc }
        L_0x01fa:
            r11 = r18
            r4 = 0
            r13.f18749f = r4     // Catch:{ all -> 0x01dc }
            android.support.v4.media.session.i.i(r3, r4)
            kotlin.jvm.internal.t r3 = new kotlin.jvm.internal.t
            r3.<init>()
            io.sentry.android.replay.h r15 = new io.sentry.android.replay.h
            r10 = 0
            r5 = r15
            r6 = r16
            r8 = r43
            r9 = r3
            r5.<init>(r6, r8, r9, r10)
            I7.n.i0(r14, r15)
            java.lang.Object r3 = r3.f20330a
            java.lang.String r3 = (java.lang.String) r3
            io.sentry.android.replay.c r5 = new io.sentry.android.replay.c
            r5.<init>(r2, r0, r11)
        L_0x021f:
            if (r5 != 0) goto L_0x0223
            goto L_0x0424
        L_0x0223:
            if (r47 != 0) goto L_0x023e
            kotlin.jvm.internal.t r0 = new kotlin.jvm.internal.t
            r0.<init>()
            I7.s r2 = I7.s.f2836a
            r0.f20330a = r2
            if (r1 == 0) goto L_0x0239
            io.sentry.android.replay.k r2 = new io.sentry.android.replay.k
            r3 = 1
            r2.<init>(r0, r3)
            r1.I(r2)
        L_0x0239:
            java.lang.Object r0 = r0.f20330a
            java.util.List r0 = (java.util.List) r0
            goto L_0x0240
        L_0x023e:
            r0 = r47
        L_0x0240:
            long r1 = r37.getTime()
            long r6 = r5.f18671c
            long r1 = r1 + r6
            java.util.Date r1 = k4.u0.g(r1)
            java.lang.String r2 = "getDateTime(segmentTimestamp.time + videoDuration)"
            kotlin.jvm.internal.k.e(r1, r2)
            io.sentry.o2 r2 = new io.sentry.o2
            r2.<init>()
            r3 = r38
            r2.f17963a = r3
            r2.f19059s = r3
            r3 = r39
            r2.f19060t = r3
            r2.f19061u = r1
            r8 = r4
            r4 = r37
            r2.f19062v = r4
            r9 = r42
            r2.f19058r = r9
            java.io.File r9 = r5.f18669a
            r2.f19056p = r9
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            io.sentry.rrweb.j r11 = new io.sentry.rrweb.j
            r11.<init>()
            long r12 = r37.getTime()
            r11.f19331b = r12
            r12 = r40
            r11.f19350d = r12
            r13 = r41
            r11.f19351e = r13
            r10.add(r11)
            io.sentry.rrweb.m r11 = new io.sentry.rrweb.m
            r11.<init>()
            long r14 = r37.getTime()
            r11.f19331b = r14
            r11.f19364d = r3
            r11.f19366f = r6
            int r5 = r5.f18670b
            r11.f19370k = r5
            long r5 = r9.length()
            r11.f19365e = r5
            r5 = r44
            r11.f19372m = r5
            r11.f19369i = r12
            r11.j = r13
            r5 = 0
            r11.f19373n = r5
            r11.f19374o = r5
            r10.add(r11)
            java.util.LinkedList r5 = new java.util.LinkedList
            r5.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x02bb:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x0339
            java.lang.Object r6 = r0.next()
            io.sentry.e r6 = (io.sentry.C1198e) r6
            java.util.Date r7 = r6.a()
            long r11 = r7.getTime()
            r13 = 100
            long r11 = r11 + r13
            long r13 = r37.getTime()
            int r7 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r7 < 0) goto L_0x02bb
            java.util.Date r7 = r6.a()
            long r11 = r7.getTime()
            long r13 = r1.getTime()
            int r7 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r7 >= 0) goto L_0x02bb
            io.sentry.g1 r7 = r34.getReplayController()
            io.sentry.f1 r7 = r7.t()
            io.sentry.rrweb.b r6 = r7.l(r6)
            if (r6 == 0) goto L_0x02bb
            r10.add(r6)
            boolean r7 = r6 instanceof io.sentry.rrweb.a
            if (r7 == 0) goto L_0x0303
            r7 = r6
            io.sentry.rrweb.a r7 = (io.sentry.rrweb.a) r7
            goto L_0x0304
        L_0x0303:
            r7 = r8
        L_0x0304:
            if (r7 == 0) goto L_0x0309
            java.lang.String r7 = r7.f19324f
            goto L_0x030a
        L_0x0309:
            r7 = r8
        L_0x030a:
            java.lang.String r9 = "navigation"
            boolean r7 = kotlin.jvm.internal.k.a(r7, r9)
            if (r7 == 0) goto L_0x02bb
            io.sentry.rrweb.a r6 = (io.sentry.rrweb.a) r6
            java.util.concurrent.ConcurrentHashMap r7 = r6.f19327i
            java.lang.String r9 = "to"
            if (r7 == 0) goto L_0x0320
            java.lang.Object r7 = r7.get(r9)
            if (r7 != 0) goto L_0x0321
        L_0x0320:
            r7 = r8
        L_0x0321:
            boolean r7 = r7 instanceof java.lang.String
            if (r7 == 0) goto L_0x02bb
            java.util.concurrent.ConcurrentHashMap r6 = r6.f19327i
            kotlin.jvm.internal.k.c(r6)
            java.lang.Object r6 = r6.get(r9)
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.k.d(r6, r7)
            java.lang.String r6 = (java.lang.String) r6
            r5.add(r6)
            goto L_0x02bb
        L_0x0339:
            r6 = r46
            if (r6 == 0) goto L_0x0353
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L_0x0345
            r0 = r8
            goto L_0x034a
        L_0x0345:
            r7 = 0
            java.lang.Object r0 = r5.get(r7)
        L_0x034a:
            boolean r0 = kotlin.jvm.internal.k.a(r0, r6)
            if (r0 != 0) goto L_0x0353
            r5.addFirst(r6)
        L_0x0353:
            long r0 = r1.getTime()
            C0.b r6 = new C0.b
            r7 = 7
            r6.<init>((java.lang.Object) r4, (java.lang.Object) r10, (int) r7)
            java.util.Iterator r4 = r48.iterator()
            java.lang.String r7 = "events.iterator()"
            kotlin.jvm.internal.k.e(r4, r7)
        L_0x0366:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x037f
            java.lang.Object r7 = r4.next()
            io.sentry.rrweb.b r7 = (io.sentry.rrweb.b) r7
            long r8 = r7.f19331b
            int r11 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r11 >= 0) goto L_0x0366
            r6.invoke(r7)
            r4.remove()
            goto L_0x0366
        L_0x037f:
            if (r3 != 0) goto L_0x03f3
            io.sentry.rrweb.k r0 = new io.sentry.rrweb.k
            io.sentry.rrweb.c r1 = io.sentry.rrweb.c.Custom
            r0.<init>(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f19354d = r1
            r4 = r25
            r0.f19353c = r4
            io.sentry.protocol.r r4 = r34.getSdkVersion()
            if (r4 == 0) goto L_0x03a7
            java.lang.String r6 = r4.f19237a
            java.lang.String r7 = "nativeSdkName"
            r1.put(r7, r6)
            java.lang.String r4 = r4.f19238b
            java.lang.String r6 = "nativeSdkVersion"
            r1.put(r6, r4)
        L_0x03a7:
            io.sentry.q2 r4 = r34.getSessionReplay()
            java.lang.Double r6 = r4.f19308b
            java.lang.String r7 = "errorSampleRate"
            r1.put(r7, r6)
            java.lang.Double r6 = r4.f19307a
            java.lang.String r7 = "sessionSampleRate"
            r1.put(r7, r6)
            java.util.concurrent.CopyOnWriteArraySet r6 = r4.f19309c
            java.lang.String r7 = "android.widget.ImageView"
            boolean r7 = r6.contains(r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "maskAllImages"
            r1.put(r8, r7)
            java.lang.String r7 = "android.widget.TextView"
            boolean r7 = r6.contains(r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "maskAllText"
            r1.put(r8, r7)
            io.sentry.p2 r7 = r4.f19311e
            java.lang.String r7 = r7.serializedName()
            java.lang.String r8 = "quality"
            r1.put(r8, r7)
            java.lang.String r7 = "maskedViewClasses"
            r1.put(r7, r6)
            java.util.concurrent.CopyOnWriteArraySet r4 = r4.f19310d
            java.lang.String r6 = "unmaskedViewClasses"
            r1.put(r6, r4)
            r10.add(r0)
        L_0x03f3:
            io.sentry.i1 r0 = new io.sentry.i1
            r0.<init>()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r39)
            r0.f18986a = r1
            io.sentry.android.replay.capture.i r1 = new io.sentry.android.replay.capture.i
            r1.<init>()
            java.util.List r1 = I7.n.l0(r10, r1)
            r0.f18987b = r1
            r2.f19063w = r5
            io.sentry.android.replay.capture.k r1 = new io.sentry.android.replay.capture.k
            r1.<init>(r2, r0)
            return r1
        L_0x0411:
            throw r1     // Catch:{ all -> 0x0412 }
        L_0x0412:
            r0 = move-exception
            r2 = r0
            android.support.v4.media.session.i.i(r3, r1)
            throw r2
        L_0x0418:
            r2 = r0
            goto L_0x041d
        L_0x041a:
            r0 = move-exception
            r1 = r12
            goto L_0x0418
        L_0x041d:
            throw r2     // Catch:{ all -> 0x041e }
        L_0x041e:
            r0 = move-exception
            r3 = r0
            android.support.v4.media.session.i.i(r1, r2)
            throw r3
        L_0x0424:
            io.sentry.android.replay.capture.l r0 = io.sentry.android.replay.capture.l.f18713a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.capture.j.a(io.sentry.t1, io.sentry.m2, long, java.util.Date, io.sentry.protocol.t, int, int, int, io.sentry.n2, io.sentry.android.replay.i, int, int, java.lang.String, java.util.List, java.util.Deque):io.sentry.android.replay.capture.m");
    }
}
