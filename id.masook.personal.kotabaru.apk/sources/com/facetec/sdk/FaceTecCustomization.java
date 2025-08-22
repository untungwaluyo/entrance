package com.facetec.sdk;

import android.os.Build;
import java.util.HashMap;
import java.util.Map;

public final class FaceTecCustomization {
    public static int activityThemeId;
    public static String overrideResultScreenSuccessMessage;

    /* renamed from: q  reason: collision with root package name */
    static HashMap<ct, String> f9351q;

    /* renamed from: t  reason: collision with root package name */
    static HashMap<dp, String> f9352t;

    /* renamed from: a  reason: collision with root package name */
    boolean f9353a;

    /* renamed from: b  reason: collision with root package name */
    boolean f9354b;

    /* renamed from: c  reason: collision with root package name */
    boolean f9355c;

    /* renamed from: d  reason: collision with root package name */
    boolean f9356d;

    /* renamed from: e  reason: collision with root package name */
    boolean f9357e;
    public int exitAnimationSuccessResourceID;
    public int exitAnimationUnsuccessResourceID;

    /* renamed from: f  reason: collision with root package name */
    FaceTecOverlayCustomization f9358f;

    /* renamed from: g  reason: collision with root package name */
    FaceTecIDScanCustomization f9359g;

    /* renamed from: h  reason: collision with root package name */
    FaceTecOCRConfirmationCustomization f9360h;

    /* renamed from: i  reason: collision with root package name */
    FaceTecResultScreenCustomization f9361i;
    FaceTecGuidanceCustomization j;

    /* renamed from: k  reason: collision with root package name */
    FaceTecCancelButtonCustomization f9362k;

    /* renamed from: l  reason: collision with root package name */
    FaceTecFeedbackCustomization f9363l;

    /* renamed from: m  reason: collision with root package name */
    FaceTecOvalCustomization f9364m;

    /* renamed from: n  reason: collision with root package name */
    FaceTecInitialLoadingAnimationCustomization f9365n;

    /* renamed from: o  reason: collision with root package name */
    FaceTecFrameCustomization f9366o;

    /* renamed from: p  reason: collision with root package name */
    FaceTecExitAnimationStyle f9367p;

    /* renamed from: r  reason: collision with root package name */
    FaceTecExitAnimationStyle f9368r;

    /* renamed from: s  reason: collision with root package name */
    Map<String, String> f9369s;
    public FaceTecSecurityWatermarkImage securityWatermarkImage;
    public FaceTecVocalGuidanceCustomization vocalGuidanceCustomization;

    public FaceTecCustomization(Map<String, String> map) {
        this.f9354b = true;
        this.f9353a = false;
        this.f9355c = false;
        this.f9356d = false;
        this.f9357e = false;
        this.f9366o = new FaceTecFrameCustomization();
        this.f9363l = new FaceTecFeedbackCustomization();
        this.f9364m = new FaceTecOvalCustomization();
        this.f9362k = new FaceTecCancelButtonCustomization();
        this.j = new FaceTecGuidanceCustomization();
        this.f9361i = new FaceTecResultScreenCustomization();
        this.f9358f = new FaceTecOverlayCustomization();
        this.f9359g = new FaceTecIDScanCustomization();
        this.f9360h = new FaceTecOCRConfirmationCustomization();
        this.f9365n = new FaceTecInitialLoadingAnimationCustomization();
        this.f9368r = Build.VERSION.SDK_INT >= 23 ? FaceTecExitAnimationStyle.RIPPLE_OUT : FaceTecExitAnimationStyle.NONE;
        this.f9367p = FaceTecExitAnimationStyle.NONE;
        this.exitAnimationUnsuccessResourceID = -1;
        this.exitAnimationSuccessResourceID = -1;
        this.f9369s = map;
        this.securityWatermarkImage = FaceTecSecurityWatermarkImage.FACETEC_ZOOM;
        this.vocalGuidanceCustomization = new FaceTecVocalGuidanceCustomization();
    }

