package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.Typeface;

public final class FaceTecIDScanCustomization {

    /* renamed from: a  reason: collision with root package name */
    public static int f9378a;

    /* renamed from: d  reason: collision with root package name */
    public static int f9379d;
    public int activeTorchButtonImage = 0;
    public int additionalReviewScreenAnimation = 0;
    public double additionalReviewScreenAnimationDisplayTime = 2.0d;
    public int additionalReviewScreenBackgroundColors = -1;
    public int additionalReviewScreenForegroundColor = Color.parseColor("#417FB2");
    public int additionalReviewScreenImage = 0;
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
    public int captureFrameCornerRadius = -1;
    public int captureFrameStrokeColor = Color.parseColor("#417FB2");
    public int captureFrameStrokeWidth = -1;
    public int captureScreenBackgroundColor = -1;
    public Typeface captureScreenFocusMessageFont = null;
    public int captureScreenFocusMessageTextColor = Color.parseColor("#333333");
    public int captureScreenForegroundColor = -1;
    public int captureScreenTextBackgroundBorderColor = 0;
    public int captureScreenTextBackgroundBorderWidth = 0;
    public int captureScreenTextBackgroundColor = Color.parseColor("#417FB2");
    public int captureScreenTextBackgroundCornerRadius = -1;
    public int customNFCCardScanningAnimation = 0;
    public int customNFCCardStartingAnimation = 0;
    public int customNFCScanningAnimation = 0;
    public int customNFCSkipOrErrorAnimation = 0;
    public int customNFCStartingAnimation = 0;
    public boolean disableAdditionalReviewScreen = false;
    public boolean disableIDFeedbackScreen = false;
    public int faceMatchToIDBrandingImage = 0;
    public Typeface headerFont = null;
    public double idFeedbackScreenAnimationDisplayTime = 2.0d;
    public int idFeedbackScreenBackgroundColors = -1;
    public int idFeedbackScreenFlipIDBackImage = 0;
    public int idFeedbackScreenFlipIDFrontImage = 0;
    public int idFeedbackScreenFlipIDToBackAnimation = 0;
    public int idFeedbackScreenForegroundColor = Color.parseColor("#417FB2");
    public int inactiveTorchButtonImage = 0;
    public double nfcScreenAnimationDisplayTime = 2.0d;
    public int reviewScreenBackgroundColors = -1;
    public int reviewScreenForegroundColor = -1;
    public int reviewScreenTextBackgroundBorderColor = 0;
    public int reviewScreenTextBackgroundBorderWidth = 0;
    public int reviewScreenTextBackgroundColor = Color.parseColor("#417FB2");
    public int reviewScreenTextBackgroundCornerRadius = -1;
    public int selectionScreenBackgroundColors = -1;
    public int selectionScreenDocumentImage = 0;
    public int selectionScreenForegroundColor = Color.parseColor("#417FB2");
    public boolean showFaceMatchToIDBrandingImage = false;
    public boolean showSelectionScreenDocumentImage = true;
    public int standaloneIDScanWatermark = 0;
    public Typeface subtextFont = null;

    public static int c() {
        int i6 = f9379d;
        int i9 = i6 % 5552721;
        f9379d = i6 + 1;
        if (i9 != 0) {
            return f9378a;
        }
        int id2 = (int) Thread.currentThread().getId();
        f9378a = id2;
        return id2;
    }
}
