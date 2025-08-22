package com.google.firebase.analytics.ktx;

import V3.b;
import androidx.datastore.preferences.protobuf.i0;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

public final class FirebaseAnalyticsLegacyRegistrar implements ComponentRegistrar {
    public final List getComponents() {
        return b.F(i0.b("fire-analytics-ktx", "22.5.0"));
    }
}