    public static void setIDScanResultScreenMessageOverrides(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        HashMap<ct, String> hashMap = new HashMap<>();
        f9351q = hashMap;
        String str16 = str11;
        hashMap.put(ct.IDSCAN_RETRY_FACE_DID_NOT_MATCH, str11);
        String str17 = str12;
        f9351q.put(ct.IDSCAN_RETRY_ID_NOT_FULLY_VISIBLE, str12);
        String str18 = str13;
        f9351q.put(ct.IDSCAN_RETRY_OCR_RESULTS_NOT_GOOD_ENOUGH, str13);
        f9351q.put(ct.IDSCAN_RETRY_ID_TYPE_NOT_SUPPORTED, str14);
        f9351q.put(ct.IDSCAN_SKIP_OR_ERROR_NFC, str15);
        String str19 = str;
        f9351q.put(ct.IDSCAN_SUCCESS_FRONT_SIDE, str);
        String str20 = str2;
        f9351q.put(ct.IDSCAN_SUCCESS_FRONT_SIDE_BACK_NEXT, str2);
        String str21 = str3;
        f9351q.put(ct.IDSCAN_SUCCESS_FRONT_SIDE_NFC_NEXT, str3);
        String str22 = str4;
        f9351q.put(ct.IDSCAN_SUCCESS_BACK_SIDE, str4);
        String str23 = str5;
        f9351q.put(ct.IDSCAN_SUCCESS_BACK_SIDE_NFC_NEXT, str5);
        String str24 = str6;
        f9351q.put(ct.IDSCAN_SUCCESS_PASSPORT, str6);
        String str25 = str7;
        f9351q.put(ct.IDSCAN_SUCCESS_PASSPORT_NFC_NEXT, str7);
        String str26 = str8;
        f9351q.put(ct.IDSCAN_SUCCESS_USER_CONFIRMATION, str8);
        String str27 = str9;
        f9351q.put(ct.IDSCAN_SUCCESS_NFC, str9);
        String str28 = str10;
        f9351q.put(ct.IDSCAN_SUCCESS_ADDITIONAL_REVIEW, str10);
    }

    public static void setIDScanUploadMessageOverrides(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20) {
        HashMap<dp, String> hashMap = new HashMap<>();
        f9352t = hashMap;
        String str21 = str;
        hashMap.put(dp.IDSCAN_FRONT_SIDE_UPLOAD_STARTED, str);
        String str22 = str2;
        f9352t.put(dp.IDSCAN_FRONT_SIDE_STILL_UPLOADING, str2);
        String str23 = str3;
        f9352t.put(dp.IDSCAN_FRONT_SIDE_UPLOAD_COMPLETE_AWAITING_RESPONSE, str3);
        String str24 = str4;
        f9352t.put(dp.IDSCAN_FRONT_SIDE_UPLOAD_COMPLETE_AWAITING_PROCESSING, str4);
        String str25 = str5;
        f9352t.put(dp.IDSCAN_BACK_SIDE_UPLOAD_STARTED, str5);
        String str26 = str6;
        f9352t.put(dp.IDSCAN_BACK_SIDE_STILL_UPLOADING, str6);
        String str27 = str7;
        f9352t.put(dp.IDSCAN_BACK_SIDE_UPLOAD_COMPLETE_AWAITING_RESPONSE, str7);
        String str28 = str8;
        f9352t.put(dp.IDSCAN_BACK_SIDE_UPLOAD_COMPLETE_AWAITING_PROCESSING, str8);
        String str29 = str9;
        f9352t.put(dp.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_STARTED, str9);
        String str30 = str10;
        f9352t.put(dp.IDSCAN_USER_CONFIRMED_INFO_STILL_UPLOADING, str10);
        String str31 = str11;
        f9352t.put(dp.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_COMPLETE_AWAITING_RESPONSE, str11);
        String str32 = str12;
        f9352t.put(dp.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_COMPLETE_AWAITING_PROCESSING, str12);
        String str33 = str13;
        f9352t.put(dp.NFC_UPLOAD_STARTED, str13);
        f9352t.put(dp.NFC_STILL_UPLOADING, str14);
        f9352t.put(dp.NFC_UPLOAD_COMPLETE_AWAITING_RESPONSE, str15);
        f9352t.put(dp.NFC_UPLOAD_COMPLETE_AWAITING_PROCESSING, str16);
        f9352t.put(dp.SKIPPED_NFC_UPLOAD_STARTED, str17);
        f9352t.put(dp.SKIPPED_NFC_STILL_UPLOADING, str18);
        f9352t.put(dp.SKIPPED_NFC_UPLOAD_COMPLETE_AWAITING_RESPONSE, str19);
        f9352t.put(dp.SKIPPED_NFC_UPLOAD_COMPLETE_AWAITING_PROCESSING, str20);
    }

