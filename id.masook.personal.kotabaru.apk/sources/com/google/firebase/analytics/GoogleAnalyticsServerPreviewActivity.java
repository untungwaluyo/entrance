package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C0573l0;
import com.google.android.gms.internal.measurement.Y;

public class GoogleAnalyticsServerPreviewActivity extends Activity {
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0573l0 c9 = C0573l0.c(this, (Bundle) null);
        Intent intent = getIntent();
        c9.getClass();
        c9.a(new Y(c9, intent, 3));
        finish();
    }
}
