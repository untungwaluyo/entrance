package com.facetec.sdk;

import android.animation.Animator;

@FunctionalInterface
/* renamed from: com.facetec.sdk.d  reason: case insensitive filesystem */
interface C0471d extends Animator.AnimatorListener {
    void onAnimationCancel(Animator animator);

    void onAnimationRepeat(Animator animator);

    void onAnimationStart(Animator animator);
}
