package io.sentry.internal.modules;

import android.support.v4.media.session.i;
import io.sentry.ILogger;
import io.sentry.S1;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class c extends d {

    /* renamed from: e  reason: collision with root package name */
    public final Pattern f19003e = Pattern.compile(".*/(.+)!/META-INF/MANIFEST.MF");

    /* renamed from: f  reason: collision with root package name */
    public final Pattern f19004f = Pattern.compile("(.*?)-(\\d+\\.\\d+.*).jar");

    /* renamed from: g  reason: collision with root package name */
    public final ClassLoader f19005g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(ILogger iLogger) {
        super(iLogger);
        ClassLoader classLoader = c.class.getClassLoader();
        this.f19005g = i.h(classLoader);
    }

    public final Map b() {
        String str;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f19005g.getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                Matcher matcher = this.f19003e.matcher(resources.nextElement().toString());
                b bVar = null;
                if (!matcher.matches() || matcher.groupCount() != 1) {
                    str = null;
                } else {
                    str = matcher.group(1);
                }
                if (str != null) {
                    Matcher matcher2 = this.f19004f.matcher(str);
                    if (matcher2.matches() && matcher2.groupCount() == 2) {
                        bVar = new b(matcher2.group(1), matcher2.group(2));
                    }
                }
                if (bVar != null) {
                    arrayList.add(bVar);
                }
            }
        } catch (Throwable th) {
            this.f19007a.q(S1.ERROR, "Unable to detect modules via manifest files.", th);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar2 = (b) it.next();
            hashMap.put(bVar2.f19001a, bVar2.f19002b);
        }
        return hashMap;
    }
}
