package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.Typeface;

public final class FaceTecGuidanceCustomization {

    /* renamed from: d  reason: collision with root package name */
    public static int f9376d;

    /* renamed from: e  reason: collision with root package name */
    public static int f9377e;
    public int backgroundColors = -1;
    public int buttonBackgroundDisabledColor = Color.parseColor("#66417FB2");
    public int buttonBackgroundHighlightColor = Color.parseColor("#396E99");
    public int buttonBackgroundNormalColor = Color.parseColor("#417FB2");
    public int buttonBorderColor = 0;
    public int buttonBorderWidth = -1;
    public int buttonCornerRadius = -1;
    public Typeface buttonFont = null;
    public int buttonTextDisabledColor = -1;
    public int buttonTextHighlightColor = -1;
    public int buttonTextNormalColor = -1;
    public int cameraPermissionsScreenImage = 0;
    public boolean enableRetryScreenSlideshowShuffle = true;
    public int foregroundColor = Color.parseColor("#417FB2");
    public Typeface headerFont = null;
    public String readyScreenHeaderAttributedString = "";
    public Typeface readyScreenHeaderFont = null;
    public int readyScreenHeaderTextColor = 0;
    public int readyScreenOvalFillColor = Color.parseColor("#00FFFFFF");
    public String readyScreenSubtextAttributedString = "";
    public Typeface readyScreenSubtextFont = null;
    public int readyScreenSubtextTextColor = 0;
    public int readyScreenTextBackgroundColor = -1;
    public int readyScreenTextBackgroundCornerRadius = -1;
    public String retryScreenHeaderAttributedString = "";
    public Typeface retryScreenHeaderFont = null;
    public int retryScreenHeaderTextColor = 0;
    public int retryScreenIdealImage = 0;
    public int retryScreenImageBorderColor = Color.parseColor("#417FB2");
    public int retryScreenImageBorderWidth = -1;
    public int retryScreenImageCornerRadius = -1;
    public int retryScreenOvalStrokeColor = -1;
    public int[] retryScreenSlideshowImages = new int[0];
    public int retryScreenSlideshowInterval = 1500;
    public String retryScreenSubtextAttributedString = "";
    public Typeface retryScreenSubtextFont = null;
    public int retryScreenSubtextTextColor = 0;
    public Typeface subtextFont = null;

    public static int c() {
        int i6 = f9377e;
        int i9 = i6 % 9659123;
        f9377e = i6 + 1;
        if (i9 != 0) {
            return f9376d;
        }
        int priority = Thread.currentThread().getPriority();
        f9376d = priority;
        return priority;
    }
}
