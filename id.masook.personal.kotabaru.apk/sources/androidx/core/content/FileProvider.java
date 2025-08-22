package androidx.core.content;

import A1.c;
import K.e;
import K.f;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

public class FileProvider extends ContentProvider {

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f7213d = {"_display_name", "_size"};

    /* renamed from: e  reason: collision with root package name */
    public static final File f7214e = new File("/");

    /* renamed from: f  reason: collision with root package name */
    public static final HashMap f7215f = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final Object f7216a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public String f7217b;

    /* renamed from: c  reason: collision with root package name */
    public f f7218c;

    public static String a(String str) {
        if (str.length() <= 0 || str.charAt(str.length() - 1) != '/') {
            return str;
        }
        return str.substring(0, str.length() - 1);
    }

    public static f c(Context context, String str) {
        f fVar;
        HashMap hashMap = f7215f;
        synchronized (hashMap) {
            try {
                fVar = (f) hashMap.get(str);
                if (fVar == null) {
                    fVar = d(context, str);
                    hashMap.put(str, fVar);
                }
            } catch (IOException e9) {
                throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e9);
            } catch (XmlPullParserException e10) {
                throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e10);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static f d(Context context, String str) {
        f fVar = new f();
        ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (resolveContentProvider != null) {
            XmlResourceParser loadXmlMetaData = resolveContentProvider.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
            if (loadXmlMetaData != null) {
                while (true) {
                    int next = loadXmlMetaData.next();
                    if (next == 1) {
                        return fVar;
                    }
                    if (next == 2) {
                        String name = loadXmlMetaData.getName();
                        File file = null;
                        String attributeValue = loadXmlMetaData.getAttributeValue((String) null, "name");
                        String attributeValue2 = loadXmlMetaData.getAttributeValue((String) null, "path");
                        if ("root-path".equals(name)) {
                            file = f7214e;
                        } else if ("files-path".equals(name)) {
                            file = context.getFilesDir();
                        } else if ("cache-path".equals(name)) {
                            file = context.getCacheDir();
                        } else if ("external-path".equals(name)) {
                            file = Environment.getExternalStorageDirectory();
                        } else if ("external-files-path".equals(name)) {
                            File[] g5 = e.g(context, (String) null);
                            if (g5.length > 0) {
                                file = g5[0];
                            }
                        } else if ("external-cache-path".equals(name)) {
                            File[] f9 = e.f(context);
                            if (f9.length > 0) {
                                file = f9[0];
                            }
                        } else if ("external-media-path".equals(name)) {
                            File[] externalMediaDirs = context.getExternalMediaDirs();
                            if (externalMediaDirs.length > 0) {
                                file = externalMediaDirs[0];
                            }
                        }
                        if (file == null) {
                            continue;
                        } else {
                            String str2 = new String[]{attributeValue2}[0];
                            if (str2 != null) {
                                file = new File(file, str2);
                            }
                            if (!TextUtils.isEmpty(attributeValue)) {
                                try {
                                    fVar.f3268a.put(attributeValue, file.getCanonicalFile());
                                } catch (IOException e9) {
                                    throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e9);
                                }
                            } else {
                                throw new IllegalArgumentException("Name must not be empty");
                            }
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
            }
        } else {
            throw new IllegalArgumentException(c.j("Couldn't find meta-data for provider with authority ", str));
        }
    }

    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        } else if (providerInfo.grantUriPermissions) {
            String str = providerInfo.authority;
            if (str == null || str.trim().isEmpty()) {
                throw new SecurityException("Provider must have a non-empty authority");
            }
            String str2 = providerInfo.authority.split(";")[0];
            synchronized (this.f7216a) {
                this.f7217b = str2;
            }
            HashMap hashMap = f7215f;
            synchronized (hashMap) {
                hashMap.remove(str2);
            }
        } else {
            throw new SecurityException("Provider must grant uri permissions");
        }
    }

    public final f b() {
        f fVar;
        synchronized (this.f7216a) {
            try {
                if (this.f7217b != null) {
                    if (this.f7218c == null) {
                        this.f7218c = c(getContext(), this.f7217b);
                    }
                    fVar = this.f7218c;
                } else {
                    throw new NullPointerException("mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public final int delete(Uri uri, String str, String[] strArr) {
        return b().a(uri).delete() ? 1 : 0;
    }

    public final String getType(Uri uri) {
        String mimeTypeFromExtension;
        File a3 = b().a(uri);
        int lastIndexOf = a3.getName().lastIndexOf(46);
        if (lastIndexOf < 0 || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(a3.getName().substring(lastIndexOf + 1))) == null) {
            return "application/octet-stream";
        }
        return mimeTypeFromExtension;
    }

    public final String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    public final boolean onCreate() {
        return true;
    }

    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        int i6;
        File a3 = b().a(uri);
        if ("r".equals(str)) {
            i6 = 268435456;
        } else if ("w".equals(str) || "wt".equals(str)) {
            i6 = 738197504;
        } else if ("wa".equals(str)) {
            i6 = 704643072;
        } else if ("rw".equals(str)) {
            i6 = 939524096;
        } else if ("rwt".equals(str)) {
            i6 = 1006632960;
        } else {
            throw new IllegalArgumentException(c.j("Invalid mode: ", str));
        }
        return ParcelFileDescriptor.open(a3, i6);
    }

    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i6;
        String str3;
        File a3 = b().a(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = f7213d;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i9 = 0;
        for (String str4 : strArr) {
            if ("_display_name".equals(str4)) {
                strArr3[i9] = "_display_name";
                i6 = i9 + 1;
                if (queryParameter == null) {
                    str3 = a3.getName();
                } else {
                    str3 = queryParameter;
                }
                objArr[i9] = str3;
            } else if ("_size".equals(str4)) {
                strArr3[i9] = "_size";
                i6 = i9 + 1;
                objArr[i9] = Long.valueOf(a3.length());
            }
            i9 = i6;
        }
        String[] strArr4 = new String[i9];
        System.arraycopy(strArr3, 0, strArr4, 0, i9);
        Object[] objArr2 = new Object[i9];
        System.arraycopy(objArr, 0, objArr2, 0, i9);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArr2);
        return matrixCursor;
    }

    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }
}
