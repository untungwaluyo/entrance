package com.microsoft.clarity.models.repositories;

import V7.a;
import kotlin.jvm.internal.l;

public final class ImageRepositoryAsset$content$2 extends l implements a {
    final /* synthetic */ String $repositoryPath;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImageRepositoryAsset$content$2(String str) {
        super(0);
        this.$repositoryPath = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0020, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001c, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001d, code lost:
        w.C1807a.d(r1, r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] invoke() {
        /*
            r3 = this;
            java.lang.String r0 = r3.$repositoryPath
            java.lang.String r1 = "path"
            kotlin.jvm.internal.k.f(r0, r1)
            java.io.FileInputStream r1 = new java.io.FileInputStream
            java.io.File r2 = new java.io.File
            r2.<init>(r0)
            r1.<init>(r2)
            byte[] r0 = v7.C1806a.k(r1)     // Catch:{ all -> 0x001a }
            r2 = 0
            w.C1807a.d(r1, r2)
            return r0
        L_0x001a:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x001c }
        L_0x001c:
            r2 = move-exception
            w.C1807a.d(r1, r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.models.repositories.ImageRepositoryAsset$content$2.invoke():byte[]");
    }
}
