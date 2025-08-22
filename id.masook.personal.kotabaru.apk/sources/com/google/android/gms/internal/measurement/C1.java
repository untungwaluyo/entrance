package com.google.android.gms.internal.measurement;

import android.app.job.JobInfo;
import android.net.Uri;
import java.util.concurrent.CompletableFuture;

public abstract /* synthetic */ class C1 {
    public static /* synthetic */ JobInfo.TriggerContentUri c(Uri uri, int i6) {
        return new JobInfo.TriggerContentUri(uri, i6);
    }

    public static /* bridge */ /* synthetic */ CompletableFuture n(Object obj) {
        return (CompletableFuture) obj;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(MethodInlineVisitor.java:57)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(MethodInlineVisitor.java:47)
        */
    public static /* synthetic */ void o() {
        /*
            android.app.job.JobInfo$TriggerContentUri r0 = new android.app.job.JobInfo$TriggerContentUri
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C1.o():void");
    }
}
