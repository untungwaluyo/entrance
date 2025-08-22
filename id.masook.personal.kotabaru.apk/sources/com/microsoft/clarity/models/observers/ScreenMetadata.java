package com.microsoft.clarity.models.observers;

import A1.c;
import android.app.Activity;
import android.support.v4.media.session.h;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class ScreenMetadata {
    public static final Companion Companion = new Companion((e) null);
    private final int activityHashCode;
    private final String activityName;
    private final String name;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public static /* synthetic */ ScreenMetadata create$default(Companion companion, Activity activity, String str, int i6, Object obj) {
            if ((i6 & 2) != 0) {
                str = null;
            }
            return companion.create(activity, str);
        }

        public final ScreenMetadata create(Activity activity, String str) {
            k.f(activity, "activity");
            if (str == null) {
                str = activity.getClass().getSimpleName();
            }
            return new ScreenMetadata(str, activity.getClass().getSimpleName(), activity.hashCode());
        }

        private Companion() {
        }
    }

    public ScreenMetadata(String str, String str2, int i6) {
        k.f(str, "name");
        k.f(str2, "activityName");
        this.name = str;
        this.activityName = str2;
        this.activityHashCode = i6;
    }

    public static /* synthetic */ ScreenMetadata copy$default(ScreenMetadata screenMetadata, String str, String str2, int i6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = screenMetadata.name;
        }
        if ((i9 & 2) != 0) {
            str2 = screenMetadata.activityName;
        }
        if ((i9 & 4) != 0) {
            i6 = screenMetadata.activityHashCode;
        }
        return screenMetadata.copy(str, str2, i6);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.activityName;
    }

    public final int component3() {
        return this.activityHashCode;
    }

    public final ScreenMetadata copy(String str, String str2, int i6) {
        k.f(str, "name");
        k.f(str2, "activityName");
        return new ScreenMetadata(str, str2, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenMetadata)) {
            return false;
        }
        ScreenMetadata screenMetadata = (ScreenMetadata) obj;
        return k.a(this.name, screenMetadata.name) && k.a(this.activityName, screenMetadata.activityName) && this.activityHashCode == screenMetadata.activityHashCode;
    }

    public final int getActivityHashCode() {
        return this.activityHashCode;
    }

    public final String getActivityName() {
        return this.activityName;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.activityHashCode + c.d(this.activityName, this.name.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("(name: ");
        sb.append(this.name);
        sb.append(", activity name: ");
        sb.append(this.activityName);
        sb.append(", activity hash code: ");
        return h.o(sb, this.activityHashCode, ')');
    }
}
