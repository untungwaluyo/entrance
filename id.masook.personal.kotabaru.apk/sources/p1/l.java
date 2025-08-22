package p1;

import A1.e;
import B1.c;
import B1.m;
import I8.B;
import I8.C0107g;
import I8.z;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.bumptech.glide.d;
import io.sentry.android.core.Z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import u1.C1753c;
import u1.C1757g;
import z1.r;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f22023a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final HashSet f22024b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f22025c = {80, 75, 3, 4};

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f22026d = {31, -117, 8};

    public static C1570B a(String str, Callable callable, Z z9) {
        h hVar;
        C1570B b9 = null;
        if (str == null) {
            hVar = null;
        } else {
            hVar = C1757g.f23444b.a(str);
        }
        if (hVar != null) {
            b9 = new C1570B(hVar);
        }
        HashMap hashMap = f22023a;
        if (str != null && hashMap.containsKey(str)) {
            b9 = (C1570B) hashMap.get(str);
        }
        if (b9 != null) {
            if (z9 != null) {
                z9.run();
            }
            return b9;
        }
        C1570B b10 = new C1570B(callable, false);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            b10.b(new j(str, atomicBoolean, 0));
            b10.a(new j(str, atomicBoolean, 1));
            if (!atomicBoolean.get()) {
                hashMap.put(str, b10);
                if (hashMap.size() == 1) {
                    j();
                }
            }
        }
        return b10;
    }

    public static z b(Context context, String str, String str2) {
        h hVar;
        if (str2 == null) {
            hVar = null;
        } else {
            hVar = C1757g.f23444b.a(str2);
        }
        if (hVar != null) {
            return new z(hVar);
        }
        try {
            return c(context, context.getAssets().open(str), str2);
        } catch (IOException e9) {
            return new z((Throwable) e9);
        }
    }

    public static z c(Context context, InputStream inputStream, String str) {
        h hVar;
        if (str == null) {
            hVar = null;
        } else {
            hVar = C1757g.f23444b.a(str);
        }
        if (hVar != null) {
            return new z(hVar);
        }
        try {
            B b9 = d.b(d.E(inputStream));
            if (i(b9, f22025c).booleanValue()) {
                return g(context, new ZipInputStream(new C0107g(b9, 1)), str);
            }
            if (i(b9, f22026d).booleanValue()) {
                return d(new GZIPInputStream(new C0107g(b9, 1)), str);
            }
            String[] strArr = A1.d.f13e;
            return e(new e(b9), str, true);
        } catch (IOException e9) {
            return new z((Throwable) e9);
        }
    }

    public static z d(InputStream inputStream, String str) {
        B b9 = d.b(d.E(inputStream));
        String[] strArr = A1.d.f13e;
        return e(new e(b9), str, true);
    }

    public static z e(e eVar, String str, boolean z9) {
        h hVar;
        if (str == null) {
            hVar = null;
        } else {
            try {
                hVar = C1757g.f23444b.a(str);
            } catch (Exception e9) {
                z zVar = new z((Throwable) e9);
                if (z9) {
                    m.b(eVar);
                }
                return zVar;
            } catch (Throwable th) {
                if (z9) {
                    m.b(eVar);
                }
                throw th;
            }
        }
        if (hVar != null) {
            z zVar2 = new z(hVar);
            if (z9) {
                m.b(eVar);
            }
            return zVar2;
        }
        h a3 = r.a(eVar);
        if (str != null) {
            C1757g.f23444b.f23445a.k(str, a3);
        }
        z zVar3 = new z(a3);
        if (z9) {
            m.b(eVar);
        }
        return zVar3;
    }

    public static z f(Context context, String str, int i6) {
        h hVar;
        if (str == null) {
            hVar = null;
        } else {
            hVar = C1757g.f23444b.a(str);
        }
        if (hVar != null) {
            return new z(hVar);
        }
        try {
            B b9 = d.b(d.E(context.getResources().openRawResource(i6)));
            if (i(b9, f22025c).booleanValue()) {
                return g(context, new ZipInputStream(new C0107g(b9, 1)), str);
            }
            if (i(b9, f22026d).booleanValue()) {
                try {
                    return d(new GZIPInputStream(new C0107g(b9, 1)), str);
                } catch (IOException e9) {
                    return new z((Throwable) e9);
                }
            } else {
                String[] strArr = A1.d.f13e;
                return e(new e(b9), str, true);
            }
        } catch (Resources.NotFoundException e10) {
            return new z((Throwable) e10);
        }
    }

    public static z g(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return h(context, zipInputStream, str);
        } finally {
            m.b(zipInputStream);
        }
    }

    public static z h(Context context, ZipInputStream zipInputStream, String str) {
        h hVar;
        w wVar;
        FileOutputStream fileOutputStream;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (str == null) {
            hVar = null;
        } else {
            try {
                hVar = C1757g.f23444b.a(str);
            } catch (IOException e9) {
                return new z((Throwable) e9);
            }
        }
        if (hVar != null) {
            return new z(hVar);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        h hVar2 = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                B b9 = d.b(d.E(zipInputStream));
                String[] strArr = A1.d.f13e;
                hVar2 = e(new e(b9), (String) null, false).f22134a;
            } else {
                if (!name.contains(".png")) {
                    if (!name.contains(".webp") && !name.contains(".jpg")) {
                        if (!name.contains(".jpeg")) {
                            if (!name.contains(".ttf")) {
                                if (!name.contains(".otf")) {
                                    zipInputStream.closeEntry();
                                }
                            }
                            String[] split = name.split("/");
                            String str2 = split[split.length - 1];
                            String str3 = str2.split("\\.")[0];
                            if (context == null) {
                                return new z((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                            }
                            File file = new File(context.getCacheDir(), str2);
                            try {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                try {
                                    fileOutputStream = new FileOutputStream(file);
                                    byte[] bArr = new byte[4096];
                                    while (true) {
                                        int read = zipInputStream.read(bArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, read);
                                    }
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                    fileOutputStream2.close();
                                    Typeface createFromFile = Typeface.createFromFile(file);
                                    if (!file.delete()) {
                                        c.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                                    }
                                    hashMap2.put(str3, createFromFile);
                                } catch (Throwable th) {
                                    fileOutputStream2.close();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                c.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th2);
                            }
                        }
                    }
                }
                String[] split2 = name.split("/");
                hashMap.put(split2[split2.length - 1], BitmapFactory.decodeStream(zipInputStream));
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (hVar2 == null) {
            return new z((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) hVar2.c()).values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    wVar = null;
                    break;
                }
                wVar = (w) it.next();
                if (wVar.f22096d.equals(str4)) {
                    break;
                }
            }
            if (wVar != null) {
                wVar.f22098f = m.d((Bitmap) entry.getValue(), wVar.f22093a, wVar.f22094b);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            boolean z9 = false;
            for (C1753c cVar : hVar2.f22002f.values()) {
                if (cVar.f23432a.equals(entry2.getKey())) {
                    cVar.f23435d = (Typeface) entry2.getValue();
                    z9 = true;
                }
            }
            if (!z9) {
                c.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (hashMap.isEmpty()) {
            for (Map.Entry value : ((HashMap) hVar2.c()).entrySet()) {
                w wVar2 = (w) value.getValue();
                if (wVar2 == null) {
                    return null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                String str5 = wVar2.f22096d;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] decode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                        if (decodeByteArray != null) {
                            wVar2.f22098f = m.d(decodeByteArray, wVar2.f22093a, wVar2.f22094b);
                        }
                    } catch (IllegalArgumentException e10) {
                        c.c("data URL did not have correct base64 format.", e10);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            C1757g.f23444b.f23445a.k(str, hVar2);
        }
        return new z(hVar2);
        throw th;
    }

    public static Boolean i(B b9, byte[] bArr) {
        try {
            B b10 = d.b(new z(b9));
            for (byte b11 : bArr) {
                if (b10.e() != b11) {
                    return Boolean.FALSE;
                }
            }
            b10.close();
            return Boolean.TRUE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        } catch (Exception unused2) {
            c.f339a.getClass();
            return Boolean.FALSE;
        }
    }

    public static void j() {
        ArrayList arrayList = new ArrayList(f22024b);
        if (arrayList.size() > 0) {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public static String k(Context context, int i6) {
        String str;
        StringBuilder sb = new StringBuilder("rawRes");
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            str = "_night_";
        } else {
            str = "_day_";
        }
        sb.append(str);
        sb.append(i6);
        return sb.toString();
    }
}
