package n4;

import S.a;
import com.facebook.stetho.common.Utf8Charset;
import g6.C1000p;
import h4.h;
import h4.j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import k4.K0;
import l4.c;

/* renamed from: n4.a  reason: case insensitive filesystem */
public final class C1443a {

    /* renamed from: e  reason: collision with root package name */
    public static final Charset f20826e = Charset.forName(Utf8Charset.NAME);

    /* renamed from: f  reason: collision with root package name */
    public static final int f20827f = 15;

    /* renamed from: g  reason: collision with root package name */
    public static final c f20828g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public static final a f20829h = new a(7);

    /* renamed from: i  reason: collision with root package name */
    public static final h f20830i = new h(3);

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f20831a = new AtomicInteger(0);

    /* renamed from: b  reason: collision with root package name */
    public final C1444b f20832b;

    /* renamed from: c  reason: collision with root package name */
    public final C1000p f20833c;

    /* renamed from: d  reason: collision with root package name */
    public final j f20834d;

    public C1443a(C1444b bVar, C1000p pVar, j jVar) {
        this.f20832b = bVar;
        this.f20833c = pVar;
        this.f20834d = jVar;
    }

    public static void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String e(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), f20826e);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        throw th;
    }

    public static void f(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f20826e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        C1444b bVar = this.f20832b;
        arrayList.addAll(C1444b.e(((File) bVar.f20840f).listFiles()));
        arrayList.addAll(C1444b.e(((File) bVar.f20841g).listFiles()));
        a aVar = f20829h;
        Collections.sort(arrayList, aVar);
        List e9 = C1444b.e(((File) bVar.f20839e).listFiles());
        Collections.sort(e9, aVar);
        arrayList.addAll(e9);
        return arrayList;
    }

    public final NavigableSet c() {
        return new TreeSet(C1444b.e(((File) this.f20832b.f20838d).list())).descendingSet();
    }

    public final void d(K0 k02, String str, boolean z9) {
        String str2;
        C1444b bVar = this.f20832b;
        Q2.h hVar = this.f20833c.b().f22190a;
        f20828g.getClass();
        String g5 = c.f20440a.g(k02);
        String format = String.format(Locale.US, "%010d", new Object[]{Integer.valueOf(this.f20831a.getAndIncrement())});
        if (z9) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            f(bVar.b(str, A1.c.k("event", format, str2)), g5);
        } catch (IOException unused) {
        }
        h hVar2 = new h(4);
        bVar.getClass();
        File file = new File((File) bVar.f20838d, str);
        file.mkdirs();
        List<File> e9 = C1444b.e(file.listFiles(hVar2));
        Collections.sort(e9, new a(8));
        int size = e9.size();
        for (File file2 : e9) {
            if (size > hVar.f4766a) {
                C1444b.d(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