    public final FaceTecCancelButtonCustomization getCancelButtonCustomization() {
        return this.f9362k;
    }

    public final FaceTecExitAnimationStyle getExitAnimationSuccessCustom() {
        return this.f9368r;
    }

    public final FaceTecExitAnimationStyle getExitAnimationUnsuccessCustom() {
        return this.f9367p;
    }

    public final FaceTecFeedbackCustomization getFeedbackCustomization() {
        return this.f9363l;
    }

    public final FaceTecFrameCustomization getFrameCustomization() {
        return this.f9366o;
    }

    public final FaceTecGuidanceCustomization getGuidanceCustomization() {
        return this.j;
    }

    public final FaceTecIDScanCustomization getIdScanCustomization() {
        return this.f9359g;
    }

    public final FaceTecInitialLoadingAnimationCustomization getInitialLoadingAnimationCustomization() {
        return this.f9365n;
    }

    public final FaceTecOCRConfirmationCustomization getOcrConfirmationCustomization() {
        return this.f9360h;
    }

    public final FaceTecOvalCustomization getOvalCustomization() {
        return this.f9364m;
    }

    public final FaceTecOverlayCustomization getOverlayCustomization() {
        return this.f9358f;
    }

    public final FaceTecResultScreenCustomization getResultScreenCustomization() {
        return this.f9361i;
    }

    public final void setCancelButtonCustomization(FaceTecCancelButtonCustomization faceTecCancelButtonCustomization) {
        if (faceTecCancelButtonCustomization == null) {
            faceTecCancelButtonCustomization = new FaceTecCancelButtonCustomization();
        }
        this.f9362k = faceTecCancelButtonCustomization;
    }

    public final void setExitAnimationSuccessCustom(FaceTecExitAnimationStyle faceTecExitAnimationStyle) {
        if (faceTecExitAnimationStyle == null) {
            faceTecExitAnimationStyle = FaceTecExitAnimationStyle.CIRCLE_FADE;
        }
        this.f9368r = faceTecExitAnimationStyle;
        if (faceTecExitAnimationStyle == FaceTecExitAnimationStyle.CIRCLE_FADE && Build.VERSION.SDK_INT < 23) {
            this.f9368r = FaceTecExitAnimationStyle.NONE;
        }
    }

    public final void setExitAnimationUnsuccessCustom(FaceTecExitAnimationStyle faceTecExitAnimationStyle) {
        if (faceTecExitAnimationStyle == null) {
            faceTecExitAnimationStyle = FaceTecExitAnimationStyle.CIRCLE_FADE;
        }
        this.f9367p = faceTecExitAnimationStyle;
        if (faceTecExitAnimationStyle == FaceTecExitAnimationStyle.CIRCLE_FADE && Build.VERSION.SDK_INT < 23) {
            this.f9367p = FaceTecExitAnimationStyle.NONE;
        }
    }

    public final void setFeedbackCustomization(FaceTecFeedbackCustomization faceTecFeedbackCustomization) {
        if (faceTecFeedbackCustomization == null) {
            faceTecFeedbackCustomization = new FaceTecFeedbackCustomization();
        }
        this.f9363l = faceTecFeedbackCustomization;
    }

    public final void setFrameCustomization(FaceTecFrameCustomization faceTecFrameCustomization) {
        if (faceTecFrameCustomization == null) {
            faceTecFrameCustomization = new FaceTecFrameCustomization();
        }
        this.f9366o = faceTecFrameCustomization;
    }

