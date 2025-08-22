package M;

import L.e;
import L.f;
import S.j;
import a.C0252a;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class k extends C0252a {
    public static Font F(FontFamily fontFamily, int i6) {
        int i9;
        int i10;
        if ((i6 & 1) != 0) {
            i9 = 700;
        } else {
            i9 = 400;
        }
        if ((i6 & 2) != 0) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        FontStyle fontStyle = new FontStyle(i9, i10);
        Font font = fontFamily.getFont(0);
        int H8 = H(fontStyle, font.getStyle());
        for (int i11 = 1; i11 < fontFamily.getSize(); i11++) {
            Font font2 = fontFamily.getFont(i11);
            int H9 = H(fontStyle, font2.getStyle());
            if (H9 < H8) {
                font = font2;
                H8 = H9;
            }
        }
        return font;
    }

    public static FontFamily G(j[] jVarArr, ContentResolver contentResolver) {
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (j jVar : jVarArr) {
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(jVar.f5251a, "r", (CancellationSignal) null);
                if (openFileDescriptor != null) {
                    Font build = new Font.Builder(openFileDescriptor).setWeight(jVar.f5253c).setSlant(jVar.f5254d ? 1 : 0).setTtcIndex(jVar.f5252b).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } else if (openFileDescriptor == null) {
                }
                openFileDescriptor.close();
            } catch (IOException unused) {
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
        throw th;
    }

    public static int H(FontStyle fontStyle, FontStyle fontStyle2) {
        int i6;
        int abs = Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100;
        if (fontStyle.getSlant() == fontStyle2.getSlant()) {
            i6 = 0;
        } else {
            i6 = 2;
        }
        return abs + i6;
    }

    public final Typeface j(Context context, e eVar, Resources resources, int i6) {
        try {
            FontFamily.Builder builder = null;
            for (f fVar : eVar.f3638a) {
                try {
                    Font build = new Font.Builder(resources, fVar.f3644f).setWeight(fVar.f3640b).setSlant(fVar.f3641c ? 1 : 0).setTtcIndex(fVar.f3643e).setFontVariationSettings(fVar.f3642d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(F(build2, i6).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    public final Typeface k(Context context, j[] jVarArr, int i6) {
        try {
            FontFamily G9 = G(jVarArr, context.getContentResolver());
            if (G9 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(G9).setStyle(F(G9, i6).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    public final Typeface l(Context context, List list, int i6) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily G9 = G((j[]) list.get(0), contentResolver);
            if (G9 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(G9);
            for (int i9 = 1; i9 < list.size(); i9++) {
                FontFamily G10 = G((j[]) list.get(i9), contentResolver);
                if (G10 != null) {
                    customFallbackBuilder.addCustomFallback(G10);
                }
            }
            return customFallbackBuilder.setStyle(F(G9, i6).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    public final Typeface m(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    public final Typeface n(Context context, Resources resources, int i6, String str, int i9) {
        try {
            Font build = new Font.Builder(resources, i6).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    public final j o(j[] jVarArr, int i6) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
