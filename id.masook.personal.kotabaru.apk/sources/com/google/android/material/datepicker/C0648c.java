package com.google.android.material.datepicker;

import A1.c;
import H0.C0004b;
import H7.d;
import H7.s;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import c1.K;
import g3.C0975a;
import h1.C1037l;
import id.masook.personal.kotabaru.R;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.replay.video.a;
import io.sentry.android.replay.video.b;
import io.sentry.m2;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;

/* renamed from: com.google.android.material.datepicker.c  reason: case insensitive filesystem */
public final class C0648c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f13943a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f13944b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f13945c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f13946d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f13947e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f13948f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f13949g;

    /* renamed from: h  reason: collision with root package name */
    public Object f13950h;

    public C0648c(m2 m2Var, a aVar) {
        MediaCodec mediaCodec;
        k.f(m2Var, "options");
        this.f13943a = m2Var;
        this.f13944b = aVar;
        d q5 = K.q(io.sentry.android.replay.video.d.f18807h);
        this.f13945c = q5;
        if (((Boolean) ((s) q5).getValue()).booleanValue()) {
            mediaCodec = MediaCodec.createByCodecName("c2.android.avc.encoder");
        } else {
            mediaCodec = MediaCodec.createEncoderByType(aVar.f18800f);
        }
        k.e(mediaCodec, "if (hasExynosCodec) {\n  …rConfig.mimeType)\n      }");
        this.f13946d = mediaCodec;
        this.f13947e = K.q(new C1037l(this, 2));
        this.f13948f = new MediaCodec.BufferInfo();
        String absolutePath = aVar.f18795a.getAbsolutePath();
        k.e(absolutePath, "muxerConfig.file.absolutePath");
        this.f13949g = new b(absolutePath, (float) aVar.f18798d);
    }

    public void a(boolean z9) {
        int dequeueOutputBuffer;
        ByteBuffer byteBuffer;
        m2 m2Var = (m2) this.f13943a;
        if (m2Var.getSessionReplay().f19317l) {
            ILogger logger = m2Var.getLogger();
            S1 s12 = S1.DEBUG;
            logger.h(s12, "[Encoder]: drainCodec(" + z9 + ')', new Object[0]);
        }
        MediaCodec mediaCodec = (MediaCodec) this.f13946d;
        if (z9) {
            if (m2Var.getSessionReplay().f19317l) {
                m2Var.getLogger().h(S1.DEBUG, "[Encoder]: sending EOS to encoder", new Object[0]);
            }
            mediaCodec.signalEndOfInputStream();
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        while (true) {
            MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) this.f13948f;
            dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 100000);
            if (dequeueOutputBuffer == -1) {
                if (z9) {
                    if (m2Var.getSessionReplay().f19317l) {
                        m2Var.getLogger().h(S1.DEBUG, "[Encoder]: no output available, spinning to await EOS", new Object[0]);
                    }
                } else {
                    return;
                }
            } else if (dequeueOutputBuffer == -3) {
                outputBuffers = mediaCodec.getOutputBuffers();
            } else {
                b bVar = (b) this.f13949g;
                if (dequeueOutputBuffer == -2) {
                    if (!bVar.f18803c) {
                        MediaFormat outputFormat = mediaCodec.getOutputFormat();
                        k.e(outputFormat, "mediaCodec.outputFormat");
                        if (m2Var.getSessionReplay().f19317l) {
                            ILogger logger2 = m2Var.getLogger();
                            S1 s13 = S1.DEBUG;
                            logger2.h(s13, "[Encoder]: encoder output format changed: " + outputFormat, new Object[0]);
                        }
                        MediaMuxer mediaMuxer = bVar.f18802b;
                        bVar.f18804d = mediaMuxer.addTrack(outputFormat);
                        mediaMuxer.start();
                        bVar.f18803c = true;
                    } else {
                        throw new RuntimeException("format changed twice");
                    }
                } else if (dequeueOutputBuffer < 0) {
                    if (m2Var.getSessionReplay().f19317l) {
                        m2Var.getLogger().h(S1.DEBUG, j.e(dequeueOutputBuffer, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: "), new Object[0]);
                    }
                } else if (outputBuffers != null && (byteBuffer = outputBuffers[dequeueOutputBuffer]) != null) {
                    if ((bufferInfo.flags & 2) != 0) {
                        if (m2Var.getSessionReplay().f19317l) {
                            m2Var.getLogger().h(S1.DEBUG, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG", new Object[0]);
                        }
                        bufferInfo.size = 0;
                    }
                    if (bufferInfo.size != 0) {
                        if (bVar.f18803c) {
                            int i6 = bVar.f18805e;
                            bVar.f18805e = i6 + 1;
                            long j = bVar.f18801a * ((long) i6);
                            bVar.f18806f = j;
                            bufferInfo.presentationTimeUs = j;
                            bVar.f18802b.writeSampleData(bVar.f18804d, byteBuffer, bufferInfo);
                            if (m2Var.getSessionReplay().f19317l) {
                                m2Var.getLogger().h(S1.DEBUG, c.l(new StringBuilder("[Encoder]: sent "), bufferInfo.size, " bytes to muxer"), new Object[0]);
                            }
                        } else {
                            throw new RuntimeException("muxer hasn't started");
                        }
                    }
                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                    if ((bufferInfo.flags & 4) != 0) {
                        if (!m2Var.getSessionReplay().f19317l) {
                            return;
                        }
                        if (!z9) {
                            m2Var.getLogger().h(S1.DEBUG, "[Encoder]: reached end of stream unexpectedly", new Object[0]);
                            return;
                        } else {
                            m2Var.getLogger().h(S1.DEBUG, "[Encoder]: end of stream reached", new Object[0]);
                            return;
                        }
                    }
                }
            }
        }
        throw new RuntimeException(c.g(dequeueOutputBuffer, "encoderOutputBuffer ", " was null"));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0057  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(android.graphics.Bitmap r5) {
        /*
            r4 = this;
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r1 = "MANUFACTURER"
            kotlin.jvm.internal.k.e(r0, r1)
            java.lang.String r1 = "xiaomi"
            r2 = 1
            boolean r1 = d8.l.D(r0, r1, r2)
            r3 = 0
            if (r1 != 0) goto L_0x0041
            java.lang.String r1 = "motorola"
            boolean r0 = d8.l.D(r0, r1, r2)
            if (r0 != 0) goto L_0x0041
            io.sentry.android.replay.util.b r0 = io.sentry.android.replay.util.b.SOC_MANUFACTURER
            java.lang.String r1 = io.sentry.android.replay.util.d.a(r0)
            java.lang.String r2 = "spreadtrum"
            boolean r1 = r1.equalsIgnoreCase(r2)
            if (r1 != 0) goto L_0x0041
            java.lang.String r0 = io.sentry.android.replay.util.d.a(r0)
            java.lang.String r1 = "unisoc"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L_0x0034
            goto L_0x0041
        L_0x0034:
            java.lang.Object r0 = r4.f13950h
            android.view.Surface r0 = (android.view.Surface) r0
            if (r0 == 0) goto L_0x003f
            android.graphics.Canvas r0 = r0.lockHardwareCanvas()
            goto L_0x004b
        L_0x003f:
            r0 = r3
            goto L_0x004b
        L_0x0041:
            java.lang.Object r0 = r4.f13950h
            android.view.Surface r0 = (android.view.Surface) r0
            if (r0 == 0) goto L_0x003f
            android.graphics.Canvas r0 = r0.lockCanvas(r3)
        L_0x004b:
            if (r0 == 0) goto L_0x0051
            r1 = 0
            r0.drawBitmap(r5, r1, r1, r3)
        L_0x0051:
            java.lang.Object r5 = r4.f13950h
            android.view.Surface r5 = (android.view.Surface) r5
            if (r5 == 0) goto L_0x005a
            r5.unlockCanvasAndPost(r0)
        L_0x005a:
            r5 = 0
            r4.a(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.C0648c.b(android.graphics.Bitmap):void");
    }

    public void c() {
        MediaCodec mediaCodec = (MediaCodec) this.f13946d;
        try {
            a(true);
            mediaCodec.stop();
            mediaCodec.release();
            Surface surface = (Surface) this.f13950h;
            if (surface != null) {
                surface.release();
            }
            MediaMuxer mediaMuxer = ((b) this.f13949g).f18802b;
            mediaMuxer.stop();
            mediaMuxer.release();
        } catch (Throwable th) {
            ((m2) this.f13943a).getLogger().q(S1.DEBUG, "Failed to properly release video encoder", th);
        }
    }

    public /* synthetic */ C0648c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        this.f13943a = obj;
        this.f13944b = obj2;
        this.f13945c = obj3;
        this.f13946d = obj4;
        this.f13947e = obj5;
        this.f13948f = obj6;
        this.f13949g = obj7;
        this.f13950h = obj8;
    }

    public C0648c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(com.bumptech.glide.c.o(context, l.class.getCanonicalName(), R.attr.materialCalendarStyle).data, C0975a.f16336s);
        this.f13943a = C0004b.d(context, obtainStyledAttributes.getResourceId(4, 0));
        this.f13949g = C0004b.d(context, obtainStyledAttributes.getResourceId(2, 0));
        this.f13944b = C0004b.d(context, obtainStyledAttributes.getResourceId(3, 0));
        this.f13945c = C0004b.d(context, obtainStyledAttributes.getResourceId(5, 0));
        ColorStateList j = com.bumptech.glide.d.j(context, obtainStyledAttributes, 7);
        this.f13946d = C0004b.d(context, obtainStyledAttributes.getResourceId(9, 0));
        this.f13947e = C0004b.d(context, obtainStyledAttributes.getResourceId(8, 0));
        this.f13948f = C0004b.d(context, obtainStyledAttributes.getResourceId(10, 0));
        Paint paint = new Paint();
        this.f13950h = paint;
        paint.setColor(j.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
