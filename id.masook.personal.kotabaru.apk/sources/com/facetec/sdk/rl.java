package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class rl {

    /* renamed from: c  reason: collision with root package name */
    static final Logger f13030c = Logger.getLogger(rl.class.getName());

    private rl() {
    }

    public static ra a(ro roVar) {
        return new rk(roVar);
    }

    public static ro b(Socket socket) {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getOutputStream() != null) {
            final qw c9 = c(socket);
            final OutputStream outputStream = socket.getOutputStream();
            if (outputStream != null) {
                return new ro(new ro() {

                    /* renamed from: d  reason: collision with root package name */
                    public static int f13036d;

                    /* renamed from: e  reason: collision with root package name */
                    public static int f13037e;

                    public static int e() {
                        int i6 = f13037e;
                        int i9 = i6 % 7001285;
                        f13037e = i6 + 1;
                        if (i9 != 0) {
                            return f13036d;
                        }
                        int uptimeMillis = (int) SystemClock.uptimeMillis();
                        f13036d = uptimeMillis;
                        return uptimeMillis;
                    }

                    public final void close() {
                        outputStream.close();
                    }

                    public final void d(qx qxVar, long j) {
                        rp.d(qxVar.f12938b, 0, j);
                        while (j > 0) {
                            rn.this.g();
                            rj rjVar = qxVar.f12939d;
                            int min = (int) Math.min(j, (long) (rjVar.f13022d - rjVar.f13021c));
                            outputStream.write(rjVar.f13023e, rjVar.f13021c, min);
                            int i6 = rjVar.f13021c + min;
                            rjVar.f13021c = i6;
                            long j5 = (long) min;
                            j -= j5;
                            qxVar.f12938b -= j5;
                            if (i6 == rjVar.f13022d) {
                                qxVar.f12939d = rjVar.d();
                                ri.c(rjVar);
                            }
                        }
                    }

                    public final void flush() {
                        outputStream.flush();
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder("sink(");
                        sb.append(outputStream);
                        sb.append(")");
                        return sb.toString();
                    }

                    public final rn d() {
                        return rn.this;
                    }
                }) {

                    /* renamed from: b */
                    public static int f12923b;

                    /* renamed from: e */
                    public static int f12924e;

                    /* renamed from: d */
                    private /* synthetic */ ro f12926d;

                    public static int c(
/*
Method generation error in method: com.facetec.sdk.qw.1.c():int, dex: classes.dex
                    jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.1.c():int, class status: UNLOADED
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
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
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
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                    	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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

                    public final void close(
/*
Method generation error in method: com.facetec.sdk.qw.1.close():void, dex: classes.dex
                    jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.1.close():void, class status: UNLOADED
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
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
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
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                    	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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

                    public final void d(
/*
Method generation error in method: com.facetec.sdk.qw.1.d(com.facetec.sdk.qx, long):void, dex: classes.dex
                    jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.1.d(com.facetec.sdk.qx, long):void, class status: UNLOADED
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
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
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
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                    	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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

                    public final void flush(
/*
Method generation error in method: com.facetec.sdk.qw.1.flush():void, dex: classes.dex
                    jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.1.flush():void, class status: UNLOADED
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
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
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
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                    	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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

                    public final java.lang.String toString(
/*
Method generation error in method: com.facetec.sdk.qw.1.toString():java.lang.String, dex: classes.dex
                    jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.1.toString():java.lang.String, class status: UNLOADED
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
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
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
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                    	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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

                    public final com.facetec.sdk.rn d(
/*
Method generation error in method: com.facetec.sdk.qw.1.d():com.facetec.sdk.rn, dex: classes.dex
                    jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.1.d():com.facetec.sdk.rn, class status: UNLOADED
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
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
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
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                    	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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
            }
            throw new IllegalArgumentException("out == null");
        } else {
            throw new IOException("socket's output stream == null");
        }
    }

    public static qy c(rq rqVar) {
        return new rh(rqVar);
    }

    private static rq e(final InputStream inputStream, final rn rnVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (rnVar != null) {
            return new rq() {
                private static final byte[] $$a = null;
                private static final int $$b = 0;
                private static final byte[] $$c = null;
                private static final int $$d = 0;
                private static int $10 = 0;
                private static int $11 = 1;

                /* renamed from: b  reason: collision with root package name */
                private static int f13031b = 1;

                /* renamed from: d  reason: collision with root package name */
                private static int[] f13032d = {-777578747, 1724779547, -1258370668, 986966254, -410221552, -921261518, 1158687543, 668485824, 1220906021, 553611566, 1886911986, 2041482418, 1354137169, 957635494, 1445370519, -1553532268, -128243714, -1658977850};

                /* renamed from: e  reason: collision with root package name */
                private static int f13033e = 0;

                /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String $$e(int r5, int r6, int r7) {
                    /*
                        int r7 = r7 + 4
                        byte[] r0 = $$c
                        int r5 = r5 * 2
                        int r5 = 110 - r5
                        int r6 = r6 * 2
                        int r6 = 1 - r6
                        byte[] r1 = new byte[r6]
                        r2 = 0
                        if (r0 != 0) goto L_0x0015
                        r4 = r5
                        r5 = r6
                        r3 = 0
                        goto L_0x0027
                    L_0x0015:
                        r3 = 0
                    L_0x0016:
                        byte r4 = (byte) r5
                        r1[r3] = r4
                        int r3 = r3 + 1
                        if (r3 != r6) goto L_0x0023
                        java.lang.String r5 = new java.lang.String
                        r5.<init>(r1, r2)
                        return r5
                    L_0x0023:
                        int r7 = r7 + 1
                        byte r4 = r0[r7]
                    L_0x0027:
                        int r5 = r5 + r4
                        goto L_0x0016
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rl.AnonymousClass1.$$e(int, int, int):java.lang.String");
                }

                static {
                    init$1();
                    init$0();
                }

                /* JADX WARNING: Removed duplicated region for block: B:100:0x0920 A[RETURN] */
                /* JADX WARNING: Removed duplicated region for block: B:101:0x0921  */
                /* JADX WARNING: Removed duplicated region for block: B:54:0x06c2  */
                /* JADX WARNING: Removed duplicated region for block: B:56:0x06d1 A[SYNTHETIC, Splitter:B:56:0x06d1] */
                /* JADX WARNING: Removed duplicated region for block: B:69:0x071b A[SYNTHETIC, Splitter:B:69:0x071b] */
                /* JADX WARNING: Removed duplicated region for block: B:85:0x07d7  */
                /* JADX WARNING: Removed duplicated region for block: B:86:0x07da  */
                /* JADX WARNING: Removed duplicated region for block: B:89:0x07e0  */
                /* JADX WARNING: Removed duplicated region for block: B:90:0x07e4  */
                /* JADX WARNING: Removed duplicated region for block: B:97:0x091b  */
                /* JADX WARNING: Removed duplicated region for block: B:98:0x091d  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public static java.lang.Object[] e(int r30, int r31) {
                    /*
                        r1 = r30
                        r2 = r31
                        r0 = 8
                        r5 = 18
                        r8 = 10
                        r9 = 1
                        r10 = 16
                        java.lang.String r11 = ""
                        int r12 = f13033e
                        r13 = r12 & 107(0x6b, float:1.5E-43)
                        r12 = r12 | 107(0x6b, float:1.5E-43)
                        int r13 = r13 + r12
                        int r13 = r13 % 128
                        f13031b = r13
                        r13 = 48
                        r14 = -17
                        r3 = 0
                        r7 = 2
                        r4 = 0
                        int[] r12 = new int[r8]     // Catch:{ Exception -> 0x02a7 }
                        r12 = {-992814312, 2111372439, 627421810, -1049122885, -1850778812, 1657256158, -1265646936, 1842402434, -499752136, -400307748} // fill-array     // Catch:{ Exception -> 0x02a7 }
                        char r15 = android.text.AndroidCharacter.getMirror(r13)     // Catch:{ Exception -> 0x02a7 }
                        int r15 = -r15
                        r17 = r15 | 67
                        int r17 = r17 << 1
                        r15 = r15 ^ 67
                        int r15 = r17 - r15
                        java.lang.Object[] r13 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x02a7 }
                        f(r12, r15, r13)     // Catch:{ Exception -> 0x02a7 }
                        r12 = r13[r4]     // Catch:{ Exception -> 0x02a7 }
                        java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x02a7 }
                        int[] r13 = new int[r8]     // Catch:{ Exception -> 0x02a7 }
                        r13 = {1459457897, 883714554, 1757283763, 574344717, -1080771462, -106902901, 627421810, -1049122885, -1096047843, 1853474776} // fill-array     // Catch:{ Exception -> 0x02a7 }
                        int r15 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ Exception -> 0x02a7 }
                        int r15 = -r15
                        r18 = r15 & 18
                        r15 = r15 | r5
                        int r15 = r18 + r15
                        java.lang.Object[] r5 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x02a7 }
                        f(r13, r15, r5)     // Catch:{ Exception -> 0x02a7 }
                        r5 = r5[r4]     // Catch:{ Exception -> 0x02a7 }
                        java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x02a7 }
                        java.lang.String[] r5 = new java.lang.String[]{r12, r5}     // Catch:{ Exception -> 0x02a7 }
                        r12 = 0
                    L_0x0059:
                        if (r12 >= r7) goto L_0x01b7
                        int r13 = f13033e
                        r15 = r13 | 1
                        int r15 = r15 << r9
                        r13 = r13 ^ r9
                        int r15 = r15 - r13
                        int r15 = r15 % 128
                        f13031b = r15
                        r13 = r5[r12]     // Catch:{ Exception -> 0x02a7 }
                        int[] r15 = new int[r0]     // Catch:{ Exception -> 0x02a7 }
                        r15 = {756239611, 1609222492, -1399797165, -1175847023, 2062508714, -1738878372, 1219452906, -216468744} // fill-array     // Catch:{ Exception -> 0x02a7 }
                        int r19 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ Exception -> 0x02a7 }
                        int r8 = r19 >> 16
                        int r8 = -r8
                        int r0 = r8 * 624
                        r7 = r0 & -9952(0xffffffffffffd920, float:NaN)
                        r0 = r0 | -9952(0xffffffffffffd920, float:NaN)
                        int r7 = r7 + r0
                        r0 = r14 ^ r8
                        r21 = r14 & r8
                        r0 = r0 | r21
                        r21 = r0 ^ r1
                        r0 = r0 & r1
                        r0 = r21 | r0
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        int r0 = r0 * 623
                        r21 = r7 | r0
                        int r21 = r21 << 1
                        r0 = r0 ^ r7
                        int r21 = r21 - r0
                        int r0 = ~r1     // Catch:{ Exception -> 0x02a7 }
                        int r7 = ~r8     // Catch:{ Exception -> 0x02a7 }
                        r22 = r7 ^ 16
                        r7 = r7 & r10
                        r7 = r22 | r7
                        int r7 = ~r7     // Catch:{ Exception -> 0x02a7 }
                        r7 = r7 | r0
                        int r7 = r7 * -623
                        int r7 = r7 + r21
                        r21 = r14 ^ r8
                        r22 = r14 & r8
                        r10 = r21 | r22
                        int r10 = ~r10     // Catch:{ Exception -> 0x02a7 }
                        r6 = r14 | r1
                        int r6 = ~r6     // Catch:{ Exception -> 0x02a7 }
                        r6 = r6 | r10
                        r10 = r8 ^ r1
                        r8 = r8 & r1
                        r8 = r8 | r10
                        int r8 = ~r8     // Catch:{ Exception -> 0x02a7 }
                        r10 = r6 ^ r8
                        r6 = r6 & r8
                        r6 = r6 | r10
                        int r6 = r6 * 623
                        int r6 = -r6
                        int r6 = -r6
                        int r6 = ~r6     // Catch:{ Exception -> 0x02a7 }
                        int r7 = r7 - r6
                        int r7 = r7 - r9
                        java.lang.Object[] r6 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x02a7 }
                        f(r15, r7, r6)     // Catch:{ Exception -> 0x02a7 }
                        r6 = r6[r4]     // Catch:{ Exception -> 0x02a7 }
                        java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x02a7 }
                        java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ Exception -> 0x02a7 }
                        java.lang.Class[] r7 = new java.lang.Class[r4]     // Catch:{ Exception -> 0x02a7 }
                        java.lang.reflect.Method r7 = r6.getMethod(r13, r7)     // Catch:{ Exception -> 0x02a7 }
                        java.lang.Object r6 = r7.invoke(r6, r3)     // Catch:{ Exception -> 0x02a7 }
                        java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ Exception -> 0x02a7 }
                        boolean r6 = r6.booleanValue()     // Catch:{ Exception -> 0x02a7 }
                        if (r6 == 0) goto L_0x01a2
                        r5 = r1 & 1
                        int r5 = ~r5     // Catch:{ Exception -> 0x02a7 }
                        r6 = r1 | 1
                        r5 = r5 & r6
                        r6 = 4
                        java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x02a7 }
                        int[] r6 = new int[r9]     // Catch:{ Exception -> 0x02a7 }
                        r7[r4] = r6     // Catch:{ Exception -> 0x02a7 }
                        int[] r8 = new int[r9]     // Catch:{ Exception -> 0x02a7 }
                        r10 = 2
                        r7[r10] = r8     // Catch:{ Exception -> 0x02a7 }
                        int[] r10 = new int[r9]     // Catch:{ Exception -> 0x02a7 }
                        r12 = 3
                        r7[r12] = r10     // Catch:{ Exception -> 0x02a7 }
                        int[] r10 = (int[]) r10     // Catch:{ Exception -> 0x02a7 }
                        r10[r4] = r1     // Catch:{ Exception -> 0x02a7 }
                        int[] r8 = (int[]) r8     // Catch:{ Exception -> 0x02a7 }
                        r8[r4] = r5     // Catch:{ Exception -> 0x02a7 }
                        r7[r9] = r3     // Catch:{ Exception -> 0x02a7 }
                        int r5 = ~r1     // Catch:{ Exception -> 0x02a7 }
                        r8 = -1023977845(0xffffffffc2f7568b, float:-123.66903)
                        r10 = r8 | r5
                        int r10 = ~r10     // Catch:{ Exception -> 0x02a7 }
                        r12 = -329110882(0xffffffffec622a9e, float:-1.09367396E27)
                        r13 = r12 | r5
                        int r13 = ~r13     // Catch:{ Exception -> 0x02a7 }
                        r10 = r10 | r13
                        int r10 = r10 * -867
                        r13 = 1954941492(0x74860a34, float:8.495785E31)
                        int r10 = r10 + r13
                        r8 = r8 | r1
                        int r8 = ~r8     // Catch:{ Exception -> 0x02a7 }
                        r13 = 285770080(0x11088160, float:1.0768375E-28)
                        r8 = r8 | r13
                        r12 = r12 | r1
                        int r12 = ~r12     // Catch:{ Exception -> 0x02a7 }
                        r8 = r8 | r12
                        int r8 = r8 * -1734
                        int r8 = r8 + r10
                        r10 = -285770081(0xffffffffeef77e9f, float:-3.8297936E28)
                        r10 = r10 | r5
                        int r10 = ~r10     // Catch:{ Exception -> 0x02a7 }
                        r12 = -738207765(0xffffffffd3ffd7eb, float:-2.19767833E12)
                        r12 = r12 | r1
                        int r12 = ~r12     // Catch:{ Exception -> 0x02a7 }
                        r10 = r10 | r12
                        r12 = -43340802(0xfffffffffd6aabfe, float:-1.9495774E37)
                        r12 = r12 | r1
                        int r12 = ~r12     // Catch:{ Exception -> 0x02a7 }
                        r10 = r10 | r12
                        int r10 = r10 * 867
                        int r10 = r10 + r8
                        r8 = 16
                        r12 = r10 ^ 16
                        r10 = r10 & r8
                        int r8 = r10 << 1
                        int r12 = r12 + r8
                        int r8 = r12 * 989
                        int r10 = r2 * -987
                        int r10 = -r10
                        int r10 = -r10
                        r13 = r8 ^ r10
                        r8 = r8 & r10
                        int r8 = r8 << r9
                        int r13 = r13 + r8
                        int r8 = ~r2     // Catch:{ Exception -> 0x02a7 }
                        r10 = r8 ^ r0
                        r0 = r0 & r8
                        r0 = r0 | r10
                        r10 = r0 ^ r12
                        r0 = r0 & r12
                        r0 = r0 | r10
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r10 = r12 ^ r2
                        r15 = r12 & r2
                        r10 = r10 | r15
                        r15 = r10 ^ r1
                        r10 = r10 & r1
                        r10 = r10 | r15
                        int r10 = ~r10     // Catch:{ Exception -> 0x02a7 }
                        r15 = r0 ^ r10
                        r0 = r0 & r10
                        r0 = r0 | r15
                        int r0 = r0 * 988
                        int r0 = r0 + r13
                        int r10 = ~r2     // Catch:{ Exception -> 0x02a7 }
                        r13 = r12 | r10
                        int r13 = r13 * -988
                        r15 = r0 | r13
                        int r15 = r15 << r9
                        r0 = r0 ^ r13
                        int r15 = r15 - r0
                        int r0 = ~r12     // Catch:{ Exception -> 0x02a7 }
                        r13 = r0 ^ r10
                        r0 = r0 & r10
                        r0 = r0 | r13
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r10 = r8 ^ r1
                        r8 = r8 & r1
                        r8 = r8 | r10
                        int r8 = ~r8     // Catch:{ Exception -> 0x02a7 }
                        r10 = r0 ^ r8
                        r0 = r0 & r8
                        r0 = r0 | r10
                        r5 = r5 | r12
                        r8 = r5 ^ r2
                        r5 = r5 & r2
                        r5 = r5 | r8
                        int r5 = ~r5     // Catch:{ Exception -> 0x02a7 }
                        r8 = r0 ^ r5
                        r0 = r0 & r5
                        r0 = r0 | r8
                        int r0 = r0 * 988
                        int r0 = -r0
                        int r0 = -r0
                        r5 = r15 | r0
                        int r5 = r5 << r9
                        r0 = r0 ^ r15
                        int r5 = r5 - r0
                        int r0 = r5 << 13
                        r8 = r5 & r0
                        int r8 = ~r8     // Catch:{ Exception -> 0x02a7 }
                        r0 = r0 | r5
                        r0 = r0 & r8
                        int r5 = r0 >>> 17
                        int r8 = ~r5     // Catch:{ Exception -> 0x02a7 }
                        r8 = r8 & r0
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r0 = r0 & r5
                        r0 = r0 | r8
                        int r5 = r0 << 5
                        int r8 = ~r5     // Catch:{ Exception -> 0x02a7 }
                        r8 = r8 & r0
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r0 = r0 & r5
                        r0 = r0 | r8
                        int[] r6 = (int[]) r6     // Catch:{ Exception -> 0x02a7 }
                        r6[r4] = r0     // Catch:{ Exception -> 0x02a7 }
                    L_0x019f:
                        r5 = 2
                        goto L_0x0364
                    L_0x01a2:
                        r0 = r12 & -27
                        r6 = r12 | -27
                        int r0 = r0 + r6
                        r6 = r0 | 28
                        int r6 = r6 << r9
                        r0 = r0 ^ 28
                        int r12 = r6 - r0
                        r0 = 8
                        r7 = 2
                        r8 = 10
                        r10 = 16
                        goto L_0x0059
                    L_0x01b7:
                        r5 = 4
                        java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x02a7 }
                        int[] r0 = new int[r9]     // Catch:{ Exception -> 0x02a7 }
                        r7[r4] = r0     // Catch:{ Exception -> 0x02a7 }
                        int[] r0 = new int[r9]     // Catch:{ Exception -> 0x02a7 }
                        r5 = 2
                        r7[r5] = r0     // Catch:{ Exception -> 0x02a7 }
                        int[] r5 = new int[r9]     // Catch:{ Exception -> 0x02a7 }
                        r6 = 3
                        r7[r6] = r5     // Catch:{ Exception -> 0x02a7 }
                        int[] r5 = (int[]) r5     // Catch:{ Exception -> 0x02a7 }
                        r5[r4] = r1     // Catch:{ Exception -> 0x02a7 }
                        int[] r0 = (int[]) r0     // Catch:{ Exception -> 0x02a7 }
                        r0[r4] = r1     // Catch:{ Exception -> 0x02a7 }
                        r7[r9] = r3     // Catch:{ Exception -> 0x02a7 }
                        long r5 = android.os.SystemClock.uptimeMillis()     // Catch:{ Exception -> 0x02a7 }
                        int r0 = (int) r5     // Catch:{ Exception -> 0x02a7 }
                        r5 = -549453833(0xffffffffdf3ffff7, float:-1.3835048E19)
                        int r6 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r5 = r5 | r6
                        int r5 = ~r5     // Catch:{ Exception -> 0x02a7 }
                        r6 = 803634893(0x2fe67ecd, float:4.1926854E-10)
                        r6 = r6 | r0
                        int r6 = ~r6     // Catch:{ Exception -> 0x02a7 }
                        r5 = r5 | r6
                        int r5 = r5 * -272
                        r6 = 1148687749(0x44779585, float:990.33624)
                        int r5 = r5 + r6
                        r6 = -652483145(0xffffffffd91be5b7, float:-2.74257472E15)
                        r6 = r6 | r0
                        int r6 = ~r6     // Catch:{ Exception -> 0x02a7 }
                        r8 = 103029312(0x6241a40, float:3.0864257E-35)
                        r6 = r6 | r8
                        int r6 = r6 * -272
                        int r6 = r6 + r5
                        r5 = 652483144(0x26e41a48, float:1.5827802E-15)
                        r0 = r0 | r5
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r5 = 700605581(0x29c2648d, float:8.6327735E-14)
                        r0 = r0 | r5
                        int r0 = r0 * 272
                        int r0 = r0 + r6
                        int r5 = r0 * -107
                        int r5 = -r5
                        int r5 = -r5
                        int r6 = r5 << 1
                        int r6 = r6 - r5
                        r5 = -1
                        r8 = r5 ^ r0
                        r5 = r8 | r0
                        int r5 = ~r5     // Catch:{ Exception -> 0x02a7 }
                        int r8 = ~r1     // Catch:{ Exception -> 0x02a7 }
                        r10 = r8 ^ r0
                        r8 = r8 & r0
                        r8 = r8 | r10
                        int r8 = ~r8     // Catch:{ Exception -> 0x02a7 }
                        r10 = r5 ^ r8
                        r5 = r5 & r8
                        r5 = r5 | r10
                        int r5 = r5 * -108
                        int r5 = r5 + r6
                        r6 = -1
                        r8 = r6 ^ r1
                        r6 = r8 | r1
                        int r6 = ~r6     // Catch:{ Exception -> 0x02a7 }
                        int r8 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        int r8 = ~r8     // Catch:{ Exception -> 0x02a7 }
                        r6 = r6 | r8
                        int r8 = ~r1     // Catch:{ Exception -> 0x02a7 }
                        int r8 = ~r8     // Catch:{ Exception -> 0x02a7 }
                        r10 = r6 ^ r8
                        r6 = r6 & r8
                        r6 = r6 | r10
                        int r6 = r6 * 54
                        int r6 = -r6
                        int r6 = -r6
                        r8 = r5 & r6
                        r5 = r5 | r6
                        int r8 = r8 + r5
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r5 = r1 ^ r0
                        r0 = r0 & r1
                        r0 = r0 | r5
                        int r0 = r0 * 54
                        int r0 = -r0
                        int r0 = -r0
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        int r8 = r8 - r0
                        int r8 = r8 - r9
                        int r0 = com.facetec.sdk.pi.c.d()     // Catch:{ Exception -> 0x02a7 }
                        int r5 = r8 * 989
                        int r6 = r2 * -987
                        int r6 = r6 + r5
                        int r5 = ~r2     // Catch:{ Exception -> 0x02a7 }
                        int r10 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r10 = r10 | r5
                        r12 = r10 ^ r8
                        r10 = r10 & r8
                        r10 = r10 | r12
                        int r10 = ~r10     // Catch:{ Exception -> 0x02a7 }
                        r12 = r8 ^ r2
                        r13 = r8 & r2
                        r12 = r12 | r13
                        r13 = r12 ^ r0
                        r12 = r12 & r0
                        r12 = r12 | r13
                        int r12 = ~r12     // Catch:{ Exception -> 0x02a7 }
                        r10 = r10 | r12
                        int r10 = r10 * 988
                        int r10 = r10 + r6
                        int r6 = ~r2     // Catch:{ Exception -> 0x02a7 }
                        r12 = r8 ^ r6
                        r6 = r6 & r8
                        r6 = r6 | r12
                        int r6 = r6 * -988
                        int r6 = ~r6     // Catch:{ Exception -> 0x02a7 }
                        int r10 = r10 - r6
                        int r10 = r10 - r9
                        int r6 = ~r8     // Catch:{ Exception -> 0x02a7 }
                        r6 = r6 | r5
                        int r6 = ~r6     // Catch:{ Exception -> 0x02a7 }
                        r12 = r5 ^ r0
                        r5 = r5 & r0
                        r5 = r5 | r12
                        int r5 = ~r5     // Catch:{ Exception -> 0x02a7 }
                        r12 = r6 ^ r5
                        r5 = r5 & r6
                        r5 = r5 | r12
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r6 = r0 ^ r8
                        r0 = r0 & r8
                        r0 = r0 | r6
                        r6 = r0 ^ r2
                        r0 = r0 & r2
                        r0 = r0 | r6
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r6 = r5 ^ r0
                        r0 = r0 & r5
                        r0 = r0 | r6
                        int r0 = r0 * 988
                        int r0 = -r0
                        int r0 = -r0
                        r5 = r10 & r0
                        r0 = r0 | r10
                        int r5 = r5 + r0
                        int r0 = r5 << 13
                        r6 = r5 & r0
                        int r6 = ~r6     // Catch:{ Exception -> 0x02a7 }
                        r0 = r0 | r5
                        r0 = r0 & r6
                        int r5 = r0 >>> 17
                        r6 = r0 & r5
                        int r6 = ~r6     // Catch:{ Exception -> 0x02a7 }
                        r0 = r0 | r5
                        r0 = r0 & r6
                        int r5 = r0 << 5
                        int r6 = ~r5     // Catch:{ Exception -> 0x02a7 }
                        r6 = r6 & r0
                        int r0 = ~r0     // Catch:{ Exception -> 0x02a7 }
                        r0 = r0 & r5
                        r0 = r0 | r6
                        r5 = r7[r4]     // Catch:{ Exception -> 0x02a7 }
                        int[] r5 = (int[]) r5     // Catch:{ Exception -> 0x02a7 }
                        r5[r4] = r0     // Catch:{ Exception -> 0x02a7 }
                        goto L_0x019f
                    L_0x02a7:
                        r0 = r1 & -3
                        int r5 = ~r1
                        r6 = 2
                        r5 = r5 & r6
                        r0 = r0 | r5
                        r5 = 4
                        java.lang.Object[] r7 = new java.lang.Object[r5]
                        int[] r5 = new int[r9]
                        r7[r4] = r5
                        int[] r5 = new int[r9]
                        r7[r6] = r5
                        int[] r6 = new int[r9]
                        r8 = 3
                        r7[r8] = r6
                        int[] r6 = (int[]) r6
                        r6[r4] = r1
                        int[] r5 = (int[]) r5
                        r5[r4] = r0
                        r7[r9] = r3
                        int r0 = java.lang.Thread.activeCount()
                        int r5 = ~r0
                        r6 = -320184179(0xffffffffecea608d, float:-2.2667567E27)
                        r6 = r6 | r5
                        int r6 = ~r6
                        r8 = 33882128(0x2050010, float:9.771315E-38)
                        r6 = r6 | r8
                        r10 = 1032904547(0x3d90df63, float:0.07073858)
                        r5 = r5 | r10
                        int r5 = ~r5
                        r5 = r5 | r6
                        int r5 = r5 * 464
                        r6 = 1342858149(0x500a63a5, float:9.2871444E9)
                        int r5 = r5 + r6
                        r6 = -286302051(0xffffffffeeef609d, float:-3.7041858E28)
                        r6 = r6 | r0
                        int r6 = r6 * -464
                        int r6 = r6 + r5
                        r0 = r0 | r10
                        int r0 = ~r0
                        r0 = r0 | r8
                        int r0 = r0 * 464
                        int r0 = r0 + r6
                        int r5 = com.facetec.sdk.qc.AnonymousClass4.d()
                        int r6 = r0 * -721
                        r8 = -11536(0xffffffffffffd2f0, float:NaN)
                        r10 = r8 & r6
                        r6 = r6 | r8
                        int r10 = r10 + r6
                        int r6 = ~r5
                        int r8 = ~r0
                        r12 = r14 ^ r8
                        r13 = r14 & r8
                        r12 = r12 | r13
                        int r12 = ~r12
                        r13 = r6 ^ r12
                        r6 = r6 & r12
                        r6 = r6 | r13
                        r12 = 16
                        r13 = r0 ^ 16
                        r15 = r0 & 16
                        r12 = r13 | r15
                        int r12 = ~r12
                        r13 = r6 ^ r12
                        r6 = r6 & r12
                        r6 = r6 | r13
                        int r6 = r6 * 1444
                        r13 = r10 ^ r6
                        r6 = r6 & r10
                        int r6 = r6 << r9
                        int r13 = r13 + r6
                        r6 = 16
                        r10 = r5 | 16
                        int r6 = ~r10
                        r10 = r12 ^ r6
                        r6 = r6 & r12
                        r6 = r6 | r10
                        r10 = r0 ^ r5
                        r5 = r5 & r0
                        r5 = r5 | r10
                        int r5 = ~r5
                        r10 = r6 ^ r5
                        r5 = r5 & r6
                        r5 = r5 | r10
                        int r5 = r5 * -1444
                        int r5 = r5 + r13
                        r6 = r14 ^ r0
                        r0 = r0 & r14
                        r0 = r0 | r6
                        int r0 = ~r0
                        r6 = 16
                        r10 = r8 ^ 16
                        r8 = r8 & r6
                        r6 = r10 | r8
                        int r6 = ~r6
                        r8 = r0 ^ r6
                        r0 = r0 & r6
                        r0 = r0 | r8
                        int r0 = r0 * 722
                        r6 = r5 & r0
                        r0 = r0 | r5
                        int r6 = r6 + r0
                        int r6 = r6 + r2
                        int r0 = r6 << 13
                        r5 = r6 & r0
                        int r5 = ~r5
                        r0 = r0 | r6
                        r0 = r0 & r5
                        int r5 = r0 >>> 17
                        int r6 = ~r5
                        r6 = r6 & r0
                        int r0 = ~r0
                        r0 = r0 & r5
                        r0 = r0 | r6
                        int r5 = r0 << 5
                        r6 = r0 & r5
                        int r6 = ~r6
                        r0 = r0 | r5
                        r0 = r0 & r6
                        r5 = r7[r4]
                        int[] r5 = (int[]) r5
                        r5[r4] = r0
                        goto L_0x019f
                    L_0x0364:
                        r0 = r7[r5]
                        int[] r0 = (int[]) r0
                        r0 = r0[r4]
                        if (r1 == r0) goto L_0x0378
                        int r0 = f13033e
                        r1 = r0 & 103(0x67, float:1.44E-43)
                        r0 = r0 | 103(0x67, float:1.44E-43)
                        int r1 = r1 + r0
                        int r1 = r1 % 128
                        f13031b = r1
                        return r7
                    L_0x0378:
                        r0 = 784632420(0x2ec48a64, float:8.937631E-11)
                        java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x03c4 }
                        if (r0 != 0) goto L_0x03c7
                        double r5 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r4)     // Catch:{ all -> 0x03c4 }
                        r7 = 0
                        int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                        int r23 = r0 + 24
                        int r0 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x03c4 }
                        byte r0 = (byte) r0     // Catch:{ all -> 0x03c4 }
                        r5 = 44503(0xadd7, float:6.2362E-41)
                        int r0 = r0 + r5
                        char r0 = (char) r0     // Catch:{ all -> 0x03c4 }
                        int r5 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x03c4 }
                        r6 = 8
                        int r5 = r5 >> r6
                        int r5 = r5 + 1662
                        int r6 = $$b     // Catch:{ all -> 0x03c4 }
                        r7 = 4
                        int r6 = r6 - r7
                        byte r6 = (byte) r6     // Catch:{ all -> 0x03c4 }
                        int r7 = r6 + 1
                        byte r7 = (byte) r7     // Catch:{ all -> 0x03c4 }
                        byte r8 = (byte) r7     // Catch:{ all -> 0x03c4 }
                        java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x03c4 }
                        g(r6, r7, r8, r10)     // Catch:{ all -> 0x03c4 }
                        r6 = r10[r4]     // Catch:{ all -> 0x03c4 }
                        r28 = r6
                        java.lang.String r28 = (java.lang.String) r28     // Catch:{ all -> 0x03c4 }
                        java.lang.Class[] r6 = new java.lang.Class[r4]     // Catch:{ all -> 0x03c4 }
                        r26 = -27275702(0xfffffffffe5fce4a, float:-7.437224E37)
                        r27 = 0
                        r24 = r0
                        r25 = r5
                        r29 = r6
                        java.lang.Object r0 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ all -> 0x03c4 }
                        goto L_0x03c7
                    L_0x03c4:
                        r0 = move-exception
                        goto L_0x0926
                    L_0x03c7:
                        java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x03c4 }
                        java.lang.Object r0 = r0.invoke(r3, r3)     // Catch:{ all -> 0x03c4 }
                        java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x03c4 }
                        long r5 = r0.longValue()     // Catch:{ all -> 0x03c4 }
                        r0 = 182583380(0xae20054, float:2.1763132E-32)
                        long r7 = (long) r0
                        int r0 = android.os.Process.myTid()
                        r10 = -518(0xfffffffffffffdfa, float:NaN)
                        long r12 = (long) r10
                        long r23 = r12 * r7
                        long r12 = r12 * r5
                        long r12 = r12 + r23
                        r10 = 519(0x207, float:7.27E-43)
                        long r14 = (long) r10
                        r10 = -1
                        long r3 = (long) r10
                        long r23 = r7 ^ r3
                        long r9 = (long) r0
                        long r26 = r9 ^ r3
                        long r23 = r23 | r26
                        long r26 = r23 ^ r3
                        long r26 = r5 | r26
                        long r26 = r26 * r14
                        long r26 = r26 + r12
                        r0 = -519(0xfffffffffffffdf9, float:NaN)
                        long r12 = (long) r0
                        long r23 = r23 | r5
                        long r23 = r23 ^ r3
                        long r28 = r7 | r5
                        long r28 = r28 | r9
                        long r28 = r28 ^ r3
                        long r23 = r23 | r28
                        long r12 = r12 * r23
                        long r12 = r12 + r26
                        long r5 = r5 | r9
                        long r3 = r3 ^ r5
                        long r3 = r3 | r7
                        long r14 = r14 * r3
                        long r14 = r14 + r12
                        r0 = -1434458047(0xffffffffaa7fe841, float:-2.2729129E-13)
                        long r3 = (long) r0
                        long r14 = r14 + r3
                        r0 = 32
                        long r3 = r14 >> r0
                        int r0 = (int) r3
                        r3 = 2113908351(0x7dffae7f, float:4.2482397E37)
                        r3 = r3 | r1
                        int r3 = ~r3
                        int r3 = r3 * 521
                        r4 = -1466432830(0xffffffffa89802c2, float:-1.6876586E-14)
                        int r3 = r3 + r4
                        int r4 = ~r1
                        r5 = 2113908351(0x7dffae7f, float:4.2482397E37)
                        r5 = r5 | r4
                        int r5 = ~r5
                        r6 = 272892968(0x10440428, float:3.8657386E-29)
                        r5 = r5 | r6
                        int r5 = r5 * 521
                        int r5 = r5 + r3
                        r0 = r0 & r5
                        int r3 = (int) r14
                        long r5 = android.os.SystemClock.uptimeMillis()
                        int r6 = (int) r5
                        r5 = -892312174(0xffffffffcad06592, float:-6828745.0)
                        r7 = r5 | r6
                        int r7 = ~r7
                        r8 = 544914236(0x207abb3c, float:2.1237774E-19)
                        r7 = r7 | r8
                        int r7 = r7 * -465
                        r9 = -533542978(0xffffffffe032c7be, float:-5.1529897E19)
                        int r7 = r7 + r9
                        r8 = r8 | r6
                        int r8 = ~r8
                        r5 = r5 | r8
                        int r5 = r5 * 930
                        int r5 = r5 + r7
                        r7 = -352649282(0xffffffffeafaffbe, float:-1.5171958E26)
                        r6 = r6 | r7
                        int r6 = r6 * 465
                        int r6 = r6 + r5
                        r3 = r3 & r6
                        r5 = r0 ^ r3
                        r0 = r0 & r3
                        r0 = r0 | r5
                        r3 = 1
                        if (r0 != r3) goto L_0x0555
                        int r0 = f13031b
                        r5 = r0 ^ 37
                        r0 = r0 & 37
                        int r0 = r0 << r3
                        int r5 = r5 + r0
                        int r5 = r5 % 128
                        f13033e = r5
                        r0 = r1 & -11
                        r5 = 10
                        r6 = r4 & 10
                        r0 = r0 | r6
                        r6 = 4
                        java.lang.Object[] r7 = new java.lang.Object[r6]
                        int[] r6 = new int[r3]
                        r8 = 0
                        r7[r8] = r6
                        int[] r6 = new int[r3]
                        r9 = 2
                        r7[r9] = r6
                        int[] r9 = new int[r3]
                        r10 = 3
                        r7[r10] = r9
                        int[] r9 = (int[]) r9
                        r9[r8] = r1
                        int[] r6 = (int[]) r6
                        r6[r8] = r0
                        r6 = 0
                        r7[r3] = r6
                        java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
                        long r8 = r0.maxMemory()
                        int r0 = (int) r8
                        r3 = -741770533(0xffffffffd3c97adb, float:-1.7306992E12)
                        r3 = r3 | r0
                        int r3 = ~r3
                        r6 = 606503200(0x24268120, float:3.6104885E-17)
                        r3 = r3 | r6
                        int r0 = ~r0
                        r6 = 611318193(0x246ff9b1, float:5.203636E-17)
                        r8 = r0 | r6
                        r9 = 746585525(0x2c7ffdb5, float:3.6378515E-12)
                        r9 = r9 | r0
                        int r9 = ~r9
                        r3 = r3 | r9
                        int r3 = r3 * 886
                        r9 = -2096494231(0xffffffff830a0969, float:-4.0565357E-37)
                        int r3 = r3 + r9
                        r9 = 741770532(0x2c368524, float:2.5937663E-12)
                        r0 = r0 | r9
                        int r0 = ~r0
                        r0 = r0 | r6
                        int r0 = r0 * -1772
                        int r0 = r0 + r3
                        int r3 = ~r8
                        int r3 = r3 * 886
                        int r3 = r3 + r0
                        int r0 = r3 * -301
                        int r0 = -r0
                        int r0 = -r0
                        int r0 = ~r0
                        int r0 = 4847 - r0
                        int r6 = ~r1
                        r8 = -17
                        r9 = r8 ^ r6
                        r6 = r6 & r8
                        r6 = r6 | r9
                        r6 = r6 | r3
                        int r6 = ~r6
                        r8 = 16
                        r9 = r3 ^ 16
                        r10 = r3 & 16
                        r8 = r9 | r10
                        r8 = r8 | r1
                        int r8 = ~r8
                        r9 = r6 ^ r8
                        r6 = r6 & r8
                        r6 = r6 | r9
                        int r6 = r6 * -302
                        int r6 = -r6
                        int r6 = -r6
                        r8 = r0 ^ r6
                        r0 = r0 & r6
                        r6 = 1
                        int r0 = r0 << r6
                        int r8 = r8 + r0
                        r0 = -17
                        r0 = r0 | r3
                        r6 = r0 ^ r1
                        r0 = r0 & r1
                        r0 = r0 | r6
                        int r0 = ~r0
                        int r0 = r0 * -604
                        int r0 = r0 + r8
                        int r6 = ~r3
                        r8 = 16
                        r6 = r6 | r8
                        int r6 = ~r6
                        r8 = r3 ^ r1
                        r3 = r3 & r1
                        r3 = r3 | r8
                        int r3 = ~r3
                        r3 = r3 | r6
                        int r3 = r3 * 302
                        int r3 = r3 + r0
                        int r0 = com.facetec.sdk.C0477g.b.d()
                        int r6 = r3 * 829
                        int r8 = r2 * 829
                        int r8 = -r8
                        int r8 = -r8
                        r9 = r6 | r8
                        r10 = 1
                        int r9 = r9 << r10
                        r6 = r6 ^ r8
                        int r9 = r9 - r6
                        int r6 = ~r3
                        int r8 = ~r2
                        r10 = r6 ^ r8
                        r6 = r6 & r8
                        r6 = r6 | r10
                        int r6 = ~r6
                        int r8 = ~r0
                        r8 = r8 | r3
                        r8 = r8 | r2
                        int r8 = ~r8
                        r10 = r6 ^ r8
                        r6 = r6 & r8
                        r6 = r6 | r10
                        int r6 = r6 * -828
                        int r6 = r6 + r9
                        r8 = r3 ^ r2
                        r9 = r3 & r2
                        r8 = r8 | r9
                        int r0 = ~r0
                        r0 = r0 | r8
                        int r0 = r0 * -828
                        int r0 = ~r0
                        int r6 = r6 - r0
                        r8 = 1
                        int r6 = r6 - r8
                        r0 = r3 | r2
                        int r0 = ~r0
                        int r0 = r0 * 828
                        r3 = r6 ^ r0
                        r0 = r0 & r6
                        int r0 = r0 << r8
                        int r3 = r3 + r0
                        int r0 = r3 << 13
                        int r6 = ~r0
                        r6 = r6 & r3
                        int r3 = ~r3
                        r0 = r0 & r3
                        r0 = r0 | r6
                        int r3 = r0 >>> 17
                        r0 = r0 ^ r3
                        int r3 = r0 << 5
                        int r6 = ~r3
                        r6 = r6 & r0
                        int r0 = ~r0
                        r0 = r0 & r3
                        r0 = r0 | r6
                        r3 = 0
                        r6 = r7[r3]
                        int[] r6 = (int[]) r6
                        r6[r3] = r0
                        r3 = 2
                        r6 = 0
                        goto L_0x05b1
                    L_0x0555:
                        r3 = 0
                        r5 = 10
                        r6 = 4
                        java.lang.Object[] r7 = new java.lang.Object[r6]
                        r6 = 1
                        int[] r0 = new int[r6]
                        r7[r3] = r0
                        int[] r8 = new int[r6]
                        r9 = 2
                        r7[r9] = r8
                        int[] r9 = new int[r6]
                        r10 = 3
                        r7[r10] = r9
                        int[] r9 = (int[]) r9
                        r9[r3] = r1
                        int[] r8 = (int[]) r8
                        r8[r3] = r1
                        r3 = 0
                        r7[r6] = r3
                        r3 = -1098606901(0xffffffffbe8496cb, float:-0.25896296)
                        r6 = r3 | r4
                        int r6 = ~r6
                        r8 = 254481825(0xf2b15a1, float:8.4351165E-30)
                        r9 = r1 | r8
                        int r9 = ~r9
                        r6 = r6 | r9
                        int r6 = r6 * 959
                        r9 = -709005593(0xffffffffd5bd6ee7, float:-2.60355024E13)
                        int r6 = r6 + r9
                        r3 = r3 | r1
                        int r3 = ~r3
                        r8 = r8 | r4
                        int r8 = ~r8
                        r3 = r3 | r8
                        int r3 = r3 * 959
                        int r3 = r3 + r6
                        r6 = r2 | r3
                        r8 = 1
                        int r6 = r6 << r8
                        r3 = r3 ^ r2
                        int r6 = r6 - r3
                        int r3 = r6 << 13
                        int r8 = ~r3
                        r8 = r8 & r6
                        int r6 = ~r6
                        r3 = r3 & r6
                        r3 = r3 | r8
                        int r6 = r3 >>> 17
                        r8 = r3 & r6
                        int r8 = ~r8
                        r3 = r3 | r6
                        r3 = r3 & r8
                        int r6 = r3 << 5
                        r8 = r3 & r6
                        int r8 = ~r8
                        r3 = r3 | r6
                        r3 = r3 & r8
                        int[] r0 = (int[]) r0
                        r6 = 0
                        r0[r6] = r3
                        r3 = 2
                    L_0x05b1:
                        r0 = r7[r3]
                        int[] r0 = (int[]) r0
                        r0 = r0[r6]
                        if (r1 == r0) goto L_0x05ba
                        return r7
                    L_0x05ba:
                        java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x069d }
                        r3 = 20
                        int[] r7 = new int[r3]     // Catch:{ Exception -> 0x069d }
                        r7 = {-23485904, 1594756810, 993328950, 24059715, 969188524, -1492338757, 460765085, 831632652, 1619348305, 1955258999, 1241276568, 791404079, -1970974291, 199813829, 1747794224, -336172860, 1063342597, -2037706309, -1871541898, -910868215} // fill-array     // Catch:{ Exception -> 0x069d }
                        int r3 = android.text.TextUtils.indexOf(r11, r11, r6)     // Catch:{ Exception -> 0x069d }
                        int r3 = -r3
                        r6 = r3 ^ 40
                        r3 = r3 & 40
                        r8 = 1
                        int r3 = r3 << r8
                        int r6 = r6 + r3
                        java.lang.Object[] r3 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x069d }
                        f(r7, r6, r3)     // Catch:{ Exception -> 0x069d }
                        r6 = 0
                        r3 = r3[r6]     // Catch:{ Exception -> 0x069d }
                        java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x069d }
                        r0.<init>(r3)     // Catch:{ Exception -> 0x069d }
                        boolean r3 = r0.canRead()     // Catch:{ Exception -> 0x069d }
                        r6 = 1
                        r3 = r3 ^ r6
                        if (r3 == r6) goto L_0x0690
                        java.io.FileReader r3 = new java.io.FileReader     // Catch:{ Exception -> 0x069d }
                        r3.<init>(r0)     // Catch:{ Exception -> 0x069d }
                        java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ Exception -> 0x069d }
                        r6.<init>(r3)     // Catch:{ Exception -> 0x069d }
                        java.lang.String r0 = r6.readLine()     // Catch:{ all -> 0x0688 }
                        r7 = -1586042745(0xffffffffa176e887, float:-8.365579E-19)
                        r8 = 1883812843(0x7048b3eb, float:2.4845804E29)
                        int[] r7 = new int[]{r8, r7}     // Catch:{ all -> 0x0688 }
                        r8 = 48
                        r9 = 0
                        int r10 = android.text.TextUtils.lastIndexOf(r11, r8, r9)     // Catch:{ all -> 0x0688 }
                        int r8 = com.facetec.sdk.C0483j.a()     // Catch:{ all -> 0x0688 }
                        int r9 = r10 * 85
                        int r9 = r9 + 340
                        int r12 = ~r10     // Catch:{ all -> 0x0688 }
                        r13 = -5
                        r14 = r12 ^ -5
                        r15 = r12 & -5
                        r13 = r14 | r15
                        int r13 = ~r13     // Catch:{ all -> 0x0688 }
                        int r14 = ~r8     // Catch:{ all -> 0x0688 }
                        r15 = r12 ^ r14
                        r12 = r12 & r14
                        r12 = r12 | r15
                        int r12 = ~r12     // Catch:{ all -> 0x0688 }
                        r15 = r13 ^ r12
                        r12 = r12 & r13
                        r12 = r12 | r15
                        int r13 = ~r8     // Catch:{ all -> 0x0688 }
                        r15 = -5
                        r19 = r15 ^ r13
                        r20 = r15 & r13
                        r15 = r19 | r20
                        int r15 = ~r15     // Catch:{ all -> 0x0688 }
                        r12 = r12 | r15
                        r15 = 4
                        r19 = r10 | 4
                        r15 = r19 ^ r8
                        r19 = r19 & r8
                        r15 = r15 | r19
                        int r15 = ~r15     // Catch:{ all -> 0x0688 }
                        r12 = r12 | r15
                        int r12 = r12 * -84
                        int r12 = r12 + r9
                        r9 = -5
                        r15 = r9 ^ r8
                        r8 = r8 & r9
                        r8 = r8 | r15
                        int r8 = ~r8     // Catch:{ all -> 0x0688 }
                        r9 = r10 ^ r8
                        r8 = r8 & r10
                        r8 = r8 | r9
                        r9 = 4
                        r13 = r13 | r9
                        int r13 = ~r13     // Catch:{ all -> 0x0688 }
                        r15 = r8 ^ r13
                        r8 = r8 & r13
                        r8 = r8 | r15
                        int r8 = r8 * -84
                        r13 = r12 ^ r8
                        r8 = r8 & r12
                        r12 = 1
                        int r8 = r8 << r12
                        int r13 = r13 + r8
                        r8 = r14 | 4
                        int r8 = ~r8     // Catch:{ all -> 0x0688 }
                        r12 = r10 ^ 4
                        r10 = r10 & r9
                        r9 = r12 | r10
                        int r9 = ~r9     // Catch:{ all -> 0x0688 }
                        r8 = r8 | r9
                        int r8 = r8 * 84
                        r9 = r13 ^ r8
                        r8 = r8 & r13
                        r10 = 1
                        int r8 = r8 << r10
                        int r9 = r9 + r8
                        java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ all -> 0x0688 }
                        f(r7, r9, r8)     // Catch:{ all -> 0x0688 }
                        r7 = 0
                        r8 = r8[r7]     // Catch:{ all -> 0x0688 }
                        java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0688 }
                        boolean r7 = r0.equals(r8)     // Catch:{ all -> 0x0688 }
                        if (r7 != 0) goto L_0x0681
                        int r7 = f13031b
                        int r7 = r7 + 35
                        int r7 = r7 % 128
                        f13033e = r7
                        r3.close()     // Catch:{ Exception -> 0x069d }
                        r6.close()     // Catch:{ Exception -> 0x069d }
                        r6 = r0
                        goto L_0x069e
                    L_0x0681:
                        r3.close()     // Catch:{ Exception -> 0x069d }
                        r6.close()     // Catch:{ Exception -> 0x069d }
                        goto L_0x069d
                    L_0x0688:
                        r0 = move-exception
                        r3.close()     // Catch:{ Exception -> 0x069d }
                        r6.close()     // Catch:{ Exception -> 0x069d }
                        throw r0     // Catch:{ Exception -> 0x069d }
                    L_0x0690:
                        int r0 = f13033e
                        r3 = r0 ^ 83
                        r0 = r0 & 83
                        r6 = 1
                        int r0 = r0 << r6
                        int r3 = r3 + r0
                        int r3 = r3 % 128
                        f13031b = r3
                    L_0x069d:
                        r6 = 0
                    L_0x069e:
                        java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x070f }
                        r3 = 16
                        int[] r7 = new int[r3]     // Catch:{ Exception -> 0x070f }
                        r7 = {448987043, 365557322, -1471608609, 2140567361, -372764497, -945194571, -2049046666, 1123423243, 2062318624, 298851460, -687232852, 856625198, -930567441, 1829146625, 1210778358, 810644111} // fill-array     // Catch:{ Exception -> 0x070f }
                        int r8 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ Exception -> 0x070f }
                        int r8 = r8 >> r3
                        int r3 = 31 - r8
                        r8 = 1
                        java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x070f }
                        f(r7, r3, r9)     // Catch:{ Exception -> 0x070f }
                        r3 = 0
                        r7 = r9[r3]     // Catch:{ Exception -> 0x070f }
                        java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x070f }
                        r0.<init>(r7)     // Catch:{ Exception -> 0x070f }
                        boolean r3 = r0.canRead()     // Catch:{ Exception -> 0x070f }
                        if (r3 != 0) goto L_0x06d1
                        int r0 = f13033e
                        r3 = r0 ^ 39
                        r0 = r0 & 39
                        r7 = 1
                        int r0 = r0 << r7
                        int r3 = r3 + r0
                        int r3 = r3 % 128
                        f13031b = r3
                    L_0x06cf:
                        r0 = 0
                        goto L_0x0719
                    L_0x06d1:
                        java.io.FileReader r3 = new java.io.FileReader     // Catch:{ Exception -> 0x070f }
                        r3.<init>(r0)     // Catch:{ Exception -> 0x070f }
                        java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch:{ Exception -> 0x070f }
                        r7.<init>(r3)     // Catch:{ Exception -> 0x070f }
                        java.lang.String r0 = r7.readLine()     // Catch:{ all -> 0x0711 }
                        r8 = 1755823689(0x68a7be49, float:6.337163E24)
                        r9 = 1091347385(0x410ca3b9, float:8.789971)
                        int[] r8 = new int[]{r9, r8}     // Catch:{ all -> 0x0711 }
                        long r9 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0711 }
                        r12 = -1
                        int r14 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
                        r9 = 1
                        java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0711 }
                        f(r8, r14, r10)     // Catch:{ all -> 0x0711 }
                        r8 = 0
                        r9 = r10[r8]     // Catch:{ all -> 0x0711 }
                        java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0711 }
                        boolean r0 = r0.equals(r9)     // Catch:{ all -> 0x0711 }
                        r3.close()     // Catch:{ Exception -> 0x070f }
                        r7.close()     // Catch:{ Exception -> 0x070f }
                        int r3 = f13031b
                        int r3 = r3 + 79
                        int r3 = r3 % 128
                        f13033e = r3
                        goto L_0x0719
                    L_0x070f:
                        goto L_0x06cf
                    L_0x0711:
                        r0 = move-exception
                        r3.close()     // Catch:{ Exception -> 0x070f }
                        r7.close()     // Catch:{ Exception -> 0x070f }
                        throw r0     // Catch:{ Exception -> 0x070f }
                    L_0x0719:
                        if (r0 == 0) goto L_0x0865
                        java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x07c2 }
                        r3 = 18
                        int[] r3 = new int[r3]     // Catch:{ Exception -> 0x07c2 }
                        r3 = {-23485904, 1594756810, 993328950, 24059715, 969188524, -1492338757, 460765085, 831632652, 1619348305, 1955258999, 1241276568, 791404079, 1619348305, 1955258999, 1241276568, 791404079, 528117019, -638548974} // fill-array     // Catch:{ Exception -> 0x07c2 }
                        int r7 = android.os.Process.myTid()     // Catch:{ Exception -> 0x07c2 }
                        int r7 = r7 >> 22
                        int r7 = -r7
                        int r8 = com.facetec.sdk.ol.a()     // Catch:{ Exception -> 0x07c2 }
                        int r9 = r7 * -433
                        int r9 = r9 + -7776
                        int r10 = ~r7     // Catch:{ Exception -> 0x07c2 }
                        int r12 = ~r8     // Catch:{ Exception -> 0x07c2 }
                        r13 = r10 ^ r12
                        r14 = r10 & r12
                        r13 = r13 | r14
                        int r13 = ~r13     // Catch:{ Exception -> 0x07c2 }
                        r14 = -37
                        r15 = r14 ^ r8
                        r16 = r14 & r8
                        r14 = r15 | r16
                        int r14 = ~r14     // Catch:{ Exception -> 0x07c2 }
                        r15 = r13 ^ r14
                        r13 = r13 & r14
                        r13 = r13 | r15
                        int r13 = r13 * 217
                        int r13 = -r13
                        int r13 = -r13
                        int r13 = ~r13     // Catch:{ Exception -> 0x07c2 }
                        int r9 = r9 - r13
                        r13 = 1
                        int r9 = r9 - r13
                        r13 = -37
                        r14 = r10 ^ -37
                        r10 = r10 & r13
                        r10 = r10 | r14
                        int r10 = ~r10     // Catch:{ Exception -> 0x07c2 }
                        int r13 = ~r7     // Catch:{ Exception -> 0x07c2 }
                        r14 = r13 ^ r8
                        r8 = r8 & r13
                        r8 = r8 | r14
                        int r8 = ~r8     // Catch:{ Exception -> 0x07c2 }
                        r13 = r10 ^ r8
                        r8 = r8 & r10
                        r8 = r8 | r13
                        int r8 = r8 * 217
                        int r8 = -r8
                        int r8 = -r8
                        r10 = r9 | r8
                        r13 = 1
                        int r10 = r10 << r13
                        r8 = r8 ^ r9
                        int r10 = r10 - r8
                        r8 = -37
                        r9 = r8 ^ r12
                        r8 = r8 & r12
                        r8 = r8 | r9
                        int r8 = ~r8     // Catch:{ Exception -> 0x07c2 }
                        r9 = r7 ^ r8
                        r7 = r7 & r8
                        r7 = r7 | r9
                        int r7 = r7 * 217
                        int r7 = r7 + r10
                        r8 = 1
                        java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x07c2 }
                        f(r3, r7, r9)     // Catch:{ Exception -> 0x07c2 }
                        r3 = 0
                        r7 = r9[r3]     // Catch:{ Exception -> 0x07c2 }
                        java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x07c2 }
                        r0.<init>(r7)     // Catch:{ Exception -> 0x07c2 }
                        boolean r3 = r0.canRead()     // Catch:{ Exception -> 0x07c2 }
                        if (r3 == 0) goto L_0x07cc
                        java.io.FileReader r3 = new java.io.FileReader     // Catch:{ Exception -> 0x07c2 }
                        r3.<init>(r0)     // Catch:{ Exception -> 0x07c2 }
                        java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch:{ Exception -> 0x07c2 }
                        r7.<init>(r3)     // Catch:{ Exception -> 0x07c2 }
                        java.lang.String r0 = r7.readLine()     // Catch:{ all -> 0x07c4 }
                        r8 = 1755823689(0x68a7be49, float:6.337163E24)
                        r9 = 1091347385(0x410ca3b9, float:8.789971)
                        int[] r8 = new int[]{r9, r8}     // Catch:{ all -> 0x07c4 }
                        r9 = 48
                        r10 = 0
                        int r9 = android.text.TextUtils.indexOf(r11, r9, r10)     // Catch:{ all -> 0x07c4 }
                        int r9 = -r9
                        r11 = 1
                        java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x07c4 }
                        f(r8, r9, r12)     // Catch:{ all -> 0x07c4 }
                        r8 = r12[r10]     // Catch:{ all -> 0x07c4 }
                        java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x07c4 }
                        boolean r0 = r0.equals(r8)     // Catch:{ all -> 0x07c4 }
                        r3.close()     // Catch:{ Exception -> 0x07c2 }
                        r7.close()     // Catch:{ Exception -> 0x07c2 }
                        goto L_0x07d5
                    L_0x07c2:
                        goto L_0x07d4
                    L_0x07c4:
                        r0 = move-exception
                        r3.close()     // Catch:{ Exception -> 0x07c2 }
                        r7.close()     // Catch:{ Exception -> 0x07c2 }
                        throw r0     // Catch:{ Exception -> 0x07c2 }
                    L_0x07cc:
                        int r0 = f13033e
                        int r0 = r0 + 87
                        int r0 = r0 % 128
                        f13031b = r0
                    L_0x07d4:
                        r0 = 0
                    L_0x07d5:
                        if (r0 == 0) goto L_0x07da
                        r8 = 44
                        goto L_0x07dc
                    L_0x07da:
                        r8 = 10
                    L_0x07dc:
                        r0 = 44
                        if (r8 == r0) goto L_0x07e4
                        r3 = 4
                        r5 = 0
                        goto L_0x0867
                    L_0x07e4:
                        int r0 = f13031b
                        r3 = r0 & 71
                        r5 = r0 | 71
                        int r3 = r3 + r5
                        int r3 = r3 % 128
                        f13033e = r3
                        if (r6 == 0) goto L_0x0865
                        int r0 = r0 + 49
                        int r0 = r0 % 128
                        f13033e = r0
                        r3 = 20
                        r0 = r1 & 20
                        int r0 = ~r0
                        r3 = r3 | r1
                        r0 = r0 & r3
                        r3 = 4
                        java.lang.Object[] r3 = new java.lang.Object[r3]
                        r5 = 1
                        int[] r7 = new int[r5]
                        r8 = 0
                        r3[r8] = r7
                        int[] r9 = new int[r5]
                        r10 = 2
                        r3[r10] = r9
                        int[] r10 = new int[r5]
                        r11 = 3
                        r3[r11] = r10
                        int[] r10 = (int[]) r10
                        r10[r8] = r1
                        int[] r9 = (int[]) r9
                        r9[r8] = r0
                        r3[r5] = r6
                        r0 = -488339257(0xffffffffe2e488c7, float:-2.1078567E21)
                        r5 = r0 | r4
                        int r5 = ~r5
                        r6 = -864749470(0xffffffffcc74f862, float:-6.421748E7)
                        r6 = r6 | r1
                        int r6 = ~r6
                        r5 = r5 | r6
                        int r5 = r5 * 1150
                        r8 = 716152426(0x2aaf9e6a, float:3.1196167E-13)
                        int r5 = r5 + r8
                        r8 = 864749469(0x338b079d, float:6.474077E-8)
                        r8 = r8 | r4
                        int r8 = ~r8
                        r6 = r6 | r8
                        int r6 = r6 * -575
                        int r6 = r6 + r5
                        r0 = r0 | r1
                        int r0 = ~r0
                        r1 = 488339256(0x1d1b7738, float:2.0575714E-21)
                        r1 = r1 | r4
                        int r1 = ~r1
                        r0 = r0 | r1
                        int r0 = r0 * 575
                        int r0 = r0 + r6
                        r1 = 16
                        r4 = r0 | 16
                        r5 = 1
                        int r4 = r4 << r5
                        r0 = r0 ^ r1
                        int r4 = r4 - r0
                        int r4 = r4 + r2
                        int r0 = r4 << 13
                        int r1 = ~r0
                        r1 = r1 & r4
                        int r2 = ~r4
                        r0 = r0 & r2
                        r0 = r0 | r1
                        int r1 = r0 >>> 17
                        r2 = r0 & r1
                        int r2 = ~r2
                        r0 = r0 | r1
                        r0 = r0 & r2
                        int r1 = r0 << 5
                        int r2 = ~r1
                        r2 = r2 & r0
                        int r0 = ~r0
                        r0 = r0 & r1
                        r0 = r0 | r2
                        int[] r7 = (int[]) r7
                        r5 = 0
                        r7[r5] = r0
                        return r3
                    L_0x0865:
                        r5 = 0
                        r3 = 4
                    L_0x0867:
                        java.lang.Object[] r0 = new java.lang.Object[r3]
                        r3 = 1
                        int[] r6 = new int[r3]
                        r0[r5] = r6
                        int[] r7 = new int[r3]
                        r8 = 2
                        r0[r8] = r7
                        int[] r8 = new int[r3]
                        r9 = 3
                        r0[r9] = r8
                        int[] r8 = (int[]) r8
                        r8[r5] = r1
                        int[] r7 = (int[]) r7
                        r7[r5] = r1
                        r5 = 0
                        r0[r3] = r5
                        r3 = -570426119(0xffffffffddfffcf9, float:-2.30573649E18)
                        r5 = r3 | r1
                        int r5 = ~r5
                        r7 = -210118849(0xfffffffff379d73f, float:-1.9794428E31)
                        r7 = r7 | r4
                        int r7 = ~r7
                        r5 = r5 | r7
                        int r5 = r5 * 920
                        r7 = 2051977565(0x7a4eb15d, float:2.6830263E35)
                        int r5 = r5 + r7
                        r7 = -572543760(0xffffffffdddfacf0, float:-2.01469013E18)
                        r7 = r7 | r4
                        int r7 = ~r7
                        r8 = 570426118(0x22000306, float:1.7348835E-18)
                        r7 = r7 | r8
                        int r7 = r7 * 920
                        int r7 = r7 + r5
                        r3 = r3 | r4
                        int r3 = ~r3
                        r4 = -2117642(0xffffffffffdfaff6, float:NaN)
                        r4 = r4 | r1
                        int r4 = ~r4
                        r3 = r3 | r4
                        r4 = -210118849(0xfffffffff379d73f, float:-1.9794428E31)
                        r4 = r4 | r1
                        int r4 = ~r4
                        r3 = r3 | r4
                        int r3 = r3 * 920
                        int r3 = r3 + r7
                        r4 = 1
                        int r5 = r3 << 1
                        int r5 = r5 - r3
                        int r3 = r5 * -501
                        int r7 = r2 * 503
                        int r7 = ~r7
                        int r3 = r3 - r7
                        int r3 = r3 - r4
                        int r4 = ~r2
                        r7 = r4 ^ r1
                        r4 = r4 & r1
                        r4 = r4 | r7
                        int r4 = ~r4
                        r7 = r5 ^ r2
                        r8 = r5 & r2
                        r7 = r7 | r8
                        int r7 = ~r7
                        r4 = r4 | r7
                        int r4 = r4 * -502
                        int r4 = r4 + r3
                        int r2 = ~r2
                        int r3 = ~r1
                        r7 = r2 ^ r3
                        r3 = r3 & r2
                        r3 = r3 | r7
                        r7 = r3 ^ r5
                        r3 = r3 & r5
                        r3 = r3 | r7
                        int r3 = ~r3
                        int r3 = r3 * -502
                        r7 = r4 | r3
                        r8 = 1
                        int r7 = r7 << r8
                        r3 = r3 ^ r4
                        int r7 = r7 - r3
                        int r3 = ~r5
                        r4 = r3 ^ r1
                        r1 = r1 & r3
                        r1 = r1 | r4
                        int r1 = ~r1
                        r3 = r2 ^ r1
                        r1 = r1 & r2
                        r1 = r1 | r3
                        int r1 = r1 * 502
                        int r1 = ~r1
                        int r7 = r7 - r1
                        r1 = 1
                        int r7 = r7 - r1
                        int r1 = r7 << 13
                        int r2 = ~r1
                        r2 = r2 & r7
                        int r3 = ~r7
                        r1 = r1 & r3
                        r1 = r1 | r2
                        int r2 = r1 >>> 17
                        int r3 = ~r2
                        r3 = r3 & r1
                        int r1 = ~r1
                        r1 = r1 & r2
                        r1 = r1 | r3
                        int r2 = r1 << 5
                        int r3 = ~r2
                        r3 = r3 & r1
                        int r1 = ~r1
                        r1 = r1 & r2
                        r1 = r1 | r3
                        int[] r6 = (int[]) r6
                        r2 = 0
                        r6[r2] = r1
                        int r1 = f13031b
                        r2 = r1 | 29
                        r3 = 1
                        int r2 = r2 << r3
                        r1 = r1 ^ 29
                        int r2 = r2 - r1
                        int r1 = r2 % 128
                        f13033e = r1
                        r1 = 2
                        int r2 = r2 % r1
                        if (r2 == 0) goto L_0x091d
                        r1 = 1
                        goto L_0x091e
                    L_0x091d:
                        r1 = 0
                    L_0x091e:
                        if (r1 == r3) goto L_0x0921
                        return r0
                    L_0x0921:
                        r1 = 93
                        r2 = 0
                        int r1 = r1 / r2
                        return r0
                    L_0x0926:
                        java.lang.Throwable r1 = r0.getCause()
                        if (r1 == 0) goto L_0x092d
                        throw r1
                    L_0x092d:
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rl.AnonymousClass1.e(int, int):java.lang.Object[]");
                }

                private static void f(int[] iArr, int i6, Object[] objArr) {
                    Class<Object> cls;
                    int i9;
                    int[] iArr2;
                    int[] iArr3 = iArr;
                    int i10 = 5;
                    char c9 = 0;
                    int i11 = 1;
                    gz gzVar = new gz();
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[(iArr3.length * 2)];
                    int[] iArr4 = f13032d;
                    long j = 0;
                    int i12 = -1061859755;
                    if (iArr4 != null) {
                        int length = iArr4.length;
                        int[] iArr5 = new int[length];
                        int i13 = 0;
                        while (i13 < length) {
                            try {
                                Object[] objArr2 = new Object[1];
                                objArr2[c9] = Integer.valueOf(iArr4[i13]);
                                Object c10 = jf.c(i12);
                                if (c10 == null) {
                                    byte b9 = (byte) i10;
                                    byte b10 = (byte) (b9 - 5);
                                    c10 = jf.c((SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) + 23, (char) (-1 - ((byte) KeyEvent.getModifierMetaStateMask())), TextUtils.indexOf("", "") + 1178, 271452795, false, $$e(b9, b10, (byte) (b10 - 1)), new Class[]{Integer.TYPE});
                                }
                                iArr5[i13] = ((Integer) ((Method) c10).invoke((Object) null, objArr2)).intValue();
                                i13++;
                                i10 = 5;
                                c9 = 0;
                                j = 0;
                                i12 = -1061859755;
                            } catch (Throwable th) {
                                Throwable cause = th.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th;
                            }
                        }
                        $11 = ($10 + 95) % 128;
                        iArr4 = iArr5;
                    }
                    int length2 = iArr4.length;
                    int[] iArr6 = new int[length2];
                    int[] iArr7 = f13032d;
                    if (iArr7 != null) {
                        int length3 = iArr7.length;
                        int[] iArr8 = new int[length3];
                        int i14 = 0;
                        while (i14 < length3) {
                            $10 = ($11 + 125) % 128;
                            Object[] objArr3 = new Object[i11];
                            objArr3[0] = Integer.valueOf(iArr7[i14]);
                            Object c11 = jf.c(-1061859755);
                            if (c11 == null) {
                                byte b11 = (byte) 5;
                                iArr2 = iArr7;
                                byte b12 = (byte) (b11 - 5);
                                i9 = length3;
                                c11 = jf.c((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 24, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 1177, 271452795, false, $$e(b11, b12, (byte) (b12 - 1)), new Class[]{Integer.TYPE});
                            } else {
                                iArr2 = iArr7;
                                i9 = length3;
                            }
                            iArr8[i14] = ((Integer) ((Method) c11).invoke((Object) null, objArr3)).intValue();
                            i14++;
                            iArr7 = iArr2;
                            length3 = i9;
                            i11 = 1;
                        }
                        iArr7 = iArr8;
                    } else {
                        int[] iArr9 = iArr7;
                    }
                    System.arraycopy(iArr7, 0, iArr6, 0, length2);
                    gzVar.f11767e = 0;
                    while (true) {
                        int i15 = gzVar.f11767e;
                        if (i15 < iArr3.length) {
                            $11 = ($10 + 117) % 128;
                            int i16 = iArr3[i15];
                            int i17 = 16;
                            char c12 = (char) (i16 >> 16);
                            cArr[0] = c12;
                            char c13 = (char) i16;
                            cArr[1] = c13;
                            char c14 = (char) (iArr3[i15 + 1] >> 16);
                            cArr[2] = c14;
                            char c15 = (char) iArr3[i15 + 1];
                            cArr[3] = c15;
                            gzVar.f11765a = (c12 << 16) + c13;
                            gzVar.f11766d = (c14 << 16) + c15;
                            gz.c(iArr6);
                            int i18 = 0;
                            while (true) {
                                cls = Object.class;
                                if (i18 >= i17) {
                                    break;
                                }
                                int i19 = $10 + 105;
                                $11 = i19 % 128;
                                if (i19 % 2 == 0) {
                                    int i20 = gzVar.f11765a ^ iArr6[i18];
                                    gzVar.f11765a = i20;
                                    int b13 = gz.b(i20);
                                    Object[] objArr4 = new Object[4];
                                    objArr4[3] = gzVar;
                                    objArr4[2] = gzVar;
                                    objArr4[1] = Integer.valueOf(b13);
                                    objArr4[0] = gzVar;
                                    Object c16 = jf.c(1049675146);
                                    if (c16 == null) {
                                        byte b14 = (byte) 0;
                                        byte b15 = (byte) b14;
                                        c16 = jf.c((ViewConfiguration.getScrollBarSize() >> 8) + 24, (char) TextUtils.getOffsetAfter("", 0), 546 - Gravity.getAbsoluteGravity(0, 0), -301235804, false, $$e(b14, b15, (byte) (b15 - 1)), new Class[]{cls, Integer.TYPE, cls, cls});
                                    }
                                    int intValue = ((Integer) ((Method) c16).invoke((Object) null, objArr4)).intValue();
                                    gzVar.f11765a = gzVar.f11766d;
                                    gzVar.f11766d = intValue;
                                    i18 += 52;
                                } else {
                                    int i21 = gzVar.f11765a ^ iArr6[i18];
                                    gzVar.f11765a = i21;
                                    int b16 = gz.b(i21);
                                    Object[] objArr5 = new Object[4];
                                    objArr5[3] = gzVar;
                                    objArr5[2] = gzVar;
                                    objArr5[1] = Integer.valueOf(b16);
                                    objArr5[0] = gzVar;
                                    Object c17 = jf.c(1049675146);
                                    if (c17 == null) {
                                        byte b17 = (byte) 0;
                                        byte b18 = (byte) b17;
                                        c17 = jf.c(Process.getGidForName("") + 25, (char) Color.blue(0), TextUtils.indexOf("", '0', 0, 0) + 547, -301235804, false, $$e(b17, b18, (byte) (b18 - 1)), new Class[]{cls, Integer.TYPE, cls, cls});
                                    }
                                    int intValue2 = ((Integer) ((Method) c17).invoke((Object) null, objArr5)).intValue();
                                    gzVar.f11765a = gzVar.f11766d;
                                    gzVar.f11766d = intValue2;
                                    i18++;
                                }
                                i17 = 16;
                            }
                            int i22 = gzVar.f11765a;
                            int i23 = gzVar.f11766d;
                            gzVar.f11765a = i23;
                            gzVar.f11766d = i22;
                            int i24 = i22 ^ iArr6[16];
                            gzVar.f11766d = i24;
                            int i25 = i23 ^ iArr6[17];
                            gzVar.f11765a = i25;
                            cArr[0] = (char) (i25 >>> 16);
                            cArr[1] = (char) i25;
                            cArr[2] = (char) (i24 >>> 16);
                            cArr[3] = (char) i24;
                            gz.c(iArr6);
                            int i26 = gzVar.f11767e;
                            cArr2[i26 * 2] = cArr[0];
                            cArr2[(i26 * 2) + 1] = cArr[1];
                            cArr2[(i26 * 2) + 2] = cArr[2];
                            cArr2[(i26 * 2) + 3] = cArr[3];
                            Object[] objArr6 = new Object[2];
                            objArr6[1] = gzVar;
                            objArr6[0] = gzVar;
                            Object c18 = jf.c(727041434);
                            if (c18 == null) {
                                int resolveSize = View.resolveSize(0, 0) + 2042;
                                byte b19 = (byte) ($$d & 5);
                                byte b20 = (byte) (b19 - 1);
                                c18 = jf.c(23 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (32492 - TextUtils.indexOf("", "", 0)), resolveSize, -70352460, false, $$e(b19, b20, (byte) (b20 - 1)), new Class[]{cls, cls});
                            }
                            ((Method) c18).invoke((Object) null, objArr6);
                        } else {
                            objArr[0] = new String(cArr2, 0, i6);
                            return;
                        }
                    }
                }

                /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static void g(int r6, short r7, int r8, java.lang.Object[] r9) {
                    /*
                        int r7 = r7 * 2
                        int r0 = 1 - r7
                        int r6 = r6 + 4
                        byte[] r1 = $$a
                        int r8 = r8 * 2
                        int r8 = r8 + 99
                        byte[] r0 = new byte[r0]
                        r2 = 0
                        int r7 = 0 - r7
                        if (r1 != 0) goto L_0x0018
                        r3 = r1
                        r4 = 0
                        r1 = r8
                        r8 = r6
                        goto L_0x0031
                    L_0x0018:
                        r3 = 0
                    L_0x0019:
                        byte r4 = (byte) r8
                        r0[r3] = r4
                        int r4 = r3 + 1
                        if (r3 != r7) goto L_0x0028
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r0, r2)
                        r9[r2] = r6
                        return
                    L_0x0028:
                        int r6 = r6 + 1
                        byte r3 = r1[r6]
                        r5 = r8
                        r8 = r6
                        r6 = r3
                        r3 = r1
                        r1 = r5
                    L_0x0031:
                        int r6 = -r6
                        int r6 = r6 + r1
                        r1 = r3
                        r3 = r4
                        r5 = r8
                        r8 = r6
                        r6 = r5
                        goto L_0x0019
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rl.AnonymousClass1.g(int, short, int, java.lang.Object[]):void");
                }

                public static void init$0() {
                    $$a = new byte[]{22, -11, 12, -109};
                    $$b = 3;
                }

                public static void init$1() {
                    $$c = new byte[]{Framer.STDERR_FRAME_PREFIX, -101, -41, -62};
                    $$d = 67;
                }

                public final long a(qx qxVar, long j) {
                    int i6 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
                    if (i6 < 0) {
                        throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
                    } else if (i6 == 0) {
                        int i9 = f13031b + 21;
                        f13033e = i9 % 128;
                        if (i9 % 2 != 0) {
                            return 1;
                        }
                        return 0;
                    } else {
                        try {
                            rn.this.g();
                            rj e9 = qxVar.e(1);
                            int read = inputStream.read(e9.f13023e, e9.f13022d, (int) Math.min(j, (long) (8192 - e9.f13022d)));
                            if (read == -1) {
                                int i10 = f13031b;
                                int i11 = i10 + 61;
                                f13033e = i11 % 128;
                                if (i11 % 2 != 0) {
                                    int i12 = 70 / 0;
                                }
                                f13033e = (i10 + 39) % 128;
                                return -1;
                            }
                            e9.f13022d += read;
                            long j5 = (long) read;
                            qxVar.f12938b += j5;
                            return j5;
                        } catch (AssertionError e10) {
                            if (rl.e(e10)) {
                                throw new IOException(e10);
                            }
                            throw e10;
                        }
                    }
                }

                public final void close() {
                    f13031b = (f13033e + 17) % 128;
                    inputStream.close();
                    int i6 = f13033e + 43;
                    f13031b = i6 % 128;
                    if (i6 % 2 == 0) {
                        throw null;
                    }
                }

                public final rn d() {
                    int i6 = (f13031b + 27) % 128;
                    f13033e = i6;
                    rn rnVar = rn.this;
                    int i9 = i6 + 65;
                    f13031b = i9 % 128;
                    if (i9 % 2 == 0) {
                        int i10 = 24 / 0;
                    }
                    return rnVar;
                }

                public final String toString() {
                    StringBuilder sb = new StringBuilder("source(");
                    sb.append(inputStream);
                    sb.append(")");
                    String obj = sb.toString();
                    f13033e = (f13031b + 107) % 128;
                    return obj;
                }
            };
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    public static rq a(Socket socket) {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getInputStream() != null) {
            qw c9 = c(socket);
            return new rq(e(socket.getInputStream(), c9)) {

                /* renamed from: b */
                public static int f12927b;

                /* renamed from: d */
                public static int f12928d;

                /* renamed from: c */
                private /* synthetic */ rq f12929c;

                public static int e(
/*
Method generation error in method: com.facetec.sdk.qw.2.e():int, dex: classes.dex
                jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.2.e():int, class status: UNLOADED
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
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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

                public final long a(
/*
Method generation error in method: com.facetec.sdk.qw.2.a(com.facetec.sdk.qx, long):long, dex: classes.dex
                jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.2.a(com.facetec.sdk.qx, long):long, class status: UNLOADED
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
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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

                public final void close(
/*
Method generation error in method: com.facetec.sdk.qw.2.close():void, dex: classes.dex
                jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.2.close():void, class status: UNLOADED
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
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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

                public final com.facetec.sdk.rn d(
/*
Method generation error in method: com.facetec.sdk.qw.2.d():com.facetec.sdk.rn, dex: classes.dex
                jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.2.d():com.facetec.sdk.rn, class status: UNLOADED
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
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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

                public final java.lang.String toString(
/*
Method generation error in method: com.facetec.sdk.qw.2.toString():java.lang.String, dex: classes.dex
                jadx.core.utils.exceptions.JadxRuntimeException: Method args not loaded: com.facetec.sdk.qw.2.toString():java.lang.String, class status: UNLOADED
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
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:314)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:175)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:152)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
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
        } else {
            throw new IOException("socket's input stream == null");
        }
    }

    private static qw c(final Socket socket) {
        return new qw() {
            public final IOException b(IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            public final void d() {
                try {
                    socket.close();
                } catch (Exception e9) {
                    Logger logger = rl.f13030c;
                    Level level = Level.WARNING;
                    StringBuilder sb = new StringBuilder("Failed to close timed out socket ");
                    sb.append(socket);
                    logger.log(level, sb.toString(), e9);
                } catch (AssertionError e10) {
                    if (rl.e(e10)) {
                        Logger logger2 = rl.f13030c;
                        Level level2 = Level.WARNING;
                        StringBuilder sb2 = new StringBuilder("Failed to close timed out socket ");
                        sb2.append(socket);
                        logger2.log(level2, sb2.toString(), e10);
                        return;
                    }
                    throw e10;
                }
            }
        };
    }

    public static boolean e(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static rq b(InputStream inputStream) {
        return e(inputStream, new rn());
    }
}
