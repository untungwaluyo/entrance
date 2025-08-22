package K;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextPaint;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import android.widget.TextView;
import p.C1552u;

public abstract class a {
    public static int a(TextView textView) {
        return textView.getBreakStrategy();
    }

    public static Drawable b(CompoundButton compoundButton) {
        return compoundButton.getButtonDrawable();
    }

    public static int c(Context context, int i6) {
        return context.getColor(i6);
    }

    public static int d(TextView textView) {
        return textView.getHyphenationFrequency();
    }

    public static int e(Drawable drawable) {
        return drawable.getLayoutDirection();
    }

    public static Object f(Context context, Class cls) {
        return context.getSystemService(cls);
    }

    public static String g(Context context, Class cls) {
        return context.getSystemServiceName(cls);
    }

    public static boolean h(TextPaint textPaint, String str) {
        return textPaint.hasGlyph(str);
    }

    public static void i(TextView textView, int i6) {
        textView.setBreakStrategy(i6);
    }

    public static void j(TextView textView, ColorStateList colorStateList) {
        textView.setCompoundDrawableTintList(colorStateList);
    }

    public static void k(TextView textView, PorterDuff.Mode mode) {
        textView.setCompoundDrawableTintMode(mode);
    }

    public static void l(TextView textView, int i6) {
        textView.setHyphenationFrequency(i6);
    }

    public static boolean m(Drawable drawable, int i6) {
        return drawable.setLayoutDirection(i6);
    }

    public static void n(C1552u uVar, boolean z9) {
        uVar.setOverlapAnchor(z9);
    }

