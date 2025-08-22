package io.sentry.android.replay.video;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

public abstract /* synthetic */ class c {
    public static /* synthetic */ WebMessage h(WebMessagePort[] webMessagePortArr) {
        return new WebMessage("clarityNativePort", webMessagePortArr);
    }

    public static /* bridge */ /* synthetic */ WebMessagePort i(Object obj) {
        return (WebMessagePort) obj;
    }

    public static /* bridge */ /* synthetic */ ThemedSpinnerAdapter j(SpinnerAdapter spinnerAdapter) {
        return (ThemedSpinnerAdapter) spinnerAdapter;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(MethodInlineVisitor.java:57)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(MethodInlineVisitor.java:47)
        */
    public static /* synthetic */ void l() {
        /*
            android.webkit.WebMessage r0 = new android.webkit.WebMessage
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.video.c.l():void");
    }

    public static /* bridge */ /* synthetic */ boolean y(SpinnerAdapter spinnerAdapter) {
        return spinnerAdapter instanceof ThemedSpinnerAdapter;
    }
}
