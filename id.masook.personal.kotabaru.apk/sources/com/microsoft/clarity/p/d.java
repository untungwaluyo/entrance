package com.microsoft.clarity.p;

import I7.m;
import I7.n;
import I7.s;
import S7.g;
import c8.h;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public abstract class d {
    public static File a(e eVar, String str, boolean z9, boolean z10, int i6) {
        File parentFile;
        if ((i6 & 2) != 0) {
            z9 = false;
        }
        if ((i6 & 4) != 0) {
            z10 = false;
        }
        c cVar = (c) eVar;
        cVar.getClass();
        k.f(str, "filename");
        File file = new File(cVar.a(str));
        if ((z9 || z10) && (parentFile = file.getParentFile()) != null) {
            parentFile.mkdirs();
        }
        if (z10) {
            file.createNewFile();
        }
        return file;
    }

    public static List a(c cVar, String str, long j, int i6) {
        if ((i6 & 1) != 0) {
            str = "";
        }
        if ((i6 & 2) != 0) {
            j = 0;
        }
        k.f(str, "prefix");
        File[] listFiles = new File(m.i0(String.valueOf(File.separatorChar), 62, new String[]{cVar.f15260a, str})).listFiles();
        if (listFiles == null) {
            return s.f2836a;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            if (file.lastModified() > j) {
                arrayList.add(file);
            }
        }
        return n.p0(arrayList);
    }

    public static List a(e eVar, String str, int i6) {
        if ((i6 & 1) != 0) {
            str = "";
        }
        c cVar = (c) eVar;
        cVar.getClass();
        k.f(str, "prefix");
        return h.s(new g(new g(new File(m.i0(String.valueOf(File.separatorChar), 62, new String[]{cVar.f15260a, str})), S7.h.f5390a, 0), new b(false)));
    }
}
