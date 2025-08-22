package H6;

import B5.a;
import H5.b;
import H7.r;
import L7.d;
import V7.l;
import W6.f;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.support.v4.media.session.i;
import androidx.lifecycle.Q;
import com.google.android.gms.internal.measurement.C0540e2;
import e7.e;
import f8.C0965v;
import f8.C0966w;
import g6.C0978B;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.enrollUser.Enroll2DActivity;
import j7.C1302c;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.jvm.internal.k;
import n6.C1465r;
import q8.C1660z;
import y1.C1868e;
import y7.C1889a;

public final /* synthetic */ class j implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2024a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Enroll2DActivity f2025b;

    public /* synthetic */ j(Enroll2DActivity enroll2DActivity, int i6) {
        this.f2024a = i6;
        this.f2025b = enroll2DActivity;
    }

    public final Object invoke(Object obj) {
        b bVar;
        Bitmap bitmap;
        int i6;
        r rVar = r.f2055a;
        Enroll2DActivity enroll2DActivity = this.f2025b;
        switch (this.f2024a) {
            case 0:
                String str = (String) obj;
                int i9 = Enroll2DActivity.f17796L;
                k.c(str);
                k.f(enroll2DActivity, "<this>");
                AlertDialog.Builder builder = new AlertDialog.Builder(enroll2DActivity);
                builder.setTitle("Error");
                builder.setMessage(str);
                builder.setPositiveButton(17039370, new a(new j(enroll2DActivity, 5), 0));
                k.e(builder.show(), "show(...)");
                return rVar;
            case 1:
                int i10 = Enroll2DActivity.f17796L;
                if (!((Boolean) obj).booleanValue() && (bVar = enroll2DActivity.f17806K) != null) {
                    bVar.dismiss();
                }
                return rVar;
            case 2:
                Boolean bool = (Boolean) obj;
                File file = enroll2DActivity.f17805J;
                if (file != null) {
                    file.delete();
                    if (bool.booleanValue()) {
                        C1465r rVar2 = (C1465r) enroll2DActivity.f17801F.getValue();
                        M5.b bVar2 = enroll2DActivity.f17797B;
                        if (bVar2 != null) {
                            Organisasi h5 = bVar2.h();
                            k.c(h5);
                            rVar2.g(String.valueOf(h5.getOrganisasiKode()));
                        } else {
                            k.m("sessionManager");
                            throw null;
                        }
                    }
                    return rVar;
                }
                k.m("dest");
                throw null;
            case 3:
                User user = (User) obj;
                int i11 = Enroll2DActivity.f17796L;
                W6.a.s(enroll2DActivity, new q());
                return rVar;
            case 4:
                C1889a aVar = (C1889a) obj;
                if (aVar != null) {
                    int i12 = Enroll2DActivity.f17796L;
                    bitmap = aVar.f24542a;
                } else {
                    bitmap = null;
                }
                enroll2DActivity.f17803H = bitmap;
                File file2 = enroll2DActivity.f17805J;
                if (file2 != null) {
                    int attributeInt = new ExifInterface(file2.getAbsolutePath()).getAttributeInt("Orientation", 1);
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
                    Bitmap bitmap2 = enroll2DActivity.f17803H;
                    k.c(bitmap2);
                    Bitmap bitmap3 = enroll2DActivity.f17803H;
                    k.c(bitmap3);
                    int width = bitmap3.getWidth();
                    Bitmap bitmap4 = enroll2DActivity.f17803H;
                    k.c(bitmap4);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap2, 0, 0, width, bitmap4.getHeight(), matrix, true);
                    k.e(createBitmap, "createBitmap(...)");
                    enroll2DActivity.f17803H = createBitmap;
                    float width2 = 900.0f / ((float) createBitmap.getWidth());
                    float height = 900.0f / ((float) createBitmap.getHeight());
                    if (width2 > height) {
                        width2 = height;
                    }
                    k.e(Bitmap.createScaledBitmap(createBitmap, i.A(((float) createBitmap.getWidth()) * width2), i.A(width2 * ((float) createBitmap.getHeight())), true), "createScaledBitmap(...)");
                    C0978B b9 = enroll2DActivity.f17798C;
                    if (b9 != null) {
                        b9.f16358y.setImageBitmap(enroll2DActivity.f17803H);
                        C0978B b10 = enroll2DActivity.f17798C;
                        if (b10 != null) {
                            b10.x.setVisibility(4);
                            C0978B b11 = enroll2DActivity.f17798C;
                            if (b11 != null) {
                                b11.f16358y.setVisibility(0);
                                C0978B b12 = enroll2DActivity.f17798C;
                                if (b12 != null) {
                                    b12.f16355u.setVisibility(4);
                                    C0978B b13 = enroll2DActivity.f17798C;
                                    if (b13 != null) {
                                        b13.f16357w.setVisibility(4);
                                        C0978B b14 = enroll2DActivity.f17798C;
                                        if (b14 != null) {
                                            b14.f16356v.setVisibility(0);
                                            C0978B b15 = enroll2DActivity.f17798C;
                                            if (b15 != null) {
                                                b15.f16354t.setVisibility(4);
                                                try {
                                                    File file3 = enroll2DActivity.f17805J;
                                                    if (file3 != null) {
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                                        Bitmap bitmap5 = enroll2DActivity.f17803H;
                                                        k.c(bitmap5);
                                                        bitmap5.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                                        fileOutputStream.flush();
                                                        fileOutputStream.close();
                                                        e eVar = enroll2DActivity.f17804I;
                                                        if (eVar != null) {
                                                            eVar.e(new C1302c(C0540e2.v()));
                                                            b bVar3 = enroll2DActivity.f17806K;
                                                            if (bVar3 != null) {
                                                                bVar3.show();
                                                            }
                                                            File file4 = enroll2DActivity.f17805J;
                                                            if (file4 != null) {
                                                                String path = file4.getPath();
                                                                k.e(path, "getPath(...)");
                                                                File file5 = enroll2DActivity.f17805J;
                                                                if (file5 != null) {
                                                                    W6.a.m(enroll2DActivity, path, file5.getPath());
                                                                    File file6 = enroll2DActivity.f17805J;
                                                                    if (file6 != null) {
                                                                        String path2 = file6.getPath();
                                                                        k.e(path2, "getPath(...)");
                                                                        File file7 = new File(path2);
                                                                        m mVar = (m) enroll2DActivity.f17800E.getValue();
                                                                        if (enroll2DActivity.f17802G != null) {
                                                                            C1660z b16 = f.b(file7, "file");
                                                                            mVar.getClass();
                                                                            C0966w.q(Q.g(mVar), (L7.i) null, (C0965v) null, new l(mVar, b16, (d) null), 3);
                                                                            return rVar;
                                                                        }
                                                                        k.m("multipartRequestUtils");
                                                                        throw null;
                                                                    }
                                                                    k.m("dest");
                                                                    throw null;
                                                                }
                                                                k.m("dest");
                                                                throw null;
                                                            }
                                                            k.m("dest");
                                                            throw null;
                                                        }
                                                        k.m("fotoapparat");
                                                        throw null;
                                                    }
                                                    k.m("dest");
                                                    throw null;
                                                } catch (Exception e9) {
                                                    C1868e eVar2 = U8.a.f5785a;
                                                    e9.toString();
                                                    eVar2.getClass();
                                                    C1868e.g(new Object[0]);
                                                }
                                            } else {
                                                k.m("binding");
                                                throw null;
                                            }
                                        } else {
                                            k.m("binding");
                                            throw null;
                                        }
                                    } else {
                                        k.m("binding");
                                        throw null;
                                    }
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        k.m("binding");
                        throw null;
                    }
                } else {
                    k.m("dest");
                    throw null;
                }
            default:
                int i13 = Enroll2DActivity.f17796L;
                k.f((DialogInterface) obj, "it");
                enroll2DActivity.s();
                return rVar;
        }
    }
}
