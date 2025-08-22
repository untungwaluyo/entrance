package f1;

import I0.Y;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import c1.G;
import java.util.Objects;

public final class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16136a;

    /* renamed from: b  reason: collision with root package name */
    public final h f16137b;

    public /* synthetic */ g(h hVar, int i6) {
        this.f16136a = i6;
        this.f16137b = hVar;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:12|13|14) */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r2 = c1.G.b();
        r3 = f1.h.f16138k;
        r2.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0096, code lost:
        r2 = c1.G.b();
        r1.toString();
        r2.getClass();
        r1.release();
        r1 = r6.f16137b;
        r2 = (H2.m) r1.f16140b.f2686e;
        r3 = new f1.g(r1, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00b1, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00b2, code lost:
        r3 = c1.G.b();
        r4 = f1.h.f16138k;
        r1.toString();
        r3.getClass();
        r1.release();
        r1 = r6.f16137b;
        ((H2.m) r1.f16140b.f2686e).execute(new f1.g(r1, 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00d1, code lost:
        throw r2;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x008d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a() {
        /*
            r6 = this;
            r0 = 1
            f1.h r1 = r6.f16137b
            java.util.ArrayList r1 = r1.f16145g
            monitor-enter(r1)
            f1.h r2 = r6.f16137b     // Catch:{ all -> 0x00d3 }
            java.util.ArrayList r3 = r2.f16145g     // Catch:{ all -> 0x00d3 }
            r4 = 0
            java.lang.Object r3 = r3.get(r4)     // Catch:{ all -> 0x00d3 }
            android.content.Intent r3 = (android.content.Intent) r3     // Catch:{ all -> 0x00d3 }
            r2.f16146h = r3     // Catch:{ all -> 0x00d3 }
            monitor-exit(r1)     // Catch:{ all -> 0x00d3 }
            f1.h r1 = r6.f16137b
            android.content.Intent r1 = r1.f16146h
            if (r1 == 0) goto L_0x00d2
            java.lang.String r1 = r1.getAction()
            f1.h r2 = r6.f16137b
            android.content.Intent r2 = r2.f16146h
            java.lang.String r3 = "KEY_START_ID"
            int r2 = r2.getIntExtra(r3, r4)
            c1.G r3 = c1.G.b()
            int r4 = f1.h.f16138k
            f1.h r4 = r6.f16137b
            android.content.Intent r4 = r4.f16146h
            java.util.Objects.toString(r4)
            r3.getClass()
            f1.h r3 = r6.f16137b
            android.content.Context r3 = r3.f16139a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = " ("
            r4.append(r1)
            r4.append(r2)
            java.lang.String r1 = ")"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            android.os.PowerManager$WakeLock r1 = m1.j.a(r3, r1)
            c1.G r3 = c1.G.b()     // Catch:{ all -> 0x008d }
            r1.toString()     // Catch:{ all -> 0x008d }
            r3.getClass()     // Catch:{ all -> 0x008d }
            r1.acquire()     // Catch:{ all -> 0x008d }
            f1.h r3 = r6.f16137b     // Catch:{ all -> 0x008d }
            f1.b r4 = r3.f16144f     // Catch:{ all -> 0x008d }
            android.content.Intent r5 = r3.f16146h     // Catch:{ all -> 0x008d }
            r4.c(r5, r2, r3)     // Catch:{ all -> 0x008d }
            c1.G r2 = c1.G.b()
            r1.toString()
            r2.getClass()
            r1.release()
            f1.h r1 = r6.f16137b
            I4.w r2 = r1.f16140b
            java.lang.Object r2 = r2.f2686e
            H2.m r2 = (H2.m) r2
            f1.g r3 = new f1.g
            r3.<init>(r1, r0)
        L_0x0089:
            r2.execute(r3)
            goto L_0x00d2
        L_0x008d:
            c1.G r2 = c1.G.b()     // Catch:{ all -> 0x00b1 }
            int r3 = f1.h.f16138k     // Catch:{ all -> 0x00b1 }
            r2.getClass()     // Catch:{ all -> 0x00b1 }
            c1.G r2 = c1.G.b()
            r1.toString()
            r2.getClass()
            r1.release()
            f1.h r1 = r6.f16137b
            I4.w r2 = r1.f16140b
            java.lang.Object r2 = r2.f2686e
            H2.m r2 = (H2.m) r2
            f1.g r3 = new f1.g
            r3.<init>(r1, r0)
            goto L_0x0089
        L_0x00b1:
            r2 = move-exception
            c1.G r3 = c1.G.b()
            int r4 = f1.h.f16138k
            r1.toString()
            r3.getClass()
            r1.release()
            f1.h r1 = r6.f16137b
            I4.w r3 = r1.f16140b
            java.lang.Object r3 = r3.f2686e
            H2.m r3 = (H2.m) r3
            f1.g r4 = new f1.g
            r4.<init>(r1, r0)
            r3.execute(r4)
            throw r2
        L_0x00d2:
            return
        L_0x00d3:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00d3 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.g.a():void");
    }

    public final void run() {
        switch (this.f16136a) {
            case 0:
                a();
                return;
            default:
                h hVar = this.f16137b;
                hVar.getClass();
                G.b().getClass();
                h.c();
                synchronized (hVar.f16145g) {
                    try {
                        if (hVar.f16146h != null) {
                            G b9 = G.b();
                            Objects.toString(hVar.f16146h);
                            b9.getClass();
                            if (((Intent) hVar.f16145g.remove(0)).equals(hVar.f16146h)) {
                                hVar.f16146h = null;
                            } else {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                        }
                        Y y8 = (Y) hVar.f16140b.f2683b;
                        if (!hVar.f16144f.b() && hVar.f16145g.isEmpty() && !y8.c()) {
                            G.b().getClass();
                            SystemAlarmService systemAlarmService = hVar.f16147i;
                            if (systemAlarmService != null) {
                                systemAlarmService.b();
                            }
                        } else if (!hVar.f16145g.isEmpty()) {
                            hVar.e();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