    public final void setGuidanceCustomization(FaceTecGuidanceCustomization faceTecGuidanceCustomization) {
        if (faceTecGuidanceCustomization == null) {
            faceTecGuidanceCustomization = new FaceTecGuidanceCustomization();
        }
        this.j = faceTecGuidanceCustomization;
    }

    public final void setIdScanCustomization(FaceTecIDScanCustomization faceTecIDScanCustomization) {
        if (faceTecIDScanCustomization == null) {
            faceTecIDScanCustomization = new FaceTecIDScanCustomization();
        }
        this.f9359g = faceTecIDScanCustomization;
    }

    public final void setInitialLoadingAnimationCustomization(FaceTecInitialLoadingAnimationCustomization faceTecInitialLoadingAnimationCustomization) {
        if (faceTecInitialLoadingAnimationCustomization == null) {
            faceTecInitialLoadingAnimationCustomization = new FaceTecInitialLoadingAnimationCustomization();
        }
        this.f9365n = faceTecInitialLoadingAnimationCustomization;
    }

    public final void setOcrConfirmationCustomization(FaceTecOCRConfirmationCustomization faceTecOCRConfirmationCustomization) {
        if (faceTecOCRConfirmationCustomization == null) {
            faceTecOCRConfirmationCustomization = new FaceTecOCRConfirmationCustomization();
        }
        this.f9360h = faceTecOCRConfirmationCustomization;
    }

    public final void setOvalCustomization(FaceTecOvalCustomization faceTecOvalCustomization) {
        if (faceTecOvalCustomization == null) {
            faceTecOvalCustomization = new FaceTecOvalCustomization();
        }
        this.f9364m = faceTecOvalCustomization;
    }

    public final void setOverlayCustomization(FaceTecOverlayCustomization faceTecOverlayCustomization) {
        if (faceTecOverlayCustomization == null) {
            faceTecOverlayCustomization = new FaceTecOverlayCustomization();
        }
        this.f9358f = faceTecOverlayCustomization;
    }

    public final void setResultScreenCustomization(FaceTecResultScreenCustomization faceTecResultScreenCustomization) {
        if (faceTecResultScreenCustomization == null) {
            faceTecResultScreenCustomization = new FaceTecResultScreenCustomization();
        }
        this.f9361i = faceTecResultScreenCustomization;
    }

    @Deprecated
    public static void setIDScanResultScreenMessageOverrides(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        aw.c("FaceTec SDK Deprecated Method Warning:  The setIDScanResultScreenMessageOverrides function with these arguments is deprecated, please use the updated overload in order to customize all available strings.");
        HashMap<ct, String> hashMap = new HashMap<>();
        f9351q = hashMap;
        hashMap.put(ct.IDSCAN_RETRY_FACE_DID_NOT_MATCH, str10);
        f9351q.put(ct.IDSCAN_RETRY_ID_NOT_FULLY_VISIBLE, str11);
        f9351q.put(ct.IDSCAN_RETRY_OCR_RESULTS_NOT_GOOD_ENOUGH, str12);
        f9351q.put(ct.IDSCAN_RETRY_ID_TYPE_NOT_SUPPORTED, str13);
        f9351q.put(ct.IDSCAN_SKIP_OR_ERROR_NFC, str14);
        f9351q.put(ct.IDSCAN_SUCCESS_FRONT_SIDE, str);
        f9351q.put(ct.IDSCAN_SUCCESS_FRONT_SIDE_BACK_NEXT, str2);
        f9351q.put(ct.IDSCAN_SUCCESS_FRONT_SIDE_NFC_NEXT, str3);
        f9351q.put(ct.IDSCAN_SUCCESS_BACK_SIDE, str4);
        f9351q.put(ct.IDSCAN_SUCCESS_BACK_SIDE_NFC_NEXT, str5);
        f9351q.put(ct.IDSCAN_SUCCESS_PASSPORT, str6);
        f9351q.put(ct.IDSCAN_SUCCESS_PASSPORT_NFC_NEXT, str7);
        f9351q.put(ct.IDSCAN_SUCCESS_USER_CONFIRMATION, str8);
        f9351q.put(ct.IDSCAN_SUCCESS_NFC, str9);
    }

    public FaceTecCustomization() {
        this(new HashMap());
    }
}