    public static void o(PopupWindow popupWindow, int i6) {
        popupWindow.setWindowLayoutType(i6);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v4 */
    /* JADX WARNING: type inference failed for: r2v6, types: [java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r2v8 */
    /* JADX WARNING: type inference failed for: r2v9 */
    /* JADX WARNING: type inference failed for: r2v10 */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: type inference failed for: r2v12 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.drawable.Icon p(androidx.core.graphics.drawable.IconCompat r6, android.content.Context r7) {
        /*
            int r0 = r6.f7221a
            r1 = 26
            r2 = 0
            r3 = 0
            switch(r0) {
                case -1: goto L_0x0158;
                case 0: goto L_0x0009;
                case 1: goto L_0x013f;
                case 2: goto L_0x00dd;
                case 3: goto L_0x00d0;
                case 4: goto L_0x00c6;
                case 5: goto L_0x00aa;
                case 6: goto L_0x0011;
                default: goto L_0x0009;
            }
        L_0x0009:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Unknown type"
            r6.<init>(r7)
            throw r6
        L_0x0011:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 30
            if (r0 < r4) goto L_0x0021
            android.net.Uri r7 = r6.f()
            android.graphics.drawable.Icon r7 = N.b.a(r7)
            goto L_0x0147
        L_0x0021:
            if (r7 == 0) goto L_0x0092
            android.net.Uri r0 = r6.f()
            java.lang.String r4 = r0.getScheme()
            java.lang.String r5 = "content"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L_0x0050
            java.lang.String r5 = "file"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x003c
            goto L_0x0050
        L_0x003c:
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x004c }
            java.io.File r4 = new java.io.File     // Catch:{ FileNotFoundException -> 0x004c }
            java.lang.Object r5 = r6.f7222b     // Catch:{ FileNotFoundException -> 0x004c }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ FileNotFoundException -> 0x004c }
            r4.<init>(r5)     // Catch:{ FileNotFoundException -> 0x004c }
            r7.<init>(r4)     // Catch:{ FileNotFoundException -> 0x004c }
            r2 = r7
            goto L_0x005c
        L_0x004c:
            r0.toString()
            goto L_0x005c
        L_0x0050:
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch:{ Exception -> 0x0059 }
            java.io.InputStream r2 = r7.openInputStream(r0)     // Catch:{ Exception -> 0x0059 }
            goto L_0x005c
        L_0x0059:
            r0.toString()
        L_0x005c:
            if (r2 == 0) goto L_0x007a
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r1) goto L_0x006c
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeStream(r2)
            android.graphics.drawable.Icon r7 = K.c.a(r7)
            goto L_0x0147
        L_0x006c:
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeStream(r2)
            android.graphics.Bitmap r7 = androidx.core.graphics.drawable.IconCompat.a(r7, r3)
            android.graphics.drawable.Icon r7 = android.graphics.drawable.Icon.createWithBitmap(r7)
            goto L_0x0147
        L_0x007a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot load adaptive icon from uri: "
            r0.<init>(r1)
            android.net.Uri r6 = r6.f()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L_0x0092:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Context is required to resolve the file uri of the icon: "
            r0.<init>(r1)
            android.net.Uri r6 = r6.f()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L_0x00aa:
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r1) goto L_0x00b8
            java.lang.Object r7 = r6.f7222b
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            android.graphics.drawable.Icon r7 = K.c.a(r7)
            goto L_0x0147
        L_0x00b8:
            java.lang.Object r7 = r6.f7222b
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            android.graphics.Bitmap r7 = androidx.core.graphics.drawable.IconCompat.a(r7, r3)
            android.graphics.drawable.Icon r7 = android.graphics.drawable.Icon.createWithBitmap(r7)
            goto L_0x0147
        L_0x00c6:
            java.lang.Object r7 = r6.f7222b
            java.lang.String r7 = (java.lang.String) r7
            android.graphics.drawable.Icon r7 = android.graphics.drawable.Icon.createWithContentUri(r7)
            goto L_0x0147
        L_0x00d0:
            java.lang.Object r7 = r6.f7222b
            byte[] r7 = (byte[]) r7
            int r0 = r6.f7225e
            int r1 = r6.f7226f
            android.graphics.drawable.Icon r7 = android.graphics.drawable.Icon.createWithData(r7, r0, r1)
            goto L_0x0147
        L_0x00dd:
            r7 = -1
            if (r0 != r7) goto L_0x0107
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 23
            if (r1 < r4) goto L_0x0107
            java.lang.Object r7 = r6.f7222b
            r0 = 28
            if (r1 < r0) goto L_0x00f1
            java.lang.String r2 = N.a.f(r7)
            goto L_0x0124
        L_0x00f1:
            java.lang.Class r0 = r7.getClass()     // Catch:{ IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x0124 }
            java.lang.String r1 = "getResPackage"
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x0124 }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r4)     // Catch:{ IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x0124 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x0124 }
            java.lang.Object r7 = r0.invoke(r7, r1)     // Catch:{ IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x0124 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x0124 }
            r2 = r7
            goto L_0x0124
        L_0x0107:
            r1 = 2
            if (r0 != r1) goto L_0x012b
            java.lang.String r0 = r6.j
            if (r0 == 0) goto L_0x0118
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0115
            goto L_0x0118
        L_0x0115:
            java.lang.String r2 = r6.j
            goto L_0x0124
        L_0x0118:
            java.lang.Object r0 = r6.f7222b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = ":"
            java.lang.String[] r7 = r0.split(r1, r7)
            r2 = r7[r3]
        L_0x0124:
            int r7 = r6.f7225e
            android.graphics.drawable.Icon r7 = android.graphics.drawable.Icon.createWithResource(r2, r7)
            goto L_0x0147
        L_0x012b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "called getResPackage() on "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L_0x013f:
            java.lang.Object r7 = r6.f7222b
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            android.graphics.drawable.Icon r7 = android.graphics.drawable.Icon.createWithBitmap(r7)
        L_0x0147:
            android.content.res.ColorStateList r0 = r6.f7227g
            if (r0 == 0) goto L_0x014e
            r7.setTintList(r0)
        L_0x014e:
            android.graphics.PorterDuff$Mode r6 = r6.f7228h
            android.graphics.PorterDuff$Mode r0 = androidx.core.graphics.drawable.IconCompat.f7220k
            if (r6 == r0) goto L_0x0157
            r7.setTintMode(r6)
        L_0x0157:
            return r7
        L_0x0158:
            java.lang.Object r6 = r6.f7222b
            android.graphics.drawable.Icon r6 = (android.graphics.drawable.Icon) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: K.a.p(androidx.core.graphics.drawable.IconCompat, android.content.Context):android.graphics.drawable.Icon");
    }

    public static void q(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i6) {
        layerDrawable2.setLayerGravity(i6, layerDrawable.getLayerGravity(i6));
        layerDrawable2.setLayerWidth(i6, layerDrawable.getLayerWidth(i6));
        layerDrawable2.setLayerHeight(i6, layerDrawable.getLayerHeight(i6));
        layerDrawable2.setLayerInsetLeft(i6, layerDrawable.getLayerInsetLeft(i6));
        layerDrawable2.setLayerInsetRight(i6, layerDrawable.getLayerInsetRight(i6));
        layerDrawable2.setLayerInsetTop(i6, layerDrawable.getLayerInsetTop(i6));
        layerDrawable2.setLayerInsetBottom(i6, layerDrawable.getLayerInsetBottom(i6));
        layerDrawable2.setLayerInsetStart(i6, layerDrawable.getLayerInsetStart(i6));
        layerDrawable2.setLayerInsetEnd(i6, layerDrawable.getLayerInsetEnd(i6));
    }
}
