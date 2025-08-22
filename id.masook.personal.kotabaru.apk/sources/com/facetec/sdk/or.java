package com.facetec.sdk;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.stetho.common.Utf8Charset;
import com.facetec.sdk.od;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import z.e;

public final class or {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f12337a;

    /* renamed from: b  reason: collision with root package name */
    public static final TimeZone f12338b = TimeZone.getTimeZone("GMT");

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f12339c = Charset.forName(Utf8Charset.NAME);

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f12340d = new String[0];

    /* renamed from: e  reason: collision with root package name */
    public static final ok f12341e;

    /* renamed from: f  reason: collision with root package name */
    public static final Comparator<String> f12342f = new Comparator<String>() {

        /* renamed from: a  reason: collision with root package name */
        public static int f12354a;

        /* renamed from: b  reason: collision with root package name */
        public static int f12355b;

        public static int d() {
            int i6 = f12354a;
            int i9 = i6 % 5642154;
            f12354a = i6 + 1;
            if (i9 != 0) {
                return f12355b;
            }
            int activeCount = Thread.activeCount();
            f12355b = activeCount;
            return activeCount;
        }

        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return ((String) obj).compareTo((String) obj2);
        }
    };

    /* renamed from: g  reason: collision with root package name */
    private static final qz f12343g = qz.e("0000ffff");

    /* renamed from: h  reason: collision with root package name */
    private static final qz f12344h = qz.e("fffe");

    /* renamed from: i  reason: collision with root package name */
    private static final qz f12345i = qz.e("efbbbf");
    private static final qz j = qz.e("feff");

    /* renamed from: k  reason: collision with root package name */
    private static final Charset f12346k = Charset.forName("UTF-16BE");

    /* renamed from: l  reason: collision with root package name */
    private static final qz f12347l = qz.e("ffff0000");

    /* renamed from: m  reason: collision with root package name */
    private static final Charset f12348m = Charset.forName("UTF-32BE");

    /* renamed from: n  reason: collision with root package name */
    private static final Charset f12349n = Charset.forName("UTF-32LE");

    /* renamed from: o  reason: collision with root package name */
    private static final Charset f12350o = Charset.forName("UTF-16LE");

    /* renamed from: p  reason: collision with root package name */
    private static final Method f12351p;

    /* renamed from: s  reason: collision with root package name */
    private static int[] f12352s;

    /* renamed from: t  reason: collision with root package name */
    private static final Pattern f12353t = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r6, byte r7, int r8) {
        /*
            byte[] r0 = $$a
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r8 = r8 * 2
            int r8 = r8 + 100
            int r6 = r6 * 3
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0018
            r4 = 0
            r8 = r7
            r3 = r0
            r0 = r6
            goto L_0x002f
        L_0x0018:
            r3 = 0
        L_0x0019:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r7 = r7 + 1
            int r4 = r3 + 1
            if (r3 != r6) goto L_0x0028
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0028:
            byte r3 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r5
        L_0x002f:
            int r7 = r7 + r0
            r0 = r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.or.$$c(short, byte, int):java.lang.String");
    }

    static {
        Class<Throwable> cls = Throwable.class;
        init$0();
        b();
        byte[] bArr = new byte[0];
        f12337a = bArr;
        qx b9 = new qx().d(bArr);
        long length = (long) bArr.length;
        if (b9 != null) {
            f12341e = new ok(length, b9) {

                /* renamed from: a */
                public static int f12271a;

                /* renamed from: e */
                public static int f12272e;

                /* renamed from: b */
                private /* synthetic */ og f12273b;

                /* renamed from: f */
                private /* synthetic */ long f12274f;

                /* renamed from: g */
                private /* synthetic */ qy f12275g;

                public static int g(
/*
Method generation error in method: com.facetec.sdk.ok.2.g():int, dex: classes.dex
                jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.ok.2.g():int, class status: UNLOADED
                	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:278)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:116)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:676)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:607)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:231)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:123)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:107)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:440)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                
*/

                public final com.facetec.sdk.qy a(
/*
Method generation error in method: com.facetec.sdk.ok.2.a():com.facetec.sdk.qy, dex: classes.dex
                jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.ok.2.a():com.facetec.sdk.qy, class status: UNLOADED
                	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:278)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:116)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:676)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:607)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:231)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:123)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:107)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:440)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                
*/

                public final long b(
/*
Method generation error in method: com.facetec.sdk.ok.2.b():long, dex: classes.dex
                jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.ok.2.b():long, class status: UNLOADED
                	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:278)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:116)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:676)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:607)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:231)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:123)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:107)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:440)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                
*/

                public final com.facetec.sdk.og d(
/*
Method generation error in method: com.facetec.sdk.ok.2.d():com.facetec.sdk.og, dex: classes.dex
                jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.ok.2.d():com.facetec.sdk.og, class status: UNLOADED
                	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:278)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:116)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:676)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:607)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:231)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:123)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:107)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:440)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                
*/
            };
            Method method = null;
            om.b((og) null, bArr);
            Charset.forName("ISO-8859-1");
            try {
                method = cls.getDeclaredMethod("addSuppressed", new Class[]{cls});
            } catch (Exception unused) {
            }
            f12351p = method;
            return;
        }
        throw new NullPointerException("source == null");
    }

    public static int a(char c9) {
        if (c9 >= '0' && c9 <= '9') {
            return c9 - '0';
        }
        if (c9 >= 'a' && c9 <= 'f') {
            return c9 - 'W';
        }
        if (c9 < 'A' || c9 > 'F') {
            return -1;
        }
        return c9 - '7';
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e9) {
                throw e9;
            } catch (Exception unused) {
            }
        }
    }

    public static String c(oc ocVar, boolean z9) {
        String str;
        if (ocVar.i().contains(":")) {
            StringBuilder sb = new StringBuilder("[");
            sb.append(ocVar.i());
            sb.append("]");
            str = sb.toString();
        } else {
            str = ocVar.i();
        }
        if (!z9 && ocVar.h() == oc.a(ocVar.c())) {
            return str;
        }
        StringBuilder c9 = e.c(str, ":");
        c9.append(ocVar.h());
        return c9.toString();
    }

    public static void d(Throwable th, Throwable th2) {
        Method method = f12351p;
        if (method != null) {
            try {
                method.invoke(th, new Object[]{th2});
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void init$0() {
        $$a = new byte[]{116, Framer.STDOUT_FRAME_PREFIX, -103, -123};
        $$b = 115;
    }

    private static void q(int[] iArr, int i6, Object[] objArr) {
        Class<Object> cls;
        int[] iArr2;
        int[] iArr3 = iArr;
        gz gzVar = new gz();
        char[] cArr = new char[4];
        char[] cArr2 = new char[(iArr3.length * 2)];
        int[] iArr4 = f12352s;
        long j5 = 0;
        int i9 = -1061859755;
        int i10 = 1;
        int i11 = 0;
        if (iArr4 != null) {
            int length = iArr4.length;
            int[] iArr5 = new int[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i11] = Integer.valueOf(iArr4[i12]);
                    Object c9 = jf.c(i9);
                    if (c9 == null) {
                        byte b9 = (byte) i11;
                        byte b10 = (byte) b9;
                        c9 = jf.c(23 - TextUtils.indexOf("", '0'), (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > j5 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j5 ? 0 : -1))), 1178 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 271452795, false, $$c(b9, b10, (byte) b10), new Class[]{Integer.TYPE});
                    }
                    iArr5[i12] = ((Integer) ((Method) c9).invoke((Object) null, objArr2)).intValue();
                    i12++;
                    j5 = 0;
                    i9 = -1061859755;
                    i11 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            iArr4 = iArr5;
        }
        int length2 = iArr4.length;
        int[] iArr6 = new int[length2];
        int[] iArr7 = f12352s;
        if (iArr7 != null) {
            int length3 = iArr7.length;
            int[] iArr8 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr3 = new Object[i10];
                objArr3[0] = Integer.valueOf(iArr7[i13]);
                Object c10 = jf.c(-1061859755);
                if (c10 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    iArr2 = iArr7;
                    c10 = jf.c(24 - (ViewConfiguration.getTapTimeout() >> 16), (char) (Process.myTid() >> 22), 1178 - (ViewConfiguration.getJumpTapTimeout() >> 16), 271452795, false, $$c(b11, b12, (byte) b12), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr7;
                }
                iArr8[i13] = ((Integer) ((Method) c10).invoke((Object) null, objArr3)).intValue();
                i13++;
                iArr7 = iArr2;
                i10 = 1;
            }
            iArr7 = iArr8;
        } else {
            int[] iArr9 = iArr7;
        }
        char c11 = 0;
        System.arraycopy(iArr7, 0, iArr6, 0, length2);
        gzVar.f11767e = 0;
        while (true) {
            int i14 = gzVar.f11767e;
            if (i14 < iArr3.length) {
                int i15 = iArr3[i14];
                int i16 = 16;
                char c12 = (char) (i15 >> 16);
                cArr[c11] = c12;
                char c13 = (char) i15;
                cArr[1] = c13;
                char c14 = (char) (iArr3[i14 + 1] >> 16);
                cArr[2] = c14;
                char c15 = (char) iArr3[i14 + 1];
                cArr[3] = c15;
                gzVar.f11765a = (c12 << 16) + c13;
                gzVar.f11766d = (c14 << 16) + c15;
                gz.c(iArr6);
                int i17 = 0;
                while (true) {
                    cls = Object.class;
                    if (i17 >= i16) {
                        break;
                    }
                    int i18 = gzVar.f11765a ^ iArr6[i17];
                    gzVar.f11765a = i18;
                    int b13 = gz.b(i18);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = gzVar;
                    objArr4[2] = gzVar;
                    objArr4[1] = Integer.valueOf(b13);
                    objArr4[0] = gzVar;
                    Object c16 = jf.c(1049675146);
                    if (c16 == null) {
                        byte b14 = (byte) 0;
                        byte b15 = (byte) b14;
                        c16 = jf.c(ExpandableListView.getPackedPositionType(0) + 24, (char) Color.argb(0, 0, 0, 0), Color.alpha(0) + 546, -301235804, false, $$c(b14, b15, (byte) (b15 + 5)), new Class[]{cls, Integer.TYPE, cls, cls});
                    }
                    int intValue = ((Integer) ((Method) c16).invoke((Object) null, objArr4)).intValue();
                    gzVar.f11765a = gzVar.f11766d;
                    gzVar.f11766d = intValue;
                    i17++;
                    i16 = 16;
                }
                int i19 = gzVar.f11765a;
                int i20 = gzVar.f11766d;
                gzVar.f11765a = i20;
                gzVar.f11766d = i19;
                int i21 = i19 ^ iArr6[16];
                gzVar.f11766d = i21;
                int i22 = i20 ^ iArr6[17];
                gzVar.f11765a = i22;
                cArr[0] = (char) (i22 >>> 16);
                cArr[1] = (char) i22;
                cArr[2] = (char) (i21 >>> 16);
                cArr[3] = (char) i21;
                gz.c(iArr6);
                int i23 = gzVar.f11767e;
                cArr2[i23 * 2] = cArr[0];
                cArr2[(i23 * 2) + 1] = cArr[1];
                cArr2[(i23 * 2) + 2] = cArr[2];
                cArr2[(i23 * 2) + 3] = cArr[3];
                Object[] objArr5 = new Object[2];
                objArr5[1] = gzVar;
                objArr5[0] = gzVar;
                Object c17 = jf.c(727041434);
                if (c17 == null) {
                    byte b16 = (byte) 0;
                    c17 = jf.c(24 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 32492), 2042 - TextUtils.getTrimmedLength(""), -70352460, false, $$c(b16, (byte) b16, (byte) $$a.length), new Class[]{cls, cls});
                }
                ((Method) c17).invoke((Object) null, objArr5);
                c11 = 0;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    public static void a(long j5, long j9) {
        if (j9 < 0 || 0 > j5 || j5 < j9) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static boolean e(rq rqVar, TimeUnit timeUnit) {
        try {
            return e(rqVar, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String[] a(java.lang.String[] r12, java.lang.String r13) {
        /*
            r0 = 8
            r1 = 2
            r2 = 3
            r3 = 0
            r4 = 4
            r5 = 5
            int r6 = r12.length
            r7 = 1
            int r8 = r6 + 1
            java.lang.String[] r8 = new java.lang.String[r8]
            int r9 = r12.length
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x0071 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0071 }
            r10[r4] = r9     // Catch:{ all -> 0x0071 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0071 }
            r10[r2] = r9     // Catch:{ all -> 0x0071 }
            r10[r1] = r8     // Catch:{ all -> 0x0071 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0071 }
            r10[r7] = r9     // Catch:{ all -> 0x0071 }
            r10[r3] = r12     // Catch:{ all -> 0x0071 }
            int[] r12 = new int[r0]     // Catch:{ all -> 0x0071 }
            r12 = {-1243467375, -882565479, 2035638880, 1962449572, 572041656, 1150265139, 283467444, 870332636} // fill-array     // Catch:{ all -> 0x0071 }
            int r9 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0071 }
            int r9 = r9 >> 16
            int r9 = 16 - r9
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x0071 }
            q(r12, r9, r11)     // Catch:{ all -> 0x0071 }
            r12 = r11[r3]     // Catch:{ all -> 0x0071 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0071 }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x0071 }
            r9 = 6
            int[] r9 = new int[r9]     // Catch:{ all -> 0x0071 }
            r9 = {-784148218, -2083184855, 506445669, 1308604246, -984151045, 975543074} // fill-array     // Catch:{ all -> 0x0071 }
            java.lang.String r11 = ""
            int r11 = android.view.MotionEvent.axisFromString(r11)     // Catch:{ all -> 0x0071 }
            int r0 = r0 - r11
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x0071 }
            q(r9, r0, r11)     // Catch:{ all -> 0x0071 }
            r0 = r11[r3]     // Catch:{ all -> 0x0071 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0071 }
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x0071 }
            java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
            r5[r3] = r9     // Catch:{ all -> 0x0071 }
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0071 }
            r5[r7] = r3     // Catch:{ all -> 0x0071 }
            r5[r1] = r9     // Catch:{ all -> 0x0071 }
            r5[r2] = r3     // Catch:{ all -> 0x0071 }
            r5[r4] = r3     // Catch:{ all -> 0x0071 }
            java.lang.reflect.Method r12 = r12.getMethod(r0, r5)     // Catch:{ all -> 0x0071 }
            r0 = 0
            r12.invoke(r0, r10)     // Catch:{ all -> 0x0071 }
            r8[r6] = r13
            return r8
        L_0x0071:
            r12 = move-exception
            java.lang.Throwable r13 = r12.getCause()
            if (r13 == 0) goto L_0x0079
            throw r13
        L_0x0079:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.or.a(java.lang.String[], java.lang.String):java.lang.String[]");
    }

    public static void b(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e9) {
                if (!b(e9)) {
                    throw e9;
                }
            } catch (RuntimeException e10) {
                if (!"bio == null".equals(e10.getMessage())) {
                    throw e10;
                }
            } catch (Exception unused) {
            }
        }
    }

    public static int d(String str, int i6, int i9) {
        while (true) {
            i9--;
            if (i9 < i6) {
                return i6;
            }
            char charAt = str.charAt(i9);
            if (charAt != 9 && charAt != 10 && charAt != 12 && charAt != 13 && charAt != ' ') {
                return i9 + 1;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(com.facetec.sdk.rq r15, int r16, java.util.concurrent.TimeUnit r17) {
        /*
            r0 = 8
            int[] r1 = new int[r0]     // Catch:{ all -> 0x00da }
            r1 = {-1243467375, -882565479, 2035638880, 1962449572, 572041656, 1150265139, 283467444, 870332636} // fill-array     // Catch:{ all -> 0x00da }
            int r2 = android.os.Process.myTid()     // Catch:{ all -> 0x00da }
            int r2 = r2 >> 22
            int r2 = 16 - r2
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x00da }
            q(r1, r2, r4)     // Catch:{ all -> 0x00da }
            r1 = 0
            r2 = r4[r1]     // Catch:{ all -> 0x00da }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x00da }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x00da }
            r4 = 1989793731(0x7699d7c3, float:1.5601515E33)
            r5 = -920780582(0xffffffffc91e00da, float:-647181.6)
            r6 = -10732052(0xffffffffff5c3dec, float:-2.9275168E38)
            r7 = 1008061154(0x3c15cae2, float:0.009142609)
            int[] r4 = new int[]{r5, r6, r7, r4}     // Catch:{ all -> 0x00da }
            java.lang.String r5 = ""
            int r5 = android.text.TextUtils.getOffsetAfter(r5, r1)     // Catch:{ all -> 0x00da }
            int r5 = r5 + r0
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch:{ all -> 0x00da }
            q(r4, r5, r0)     // Catch:{ all -> 0x00da }
            r0 = r0[r1]     // Catch:{ all -> 0x00da }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00da }
            r4 = 0
            java.lang.reflect.Method r0 = r2.getMethod(r0, r4)     // Catch:{ all -> 0x00da }
            java.lang.Object r0 = r0.invoke(r4, r4)     // Catch:{ all -> 0x00da }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x00da }
            long r4 = r0.longValue()     // Catch:{ all -> 0x00da }
            com.facetec.sdk.rn r0 = r15.d()
            boolean r0 = r0.b_()
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 == 0) goto L_0x0066
            com.facetec.sdk.rn r0 = r15.d()
            long r8 = r0.c_()
            long r8 = r8 - r4
            goto L_0x0067
        L_0x0066:
            r8 = r6
        L_0x0067:
            com.facetec.sdk.rn r0 = r15.d()
            r2 = r16
            long r10 = (long) r2
            r2 = r17
            long r10 = r2.toNanos(r10)
            long r10 = java.lang.Math.min(r8, r10)
            long r10 = r10 + r4
            r0.a(r10)
            com.facetec.sdk.qx r0 = new com.facetec.sdk.qx     // Catch:{ InterruptedIOException -> 0x00ae, all -> 0x00ab }
            r0.<init>()     // Catch:{ InterruptedIOException -> 0x00ae, all -> 0x00ab }
        L_0x0081:
            r10 = 8192(0x2000, double:4.0474E-320)
            r2 = r15
            long r10 = r15.a(r0, r10)     // Catch:{ InterruptedIOException -> 0x0094, all -> 0x0092 }
            r12 = -1
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 == 0) goto L_0x0096
            r0.p()     // Catch:{ InterruptedIOException -> 0x0094, all -> 0x0092 }
            goto L_0x0081
        L_0x0092:
            r0 = move-exception
            goto L_0x00b0
        L_0x0094:
            goto L_0x00c5
        L_0x0096:
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x00a2
            com.facetec.sdk.rn r0 = r15.d()
            r0.d_()
            goto L_0x00aa
        L_0x00a2:
            com.facetec.sdk.rn r0 = r15.d()
            long r4 = r4 + r8
            r0.a(r4)
        L_0x00aa:
            return r3
        L_0x00ab:
            r0 = move-exception
            r2 = r15
            goto L_0x00b0
        L_0x00ae:
            r2 = r15
            goto L_0x0094
        L_0x00b0:
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 != 0) goto L_0x00bc
            com.facetec.sdk.rn r1 = r15.d()
            r1.d_()
            goto L_0x00c4
        L_0x00bc:
            com.facetec.sdk.rn r1 = r15.d()
            long r4 = r4 + r8
            r1.a(r4)
        L_0x00c4:
            throw r0
        L_0x00c5:
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x00d1
            com.facetec.sdk.rn r0 = r15.d()
            r0.d_()
            goto L_0x00d9
        L_0x00d1:
            com.facetec.sdk.rn r0 = r15.d()
            long r4 = r4 + r8
            r0.a(r4)
        L_0x00d9:
            return r1
        L_0x00da:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00e2
            throw r1
        L_0x00e2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.or.e(com.facetec.sdk.rq, int, java.util.concurrent.TimeUnit):boolean");
    }

    public static int d(String str, int i6, int i9, char c9) {
        while (i6 < i9) {
            if (str.charAt(i6) == c9) {
                return i6;
            }
            i6++;
        }
        return i9;
    }

    public static boolean d(String str) {
        return f12353t.matcher(str).matches();
    }

    public static String a(String str, int i6, int i9) {
        int c9 = c(str, i6, i9);
        return str.substring(c9, d(str, c9, i9));
    }

    public static <K, V> Map<K, V> b(Map<K, V> map) {
        if (map.isEmpty()) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public static int a(String str) {
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (charAt <= 31 || charAt >= 127) {
                return i6;
            }
        }
        return -1;
    }

    public static ThreadFactory b(final String str, final boolean z9) {
        return new ThreadFactory() {

            /* renamed from: b  reason: collision with root package name */
            public static int f12356b;

            /* renamed from: c  reason: collision with root package name */
            public static int f12357c;

            public static int b() {
                int i6 = f12356b;
                int i9 = i6 % 9344480;
                f12356b = i6 + 1;
                if (i9 != 0) {
                    return f12357c;
                }
                int maxMemory = (int) Runtime.getRuntime().maxMemory();
                f12357c = maxMemory;
                return maxMemory;
            }

            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z9);
                return thread;
            }
        };
    }

    public static String[] b(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                } else if (comparator.compare(str, strArr2[i6]) == 0) {
                    arrayList.add(str);
                    break;
                } else {
                    i6++;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static int c(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (comparator.compare(strArr[i6], str) == 0) {
                return i6;
            }
        }
        return -1;
    }

    public static int c(String str, int i6, int i9) {
        while (i6 < i9) {
            char charAt = str.charAt(i6);
            if (charAt != 9 && charAt != 10 && charAt != 12 && charAt != 13 && charAt != ' ') {
                return i6;
            }
            i6++;
        }
        return i9;
    }

    public static int c(String str, int i6, int i9, String str2) {
        while (i6 < i9) {
            if (str2.indexOf(str.charAt(i6)) != -1) {
                return i6;
            }
            i6++;
        }
        return i9;
    }

    public static String c(String str) {
        InetAddress inetAddress;
        int i6 = -1;
        int i9 = 0;
        if (str.contains(":")) {
            if (!str.startsWith("[") || !str.endsWith("]")) {
                inetAddress = b(str, 0, str.length());
            } else {
                inetAddress = b(str, 1, str.length() - 1);
            }
            if (inetAddress == null) {
                return null;
            }
            byte[] address = inetAddress.getAddress();
            if (address.length == 16) {
                int i10 = 0;
                int i11 = 0;
                while (i10 < address.length) {
                    int i12 = i10;
                    while (i12 < 16 && address[i12] == 0 && address[i12 + 1] == 0) {
                        i12 += 2;
                    }
                    int i13 = i12 - i10;
                    if (i13 > i11 && i13 >= 4) {
                        i6 = i10;
                        i11 = i13;
                    }
                    i10 = i12 + 2;
                }
                qx qxVar = new qx();
                while (i9 < address.length) {
                    if (i9 == i6) {
                        qxVar.h(58);
                        i9 += i11;
                        if (i9 == 16) {
                            qxVar.h(58);
                        }
                    } else {
                        if (i9 > 0) {
                            qxVar.h(58);
                        }
                        qxVar.h((long) (((address[i9] & 255) << 8) | (address[i9 + 1] & 255)));
                        i9 += 2;
                    }
                }
                return qxVar.l();
            }
            StringBuilder sb = new StringBuilder("Invalid IPv6 address: '");
            sb.append(str);
            sb.append("'");
            throw new AssertionError(sb.toString());
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            while (i9 < lowerCase.length()) {
                char charAt = lowerCase.charAt(i9);
                if (charAt > 31) {
                    if (charAt < 127) {
                        if (" #%/:?@[\\]".indexOf(charAt) == -1) {
                            i9++;
                        }
                    }
                }
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static boolean b(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static <T> List<T> e(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <T> List<T> e(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static String b(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static boolean e(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (!(strArr == null || strArr2 == null || strArr.length == 0 || strArr2.length == 0)) {
            for (String str : strArr) {
                for (String compare : strArr2) {
                    if (comparator.compare(str, compare) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static AssertionError b(String str, Exception exc) {
        AssertionError assertionError = new AssertionError(str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0083, code lost:
        if ((r10 - r15) != 0) goto L_0x0086;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.net.InetAddress b(java.lang.String r16, int r17, int r18) {
        /*
            r0 = r16
            r1 = r18
            r6 = 2
            r7 = 1
            r8 = 16
            byte[] r9 = new byte[r8]
            r10 = 0
            r11 = -1
            r12 = r17
            r13 = 0
            r14 = -1
            r15 = -1
        L_0x0011:
            r2 = 0
            if (r12 >= r1) goto L_0x002a
            if (r13 != r8) goto L_0x0017
            return r2
        L_0x0017:
            int r3 = r12 + 2
            if (r3 > r1) goto L_0x0032
            java.lang.String r4 = "::"
            boolean r4 = r0.regionMatches(r12, r4, r10, r6)
            if (r4 == 0) goto L_0x0032
            if (r14 == r11) goto L_0x0026
            return r2
        L_0x0026:
            int r13 = r13 + r6
            if (r3 != r1) goto L_0x002e
            r14 = r13
        L_0x002a:
            r0 = 16
            goto L_0x00ca
        L_0x002e:
            r15 = r3
            r14 = r13
            goto L_0x009a
        L_0x0032:
            if (r13 == 0) goto L_0x003d
            java.lang.String r3 = ":"
            boolean r3 = r0.regionMatches(r12, r3, r10, r7)
            if (r3 == 0) goto L_0x0040
            int r12 = r12 + r7
        L_0x003d:
            r15 = r12
            goto L_0x009a
        L_0x0040:
            java.lang.String r3 = "."
            boolean r3 = r0.regionMatches(r12, r3, r10, r7)
            if (r3 == 0) goto L_0x0099
            int r3 = r13 + -2
            r4 = r3
        L_0x004b:
            if (r15 >= r1) goto L_0x0092
            if (r4 != r8) goto L_0x0050
            goto L_0x0096
        L_0x0050:
            if (r4 == r3) goto L_0x005c
            char r12 = r0.charAt(r15)
            r10 = 46
            if (r12 == r10) goto L_0x005b
            goto L_0x0096
        L_0x005b:
            int r15 = r15 + r7
        L_0x005c:
            r10 = r15
            r12 = 0
        L_0x005e:
            if (r10 >= r1) goto L_0x0081
            char r8 = r0.charAt(r10)
            r5 = 48
            if (r8 < r5) goto L_0x0081
            r11 = 57
            if (r8 > r11) goto L_0x0081
            if (r12 != 0) goto L_0x0071
            if (r15 == r10) goto L_0x0071
            goto L_0x0096
        L_0x0071:
            r11 = 10
            int r12 = android.support.v4.media.session.h.z(r12, r11, r8, r5)
            r5 = 255(0xff, float:3.57E-43)
            if (r12 <= r5) goto L_0x007c
            goto L_0x0096
        L_0x007c:
            int r10 = r10 + r7
            r8 = 16
            r11 = -1
            goto L_0x005e
        L_0x0081:
            int r5 = r10 - r15
            if (r5 != 0) goto L_0x0086
            goto L_0x0096
        L_0x0086:
            int r5 = r4 + 1
            byte r8 = (byte) r12
            r9[r4] = r8
            r4 = r5
            r15 = r10
            r8 = 16
            r10 = 0
            r11 = -1
            goto L_0x004b
        L_0x0092:
            int r0 = r13 + 2
            if (r4 == r0) goto L_0x0097
        L_0x0096:
            return r2
        L_0x0097:
            int r13 = r13 + r6
            goto L_0x002a
        L_0x0099:
            return r2
        L_0x009a:
            r12 = r15
            r3 = 0
        L_0x009c:
            if (r12 >= r1) goto L_0x00ae
            char r4 = r0.charAt(r12)
            int r4 = a((char) r4)
            r5 = -1
            if (r4 == r5) goto L_0x00ae
            r5 = 4
            int r3 = r3 << r5
            int r3 = r3 + r4
            int r12 = r12 + r7
            goto L_0x009c
        L_0x00ae:
            r5 = 4
            int r4 = r12 - r15
            if (r4 == 0) goto L_0x00c9
            if (r4 <= r5) goto L_0x00b6
            goto L_0x00c9
        L_0x00b6:
            int r2 = r13 + 1
            r4 = 8
            int r5 = r3 >>> 8
            byte r4 = (byte) r5
            r9[r13] = r4
            int r13 = r13 + r6
            byte r3 = (byte) r3
            r9[r2] = r3
            r8 = 16
            r10 = 0
            r11 = -1
            goto L_0x0011
        L_0x00c9:
            return r2
        L_0x00ca:
            if (r13 == r0) goto L_0x0153
            r1 = -1
            if (r14 != r1) goto L_0x00d0
            return r2
        L_0x00d0:
            int r1 = r13 - r14
            int r8 = 16 - r1
            r0 = 5
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch:{ all -> 0x014a }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x014a }
            r1 = 4
            r3[r1] = r0     // Catch:{ all -> 0x014a }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x014a }
            r1 = 3
            r3[r1] = r0     // Catch:{ all -> 0x014a }
            r3[r6] = r9     // Catch:{ all -> 0x014a }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x014a }
            r3[r7] = r0     // Catch:{ all -> 0x014a }
            r0 = 0
            r3[r0] = r9     // Catch:{ all -> 0x014a }
            r0 = 8
            int[] r0 = new int[r0]     // Catch:{ all -> 0x014a }
            r0 = {-1243467375, -882565479, 2035638880, 1962449572, 572041656, 1150265139, 283467444, 870332636} // fill-array     // Catch:{ all -> 0x014a }
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x014a }
            r4 = 16
            int r1 = r1 >> r4
            int r1 = r1 + r4
            java.lang.Object[] r4 = new java.lang.Object[r7]     // Catch:{ all -> 0x014a }
            q(r0, r1, r4)     // Catch:{ all -> 0x014a }
            r0 = 0
            r1 = r4[r0]     // Catch:{ all -> 0x014a }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x014a }
            java.lang.Class r0 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x014a }
            r1 = 6
            int[] r1 = new int[r1]     // Catch:{ all -> 0x014a }
            r1 = {-784148218, -2083184855, 506445669, 1308604246, -984151045, 975543074} // fill-array     // Catch:{ all -> 0x014a }
            int r4 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x014a }
            r5 = 16
            int r4 = r4 >> r5
            int r4 = r4 + 9
            java.lang.Object[] r5 = new java.lang.Object[r7]     // Catch:{ all -> 0x014a }
            q(r1, r4, r5)     // Catch:{ all -> 0x014a }
            r1 = 0
            r4 = r5[r1]     // Catch:{ all -> 0x014a }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x014a }
            r5 = 5
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x014a }
            java.lang.Class<java.lang.Object> r8 = java.lang.Object.class
            r5[r1] = r8     // Catch:{ all -> 0x014a }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x014a }
            r5[r7] = r1     // Catch:{ all -> 0x014a }
            r5[r6] = r8     // Catch:{ all -> 0x014a }
            r6 = 3
            r5[r6] = r1     // Catch:{ all -> 0x014a }
            r6 = 4
            r5[r6] = r1     // Catch:{ all -> 0x014a }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r5)     // Catch:{ all -> 0x014a }
            r0.invoke(r2, r3)     // Catch:{ all -> 0x014a }
            r0 = 16
            int r8 = 16 - r13
            int r8 = r8 + r14
            r0 = 0
            java.util.Arrays.fill(r9, r14, r8, r0)
            goto L_0x0153
        L_0x014a:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0152
            throw r1
        L_0x0152:
            throw r0
        L_0x0153:
            java.net.InetAddress r0 = java.net.InetAddress.getByAddress(r9)     // Catch:{ UnknownHostException -> 0x0158 }
            return r0
        L_0x0158:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.or.b(java.lang.String, int, int):java.net.InetAddress");
    }

    public static Charset c(qy qyVar, Charset charset) {
        qz qzVar = f12345i;
        if (qyVar.e(qzVar)) {
            qyVar.g((long) qzVar.i());
            return f12339c;
        }
        qz qzVar2 = j;
        if (qyVar.e(qzVar2)) {
            qyVar.g((long) qzVar2.i());
            return f12346k;
        }
        qz qzVar3 = f12344h;
        if (qyVar.e(qzVar3)) {
            qyVar.g((long) qzVar3.i());
            return f12350o;
        }
        qz qzVar4 = f12343g;
        if (qyVar.e(qzVar4)) {
            qyVar.g((long) qzVar4.i());
            return f12348m;
        }
        qz qzVar5 = f12347l;
        if (!qyVar.e(qzVar5)) {
            return charset;
        }
        qyVar.g((long) qzVar5.i());
        return f12349n;
    }

    public static void b() {
        f12352s = new int[]{-260114984, 1981432220, 367800825, 517763961, 1123285098, 2105017708, -751806101, -1861349512, 1120886150, -1586417707, -353628626, 1660010271, 1198801230, 1928069639, -1795664732, 395899194, 1329933704, 69081929};
    }

    public static int c(String str, TimeUnit timeUnit) {
        if (timeUnit != null) {
            long millis = timeUnit.toMillis(60);
            if (millis > 2147483647L) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" too large.");
                throw new IllegalArgumentException(sb.toString());
            } else if (millis != 0) {
                return (int) millis;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(" too small.");
                throw new IllegalArgumentException(sb2.toString());
            }
        } else {
            throw new NullPointerException("unit == null");
        }
    }

    public static X509TrustManager c() {
        try {
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance.init((KeyStore) null);
            TrustManager[] trustManagers = instance.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            StringBuilder sb = new StringBuilder("Unexpected default trust managers:");
            sb.append(Arrays.toString(trustManagers));
            throw new IllegalStateException(sb.toString());
        } catch (GeneralSecurityException e9) {
            throw b("No System TLS", (Exception) e9);
        }
    }

    public static od c(List<pt> list) {
        od.d dVar = new od.d();
        for (pt next : list) {
            op.f12332d.a(dVar, next.f12582i.b(), next.f12581h.b());
        }
        return dVar.c();
    }
}
