package com.facebook.stetho.dumpapp;

import A1.c;
import K5.h;
import K8.a;
import K8.b;
import K8.d;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Dumper {
    private final Map<String, DumperPlugin> mDumperPlugins;
    private final GlobalOptions mGlobalOptions;
    private final b mParser;

    /* JADX WARNING: type inference failed for: r0v0, types: [K8.b, java.lang.Object] */
    public Dumper(Iterable<DumperPlugin> iterable) {
        this(iterable, new Object());
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [K8.a, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0246 A[LOOP:5: B:111:0x0246->B:162:0x0246, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x00f7 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x010f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ec A[LOOP:2: B:34:0x00ec->B:36:0x00f1, LOOP_START, PHI: r8 
      PHI: (r8v38 int) = (r8v1 int), (r8v39 int) binds: [B:33:0x00ea, B:36:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int doDump(java.io.InputStream r17, java.io.PrintStream r18, java.io.PrintStream r19, java.lang.String[] r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r19
            K8.b r3 = r0.mParser
            com.facebook.stetho.dumpapp.GlobalOptions r4 = r0.mGlobalOptions
            K8.f r4 = r4.options
            K8.c r3 = (K8.c) r3
            r3.getClass()
            r4.getClass()
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.HashMap r6 = r4.f3620a
            java.util.Collection r6 = r6.values()
            r5.<init>(r6)
            java.util.Iterator r5 = r5.iterator()
        L_0x0023:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0035
            java.lang.Object r6 = r5.next()
            K8.e r6 = (K8.e) r6
            java.util.ArrayList r6 = r6.f3619e
            r6.clear()
            goto L_0x0023
        L_0x0035:
            r3.f3613b = r4
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.ArrayList r4 = r4.f3622c
            r5.<init>(r4)
            r3.f3614c = r5
            K8.a r4 = new K8.a
            r4.<init>()
            java.util.LinkedList r5 = new java.util.LinkedList
            r5.<init>()
            r4.f3610a = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.f3611b = r5
            r3.f3612a = r4
            r4 = 0
            if (r20 != 0) goto L_0x005b
            java.lang.String[] r5 = new java.lang.String[r4]
            goto L_0x005d
        L_0x005b:
            r5 = r20
        L_0x005d:
            K8.f r6 = r3.f3613b
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r8 = 0
            r9 = 0
        L_0x0066:
            int r10 = r5.length
            r11 = -1
            r12 = 1
            java.lang.String r13 = "--"
            java.lang.String r14 = "-"
            if (r8 >= r10) goto L_0x00fa
            r10 = r5[r8]
            boolean r15 = r13.equals(r10)
            if (r15 == 0) goto L_0x007d
            r7.add(r13)
        L_0x007a:
            r9 = 1
            goto L_0x00ea
        L_0x007d:
            boolean r13 = r14.equals(r10)
            if (r13 == 0) goto L_0x0087
            r7.add(r14)
            goto L_0x00ea
        L_0x0087:
            boolean r13 = r10.startsWith(r14)
            if (r13 == 0) goto L_0x00e7
            java.lang.String r13 = O3.b.r(r10)
            boolean r14 = r6.b(r13)
            if (r14 == 0) goto L_0x009b
            r7.add(r10)
            goto L_0x00ea
        L_0x009b:
            r14 = 61
            int r15 = r13.indexOf(r14)
            if (r15 == r11) goto L_0x00c9
            int r11 = r13.indexOf(r14)
            java.lang.String r11 = r13.substring(r4, r11)
            boolean r11 = r6.b(r11)
            if (r11 == 0) goto L_0x00c9
            int r11 = r10.indexOf(r14)
            java.lang.String r11 = r10.substring(r4, r11)
            r7.add(r11)
            int r11 = r10.indexOf(r14)
            int r11 = r11 + r12
            java.lang.String r10 = r10.substring(r11)
            r7.add(r10)
            goto L_0x00ea
        L_0x00c9:
            r11 = 2
            java.lang.String r13 = r10.substring(r4, r11)
            boolean r13 = r6.b(r13)
            if (r13 == 0) goto L_0x00e3
            java.lang.String r13 = r10.substring(r4, r11)
            r7.add(r13)
            java.lang.String r10 = r10.substring(r11)
            r7.add(r10)
            goto L_0x00ea
        L_0x00e3:
            r7.add(r10)
            goto L_0x007a
        L_0x00e7:
            r7.add(r10)
        L_0x00ea:
            if (r9 == 0) goto L_0x00f7
        L_0x00ec:
            int r8 = r8 + 1
            int r10 = r5.length
            if (r8 >= r10) goto L_0x00f7
            r10 = r5[r8]
            r7.add(r10)
            goto L_0x00ec
        L_0x00f7:
            int r8 = r8 + r12
            goto L_0x0066
        L_0x00fa:
            int r5 = r7.size()
            java.lang.String[] r5 = new java.lang.String[r5]
            java.lang.Object[] r5 = r7.toArray(r5)
            java.lang.String[] r5 = (java.lang.String[]) r5
            java.util.List r5 = java.util.Arrays.asList(r5)
            java.util.ListIterator r5 = r5.listIterator()
            r6 = 0
        L_0x010f:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0260
            java.lang.Object r7 = r5.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r8 = r13.equals(r7)
            if (r8 == 0) goto L_0x0124
        L_0x0121:
            r6 = 1
            goto L_0x0244
        L_0x0124:
            boolean r8 = r14.equals(r7)
            if (r8 == 0) goto L_0x012b
            goto L_0x0121
        L_0x012b:
            boolean r8 = r7.startsWith(r14)
            if (r8 == 0) goto L_0x023b
            K8.f r8 = r3.f3613b
            boolean r8 = r8.b(r7)
            if (r8 != 0) goto L_0x0141
            K8.a r6 = r3.f3612a
            java.util.LinkedList r6 = r6.f3610a
            r6.add(r7)
            goto L_0x0121
        L_0x0141:
            K8.f r8 = r3.f3613b
            boolean r8 = r8.b(r7)
            if (r8 == 0) goto L_0x022f
            K8.f r8 = r3.f3613b
            r8.getClass()
            java.lang.String r7 = O3.b.r(r7)
            java.util.HashMap r9 = r8.f3620a
            boolean r10 = r9.containsKey(r7)
            if (r10 == 0) goto L_0x0161
            java.lang.Object r7 = r9.get(r7)
            K8.e r7 = (K8.e) r7
            goto L_0x0169
        L_0x0161:
            java.util.HashMap r8 = r8.f3621b
            java.lang.Object r7 = r8.get(r7)
            K8.e r7 = (K8.e) r7
        L_0x0169:
            java.lang.Object r7 = r7.clone()
            K8.e r7 = (K8.e) r7
            K8.f r8 = r3.f3613b
            java.util.HashMap r8 = r8.f3623d
            java.lang.String r9 = r7.f3615a
            if (r9 != 0) goto L_0x0179
            java.lang.String r9 = r7.f3616b
        L_0x0179:
            java.lang.Object r8 = r8.get(r9)
            if (r8 != 0) goto L_0x0229
            int r8 = r7.f3618d
            if (r8 > 0) goto L_0x0186
            r9 = -2
            if (r8 != r9) goto L_0x0207
        L_0x0186:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x01ed
            java.lang.Object r8 = r5.next()
            java.lang.String r8 = (java.lang.String) r8
            K8.f r9 = r3.f3613b
            boolean r9 = r9.b(r8)
            if (r9 == 0) goto L_0x01a4
            boolean r9 = r8.startsWith(r14)
            if (r9 == 0) goto L_0x01a4
            r5.previous()
            goto L_0x01ed
        L_0x01a4:
            java.lang.String r9 = "\""
            boolean r10 = r8.startsWith(r9)     // Catch:{ RuntimeException -> 0x01ea }
            if (r10 == 0) goto L_0x01b4
            int r10 = r8.length()     // Catch:{ RuntimeException -> 0x01ea }
            java.lang.String r8 = r8.substring(r12, r10)     // Catch:{ RuntimeException -> 0x01ea }
        L_0x01b4:
            boolean r9 = r8.endsWith(r9)     // Catch:{ RuntimeException -> 0x01ea }
            if (r9 == 0) goto L_0x01c3
            int r9 = r8.length()     // Catch:{ RuntimeException -> 0x01ea }
            int r9 = r9 - r12
            java.lang.String r8 = r8.substring(r4, r9)     // Catch:{ RuntimeException -> 0x01ea }
        L_0x01c3:
            int r9 = r7.f3618d     // Catch:{ RuntimeException -> 0x01ea }
            if (r9 == r11) goto L_0x01e2
            if (r9 <= 0) goto L_0x01dc
            java.util.ArrayList r10 = r7.f3619e     // Catch:{ RuntimeException -> 0x01ea }
            int r10 = r10.size()     // Catch:{ RuntimeException -> 0x01ea }
            int r9 = r9 + -1
            if (r10 > r9) goto L_0x01d4
            goto L_0x01dc
        L_0x01d4:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch:{ RuntimeException -> 0x01ea }
            java.lang.String r9 = "Cannot add value, list full."
            r8.<init>(r9)     // Catch:{ RuntimeException -> 0x01ea }
            throw r8     // Catch:{ RuntimeException -> 0x01ea }
        L_0x01dc:
            java.util.ArrayList r9 = r7.f3619e     // Catch:{ RuntimeException -> 0x01ea }
            r9.add(r8)     // Catch:{ RuntimeException -> 0x01ea }
            goto L_0x0186
        L_0x01e2:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch:{ RuntimeException -> 0x01ea }
            java.lang.String r9 = "NO_ARGS_ALLOWED"
            r8.<init>(r9)     // Catch:{ RuntimeException -> 0x01ea }
            throw r8     // Catch:{ RuntimeException -> 0x01ea }
        L_0x01ea:
            r5.previous()
        L_0x01ed:
            java.util.ArrayList r8 = r7.f3619e
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L_0x01f7
            r8 = 0
            goto L_0x0205
        L_0x01f7:
            java.util.ArrayList r8 = r7.f3619e
            int r9 = r8.size()
            java.lang.String[] r9 = new java.lang.String[r9]
            java.lang.Object[] r8 = r8.toArray(r9)
            java.lang.String[] r8 = (java.lang.String[]) r8
        L_0x0205:
            if (r8 == 0) goto L_0x020f
        L_0x0207:
            K8.a r8 = r3.f3612a
            java.util.ArrayList r8 = r8.f3611b
            r8.add(r7)
            goto L_0x0244
        L_0x020f:
            K8.d r1 = new K8.d
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            java.lang.String r3 = "Missing argument for option: "
            r2.<init>(r3)
            java.lang.String r3 = r7.f3615a
            if (r3 != 0) goto L_0x021e
            java.lang.String r3 = r7.f3616b
        L_0x021e:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0229:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x022f:
            K8.d r1 = new K8.d
            java.lang.String r2 = "Unrecognized option: "
            java.lang.String r2 = r2.concat(r7)
            r1.<init>(r2)
            throw r1
        L_0x023b:
            K8.a r6 = r3.f3612a
            java.util.LinkedList r6 = r6.f3610a
            r6.add(r7)
            goto L_0x0121
        L_0x0244:
            if (r6 == 0) goto L_0x010f
        L_0x0246:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x010f
            java.lang.Object r7 = r5.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r8 = r13.equals(r7)
            if (r8 != 0) goto L_0x0246
            K8.a r8 = r3.f3612a
            java.util.LinkedList r8 = r8.f3610a
            r8.add(r7)
            goto L_0x0246
        L_0x0260:
            java.util.ArrayList r5 = r3.f3614c
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x02ab
            K8.d r1 = new K8.d
            java.util.ArrayList r2 = r3.f3614c
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            java.lang.String r4 = "Missing required option"
            r3.<init>(r4)
            int r4 = r2.size()
            if (r4 != r12) goto L_0x027c
            java.lang.String r4 = ""
            goto L_0x027e
        L_0x027c:
            java.lang.String r4 = "s"
        L_0x027e:
            r3.append(r4)
            java.lang.String r4 = ": "
            r3.append(r4)
            java.util.Iterator r2 = r2.iterator()
        L_0x028a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x02a3
            java.lang.Object r4 = r2.next()
            r3.append(r4)
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x028a
            java.lang.String r4 = ", "
            r3.append(r4)
            goto L_0x028a
        L_0x02a3:
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
        L_0x02ab:
            K8.a r3 = r3.f3612a
            com.facebook.stetho.dumpapp.GlobalOptions r5 = r0.mGlobalOptions
            K8.e r5 = r5.optionHelp
            java.lang.String r5 = r5.f3615a
            boolean r5 = r3.a(r5)
            if (r5 == 0) goto L_0x02bd
            r0.dumpUsage(r1)
            return r4
        L_0x02bd:
            com.facebook.stetho.dumpapp.GlobalOptions r5 = r0.mGlobalOptions
            K8.e r5 = r5.optionListPlugins
            java.lang.String r5 = r5.f3615a
            boolean r5 = r3.a(r5)
            if (r5 == 0) goto L_0x02cd
            r0.dumpAvailablePlugins(r1)
            return r4
        L_0x02cd:
            java.util.LinkedList r5 = r3.f3610a
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x02db
            r5 = r17
            r0.dumpPluginOutput(r5, r1, r2, r3)
            return r4
        L_0x02db:
            r0.dumpUsage(r2)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.dumpapp.Dumper.doDump(java.io.InputStream, java.io.PrintStream, java.io.PrintStream, java.lang.String[]):int");
    }

    private void dumpAvailablePlugins(PrintStream printStream) {
        ArrayList arrayList = new ArrayList();
        for (DumperPlugin name : this.mDumperPlugins.values()) {
            arrayList.add(name.getName());
        }
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            printStream.println((String) it.next());
        }
    }

    private void dumpPluginOutput(InputStream inputStream, PrintStream printStream, PrintStream printStream2, a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f3610a);
        if (arrayList.size() >= 1) {
            String str = (String) arrayList.remove(0);
            DumperPlugin dumperPlugin = this.mDumperPlugins.get(str);
            if (dumperPlugin != null) {
                dumperPlugin.dump(new DumperContext(inputStream, printStream, printStream2, this.mParser, arrayList));
                return;
            }
            throw new DumpException(c.k("No plugin named '", str, "'"));
        }
        throw new DumpException("Expected plugin argument");
    }

    private void dumpUsage(PrintStream printStream) {
        h hVar = new h(6, false);
        hVar.f3555b = System.getProperty("line.separator");
        hVar.f3556c = new G.h(4);
        printStream.println("Usage: dumpapp [options] <plugin> [plugin-options]");
        PrintWriter printWriter = new PrintWriter(printStream);
        try {
            hVar.E(printWriter, this.mGlobalOptions.options);
        } finally {
            printWriter.flush();
        }
    }

    private static Map<String, DumperPlugin> generatePluginMap(Iterable<DumperPlugin> iterable) {
        HashMap hashMap = new HashMap();
        for (DumperPlugin next : iterable) {
            hashMap.put(next.getName(), next);
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public int dump(InputStream inputStream, PrintStream printStream, PrintStream printStream2, String[] strArr) {
        try {
            return doDump(inputStream, printStream, printStream2, strArr);
        } catch (d e9) {
            printStream2.println(e9.getMessage());
            dumpUsage(printStream2);
            return 1;
        } catch (DumpException e10) {
            printStream2.println(e10.getMessage());
            return 1;
        } catch (DumpappOutputBrokenException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            e12.printStackTrace(printStream2);
            return 1;
        }
    }

    public Dumper(Iterable<DumperPlugin> iterable, b bVar) {
        this.mDumperPlugins = generatePluginMap(iterable);
        this.mParser = bVar;
        this.mGlobalOptions = new GlobalOptions();
    }
}
