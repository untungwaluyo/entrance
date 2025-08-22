package androidx.core.graphics.drawable;

import N.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    public static final PorterDuff.Mode f7220k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    public int f7221a;

    /* renamed from: b  reason: collision with root package name */
    public Object f7222b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f7223c;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f7224d;

    /* renamed from: e  reason: collision with root package name */
    public int f7225e;

    /* renamed from: f  reason: collision with root package name */
    public int f7226f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f7227g;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f7228h;

    /* renamed from: i  reason: collision with root package name */
    public String f7229i;
    public String j;

    public IconCompat() {
        this.f7221a = -1;
        this.f7223c = null;
        this.f7224d = null;
        this.f7225e = 0;
        this.f7226f = 0;
        this.f7227g = null;
        this.f7228h = f7220k;
        this.f7229i = null;
    }

    public static Bitmap a(Bitmap bitmap, boolean z9) {
        int min = (int) (((float) Math.min(bitmap.getWidth(), bitmap.getHeight())) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f9 = (float) min;
        float f10 = 0.5f * f9;
        float f11 = 0.9166667f * f10;
        if (z9) {
            float f12 = 0.010416667f * f9;
            paint.setColor(0);
            paint.setShadowLayer(f12, 0.0f, f9 * 0.020833334f, 1023410176);
            canvas.drawCircle(f10, f10, f11, paint);
            paint.setShadowLayer(f12, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f10, f10, f11, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate(((float) (-(bitmap.getWidth() - min))) / 2.0f, ((float) (-(bitmap.getHeight() - min))) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f10, f10, f11, paint);
        canvas.setBitmap((Bitmap) null);
        return createBitmap;
    }

    public static IconCompat b(int i6) {
        if (i6 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f7225e = i6;
            iconCompat.f7222b = "";
            iconCompat.j = "";
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final Bitmap c() {
        int i6 = this.f7221a;
        if (i6 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f7222b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        } else if (i6 == 1) {
            return (Bitmap) this.f7222b;
        } else {
            if (i6 == 5) {
                return a((Bitmap) this.f7222b, true);
            }
            throw new IllegalStateException("called getBitmap() on " + this);
        }
    }

    public final int d() {
        int i6;
        int i9 = this.f7221a;
        if (i9 == -1 && (i6 = Build.VERSION.SDK_INT) >= 23) {
            Object obj = this.f7222b;
            if (i6 >= 28) {
                return a.e(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return 0;
            }
        } else if (i9 == 2) {
            return this.f7225e;
        } else {
            throw new IllegalStateException("called getResId() on " + this);
        }
    }

    public final int e() {
        int i6;
        int i9 = this.f7221a;
        if (i9 != -1 || (i6 = Build.VERSION.SDK_INT) < 23) {
            return i9;
        }
        Object obj = this.f7222b;
        if (i6 >= 28) {
            return a.m(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
        } catch (IllegalAccessException unused) {
            Objects.toString(obj);
            return -1;
        } catch (InvocationTargetException unused2) {
            Objects.toString(obj);
            return -1;
        } catch (NoSuchMethodException unused3) {
            Objects.toString(obj);
            return -1;
        }
    }

    public final Uri f() {
        int i6;
        int i9 = this.f7221a;
        if (i9 == -1 && (i6 = Build.VERSION.SDK_INT) >= 23) {
            Object obj = this.f7222b;
            if (i6 >= 28) {
                return a.n(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        } else if (i9 == 4 || i9 == 6) {
            return Uri.parse((String) this.f7222b);
        } else {
            throw new IllegalStateException("called getUri() on " + this);
        }
    }

    public final Icon g(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return K.a.p(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    public final String toString() {
        String str;
        if (this.f7221a == -1) {
            return String.valueOf(this.f7222b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f7221a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f7221a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f7222b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f7222b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", new Object[]{Integer.valueOf(d())}));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f7225e);
                if (this.f7226f != 0) {
                    sb.append(" off=");
                    sb.append(this.f7226f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f7222b);
                break;
        }
        if (this.f7227g != null) {
            sb.append(" tint=");
            sb.append(this.f7227g);
        }
        if (this.f7228h != f7220k) {
            sb.append(" mode=");
            sb.append(this.f7228h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i6) {
        this.f7223c = null;
        this.f7224d = null;
        this.f7225e = 0;
        this.f7226f = 0;
        this.f7227g = null;
        this.f7228h = f7220k;
        this.f7229i = null;
        this.f7221a = i6;
    }
}
