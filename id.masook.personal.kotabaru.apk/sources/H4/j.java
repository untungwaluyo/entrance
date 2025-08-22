package h4;

import D8.a;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import n4.C1444b;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final a f16953a;

    /* renamed from: b  reason: collision with root package name */
    public final i f16954b;

    public j(a aVar, C1444b bVar) {
        this.f16953a = aVar;
        this.f16954b = new i(bVar);
    }

    public final String a(String str) {
        String str2;
        i iVar = this.f16954b;
        synchronized (iVar) {
            if (Objects.equals(iVar.f16951b, str)) {
                str2 = iVar.f16952c;
            } else {
                C1444b bVar = iVar.f16950a;
                h hVar = i.f16948d;
                File file = new File((File) bVar.f20838d, str);
                file.mkdirs();
                List e9 = C1444b.e(file.listFiles(hVar));
                if (e9.isEmpty()) {
                    str2 = null;
                } else {
                    str2 = ((File) Collections.min(e9, i.f16949e)).getName().substring(4);
                }
            }
        }
        return str2;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:5|(2:8|9)|10|11) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0020 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.String r5) {
        /*
            r4 = this;
            h4.i r0 = r4.f16954b
            monitor-enter(r0)
            java.lang.String r1 = r0.f16951b     // Catch:{ all -> 0x0023 }
            boolean r1 = java.util.Objects.equals(r1, r5)     // Catch:{ all -> 0x0023 }
            if (r1 != 0) goto L_0x0025
            n4.b r1 = r0.f16950a     // Catch:{ all -> 0x0023 }
            java.lang.String r2 = r0.f16952c     // Catch:{ all -> 0x0023 }
            java.lang.String r3 = "aqs."
            if (r5 == 0) goto L_0x0020
            if (r2 == 0) goto L_0x0020
            java.lang.String r2 = r3.concat(r2)     // Catch:{ IOException -> 0x0020 }
            java.io.File r1 = r1.b(r5, r2)     // Catch:{ IOException -> 0x0020 }
            r1.createNewFile()     // Catch:{ IOException -> 0x0020 }
        L_0x0020:
            r0.f16951b = r5     // Catch:{ all -> 0x0023 }
            goto L_0x0025
        L_0x0023:
            r5 = move-exception
            goto L_0x0027
        L_0x0025:
            monitor-exit(r0)
            return
        L_0x0027:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.j.b(java.lang.String):void");
    }
}
