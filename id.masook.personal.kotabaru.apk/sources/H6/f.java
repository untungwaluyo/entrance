package H6;

import H5.b;
import H7.g;
import H7.r;
import V7.l;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.support.v4.media.session.i;
import g6.C0998n;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.enrollUser.CapturePhotoProfileActivity;
import java.io.File;
import kotlin.jvm.internal.k;
import y7.C1889a;

public final /* synthetic */ class f implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2016a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CapturePhotoProfileActivity f2017b;

    public /* synthetic */ f(CapturePhotoProfileActivity capturePhotoProfileActivity, int i6) {
        this.f2016a = i6;
        this.f2017b = capturePhotoProfileActivity;
    }

    public final Object invoke(Object obj) {
        Bitmap bitmap;
        int i6;
        r rVar = r.f2055a;
        CapturePhotoProfileActivity capturePhotoProfileActivity = this.f2017b;
        switch (this.f2016a) {
            case 0:
                User user = (User) obj;
                b bVar = capturePhotoProfileActivity.f17795P;
                if (bVar != null) {
                    bVar.dismiss();
                }
                Intent f9 = V3.b.f(capturePhotoProfileActivity, MainActivity.class, new g[]{new g("internetAvailability", Boolean.valueOf(capturePhotoProfileActivity.f17794O)), new g("dariCaptureProfPict", "CapturePhotoProfileActivity")});
                f9.addFlags(32768);
                f9.addFlags(268435456);
                capturePhotoProfileActivity.startActivity(f9);
                return rVar;
            default:
                C1889a aVar = (C1889a) obj;
                if (aVar != null) {
                    int i9 = CapturePhotoProfileActivity.Q;
                    bitmap = aVar.f24542a;
                } else {
                    bitmap = null;
                }
                capturePhotoProfileActivity.f17787H = bitmap;
                try {
                    File file = capturePhotoProfileActivity.f17789J;
                    if (file != null) {
                        int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 1);
                        if (attributeInt == 3) {
                            i6 = 180;
                        } else if (attributeInt == 6) {
                            i6 = 90;
                        } else if (attributeInt != 8) {
                            i6 = 0;
                        } else {
                            i6 = 270;
                        }
                        Matrix matrix = new Matrix();
                        if (attributeInt != 0) {
                            matrix.preRotate((float) i6);
                        }
                        Bitmap bitmap2 = capturePhotoProfileActivity.f17787H;
                        k.c(bitmap2);
                        Bitmap bitmap3 = capturePhotoProfileActivity.f17787H;
                        k.c(bitmap3);
                        int width = bitmap3.getWidth();
                        Bitmap bitmap4 = capturePhotoProfileActivity.f17787H;
                        k.c(bitmap4);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap2, 0, 0, width, bitmap4.getHeight(), matrix, true);
                        k.e(createBitmap, "createBitmap(...)");
                        capturePhotoProfileActivity.f17787H = createBitmap;
                        Bitmap bitmap5 = capturePhotoProfileActivity.f17787H;
                        if (bitmap5 != null) {
                            float width2 = 900.0f / ((float) bitmap5.getWidth());
                            float height = 900.0f / ((float) bitmap5.getHeight());
                            if (width2 > height) {
                                width2 = height;
                            }
                            k.e(Bitmap.createScaledBitmap(bitmap5, i.A(((float) bitmap5.getWidth()) * width2), i.A(width2 * ((float) bitmap5.getHeight())), true), "createScaledBitmap(...)");
                        }
                        C0998n nVar = capturePhotoProfileActivity.f17782C;
                        if (nVar != null) {
                            nVar.f16663D.setImageBitmap(capturePhotoProfileActivity.f17787H);
                            C0998n nVar2 = capturePhotoProfileActivity.f17782C;
                            if (nVar2 != null) {
                                nVar2.f16663D.setVisibility(0);
                                C0998n nVar3 = capturePhotoProfileActivity.f17782C;
                                if (nVar3 != null) {
                                    nVar3.f16667u.setVisibility(4);
                                    C0998n nVar4 = capturePhotoProfileActivity.f17782C;
                                    if (nVar4 != null) {
                                        nVar4.f16661B.setVisibility(4);
                                        C0998n nVar5 = capturePhotoProfileActivity.f17782C;
                                        if (nVar5 != null) {
                                            nVar5.f16670y.setVisibility(4);
                                            C0998n nVar6 = capturePhotoProfileActivity.f17782C;
                                            if (nVar6 != null) {
                                                nVar6.x.setVisibility(4);
                                                C0998n nVar7 = capturePhotoProfileActivity.f17782C;
                                                if (nVar7 != null) {
                                                    nVar7.f16671z.setVisibility(4);
                                                    C0998n nVar8 = capturePhotoProfileActivity.f17782C;
                                                    if (nVar8 != null) {
                                                        nVar8.f16669w.setVisibility(0);
                                                        C0998n nVar9 = capturePhotoProfileActivity.f17782C;
                                                        if (nVar9 != null) {
                                                            nVar9.f16668v.setVisibility(8);
                                                            C0998n nVar10 = capturePhotoProfileActivity.f17782C;
                                                            if (nVar10 != null) {
                                                                nVar10.f16666t.setOnClickListener(new d(capturePhotoProfileActivity, 4));
                                                                return rVar;
                                                            }
                                                            k.m("binding");
                                                            throw null;
                                                        }
                                                        k.m("binding");
                                                        throw null;
                                                    }
                                                    k.m("binding");
                                                    throw null;
                                                }
                                                k.m("binding");
                                                throw null;
                                            }
                                            k.m("binding");
                                            throw null;
                                        }
                                        k.m("binding");
                                        throw null;
                                    }
                                    k.m("binding");
                                    throw null;
                                }
                                k.m("binding");
                                throw null;
                            }
                            k.m("binding");
                            throw null;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("dest");
                    throw null;
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
        }
    }
}
