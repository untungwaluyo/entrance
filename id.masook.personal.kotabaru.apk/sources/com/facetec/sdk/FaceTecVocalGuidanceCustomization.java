package com.facetec.sdk;

import android.support.v4.media.session.h;

public class FaceTecVocalGuidanceCustomization {

    /* renamed from: c  reason: collision with root package name */
    public static int f9428c;

    /* renamed from: d  reason: collision with root package name */
    public static int f9429d;
    public int facescanSuccessfulSoundFile = -1;
    public VocalGuidanceMode mode = VocalGuidanceMode.MINIMAL_VOCAL_GUIDANCE;
    public int pleaseFrameYourFaceInTheOvalSoundFile = -1;
    public int pleaseMoveCloserSoundFile = -1;
    public int pleasePressTheButtonToStartSoundFile = -1;
    public int pleaseRetrySoundFile = -1;
    public int uploadingSoundFile = -1;

    public enum VocalGuidanceMode {
        MINIMAL_VOCAL_GUIDANCE("MINIMAL_VOCAL_GUIDANCE"),
        FULL_VOCAL_GUIDANCE("FULL_VOCAL_GUIDANCE"),
        NO_VOCAL_GUIDANCE("NO_VOCAL_GUIDANCE");
        

        /* renamed from: d  reason: collision with root package name */
        private final String f9431d;

        private VocalGuidanceMode(String str) {
            this.f9431d = str;
        }

        public final String toString() {
            return this.f9431d;
        }
    }

    public static int a() {
        int i6 = f9428c;
        int i9 = i6 % 6265258;
        f9428c = i6 + 1;
        if (i9 != 0) {
            return f9429d;
        }
        int i10 = h.i(911619445);
        f9429d = i10;
        return i10;
    }
}
