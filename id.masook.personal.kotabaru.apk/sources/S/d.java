package S;

import B1.j;
import B8.g;
import H0.w0;
import K4.c;
import L.b;
import L8.h;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final w0 f5231a = new w0(2);

    /* renamed from: b  reason: collision with root package name */
    public static final a f5232b = new a(0);

    /* JADX WARNING: type inference failed for: r5v2, types: [B1.j, java.lang.Object] */
    public static j a(Context context, List list) {
        Trace.beginSection(g.y("FontProvider.getFontFamilyResult"));
        try {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < list.size(); i6++) {
                e eVar = (e) list.get(i6);
                ProviderInfo b9 = b(context.getPackageManager(), eVar, context.getResources());
                if (b9 == null) {
                    j jVar = new j(2, false);
                    Trace.endSection();
                    return jVar;
                }
                arrayList.add(c(context, eVar, b9.authority));
            }
            ? obj = new Object();
            obj.f359a = 0;
            obj.f360b = arrayList;
            Trace.endSection();
            return obj;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARNING: type inference failed for: r11v1, types: [S.c, java.lang.Object] */
    public static ProviderInfo b(PackageManager packageManager, e eVar, Resources resources) {
        Trace.beginSection(g.y("FontProvider.getProvider"));
        try {
            List list = eVar.f5236d;
            String str = eVar.f5233a;
            String str2 = eVar.f5234b;
            if (list == null) {
                list = b.k(resources, 0);
            }
            ? obj = new Object();
            obj.f5228a = str;
            obj.f5229b = str2;
            obj.f5230c = list;
            w0 w0Var = f5231a;
            ProviderInfo providerInfo = (ProviderInfo) w0Var.g(obj);
            if (providerInfo != null) {
                return providerInfo;
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (resolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            } else if (resolveContentProvider.packageName.equals(str2)) {
                Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature byteArray : signatureArr) {
                    arrayList.add(byteArray.toByteArray());
                }
                a aVar = f5232b;
                Collections.sort(arrayList, aVar);
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ArrayList arrayList2 = new ArrayList((Collection) list.get(i6));
                    Collections.sort(arrayList2, aVar);
                    if (arrayList.size() == arrayList2.size()) {
                        int i9 = 0;
                        while (i9 < arrayList.size()) {
                            if (Arrays.equals((byte[]) arrayList.get(i9), (byte[]) arrayList2.get(i9))) {
                                i9++;
                            }
                        }
                        w0Var.k(obj, resolveContentProvider);
                        Trace.endSection();
                        return resolveContentProvider;
                    }
                }
                Trace.endSection();
                return null;
            } else {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
        } finally {
            Trace.endSection();
        }
    }

    public static j[] c(Context context, e eVar, String str) {
        b bVar;
        Cursor cursor;
        int i6;
        int i9;
        Uri withAppendedId;
        int i10;
        boolean z9;
        Context context2 = context;
        String str2 = str;
        Trace.beginSection(g.y("FontProvider.query"));
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str2).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str2).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                bVar = new c(context2, build);
            } else {
                bVar = new h(context2, build);
            }
            cursor = null;
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            Trace.beginSection(g.y("ContentQueryWrapper.query"));
            cursor = bVar.e(build, strArr, new String[]{eVar.f5235c});
            Trace.endSection();
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex("_id");
                int columnIndex3 = cursor.getColumnIndex("file_id");
                int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursor.getColumnIndex("font_weight");
                int columnIndex6 = cursor.getColumnIndex("font_italic");
                while (cursor.moveToNext()) {
                    if (columnIndex != -1) {
                        i6 = cursor.getInt(columnIndex);
                    } else {
                        i6 = 0;
                    }
                    if (columnIndex4 != -1) {
                        i9 = cursor.getInt(columnIndex4);
                    } else {
                        i9 = 0;
                    }
                    if (columnIndex3 == -1) {
                        withAppendedId = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                    } else {
                        withAppendedId = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                    }
                    Uri uri = withAppendedId;
                    if (columnIndex5 != -1) {
                        i10 = cursor.getInt(columnIndex5);
                    } else {
                        i10 = 400;
                    }
                    if (columnIndex6 == -1 || cursor.getInt(columnIndex6) != 1) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    arrayList2.add(new j(uri, i9, i10, z9, i6));
                }
                arrayList = arrayList2;
            }
            if (cursor != null) {
                cursor.close();
            }
            bVar.close();
            j[] jVarArr = (j[]) arrayList.toArray(new j[0]);
            Trace.endSection();
            return jVarArr;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
