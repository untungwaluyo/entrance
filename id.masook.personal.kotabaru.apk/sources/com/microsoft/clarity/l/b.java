package com.microsoft.clarity.l;

import android.app.Activity;

public interface b extends a {
    void onActivityDestroyed(Activity activity);

    void onActivityPaused(Activity activity);

    void onActivityResumed(Activity activity);
}
