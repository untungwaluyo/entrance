package com.facetec.sdk;

import K.e;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import java.lang.ref.WeakReference;

final class dd {

    /* renamed from: e  reason: collision with root package name */
    final WeakReference<bg> f10780e;

    public dd(Activity activity) {
        this.f10780e = new WeakReference<>((bg) activity);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean d(FaceTecSessionActivity faceTecSessionActivity, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            faceTecSessionActivity.f10041y.setAlpha(0.4f);
        } else {
            if (motionEvent.getAction() != 3 && motionEvent.getX() >= 0.0f) {
                if (motionEvent.getX() <= ((float) (faceTecSessionActivity.f10041y.getLeft() + faceTecSessionActivity.f10041y.getWidth() + 10)) && motionEvent.getY() >= 0.0f) {
                    if (motionEvent.getY() <= ((float) (faceTecSessionActivity.f10041y.getTop() + faceTecSessionActivity.f10041y.getHeight() + 10))) {
                        if (motionEvent.getAction() == 1) {
                            faceTecSessionActivity.f10041y.performClick();
                        }
                    }
                }
            }
            faceTecSessionActivity.f10041y.setAlpha(1.0f);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e(FaceTecSessionActivity faceTecSessionActivity, View view) {
        faceTecSessionActivity.f10041y.setAlpha(1.0f);
        faceTecSessionActivity.onBackPressed();
        faceTecSessionActivity.f10041y.setEnabled(false);
    }

    public final void a() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10780e.get();
        ImageView imageView = (ImageView) faceTecSessionActivity.findViewById(R.id.customLocationBackButton);
        faceTecSessionActivity.f10041y = imageView;
        if (FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM && FaceTecSDK.f9398a.f9362k.f9348d != null) {
            imageView.setAlpha(0.0f);
            faceTecSessionActivity.f10041y.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart((int) ba.d(FaceTecSDK.f9398a.f9362k.f9348d.left));
            layoutParams.topMargin = (int) ba.d(FaceTecSDK.f9398a.f9362k.f9348d.top);
            layoutParams.width = (int) ba.d(FaceTecSDK.f9398a.f9362k.f9348d.right);
            layoutParams.height = (int) ba.d(FaceTecSDK.f9398a.f9362k.f9348d.bottom);
            faceTecSessionActivity.f10041y.setLayoutParams(layoutParams);
            if (FaceTecSDK.f9398a.f9362k.customImage != 0) {
                faceTecSessionActivity.f10041y.setImageDrawable(e.e(faceTecSessionActivity, di.aP()));
            }
            faceTecSessionActivity.f10041y.setOnClickListener(new C0482i0(faceTecSessionActivity, 2));
            faceTecSessionActivity.f10041y.setOnTouchListener(new W(faceTecSessionActivity, 3));
        }
    }
}
