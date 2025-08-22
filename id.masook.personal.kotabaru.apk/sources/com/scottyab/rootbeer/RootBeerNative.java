package com.scottyab.rootbeer;

import w.C1807a;

public class RootBeerNative {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f15459a = true;

    static {
        try {
            System.loadLibrary("toolChecker");
        } catch (UnsatisfiedLinkError e9) {
            C1807a.k(e9);
        }
    }

    public native int checkForRoot(Object[] objArr);

    public native int setLogDebugMessages(boolean z9);
}
