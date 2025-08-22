package com.facebook.stetho.common.android;

import A1.c;
import android.content.res.Resources;
import com.facebook.stetho.common.LogUtil;

public class ResourcesUtil {
    private ResourcesUtil() {
    }

    private static String getFallbackIdString(int i6) {
        return "#" + Integer.toHexString(i6);
    }

    public static String getIdString(Resources resources, int i6) {
        String str;
        String str2;
        if (resources == null) {
            return getFallbackIdString(i6);
        }
        if (getResourcePackageId(i6) != 127) {
            str2 = resources.getResourcePackageName(i6);
            str = ":";
        } else {
            str2 = "";
            str = str2;
        }
        String resourceTypeName = resources.getResourceTypeName(i6);
        String resourceEntryName = resources.getResourceEntryName(i6);
        int length = str.length() + str2.length() + 1;
        StringBuilder sb = new StringBuilder(resourceEntryName.length() + resourceTypeName.length() + length + 1);
        c.p(sb, "@", str2, str, resourceTypeName);
        return c.n(sb, "/", resourceEntryName);
    }

    public static String getIdStringQuietly(Object obj, Resources resources, int i6) {
        try {
            return getIdString(resources, i6);
        } catch (Resources.NotFoundException unused) {
            String fallbackIdString = getFallbackIdString(i6);
            LogUtil.w("Unknown identifier encountered on " + obj + ": " + fallbackIdString);
            return fallbackIdString;
        }
    }

    private static int getResourcePackageId(int i6) {
        return (i6 >>> 24) & 255;
    }
}
