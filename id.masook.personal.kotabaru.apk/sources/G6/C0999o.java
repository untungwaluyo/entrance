package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.o  reason: case insensitive filesystem */
public final class C0999o extends C0998n {

    /* renamed from: I  reason: collision with root package name */
    public static final SparseIntArray f16674I;

    /* renamed from: H  reason: collision with root package name */
    public long f16675H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16674I = sparseIntArray;
        sparseIntArray.put(R.id.camera_view, 1);
        sparseIntArray.put(R.id.ivCameraPreviewOverlay, 2);
        sparseIntArray.put(R.id.tvCapture2dTitle, 3);
        sparseIntArray.put(R.id.previewFoto, 4);
        sparseIntArray.put(R.id.clContainerDoneFoto, 5);
        sparseIntArray.put(R.id.pbManualPresensi, 6);
        sparseIntArray.put(R.id.btnSetujuWrapper, 7);
        sparseIntArray.put(R.id.tvBtnSetuju, 8);
        sparseIntArray.put(R.id.tvPresensiUlang, 9);
        sparseIntArray.put(R.id.clButtonsContainer, 10);
        sparseIntArray.put(R.id.fab_camera, 11);
        sparseIntArray.put(R.id.fab_flash, 12);
        sparseIntArray.put(R.id.fab_switch_camera, 13);
        sparseIntArray.put(R.id.clContainerHeaderSwafoto, 14);
        sparseIntArray.put(R.id.imgCloseSwafoto, 15);
        sparseIntArray.put(R.id.constraintLayout3, 16);
        sparseIntArray.put(R.id.tvSwafoto, 17);
        sparseIntArray.put(R.id.imgSwafoto, 18);
    }

    public final void A() {
        synchronized (this) {
            this.f16675H = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16675H = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16675H != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
