package F0;

import A1.c;
import android.content.pm.PackageInfo;
import d4.C0846b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.jvm.internal.j;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static final C0846b f1062a = new C0846b(2);

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f1063b = {112, 114, 111, 0};

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f1064c = {112, 114, 109, 0};

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f1065d = {48, Framer.STDOUT_FRAME_PREFIX, 53, 0};

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f1066e = {48, Framer.STDOUT_FRAME_PREFIX, 48, 0};

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f1067f = {48, 48, 57, 0};

    /* renamed from: g  reason: collision with root package name */
    public static final byte[] f1068g = {48, 48, 53, 0};

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f1069h = {48, 48, Framer.STDOUT_FRAME_PREFIX, 0};

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f1070i = {48, 48, Framer.STDOUT_FRAME_PREFIX, 0};
    public static final byte[] j = {48, 48, Framer.STDERR_FRAME_PREFIX, 0};

    public static byte[] a(byte[] bArr) {
        DeflaterOutputStream deflaterOutputStream;
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr);
            deflaterOutputStream.close();
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
        throw th;
    }

    public static byte[] b(c[] cVarArr, byte[] bArr) {
        int i6 = 0;
        int i9 = 0;
        for (c cVar : cVarArr) {
            i9 += ((((cVar.f1059g * 2) + 7) & -8) / 8) + (cVar.f1057e * 2) + d(cVar.f1053a, cVar.f1054b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + cVar.f1058f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i9);
        if (Arrays.equals(bArr, f1067f)) {
            int length = cVarArr.length;
            while (i6 < length) {
                c cVar2 = cVarArr[i6];
                q(byteArrayOutputStream, cVar2, d(cVar2.f1053a, cVar2.f1054b, bArr));
                p(byteArrayOutputStream, cVar2);
                i6++;
            }
        } else {
            for (c cVar3 : cVarArr) {
                q(byteArrayOutputStream, cVar3, d(cVar3.f1053a, cVar3.f1054b, bArr));
            }
            int length2 = cVarArr.length;
            while (i6 < length2) {
                p(byteArrayOutputStream, cVarArr[i6]);
                i6++;
            }
        }
        if (byteArrayOutputStream.size() == i9) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i9);
    }

    public static boolean c(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            boolean z9 = true;
            for (File c9 : listFiles) {
                if (!c(c9) || !z9) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            }
            return z9;
        }
        file.delete();
        return true;
    }

    public static String d(String str, String str2, byte[] bArr) {
        String str3;
        byte[] bArr2 = f1069h;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f1068g;
        String str4 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            str3 = str4;
        } else {
            str3 = ":";
        }
        if (str.length() <= 0) {
            if (str4.equals(str3)) {
                return str2.replace(":", str4);
            }
            if (":".equals(str3)) {
                return str2.replace(str4, ":");
            }
            return str2;
        } else if (str2.equals("classes.dex")) {
            return str;
        } else {
            if (str2.contains(str4) || str2.contains(":")) {
                if (str4.equals(str3)) {
                    return str2.replace(":", str4);
                }
                if (":".equals(str3)) {
                    return str2.replace(str4, ":");
                }
                return str2;
            } else if (str2.endsWith(".apk")) {
                return str2;
            } else {
                StringBuilder b9 = z.e.b(str);
                if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                    str4 = ":";
                }
                return c.n(b9, str4, str2);
            }
        }
    }

    public static void e(PackageInfo packageInfo, File file) {
        DataOutputStream dataOutputStream;
        try {
            dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            dataOutputStream.writeLong(packageInfo.lastUpdateTime);
            dataOutputStream.close();
            return;
        } catch (IOException unused) {
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public static byte[] f(InputStream inputStream, int i6) {
        byte[] bArr = new byte[i6];
        int i9 = 0;
        while (i9 < i6) {
            int read = inputStream.read(bArr, i9, i6 - i9);
            if (read >= 0) {
                i9 += read;
            } else {
                throw new IllegalStateException(j.e(i6, "Not enough bytes to read: "));
            }
        }
        return bArr;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream, int i6) {
        int[] iArr = new int[i6];
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 += (int) m(byteArrayInputStream, 2);
            iArr[i10] = i9;
        }
        return iArr;
    }

    public static byte[] h(FileInputStream fileInputStream, int i6, int i9) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i9];
            byte[] bArr2 = new byte[2048];
            int i10 = 0;
            int i11 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i10 < i6) {
                int read = fileInputStream.read(bArr2);
                if (read >= 0) {
                    inflater.setInput(bArr2, 0, read);
                    i11 += inflater.inflate(bArr, i11, i9 - i11);
                    i10 += read;
                } else {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i6 + " bytes");
                }
            }
            if (i10 != i6) {
                throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i6 + " actual=" + i10);
            } else if (inflater.finished()) {
                inflater.end();
                return bArr;
            } else {
                throw new IllegalStateException("Inflater did not finish");
            }
        } catch (DataFormatException e9) {
            throw new IllegalStateException(e9.getMessage());
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static c[] i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, c[] cVarArr) {
        byte[] bArr3 = f1070i;
        if (Arrays.equals(bArr, bArr3)) {
            if (Arrays.equals(f1065d, bArr2)) {
                throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            } else if (Arrays.equals(bArr, bArr3)) {
                int m4 = (int) m(fileInputStream, 1);
                byte[] h5 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
                if (fileInputStream.read() <= 0) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h5);
                    try {
                        c[] j5 = j(byteArrayInputStream, m4, cVarArr);
                        byteArrayInputStream.close();
                        return j5;
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                } else {
                    throw new IllegalStateException("Content found after the end of file");
                }
            } else {
                throw new IllegalStateException("Unsupported meta version");
            }
        } else if (Arrays.equals(bArr, j)) {
            int m9 = (int) m(fileInputStream, 2);
            byte[] h9 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(h9);
                try {
                    c[] k2 = k(byteArrayInputStream2, bArr2, m9, cVarArr);
                    byteArrayInputStream2.close();
                    return k2;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported meta version");
        }
        throw th;
        throw th;
    }

    public static c[] j(ByteArrayInputStream byteArrayInputStream, int i6, c[] cVarArr) {
        int i9 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i6 == cVarArr.length) {
            String[] strArr = new String[i6];
            int[] iArr = new int[i6];
            for (int i10 = 0; i10 < i6; i10++) {
                int m4 = (int) m(byteArrayInputStream, 2);
                iArr[i10] = (int) m(byteArrayInputStream, 2);
                strArr[i10] = new String(f(byteArrayInputStream, m4), StandardCharsets.UTF_8);
            }
            while (i9 < i6) {
                c cVar = cVarArr[i9];
                if (cVar.f1054b.equals(strArr[i9])) {
                    int i11 = iArr[i9];
                    cVar.f1057e = i11;
                    cVar.f1060h = g(byteArrayInputStream, i11);
                    i9++;
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return cVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static c[] k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i6, c[] cVarArr) {
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i6 == cVarArr.length) {
            int i9 = 0;
            while (i9 < i6) {
                m(byteArrayInputStream, 2);
                String str2 = new String(f(byteArrayInputStream, (int) m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long m4 = m(byteArrayInputStream, 4);
                int m9 = (int) m(byteArrayInputStream, 2);
                c cVar = null;
                if (cVarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    int i10 = 0;
                    while (true) {
                        if (i10 >= cVarArr.length) {
                            break;
                        } else if (cVarArr[i10].f1054b.equals(str)) {
                            cVar = cVarArr[i10];
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
                if (cVar != null) {
                    cVar.f1056d = m4;
                    int[] g5 = g(byteArrayInputStream, m9);
                    if (Arrays.equals(bArr, f1069h)) {
                        cVar.f1057e = m9;
                        cVar.f1060h = g5;
                    }
                    i9++;
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str2));
                }
            }
            return cVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static c[] l(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, f1066e)) {
            int m4 = (int) m(fileInputStream, 1);
            byte[] h5 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h5);
                try {
                    c[] n5 = n(byteArrayInputStream, str, m4);
                    byteArrayInputStream.close();
                    return n5;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported version");
        }
        throw th;
    }

    public static long m(InputStream inputStream, int i6) {
        byte[] f9 = f(inputStream, i6);
        long j5 = 0;
        for (int i9 = 0; i9 < i6; i9++) {
            j5 += ((long) (f9[i9] & 255)) << (i9 * 8);
        }
        return j5;
    }

    public static c[] n(ByteArrayInputStream byteArrayInputStream, String str, int i6) {
        TreeMap treeMap;
        int i9;
        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
        int i10 = i6;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        c[] cVarArr = new c[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int m4 = (int) m(byteArrayInputStream2, 2);
            String str2 = str;
            cVarArr[i11] = new c(str2, new String(f(byteArrayInputStream2, (int) m(byteArrayInputStream2, 2)), StandardCharsets.UTF_8), m(byteArrayInputStream2, 4), m4, (int) m(byteArrayInputStream2, 4), (int) m(byteArrayInputStream2, 4), new int[m4], new TreeMap());
        }
        int i12 = 0;
        while (i12 < i10) {
            c cVar = cVarArr[i12];
            int available = byteArrayInputStream.available() - cVar.f1058f;
            int i13 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = cVar.f1061i;
                if (available2 <= available) {
                    break;
                }
                i13 += (int) m(byteArrayInputStream2, 2);
                treeMap.put(Integer.valueOf(i13), 1);
                for (int m9 = (int) m(byteArrayInputStream2, 2); m9 > 0; m9--) {
                    m(byteArrayInputStream2, 2);
                    int m10 = (int) m(byteArrayInputStream2, 1);
                    if (!(m10 == 6 || m10 == 7)) {
                        while (m10 > 0) {
                            m(byteArrayInputStream2, 1);
                            for (int m11 = (int) m(byteArrayInputStream2, 1); m11 > 0; m11--) {
                                m(byteArrayInputStream2, 2);
                            }
                            m10--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() == available) {
                cVar.f1060h = g(byteArrayInputStream2, cVar.f1057e);
                int i14 = cVar.f1059g;
                BitSet valueOf = BitSet.valueOf(f(byteArrayInputStream2, (((i14 * 2) + 7) & -8) / 8));
                for (int i15 = 0; i15 < i14; i15++) {
                    if (valueOf.get(i15)) {
                        i9 = 2;
                    } else {
                        i9 = 0;
                    }
                    if (valueOf.get(i15 + i14)) {
                        i9 |= 4;
                    }
                    if (i9 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i15));
                        if (num == null) {
                            num = 0;
                        }
                        treeMap.put(Integer.valueOf(i15), Integer.valueOf(i9 | num.intValue()));
                    }
                }
                i12++;
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return cVarArr;
    }

    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, c[] cVarArr) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        long j5;
        ArrayList arrayList;
        int length;
        ByteArrayOutputStream byteArrayOutputStream2;
        Throwable th4;
        ByteArrayOutputStream byteArrayOutputStream3;
        Throwable th5;
        ByteArrayOutputStream byteArrayOutputStream4 = byteArrayOutputStream;
        byte[] bArr2 = bArr;
        c[] cVarArr2 = cVarArr;
        byte[] bArr3 = f1065d;
        int i6 = 0;
        if (Arrays.equals(bArr2, bArr3)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
            try {
                v(byteArrayOutputStream5, cVarArr2.length);
                int i9 = 2;
                int i10 = 2;
                for (c cVar : cVarArr2) {
                    u(byteArrayOutputStream5, cVar.f1055c, 4);
                    u(byteArrayOutputStream5, cVar.f1056d, 4);
                    u(byteArrayOutputStream5, (long) cVar.f1059g, 4);
                    String d9 = d(cVar.f1053a, cVar.f1054b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = d9.getBytes(charset).length;
                    v(byteArrayOutputStream5, length2);
                    i10 = i10 + 14 + length2;
                    byteArrayOutputStream5.write(d9.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream5.toByteArray();
                if (i10 == byteArray.length) {
                    k kVar = new k(1, byteArray, false);
                    byteArrayOutputStream5.close();
                    arrayList2.add(kVar);
                    ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < cVarArr2.length) {
                        try {
                            c cVar2 = cVarArr2[i11];
                            v(byteArrayOutputStream6, i11);
                            v(byteArrayOutputStream6, cVar2.f1057e);
                            i12 = i12 + 4 + (cVar2.f1057e * 2);
                            int[] iArr = cVar2.f1060h;
                            int length3 = iArr.length;
                            int i13 = 0;
                            while (i6 < length3) {
                                int i14 = iArr[i6];
                                v(byteArrayOutputStream6, i14 - i13);
                                i6++;
                                i13 = i14;
                            }
                            i11++;
                            i6 = 0;
                        } catch (Throwable th6) {
                            th2.addSuppressed(th6);
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream6.toByteArray();
                    if (i12 == byteArray2.length) {
                        k kVar2 = new k(3, byteArray2, true);
                        byteArrayOutputStream6.close();
                        arrayList2.add(kVar2);
                        ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream();
                        int i15 = 0;
                        int i16 = 0;
                        while (i15 < cVarArr2.length) {
                            try {
                                c cVar3 = cVarArr2[i15];
                                int i17 = 0;
                                for (Map.Entry value : cVar3.f1061i.entrySet()) {
                                    i17 |= ((Integer) value.getValue()).intValue();
                                }
                                byteArrayOutputStream2 = new ByteArrayOutputStream();
                                r(byteArrayOutputStream2, i17, cVar3);
                                byte[] byteArray3 = byteArrayOutputStream2.toByteArray();
                                byteArrayOutputStream2.close();
                                byteArrayOutputStream3 = new ByteArrayOutputStream();
                                s(byteArrayOutputStream3, cVar3);
                                byte[] byteArray4 = byteArrayOutputStream3.toByteArray();
                                byteArrayOutputStream3.close();
                                v(byteArrayOutputStream7, i15);
                                int length4 = byteArray3.length + i9 + byteArray4.length;
                                int i18 = i16 + 6;
                                ArrayList arrayList4 = arrayList3;
                                u(byteArrayOutputStream7, (long) length4, 4);
                                v(byteArrayOutputStream7, i17);
                                byteArrayOutputStream7.write(byteArray3);
                                byteArrayOutputStream7.write(byteArray4);
                                i16 = i18 + length4;
                                i15++;
                                arrayList3 = arrayList4;
                                i9 = 2;
                            } catch (Throwable th7) {
                                th3.addSuppressed(th7);
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream7.toByteArray();
                        if (i16 == byteArray5.length) {
                            k kVar3 = new k(4, byteArray5, true);
                            byteArrayOutputStream7.close();
                            arrayList2.add(kVar3);
                            long j9 = (long) 4;
                            long size = j9 + j9 + 4 + ((long) (arrayList2.size() * 16));
                            u(byteArrayOutputStream4, (long) arrayList2.size(), 4);
                            int i19 = 0;
                            while (i19 < arrayList2.size()) {
                                k kVar4 = (k) arrayList2.get(i19);
                                int i20 = kVar4.f1082a;
                                if (i20 == 1) {
                                    j5 = 0;
                                } else if (i20 == 2) {
                                    j5 = 1;
                                } else if (i20 == 3) {
                                    j5 = 2;
                                } else if (i20 == 4) {
                                    j5 = 3;
                                } else if (i20 == 5) {
                                    j5 = 4;
                                } else {
                                    throw null;
                                }
                                u(byteArrayOutputStream4, j5, 4);
                                u(byteArrayOutputStream4, size, 4);
                                byte[] bArr4 = kVar4.f1083b;
                                if (kVar4.f1084c) {
                                    long length5 = (long) bArr4.length;
                                    byte[] a3 = a(bArr4);
                                    arrayList = arrayList5;
                                    arrayList.add(a3);
                                    u(byteArrayOutputStream4, (long) a3.length, 4);
                                    u(byteArrayOutputStream4, length5, 4);
                                    length = a3.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr4);
                                    u(byteArrayOutputStream4, (long) bArr4.length, 4);
                                    u(byteArrayOutputStream4, 0, 4);
                                    length = bArr4.length;
                                }
                                size += (long) length;
                                i19++;
                                arrayList5 = arrayList;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i21 = 0; i21 < arrayList6.size(); i21++) {
                                byteArrayOutputStream4.write((byte[]) arrayList6.get(i21));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i16 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray.length);
            } catch (Throwable th8) {
                th.addSuppressed(th8);
            }
        } else {
            byte[] bArr5 = f1066e;
            if (Arrays.equals(bArr2, bArr5)) {
                byte[] b9 = b(cVarArr2, bArr5);
                u(byteArrayOutputStream4, (long) cVarArr2.length, 1);
                u(byteArrayOutputStream4, (long) b9.length, 4);
                byte[] a7 = a(b9);
                u(byteArrayOutputStream4, (long) a7.length, 4);
                byteArrayOutputStream4.write(a7);
                return true;
            }
            byte[] bArr6 = f1068g;
            if (Arrays.equals(bArr2, bArr6)) {
                u(byteArrayOutputStream4, (long) cVarArr2.length, 1);
                for (c cVar4 : cVarArr2) {
                    String d10 = d(cVar4.f1053a, cVar4.f1054b, bArr6);
                    Charset charset2 = StandardCharsets.UTF_8;
                    v(byteArrayOutputStream4, d10.getBytes(charset2).length);
                    v(byteArrayOutputStream4, cVar4.f1060h.length);
                    u(byteArrayOutputStream4, (long) (cVar4.f1061i.size() * 4), 4);
                    u(byteArrayOutputStream4, cVar4.f1055c, 4);
                    byteArrayOutputStream4.write(d10.getBytes(charset2));
                    for (Integer intValue : cVar4.f1061i.keySet()) {
                        v(byteArrayOutputStream4, intValue.intValue());
                        v(byteArrayOutputStream4, 0);
                    }
                    for (int v9 : cVar4.f1060h) {
                        v(byteArrayOutputStream4, v9);
                    }
                }
                return true;
            }
            byte[] bArr7 = f1067f;
            if (Arrays.equals(bArr2, bArr7)) {
                byte[] b10 = b(cVarArr2, bArr7);
                u(byteArrayOutputStream4, (long) cVarArr2.length, 1);
                u(byteArrayOutputStream4, (long) b10.length, 4);
                byte[] a9 = a(b10);
                u(byteArrayOutputStream4, (long) a9.length, 4);
                byteArrayOutputStream4.write(a9);
                return true;
            }
            byte[] bArr8 = f1069h;
            if (!Arrays.equals(bArr2, bArr8)) {
                return false;
            }
            v(byteArrayOutputStream4, cVarArr2.length);
            for (c cVar5 : cVarArr2) {
                String d11 = d(cVar5.f1053a, cVar5.f1054b, bArr8);
                Charset charset3 = StandardCharsets.UTF_8;
                v(byteArrayOutputStream4, d11.getBytes(charset3).length);
                TreeMap treeMap = cVar5.f1061i;
                v(byteArrayOutputStream4, treeMap.size());
                v(byteArrayOutputStream4, cVar5.f1060h.length);
                u(byteArrayOutputStream4, cVar5.f1055c, 4);
                byteArrayOutputStream4.write(d11.getBytes(charset3));
                for (Integer intValue2 : treeMap.keySet()) {
                    v(byteArrayOutputStream4, intValue2.intValue());
                }
                for (int v10 : cVar5.f1060h) {
                    v(byteArrayOutputStream4, v10);
                }
            }
            return true;
        }
        throw th2;
        throw th4;
        throw th;
        throw th5;
        throw th3;
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, c cVar) {
        s(byteArrayOutputStream, cVar);
        int[] iArr = cVar.f1060h;
        int length = iArr.length;
        int i6 = 0;
        int i9 = 0;
        while (i6 < length) {
            int i10 = iArr[i6];
            v(byteArrayOutputStream, i10 - i9);
            i6++;
            i9 = i10;
        }
        int i11 = cVar.f1059g;
        byte[] bArr = new byte[((((i11 * 2) + 7) & -8) / 8)];
        for (Map.Entry entry : cVar.f1061i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i12 = intValue / 8;
                bArr[i12] = (byte) (bArr[i12] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i13 = intValue + i11;
                int i14 = i13 / 8;
                bArr[i14] = (byte) ((1 << (i13 % 8)) | bArr[i14]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, c cVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        v(byteArrayOutputStream, str.getBytes(charset).length);
        v(byteArrayOutputStream, cVar.f1057e);
        u(byteArrayOutputStream, (long) cVar.f1058f, 4);
        u(byteArrayOutputStream, cVar.f1055c, 4);
        u(byteArrayOutputStream, (long) cVar.f1059g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, int i6, c cVar) {
        int bitCount = Integer.bitCount(i6 & -2);
        int i9 = cVar.f1059g;
        byte[] bArr = new byte[((((bitCount * i9) + 7) & -8) / 8)];
        for (Map.Entry entry : cVar.f1061i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i10 = 0;
            for (int i11 = 1; i11 <= 4; i11 <<= 1) {
                if (!(i11 == 1 || (i11 & i6) == 0)) {
                    if ((i11 & intValue2) == i11) {
                        int i12 = (i10 * i9) + intValue;
                        int i13 = i12 / 8;
                        bArr[i13] = (byte) ((1 << (i12 % 8)) | bArr[i13]);
                    }
                    i10++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, c cVar) {
        int i6 = 0;
        for (Map.Entry entry : cVar.f1061i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                v(byteArrayOutputStream, intValue - i6);
                v(byteArrayOutputStream, 0);
                i6 = intValue;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:213:0x025e, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x0261, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x0264, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x027d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:?, code lost:
        r7.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x028c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:?, code lost:
        r5.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0299, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:?, code lost:
        r4.addSuppressed(r0);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:199:0x0240, B:228:0x0279] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:201:0x0243, B:238:0x0288] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:203:0x0246, B:247:0x0295] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x015f A[SYNTHETIC, Splitter:B:109:0x015f] */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0194 A[Catch:{ all -> 0x0181, all -> 0x018e, FileNotFoundException -> 0x017f, IOException -> 0x017c, IllegalStateException -> 0x017a }] */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x0279 A[SYNTHETIC, Splitter:B:228:0x0279] */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x0288 A[SYNTHETIC, Splitter:B:238:0x0288] */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x02c1  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x02d6 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00e6 A[SYNTHETIC, Splitter:B:58:0x00e6] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void t(android.content.Context r16, java.util.concurrent.Executor r17, F0.d r18, boolean r19) {
        /*
            r1 = r16
            r8 = r18
            android.content.Context r0 = r16.getApplicationContext()
            java.lang.String r2 = r0.getPackageName()
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()
            android.content.res.AssetManager r9 = r0.getAssets()
            java.io.File r0 = new java.io.File
            java.lang.String r3 = r3.sourceDir
            r0.<init>(r3)
            java.lang.String r6 = r0.getName()
            android.content.pm.PackageManager r0 = r16.getPackageManager()
            r11 = 0
            android.content.pm.PackageInfo r12 = r0.getPackageInfo(r2, r11)     // Catch:{ NameNotFoundException -> 0x02df }
            java.io.File r13 = r16.getFilesDir()
            r14 = 0
            r15 = 1
            if (r19 != 0) goto L_0x007a
            java.io.File r0 = new java.io.File
            java.lang.String r3 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r13, r3)
            boolean r3 = r0.exists()
            if (r3 != 0) goto L_0x003f
        L_0x003d:
            r0 = 0
            goto L_0x006e
        L_0x003f:
            java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch:{ IOException -> 0x0060 }
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0060 }
            r4.<init>(r0)     // Catch:{ IOException -> 0x0060 }
            r3.<init>(r4)     // Catch:{ IOException -> 0x0060 }
            long r4 = r3.readLong()     // Catch:{ all -> 0x0062 }
            r3.close()     // Catch:{ IOException -> 0x0060 }
            long r10 = r12.lastUpdateTime
            int r0 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r0 != 0) goto L_0x0058
            r0 = 1
            goto L_0x0059
        L_0x0058:
            r0 = 0
        L_0x0059:
            if (r0 == 0) goto L_0x006e
            r3 = 2
            r8.d(r3, r14)
            goto L_0x006e
        L_0x0060:
            goto L_0x003d
        L_0x0062:
            r0 = move-exception
            r4 = r0
            r3.close()     // Catch:{ all -> 0x0068 }
            goto L_0x006d
        L_0x0068:
            r0 = move-exception
            r3 = r0
            r4.addSuppressed(r3)     // Catch:{ IOException -> 0x0060 }
        L_0x006d:
            throw r4     // Catch:{ IOException -> 0x0060 }
        L_0x006e:
            if (r0 != 0) goto L_0x0071
            goto L_0x007a
        L_0x0071:
            r16.getPackageName()
            r2 = 0
            F0.j.c(r1, r2)
            goto L_0x02de
        L_0x007a:
            r16.getPackageName()
            java.io.File r0 = new java.io.File
            java.io.File r3 = new java.io.File
            java.lang.String r4 = "/data/misc/profiles/cur/0"
            r3.<init>(r4, r2)
            java.lang.String r2 = "primary.prof"
            r0.<init>(r3, r2)
            F0.b r10 = new F0.b
            java.lang.String r11 = "dexopt/baseline.prof"
            r2 = r10
            r3 = r9
            r4 = r17
            r5 = r18
            r7 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            byte[] r2 = r10.f1047c
            if (r2 != 0) goto L_0x00aa
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 3
            r10.b(r2, r0)
        L_0x00a7:
            r6 = 1
            goto L_0x02d3
        L_0x00aa:
            boolean r3 = r0.exists()
            r4 = 4
            if (r3 == 0) goto L_0x00bb
            boolean r0 = r0.canWrite()
            if (r0 != 0) goto L_0x00c8
            r10.b(r4, r14)
            goto L_0x00a7
        L_0x00bb:
            boolean r0 = r0.createNewFile()     // Catch:{ IOException -> 0x00c5 }
            if (r0 != 0) goto L_0x00c8
            r10.b(r4, r14)     // Catch:{ IOException -> 0x00c5 }
            goto L_0x00a7
        L_0x00c5:
            r6 = 1
            goto L_0x02d0
        L_0x00c8:
            r10.f1050f = r15
            byte[] r3 = f1063b
            r5 = 6
            java.io.FileInputStream r0 = r10.a(r9, r11)     // Catch:{ FileNotFoundException -> 0x00da, IOException -> 0x00d3 }
            r6 = r0
            goto L_0x00e0
        L_0x00d3:
            r0 = move-exception
            r6 = r0
            r7 = 7
            r8.d(r7, r6)
            goto L_0x00df
        L_0x00da:
            r0 = move-exception
            r6 = r0
            r8.d(r5, r6)
        L_0x00df:
            r6 = r14
        L_0x00e0:
            java.lang.String r7 = "Invalid magic"
            r11 = 8
            if (r6 == 0) goto L_0x013f
            byte[] r0 = f(r6, r4)     // Catch:{ IOException -> 0x010d, IllegalStateException -> 0x010b }
            boolean r0 = java.util.Arrays.equals(r3, r0)     // Catch:{ IOException -> 0x010d, IllegalStateException -> 0x010b }
            if (r0 == 0) goto L_0x010f
            byte[] r0 = f(r6, r4)     // Catch:{ IOException -> 0x010d, IllegalStateException -> 0x010b }
            java.lang.String r5 = r10.f1049e     // Catch:{ IOException -> 0x010d, IllegalStateException -> 0x010b }
            F0.c[] r5 = l(r6, r0, r5)     // Catch:{ IOException -> 0x010d, IllegalStateException -> 0x010b }
            r6.close()     // Catch:{ IOException -> 0x00fe }
            goto L_0x0131
        L_0x00fe:
            r0 = move-exception
            r6 = r0
            r15 = 7
            r8.d(r15, r6)
            goto L_0x0131
        L_0x0105:
            r1 = r0
            goto L_0x0134
        L_0x0107:
            r15 = 7
            goto L_0x0126
        L_0x0109:
            r0 = move-exception
            goto L_0x0105
        L_0x010b:
            r0 = move-exception
            goto L_0x0115
        L_0x010d:
            r0 = move-exception
            goto L_0x0107
        L_0x010f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x010d, IllegalStateException -> 0x010b }
            r0.<init>(r7)     // Catch:{ IOException -> 0x010d, IllegalStateException -> 0x010b }
            throw r0     // Catch:{ IOException -> 0x010d, IllegalStateException -> 0x010b }
        L_0x0115:
            r8.d(r11, r0)     // Catch:{ all -> 0x0123 }
            r6.close()     // Catch:{ IOException -> 0x011c }
            goto L_0x0130
        L_0x011c:
            r0 = move-exception
            r5 = r0
            r15 = 7
        L_0x011f:
            r8.d(r15, r5)
            goto L_0x0130
        L_0x0123:
            r0 = move-exception
            r15 = 7
            goto L_0x0105
        L_0x0126:
            r8.d(r15, r0)     // Catch:{ all -> 0x0109 }
            r6.close()     // Catch:{ IOException -> 0x012d }
            goto L_0x0130
        L_0x012d:
            r0 = move-exception
            r5 = r0
            goto L_0x011f
        L_0x0130:
            r5 = r14
        L_0x0131:
            r10.f1051g = r5
            goto L_0x013f
        L_0x0134:
            r6.close()     // Catch:{ IOException -> 0x0138 }
            goto L_0x013e
        L_0x0138:
            r0 = move-exception
            r2 = r0
            r3 = 7
            r8.d(r3, r2)
        L_0x013e:
            throw r1
        L_0x013f:
            F0.c[] r0 = r10.f1051g
            if (r0 == 0) goto L_0x01ad
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 24
            if (r5 >= r6) goto L_0x014b
            goto L_0x01ad
        L_0x014b:
            r15 = 31
            if (r5 < r15) goto L_0x0150
            goto L_0x0157
        L_0x0150:
            if (r5 == r6) goto L_0x0157
            r6 = 25
            if (r5 == r6) goto L_0x0157
            goto L_0x01ad
        L_0x0157:
            java.lang.String r5 = "dexopt/baseline.profm"
            java.io.FileInputStream r5 = r10.a(r9, r5)     // Catch:{ FileNotFoundException -> 0x017f, IOException -> 0x017c, IllegalStateException -> 0x017a }
            if (r5 == 0) goto L_0x0194
            byte[] r6 = f1064c     // Catch:{ all -> 0x0181 }
            byte[] r9 = f(r5, r4)     // Catch:{ all -> 0x0181 }
            boolean r6 = java.util.Arrays.equals(r6, r9)     // Catch:{ all -> 0x0181 }
            if (r6 == 0) goto L_0x0184
            byte[] r4 = f(r5, r4)     // Catch:{ all -> 0x0181 }
            F0.c[] r0 = i(r5, r4, r2, r0)     // Catch:{ all -> 0x0181 }
            r10.f1051g = r0     // Catch:{ all -> 0x0181 }
            r5.close()     // Catch:{ FileNotFoundException -> 0x017f, IOException -> 0x017c, IllegalStateException -> 0x017a }
            r0 = r10
            goto L_0x01aa
        L_0x017a:
            r0 = move-exception
            goto L_0x019a
        L_0x017c:
            r0 = move-exception
            r2 = 7
            goto L_0x01a0
        L_0x017f:
            r0 = move-exception
            goto L_0x01a4
        L_0x0181:
            r0 = move-exception
            r2 = r0
            goto L_0x018a
        L_0x0184:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0181 }
            r0.<init>(r7)     // Catch:{ all -> 0x0181 }
            throw r0     // Catch:{ all -> 0x0181 }
        L_0x018a:
            r5.close()     // Catch:{ all -> 0x018e }
            goto L_0x0193
        L_0x018e:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ FileNotFoundException -> 0x017f, IOException -> 0x017c, IllegalStateException -> 0x017a }
        L_0x0193:
            throw r2     // Catch:{ FileNotFoundException -> 0x017f, IOException -> 0x017c, IllegalStateException -> 0x017a }
        L_0x0194:
            if (r5 == 0) goto L_0x01a9
            r5.close()     // Catch:{ FileNotFoundException -> 0x017f, IOException -> 0x017c, IllegalStateException -> 0x017a }
            goto L_0x01a9
        L_0x019a:
            r10.f1051g = r14
            r8.d(r11, r0)
            goto L_0x01a9
        L_0x01a0:
            r8.d(r2, r0)
            goto L_0x01a9
        L_0x01a4:
            r2 = 9
            r8.d(r2, r0)
        L_0x01a9:
            r0 = r14
        L_0x01aa:
            if (r0 == 0) goto L_0x01ad
            r10 = r0
        L_0x01ad:
            F0.d r2 = r10.f1046b
            F0.c[] r0 = r10.f1051g
            java.lang.String r4 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?"
            if (r0 == 0) goto L_0x0205
            byte[] r5 = r10.f1047c
            if (r5 != 0) goto L_0x01ba
            goto L_0x0205
        L_0x01ba:
            boolean r6 = r10.f1050f
            if (r6 == 0) goto L_0x01ff
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x01db, IllegalStateException -> 0x01d9 }
            r6.<init>()     // Catch:{ IOException -> 0x01db, IllegalStateException -> 0x01d9 }
            r6.write(r3)     // Catch:{ all -> 0x01de }
            r6.write(r5)     // Catch:{ all -> 0x01de }
            boolean r0 = o(r6, r5, r0)     // Catch:{ all -> 0x01de }
            if (r0 != 0) goto L_0x01e1
            r0 = 5
            r2.d(r0, r14)     // Catch:{ all -> 0x01de }
            r10.f1051g = r14     // Catch:{ all -> 0x01de }
            r6.close()     // Catch:{ IOException -> 0x01db, IllegalStateException -> 0x01d9 }
            goto L_0x0205
        L_0x01d9:
            r0 = move-exception
            goto L_0x01f5
        L_0x01db:
            r0 = move-exception
            r3 = 7
            goto L_0x01f9
        L_0x01de:
            r0 = move-exception
            r3 = r0
            goto L_0x01eb
        L_0x01e1:
            byte[] r0 = r6.toByteArray()     // Catch:{ all -> 0x01de }
            r10.f1052h = r0     // Catch:{ all -> 0x01de }
            r6.close()     // Catch:{ IOException -> 0x01db, IllegalStateException -> 0x01d9 }
            goto L_0x01fc
        L_0x01eb:
            r6.close()     // Catch:{ all -> 0x01ef }
            goto L_0x01f4
        L_0x01ef:
            r0 = move-exception
            r5 = r0
            r3.addSuppressed(r5)     // Catch:{ IOException -> 0x01db, IllegalStateException -> 0x01d9 }
        L_0x01f4:
            throw r3     // Catch:{ IOException -> 0x01db, IllegalStateException -> 0x01d9 }
        L_0x01f5:
            r2.d(r11, r0)
            goto L_0x01fc
        L_0x01f9:
            r2.d(r3, r0)
        L_0x01fc:
            r10.f1051g = r14
            goto L_0x0205
        L_0x01ff:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L_0x0205:
            byte[] r0 = r10.f1052h
            if (r0 != 0) goto L_0x020d
            r2 = 0
            r6 = 1
            goto L_0x02bf
        L_0x020d:
            boolean r2 = r10.f1050f
            if (r2 == 0) goto L_0x02ca
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ FileNotFoundException -> 0x02af, IOException -> 0x02ac }
            r2.<init>(r0)     // Catch:{ FileNotFoundException -> 0x02af, IOException -> 0x02ac }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x029f }
            java.io.File r0 = r10.f1048d     // Catch:{ all -> 0x029f }
            r3.<init>(r0)     // Catch:{ all -> 0x029f }
            java.nio.channels.FileChannel r4 = r3.getChannel()     // Catch:{ all -> 0x0292 }
            java.nio.channels.FileLock r5 = r4.tryLock()     // Catch:{ all -> 0x0283 }
            if (r5 == 0) goto L_0x026a
            boolean r0 = r5.isValid()     // Catch:{ all -> 0x026c }
            if (r0 == 0) goto L_0x026a
            r0 = 512(0x200, float:7.175E-43)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x026c }
        L_0x0231:
            int r6 = r2.read(r0)     // Catch:{ all -> 0x026c }
            if (r6 <= 0) goto L_0x023c
            r7 = 0
            r3.write(r0, r7, r6)     // Catch:{ all -> 0x026c }
            goto L_0x0231
        L_0x023c:
            r6 = 1
            r10.b(r6, r14)     // Catch:{ all -> 0x0267 }
            r5.close()     // Catch:{ all -> 0x0264 }
            r4.close()     // Catch:{ all -> 0x0261 }
            r3.close()     // Catch:{ all -> 0x025e }
            r2.close()     // Catch:{ FileNotFoundException -> 0x025a, IOException -> 0x0256 }
            r10.f1052h = r14
            r10.f1051g = r14
            r2 = 1
            goto L_0x02bf
        L_0x0253:
            r0 = move-exception
            goto L_0x02c5
        L_0x0256:
            r0 = move-exception
        L_0x0257:
            r2 = 7
            goto L_0x02b2
        L_0x025a:
            r0 = move-exception
        L_0x025b:
            r2 = 6
            goto L_0x02ba
        L_0x025e:
            r0 = move-exception
        L_0x025f:
            r3 = r0
            goto L_0x02a2
        L_0x0261:
            r0 = move-exception
        L_0x0262:
            r4 = r0
            goto L_0x0295
        L_0x0264:
            r0 = move-exception
        L_0x0265:
            r5 = r0
            goto L_0x0286
        L_0x0267:
            r0 = move-exception
        L_0x0268:
            r7 = r0
            goto L_0x0277
        L_0x026a:
            r6 = 1
            goto L_0x026f
        L_0x026c:
            r0 = move-exception
            r6 = 1
            goto L_0x0268
        L_0x026f:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0267 }
            java.lang.String r7 = "Unable to acquire a lock on the underlying file channel."
            r0.<init>(r7)     // Catch:{ all -> 0x0267 }
            throw r0     // Catch:{ all -> 0x0267 }
        L_0x0277:
            if (r5 == 0) goto L_0x0282
            r5.close()     // Catch:{ all -> 0x027d }
            goto L_0x0282
        L_0x027d:
            r0 = move-exception
            r5 = r0
            r7.addSuppressed(r5)     // Catch:{ all -> 0x0264 }
        L_0x0282:
            throw r7     // Catch:{ all -> 0x0264 }
        L_0x0283:
            r0 = move-exception
            r6 = 1
            goto L_0x0265
        L_0x0286:
            if (r4 == 0) goto L_0x0291
            r4.close()     // Catch:{ all -> 0x028c }
            goto L_0x0291
        L_0x028c:
            r0 = move-exception
            r4 = r0
            r5.addSuppressed(r4)     // Catch:{ all -> 0x0261 }
        L_0x0291:
            throw r5     // Catch:{ all -> 0x0261 }
        L_0x0292:
            r0 = move-exception
            r6 = 1
            goto L_0x0262
        L_0x0295:
            r3.close()     // Catch:{ all -> 0x0299 }
            goto L_0x029e
        L_0x0299:
            r0 = move-exception
            r3 = r0
            r4.addSuppressed(r3)     // Catch:{ all -> 0x025e }
        L_0x029e:
            throw r4     // Catch:{ all -> 0x025e }
        L_0x029f:
            r0 = move-exception
            r6 = 1
            goto L_0x025f
        L_0x02a2:
            r2.close()     // Catch:{ all -> 0x02a6 }
            goto L_0x02ab
        L_0x02a6:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)     // Catch:{ FileNotFoundException -> 0x025a, IOException -> 0x0256 }
        L_0x02ab:
            throw r3     // Catch:{ FileNotFoundException -> 0x025a, IOException -> 0x0256 }
        L_0x02ac:
            r0 = move-exception
            r6 = 1
            goto L_0x0257
        L_0x02af:
            r0 = move-exception
            r6 = 1
            goto L_0x025b
        L_0x02b2:
            r10.b(r2, r0)     // Catch:{ all -> 0x0253 }
        L_0x02b5:
            r10.f1052h = r14
            r10.f1051g = r14
            goto L_0x02be
        L_0x02ba:
            r10.b(r2, r0)     // Catch:{ all -> 0x0253 }
            goto L_0x02b5
        L_0x02be:
            r2 = 0
        L_0x02bf:
            if (r2 == 0) goto L_0x02d4
            e(r12, r13)
            goto L_0x02d4
        L_0x02c5:
            r10.f1052h = r14
            r10.f1051g = r14
            throw r0
        L_0x02ca:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L_0x02d0:
            r10.b(r4, r14)
        L_0x02d3:
            r2 = 0
        L_0x02d4:
            if (r2 == 0) goto L_0x02da
            if (r19 == 0) goto L_0x02da
            r11 = 1
            goto L_0x02db
        L_0x02da:
            r11 = 0
        L_0x02db:
            F0.j.c(r1, r11)
        L_0x02de:
            return
        L_0x02df:
            r0 = move-exception
            r2 = r0
            r3 = 7
            r8.d(r3, r2)
            r2 = 0
            F0.j.c(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.e.t(android.content.Context, java.util.concurrent.Executor, F0.d, boolean):void");
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, long j5, int i6) {
        byte[] bArr = new byte[i6];
        for (int i9 = 0; i9 < i6; i9++) {
            bArr[i9] = (byte) ((int) ((j5 >> (i9 * 8)) & 255));
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream, int i6) {
        u(byteArrayOutputStream, (long) i6, 2);
    }
}
