package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MutationPayload$DisplayCommandV2 extends C0656b0 implements r {
    public static final int CLIPPATHPAYLOAD_FIELD_NUMBER = 28;
    public static final int CLIPRECTPAYLOAD_FIELD_NUMBER = 2;
    public static final int CLIPRRECTPAYLOAD_FIELD_NUMBER = 29;
    public static final int CONCAT44PAYLOAD_FIELD_NUMBER = 4;
    public static final int CONCATPAYLOAD_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final MutationPayload$DisplayCommandV2 DEFAULT_INSTANCE;
    public static final int DRAWARCPAYLOAD_FIELD_NUMBER = 5;
    public static final int DRAWBEHINDPAINTPAYLOAD_FIELD_NUMBER = 6;
    public static final int DRAWDRRECTPAYLOAD_FIELD_NUMBER = 7;
    public static final int DRAWIMAGELATTICEPAYLOAD_FIELD_NUMBER = 9;
    public static final int DRAWIMAGENINEPAYLOAD_FIELD_NUMBER = 10;
    public static final int DRAWIMAGEPAYLOAD_FIELD_NUMBER = 8;
    public static final int DRAWIMAGERECTPAYLOAD_FIELD_NUMBER = 11;
    public static final int DRAWOVALPAYLOAD_FIELD_NUMBER = 16;
    public static final int DRAWPAINTPAYLOAD_FIELD_NUMBER = 12;
    public static final int DRAWPATHPAYLOAD_FIELD_NUMBER = 13;
    public static final int DRAWPOINTSPAYLOAD_FIELD_NUMBER = 17;
    public static final int DRAWRECTPAYLOAD_FIELD_NUMBER = 14;
    public static final int DRAWRRECTPAYLOAD_FIELD_NUMBER = 18;
    public static final int DRAWTEXTBLOBPAYLOAD_FIELD_NUMBER = 19;
    public static final int DRAWVERTICESPAYLOAD_FIELD_NUMBER = 20;
    public static final int DRAWVIEWCONTENTENDANNOTATIONPAYLOAD_FIELD_NUMBER = 32;
    public static final int DRAWVIEWCONTENTSTARTANNOTATIONPAYLOAD_FIELD_NUMBER = 33;
    public static final int DRAWVIEWENDANNOTATIONPAYLOAD_FIELD_NUMBER = 30;
    public static final int DRAWVIEWSTARTANNOTATIONPAYLOAD_FIELD_NUMBER = 31;
    public static final int FILLVIEWCOMMANDSANNOTATIONPAYLOAD_FIELD_NUMBER = 34;
    private static volatile U0 PARSER = null;
    public static final int RESTOREPAYLOAD_FIELD_NUMBER = 22;
    public static final int SAVEBEHINDPAYLOAD_FIELD_NUMBER = 23;
    public static final int SAVELAYERPAYLOAD_FIELD_NUMBER = 24;
    public static final int SAVEPAYLOAD_FIELD_NUMBER = 21;
    public static final int SCALEPAYLOAD_FIELD_NUMBER = 25;
    public static final int SETMATRIX44PAYLOAD_FIELD_NUMBER = 27;
    public static final int SETMATRIXPAYLOAD_FIELD_NUMBER = 26;
    public static final int TRANSLATEPAYLOAD_FIELD_NUMBER = 15;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private int payloadCase_ = 0;
    private Object payload_;
    private int type_;

    static {
        MutationPayload$DisplayCommandV2 mutationPayload$DisplayCommandV2 = new MutationPayload$DisplayCommandV2();
        DEFAULT_INSTANCE = mutationPayload$DisplayCommandV2;
        C0656b0.registerDefaultInstance(MutationPayload$DisplayCommandV2.class, mutationPayload$DisplayCommandV2);
    }

    private MutationPayload$DisplayCommandV2() {
    }

    private void clearClipPathPayload() {
        if (this.payloadCase_ == 28) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearClipRRectPayload() {
        if (this.payloadCase_ == 29) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearClipRectPayload() {
        if (this.payloadCase_ == 2) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearConcat44Payload() {
        if (this.payloadCase_ == 4) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearConcatPayload() {
        if (this.payloadCase_ == 3) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawArcPayload() {
        if (this.payloadCase_ == 5) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawBehindPaintPayload() {
        if (this.payloadCase_ == 6) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawDRRectPayload() {
        if (this.payloadCase_ == 7) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawImageLatticePayload() {
        if (this.payloadCase_ == 9) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawImageNinePayload() {
        if (this.payloadCase_ == 10) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawImagePayload() {
        if (this.payloadCase_ == 8) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawImageRectPayload() {
        if (this.payloadCase_ == 11) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawOvalPayload() {
        if (this.payloadCase_ == 16) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawPaintPayload() {
        if (this.payloadCase_ == 12) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawPathPayload() {
        if (this.payloadCase_ == 13) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawPointsPayload() {
        if (this.payloadCase_ == 17) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawRRectPayload() {
        if (this.payloadCase_ == 18) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawRectPayload() {
        if (this.payloadCase_ == 14) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawTextBlobPayload() {
        if (this.payloadCase_ == 19) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawVerticesPayload() {
        if (this.payloadCase_ == 20) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawViewContentEndAnnotationPayload() {
        if (this.payloadCase_ == 32) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawViewContentStartAnnotationPayload() {
        if (this.payloadCase_ == 33) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawViewEndAnnotationPayload() {
        if (this.payloadCase_ == 30) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearDrawViewStartAnnotationPayload() {
        if (this.payloadCase_ == 31) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearFillViewCommandsAnnotationPayload() {
        if (this.payloadCase_ == 34) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearPayload() {
        this.payloadCase_ = 0;
        this.payload_ = null;
    }

    private void clearRestorePayload() {
        if (this.payloadCase_ == 22) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearSaveBehindPayload() {
        if (this.payloadCase_ == 23) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearSaveLayerPayload() {
        if (this.payloadCase_ == 24) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearSavePayload() {
        if (this.payloadCase_ == 21) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearScalePayload() {
        if (this.payloadCase_ == 25) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearSetMatrix44Payload() {
        if (this.payloadCase_ == 27) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearSetMatrixPayload() {
        if (this.payloadCase_ == 26) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearTranslatePayload() {
        if (this.payloadCase_ == 15) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    private void clearType() {
        this.bitField0_ &= -2;
        this.type_ = 0;
    }

    public static MutationPayload$DisplayCommandV2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeClipPathPayload(MutationPayload$ClipPathCommandPayload mutationPayload$ClipPathCommandPayload) {
        mutationPayload$ClipPathCommandPayload.getClass();
        if (this.payloadCase_ != 28 || this.payload_ == MutationPayload$ClipPathCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$ClipPathCommandPayload;
        } else {
            this.payload_ = ((C0777b) MutationPayload$ClipPathCommandPayload.newBuilder((MutationPayload$ClipPathCommandPayload) this.payload_).mergeFrom(mutationPayload$ClipPathCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 28;
    }

    private void mergeClipRRectPayload(MutationPayload$ClipRRectCommandPayload mutationPayload$ClipRRectCommandPayload) {
        mutationPayload$ClipRRectCommandPayload.getClass();
        if (this.payloadCase_ != 29 || this.payload_ == MutationPayload$ClipRRectCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$ClipRRectCommandPayload;
        } else {
            this.payload_ = ((C0779c) MutationPayload$ClipRRectCommandPayload.newBuilder((MutationPayload$ClipRRectCommandPayload) this.payload_).mergeFrom(mutationPayload$ClipRRectCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 29;
    }

    private void mergeClipRectPayload(MutationPayload$ClipRectCommandPayload mutationPayload$ClipRectCommandPayload) {
        mutationPayload$ClipRectCommandPayload.getClass();
        if (this.payloadCase_ != 2 || this.payload_ == MutationPayload$ClipRectCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$ClipRectCommandPayload;
        } else {
            this.payload_ = ((C0781d) MutationPayload$ClipRectCommandPayload.newBuilder((MutationPayload$ClipRectCommandPayload) this.payload_).mergeFrom(mutationPayload$ClipRectCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 2;
    }

    private void mergeConcat44Payload(MutationPayload$Concat44CommandPayload mutationPayload$Concat44CommandPayload) {
        mutationPayload$Concat44CommandPayload.getClass();
        if (this.payloadCase_ != 4 || this.payload_ == MutationPayload$Concat44CommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$Concat44CommandPayload;
        } else {
            this.payload_ = ((C0793j) MutationPayload$Concat44CommandPayload.newBuilder((MutationPayload$Concat44CommandPayload) this.payload_).mergeFrom(mutationPayload$Concat44CommandPayload)).buildPartial();
        }
        this.payloadCase_ = 4;
    }

    private void mergeConcatPayload(MutationPayload$ConcatCommandPayload mutationPayload$ConcatCommandPayload) {
        mutationPayload$ConcatCommandPayload.getClass();
        if (this.payloadCase_ != 3 || this.payload_ == MutationPayload$ConcatCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$ConcatCommandPayload;
        } else {
            this.payload_ = ((C0795k) MutationPayload$ConcatCommandPayload.newBuilder((MutationPayload$ConcatCommandPayload) this.payload_).mergeFrom(mutationPayload$ConcatCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 3;
    }

    private void mergeDrawArcPayload(MutationPayload$DrawArcCommandPayload mutationPayload$DrawArcCommandPayload) {
        mutationPayload$DrawArcCommandPayload.getClass();
        if (this.payloadCase_ != 5 || this.payload_ == MutationPayload$DrawArcCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawArcCommandPayload;
        } else {
            this.payload_ = ((C0822y) MutationPayload$DrawArcCommandPayload.newBuilder((MutationPayload$DrawArcCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawArcCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 5;
    }

    private void mergeDrawBehindPaintPayload(MutationPayload$DrawBehindPaintCommandPayload mutationPayload$DrawBehindPaintCommandPayload) {
        mutationPayload$DrawBehindPaintCommandPayload.getClass();
        if (this.payloadCase_ != 6 || this.payload_ == MutationPayload$DrawBehindPaintCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawBehindPaintCommandPayload;
        } else {
            this.payload_ = ((C0824z) MutationPayload$DrawBehindPaintCommandPayload.newBuilder((MutationPayload$DrawBehindPaintCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawBehindPaintCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 6;
    }

    private void mergeDrawDRRectPayload(MutationPayload$DrawDRRectCommandPayload mutationPayload$DrawDRRectCommandPayload) {
        mutationPayload$DrawDRRectCommandPayload.getClass();
        if (this.payloadCase_ != 7 || this.payload_ == MutationPayload$DrawDRRectCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawDRRectCommandPayload;
        } else {
            this.payload_ = ((A) MutationPayload$DrawDRRectCommandPayload.newBuilder((MutationPayload$DrawDRRectCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawDRRectCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 7;
    }

    private void mergeDrawImageLatticePayload(MutationPayload$DrawImageLatticeCommandPayload mutationPayload$DrawImageLatticeCommandPayload) {
        mutationPayload$DrawImageLatticeCommandPayload.getClass();
        if (this.payloadCase_ != 9 || this.payload_ == MutationPayload$DrawImageLatticeCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawImageLatticeCommandPayload;
        } else {
            this.payload_ = ((C) MutationPayload$DrawImageLatticeCommandPayload.newBuilder((MutationPayload$DrawImageLatticeCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawImageLatticeCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 9;
    }

    private void mergeDrawImageNinePayload(MutationPayload$DrawImageNineCommandPayload mutationPayload$DrawImageNineCommandPayload) {
        mutationPayload$DrawImageNineCommandPayload.getClass();
        if (this.payloadCase_ != 10 || this.payload_ == MutationPayload$DrawImageNineCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawImageNineCommandPayload;
        } else {
            this.payload_ = ((D) MutationPayload$DrawImageNineCommandPayload.newBuilder((MutationPayload$DrawImageNineCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawImageNineCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 10;
    }

    private void mergeDrawImagePayload(MutationPayload$DrawImageCommandPayload mutationPayload$DrawImageCommandPayload) {
        mutationPayload$DrawImageCommandPayload.getClass();
        if (this.payloadCase_ != 8 || this.payload_ == MutationPayload$DrawImageCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawImageCommandPayload;
        } else {
            this.payload_ = ((B) MutationPayload$DrawImageCommandPayload.newBuilder((MutationPayload$DrawImageCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawImageCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 8;
    }

    private void mergeDrawImageRectPayload(MutationPayload$DrawImageRectCommandPayload mutationPayload$DrawImageRectCommandPayload) {
        mutationPayload$DrawImageRectCommandPayload.getClass();
        if (this.payloadCase_ != 11 || this.payload_ == MutationPayload$DrawImageRectCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawImageRectCommandPayload;
        } else {
            this.payload_ = ((E) MutationPayload$DrawImageRectCommandPayload.newBuilder((MutationPayload$DrawImageRectCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawImageRectCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 11;
    }

    private void mergeDrawOvalPayload(MutationPayload$DrawOvalCommandPayload mutationPayload$DrawOvalCommandPayload) {
        mutationPayload$DrawOvalCommandPayload.getClass();
        if (this.payloadCase_ != 16 || this.payload_ == MutationPayload$DrawOvalCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawOvalCommandPayload;
        } else {
            this.payload_ = ((F) MutationPayload$DrawOvalCommandPayload.newBuilder((MutationPayload$DrawOvalCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawOvalCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 16;
    }

    private void mergeDrawPaintPayload(MutationPayload$DrawPaintCommandPayload mutationPayload$DrawPaintCommandPayload) {
        mutationPayload$DrawPaintCommandPayload.getClass();
        if (this.payloadCase_ != 12 || this.payload_ == MutationPayload$DrawPaintCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawPaintCommandPayload;
        } else {
            this.payload_ = ((G) MutationPayload$DrawPaintCommandPayload.newBuilder((MutationPayload$DrawPaintCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawPaintCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 12;
    }

    private void mergeDrawPathPayload(MutationPayload$DrawPathCommandPayload mutationPayload$DrawPathCommandPayload) {
        mutationPayload$DrawPathCommandPayload.getClass();
        if (this.payloadCase_ != 13 || this.payload_ == MutationPayload$DrawPathCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawPathCommandPayload;
        } else {
            this.payload_ = ((H) MutationPayload$DrawPathCommandPayload.newBuilder((MutationPayload$DrawPathCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawPathCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 13;
    }

    private void mergeDrawPointsPayload(MutationPayload$DrawPointsCommandPayload mutationPayload$DrawPointsCommandPayload) {
        mutationPayload$DrawPointsCommandPayload.getClass();
        if (this.payloadCase_ != 17 || this.payload_ == MutationPayload$DrawPointsCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawPointsCommandPayload;
        } else {
            this.payload_ = ((I) MutationPayload$DrawPointsCommandPayload.newBuilder((MutationPayload$DrawPointsCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawPointsCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 17;
    }

    private void mergeDrawRRectPayload(MutationPayload$DrawRRectCommandPayload mutationPayload$DrawRRectCommandPayload) {
        mutationPayload$DrawRRectCommandPayload.getClass();
        if (this.payloadCase_ != 18 || this.payload_ == MutationPayload$DrawRRectCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawRRectCommandPayload;
        } else {
            this.payload_ = ((J) MutationPayload$DrawRRectCommandPayload.newBuilder((MutationPayload$DrawRRectCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawRRectCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 18;
    }

    private void mergeDrawRectPayload(MutationPayload$DrawRectCommandPayload mutationPayload$DrawRectCommandPayload) {
        mutationPayload$DrawRectCommandPayload.getClass();
        if (this.payloadCase_ != 14 || this.payload_ == MutationPayload$DrawRectCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawRectCommandPayload;
        } else {
            this.payload_ = ((K) MutationPayload$DrawRectCommandPayload.newBuilder((MutationPayload$DrawRectCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawRectCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 14;
    }

    private void mergeDrawTextBlobPayload(MutationPayload$DrawTextBlobCommandPayload mutationPayload$DrawTextBlobCommandPayload) {
        mutationPayload$DrawTextBlobCommandPayload.getClass();
        if (this.payloadCase_ != 19 || this.payload_ == MutationPayload$DrawTextBlobCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawTextBlobCommandPayload;
        } else {
            this.payload_ = ((L) MutationPayload$DrawTextBlobCommandPayload.newBuilder((MutationPayload$DrawTextBlobCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawTextBlobCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 19;
    }

    private void mergeDrawVerticesPayload(MutationPayload$DrawVerticesCommandPayload mutationPayload$DrawVerticesCommandPayload) {
        mutationPayload$DrawVerticesCommandPayload.getClass();
        if (this.payloadCase_ != 20 || this.payload_ == MutationPayload$DrawVerticesCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawVerticesCommandPayload;
        } else {
            this.payload_ = ((M) MutationPayload$DrawVerticesCommandPayload.newBuilder((MutationPayload$DrawVerticesCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawVerticesCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 20;
    }

    private void mergeDrawViewContentEndAnnotationPayload(MutationPayload$DrawViewContentEndAnnotationCommandPayload mutationPayload$DrawViewContentEndAnnotationCommandPayload) {
        mutationPayload$DrawViewContentEndAnnotationCommandPayload.getClass();
        if (this.payloadCase_ != 32 || this.payload_ == MutationPayload$DrawViewContentEndAnnotationCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawViewContentEndAnnotationCommandPayload;
        } else {
            this.payload_ = ((N) MutationPayload$DrawViewContentEndAnnotationCommandPayload.newBuilder((MutationPayload$DrawViewContentEndAnnotationCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawViewContentEndAnnotationCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 32;
    }

    private void mergeDrawViewContentStartAnnotationPayload(MutationPayload$DrawViewContentStartAnnotationCommandPayload mutationPayload$DrawViewContentStartAnnotationCommandPayload) {
        mutationPayload$DrawViewContentStartAnnotationCommandPayload.getClass();
        if (this.payloadCase_ != 33 || this.payload_ == MutationPayload$DrawViewContentStartAnnotationCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawViewContentStartAnnotationCommandPayload;
        } else {
            this.payload_ = ((O) MutationPayload$DrawViewContentStartAnnotationCommandPayload.newBuilder((MutationPayload$DrawViewContentStartAnnotationCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawViewContentStartAnnotationCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 33;
    }

    private void mergeDrawViewEndAnnotationPayload(MutationPayload$DrawViewEndAnnotationCommandPayload mutationPayload$DrawViewEndAnnotationCommandPayload) {
        mutationPayload$DrawViewEndAnnotationCommandPayload.getClass();
        if (this.payloadCase_ != 30 || this.payload_ == MutationPayload$DrawViewEndAnnotationCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawViewEndAnnotationCommandPayload;
        } else {
            this.payload_ = ((P) MutationPayload$DrawViewEndAnnotationCommandPayload.newBuilder((MutationPayload$DrawViewEndAnnotationCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawViewEndAnnotationCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 30;
    }

    private void mergeDrawViewStartAnnotationPayload(MutationPayload$DrawViewStartAnnotationCommandPayload mutationPayload$DrawViewStartAnnotationCommandPayload) {
        mutationPayload$DrawViewStartAnnotationCommandPayload.getClass();
        if (this.payloadCase_ != 31 || this.payload_ == MutationPayload$DrawViewStartAnnotationCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$DrawViewStartAnnotationCommandPayload;
        } else {
            this.payload_ = ((Q) MutationPayload$DrawViewStartAnnotationCommandPayload.newBuilder((MutationPayload$DrawViewStartAnnotationCommandPayload) this.payload_).mergeFrom(mutationPayload$DrawViewStartAnnotationCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 31;
    }

    private void mergeFillViewCommandsAnnotationPayload(MutationPayload$FillViewCommandsAnnotationCommandPayload mutationPayload$FillViewCommandsAnnotationCommandPayload) {
        mutationPayload$FillViewCommandsAnnotationCommandPayload.getClass();
        if (this.payloadCase_ != 34 || this.payload_ == MutationPayload$FillViewCommandsAnnotationCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$FillViewCommandsAnnotationCommandPayload;
        } else {
            this.payload_ = ((S) MutationPayload$FillViewCommandsAnnotationCommandPayload.newBuilder((MutationPayload$FillViewCommandsAnnotationCommandPayload) this.payload_).mergeFrom(mutationPayload$FillViewCommandsAnnotationCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 34;
    }

    private void mergeRestorePayload(MutationPayload$RestoreCommandPayload mutationPayload$RestoreCommandPayload) {
        mutationPayload$RestoreCommandPayload.getClass();
        if (this.payloadCase_ != 22 || this.payload_ == MutationPayload$RestoreCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$RestoreCommandPayload;
        } else {
            this.payload_ = ((C0825z0) MutationPayload$RestoreCommandPayload.newBuilder((MutationPayload$RestoreCommandPayload) this.payload_).mergeFrom(mutationPayload$RestoreCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 22;
    }

    private void mergeSaveBehindPayload(MutationPayload$SaveBehindCommandPayload mutationPayload$SaveBehindCommandPayload) {
        mutationPayload$SaveBehindCommandPayload.getClass();
        if (this.payloadCase_ != 23 || this.payload_ == MutationPayload$SaveBehindCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$SaveBehindCommandPayload;
        } else {
            this.payload_ = ((D0) MutationPayload$SaveBehindCommandPayload.newBuilder((MutationPayload$SaveBehindCommandPayload) this.payload_).mergeFrom(mutationPayload$SaveBehindCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 23;
    }

    private void mergeSaveLayerPayload(MutationPayload$SaveLayerCommandPayload mutationPayload$SaveLayerCommandPayload) {
        mutationPayload$SaveLayerCommandPayload.getClass();
        if (this.payloadCase_ != 24 || this.payload_ == MutationPayload$SaveLayerCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$SaveLayerCommandPayload;
        } else {
            this.payload_ = ((F0) MutationPayload$SaveLayerCommandPayload.newBuilder((MutationPayload$SaveLayerCommandPayload) this.payload_).mergeFrom(mutationPayload$SaveLayerCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 24;
    }

    private void mergeSavePayload(MutationPayload$SaveCommandPayload mutationPayload$SaveCommandPayload) {
        mutationPayload$SaveCommandPayload.getClass();
        if (this.payloadCase_ != 21 || this.payload_ == MutationPayload$SaveCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$SaveCommandPayload;
        } else {
            this.payload_ = ((E0) MutationPayload$SaveCommandPayload.newBuilder((MutationPayload$SaveCommandPayload) this.payload_).mergeFrom(mutationPayload$SaveCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 21;
    }

    private void mergeScalePayload(MutationPayload$ScaleCommandPayload mutationPayload$ScaleCommandPayload) {
        mutationPayload$ScaleCommandPayload.getClass();
        if (this.payloadCase_ != 25 || this.payload_ == MutationPayload$ScaleCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$ScaleCommandPayload;
        } else {
            this.payload_ = ((G0) MutationPayload$ScaleCommandPayload.newBuilder((MutationPayload$ScaleCommandPayload) this.payload_).mergeFrom(mutationPayload$ScaleCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 25;
    }

    private void mergeSetMatrix44Payload(MutationPayload$SetMatrix44CommandPayload mutationPayload$SetMatrix44CommandPayload) {
        mutationPayload$SetMatrix44CommandPayload.getClass();
        if (this.payloadCase_ != 27 || this.payload_ == MutationPayload$SetMatrix44CommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$SetMatrix44CommandPayload;
        } else {
            this.payload_ = ((H0) MutationPayload$SetMatrix44CommandPayload.newBuilder((MutationPayload$SetMatrix44CommandPayload) this.payload_).mergeFrom(mutationPayload$SetMatrix44CommandPayload)).buildPartial();
        }
        this.payloadCase_ = 27;
    }

    private void mergeSetMatrixPayload(MutationPayload$SetMatrixCommandPayload mutationPayload$SetMatrixCommandPayload) {
        mutationPayload$SetMatrixCommandPayload.getClass();
        if (this.payloadCase_ != 26 || this.payload_ == MutationPayload$SetMatrixCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$SetMatrixCommandPayload;
        } else {
            this.payload_ = ((I0) MutationPayload$SetMatrixCommandPayload.newBuilder((MutationPayload$SetMatrixCommandPayload) this.payload_).mergeFrom(mutationPayload$SetMatrixCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 26;
    }

    private void mergeTranslatePayload(MutationPayload$TranslateCommandPayload mutationPayload$TranslateCommandPayload) {
        mutationPayload$TranslateCommandPayload.getClass();
        if (this.payloadCase_ != 15 || this.payload_ == MutationPayload$TranslateCommandPayload.getDefaultInstance()) {
            this.payload_ = mutationPayload$TranslateCommandPayload;
        } else {
            this.payload_ = ((Q0) MutationPayload$TranslateCommandPayload.newBuilder((MutationPayload$TranslateCommandPayload) this.payload_).mergeFrom(mutationPayload$TranslateCommandPayload)).buildPartial();
        }
        this.payloadCase_ = 15;
    }

    public static C0805p newBuilder() {
        return (C0805p) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DisplayCommandV2 parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setClipPathPayload(MutationPayload$ClipPathCommandPayload mutationPayload$ClipPathCommandPayload) {
        mutationPayload$ClipPathCommandPayload.getClass();
        this.payload_ = mutationPayload$ClipPathCommandPayload;
        this.payloadCase_ = 28;
    }

    /* access modifiers changed from: private */
    public void setClipRRectPayload(MutationPayload$ClipRRectCommandPayload mutationPayload$ClipRRectCommandPayload) {
        mutationPayload$ClipRRectCommandPayload.getClass();
        this.payload_ = mutationPayload$ClipRRectCommandPayload;
        this.payloadCase_ = 29;
    }

    /* access modifiers changed from: private */
    public void setClipRectPayload(MutationPayload$ClipRectCommandPayload mutationPayload$ClipRectCommandPayload) {
        mutationPayload$ClipRectCommandPayload.getClass();
        this.payload_ = mutationPayload$ClipRectCommandPayload;
        this.payloadCase_ = 2;
    }

    /* access modifiers changed from: private */
    public void setConcat44Payload(MutationPayload$Concat44CommandPayload mutationPayload$Concat44CommandPayload) {
        mutationPayload$Concat44CommandPayload.getClass();
        this.payload_ = mutationPayload$Concat44CommandPayload;
        this.payloadCase_ = 4;
    }

    /* access modifiers changed from: private */
    public void setConcatPayload(MutationPayload$ConcatCommandPayload mutationPayload$ConcatCommandPayload) {
        mutationPayload$ConcatCommandPayload.getClass();
        this.payload_ = mutationPayload$ConcatCommandPayload;
        this.payloadCase_ = 3;
    }

    /* access modifiers changed from: private */
    public void setDrawArcPayload(MutationPayload$DrawArcCommandPayload mutationPayload$DrawArcCommandPayload) {
        mutationPayload$DrawArcCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawArcCommandPayload;
        this.payloadCase_ = 5;
    }

    /* access modifiers changed from: private */
    public void setDrawBehindPaintPayload(MutationPayload$DrawBehindPaintCommandPayload mutationPayload$DrawBehindPaintCommandPayload) {
        mutationPayload$DrawBehindPaintCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawBehindPaintCommandPayload;
        this.payloadCase_ = 6;
    }

    /* access modifiers changed from: private */
    public void setDrawDRRectPayload(MutationPayload$DrawDRRectCommandPayload mutationPayload$DrawDRRectCommandPayload) {
        mutationPayload$DrawDRRectCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawDRRectCommandPayload;
        this.payloadCase_ = 7;
    }

    /* access modifiers changed from: private */
    public void setDrawImageLatticePayload(MutationPayload$DrawImageLatticeCommandPayload mutationPayload$DrawImageLatticeCommandPayload) {
        mutationPayload$DrawImageLatticeCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawImageLatticeCommandPayload;
        this.payloadCase_ = 9;
    }

    /* access modifiers changed from: private */
    public void setDrawImageNinePayload(MutationPayload$DrawImageNineCommandPayload mutationPayload$DrawImageNineCommandPayload) {
        mutationPayload$DrawImageNineCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawImageNineCommandPayload;
        this.payloadCase_ = 10;
    }

    /* access modifiers changed from: private */
    public void setDrawImagePayload(MutationPayload$DrawImageCommandPayload mutationPayload$DrawImageCommandPayload) {
        mutationPayload$DrawImageCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawImageCommandPayload;
        this.payloadCase_ = 8;
    }

    /* access modifiers changed from: private */
    public void setDrawImageRectPayload(MutationPayload$DrawImageRectCommandPayload mutationPayload$DrawImageRectCommandPayload) {
        mutationPayload$DrawImageRectCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawImageRectCommandPayload;
        this.payloadCase_ = 11;
    }

    /* access modifiers changed from: private */
    public void setDrawOvalPayload(MutationPayload$DrawOvalCommandPayload mutationPayload$DrawOvalCommandPayload) {
        mutationPayload$DrawOvalCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawOvalCommandPayload;
        this.payloadCase_ = 16;
    }

    /* access modifiers changed from: private */
    public void setDrawPaintPayload(MutationPayload$DrawPaintCommandPayload mutationPayload$DrawPaintCommandPayload) {
        mutationPayload$DrawPaintCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawPaintCommandPayload;
        this.payloadCase_ = 12;
    }

    /* access modifiers changed from: private */
    public void setDrawPathPayload(MutationPayload$DrawPathCommandPayload mutationPayload$DrawPathCommandPayload) {
        mutationPayload$DrawPathCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawPathCommandPayload;
        this.payloadCase_ = 13;
    }

    /* access modifiers changed from: private */
    public void setDrawPointsPayload(MutationPayload$DrawPointsCommandPayload mutationPayload$DrawPointsCommandPayload) {
        mutationPayload$DrawPointsCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawPointsCommandPayload;
        this.payloadCase_ = 17;
    }

    /* access modifiers changed from: private */
    public void setDrawRRectPayload(MutationPayload$DrawRRectCommandPayload mutationPayload$DrawRRectCommandPayload) {
        mutationPayload$DrawRRectCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawRRectCommandPayload;
        this.payloadCase_ = 18;
    }

    /* access modifiers changed from: private */
    public void setDrawRectPayload(MutationPayload$DrawRectCommandPayload mutationPayload$DrawRectCommandPayload) {
        mutationPayload$DrawRectCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawRectCommandPayload;
        this.payloadCase_ = 14;
    }

    /* access modifiers changed from: private */
    public void setDrawTextBlobPayload(MutationPayload$DrawTextBlobCommandPayload mutationPayload$DrawTextBlobCommandPayload) {
        mutationPayload$DrawTextBlobCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawTextBlobCommandPayload;
        this.payloadCase_ = 19;
    }

    /* access modifiers changed from: private */
    public void setDrawVerticesPayload(MutationPayload$DrawVerticesCommandPayload mutationPayload$DrawVerticesCommandPayload) {
        mutationPayload$DrawVerticesCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawVerticesCommandPayload;
        this.payloadCase_ = 20;
    }

    /* access modifiers changed from: private */
    public void setDrawViewContentEndAnnotationPayload(MutationPayload$DrawViewContentEndAnnotationCommandPayload mutationPayload$DrawViewContentEndAnnotationCommandPayload) {
        mutationPayload$DrawViewContentEndAnnotationCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawViewContentEndAnnotationCommandPayload;
        this.payloadCase_ = 32;
    }

    /* access modifiers changed from: private */
    public void setDrawViewContentStartAnnotationPayload(MutationPayload$DrawViewContentStartAnnotationCommandPayload mutationPayload$DrawViewContentStartAnnotationCommandPayload) {
        mutationPayload$DrawViewContentStartAnnotationCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawViewContentStartAnnotationCommandPayload;
        this.payloadCase_ = 33;
    }

    /* access modifiers changed from: private */
    public void setDrawViewEndAnnotationPayload(MutationPayload$DrawViewEndAnnotationCommandPayload mutationPayload$DrawViewEndAnnotationCommandPayload) {
        mutationPayload$DrawViewEndAnnotationCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawViewEndAnnotationCommandPayload;
        this.payloadCase_ = 30;
    }

    /* access modifiers changed from: private */
    public void setDrawViewStartAnnotationPayload(MutationPayload$DrawViewStartAnnotationCommandPayload mutationPayload$DrawViewStartAnnotationCommandPayload) {
        mutationPayload$DrawViewStartAnnotationCommandPayload.getClass();
        this.payload_ = mutationPayload$DrawViewStartAnnotationCommandPayload;
        this.payloadCase_ = 31;
    }

    /* access modifiers changed from: private */
    public void setFillViewCommandsAnnotationPayload(MutationPayload$FillViewCommandsAnnotationCommandPayload mutationPayload$FillViewCommandsAnnotationCommandPayload) {
        mutationPayload$FillViewCommandsAnnotationCommandPayload.getClass();
        this.payload_ = mutationPayload$FillViewCommandsAnnotationCommandPayload;
        this.payloadCase_ = 34;
    }

    /* access modifiers changed from: private */
    public void setRestorePayload(MutationPayload$RestoreCommandPayload mutationPayload$RestoreCommandPayload) {
        mutationPayload$RestoreCommandPayload.getClass();
        this.payload_ = mutationPayload$RestoreCommandPayload;
        this.payloadCase_ = 22;
    }

    /* access modifiers changed from: private */
    public void setSaveBehindPayload(MutationPayload$SaveBehindCommandPayload mutationPayload$SaveBehindCommandPayload) {
        mutationPayload$SaveBehindCommandPayload.getClass();
        this.payload_ = mutationPayload$SaveBehindCommandPayload;
        this.payloadCase_ = 23;
    }

    /* access modifiers changed from: private */
    public void setSaveLayerPayload(MutationPayload$SaveLayerCommandPayload mutationPayload$SaveLayerCommandPayload) {
        mutationPayload$SaveLayerCommandPayload.getClass();
        this.payload_ = mutationPayload$SaveLayerCommandPayload;
        this.payloadCase_ = 24;
    }

    /* access modifiers changed from: private */
    public void setSavePayload(MutationPayload$SaveCommandPayload mutationPayload$SaveCommandPayload) {
        mutationPayload$SaveCommandPayload.getClass();
        this.payload_ = mutationPayload$SaveCommandPayload;
        this.payloadCase_ = 21;
    }

    /* access modifiers changed from: private */
    public void setScalePayload(MutationPayload$ScaleCommandPayload mutationPayload$ScaleCommandPayload) {
        mutationPayload$ScaleCommandPayload.getClass();
        this.payload_ = mutationPayload$ScaleCommandPayload;
        this.payloadCase_ = 25;
    }

    /* access modifiers changed from: private */
    public void setSetMatrix44Payload(MutationPayload$SetMatrix44CommandPayload mutationPayload$SetMatrix44CommandPayload) {
        mutationPayload$SetMatrix44CommandPayload.getClass();
        this.payload_ = mutationPayload$SetMatrix44CommandPayload;
        this.payloadCase_ = 27;
    }

    /* access modifiers changed from: private */
    public void setSetMatrixPayload(MutationPayload$SetMatrixCommandPayload mutationPayload$SetMatrixCommandPayload) {
        mutationPayload$SetMatrixCommandPayload.getClass();
        this.payload_ = mutationPayload$SetMatrixCommandPayload;
        this.payloadCase_ = 26;
    }

    /* access modifiers changed from: private */
    public void setTranslatePayload(MutationPayload$TranslateCommandPayload mutationPayload$TranslateCommandPayload) {
        mutationPayload$TranslateCommandPayload.getClass();
        this.payload_ = mutationPayload$TranslateCommandPayload;
        this.payloadCase_ = 15;
    }

    /* access modifiers changed from: private */
    public void setType(C0803o oVar) {
        this.type_ = oVar.getNumber();
        this.bitField0_ |= 1;
    }

    private void setTypeValue(int i6) {
        this.bitField0_ |= 1;
        this.type_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DisplayCommandV2();
            case 2:
                return new C0805p();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\"\u0001\u0001\u0001\"\"\u0000\u0000\u0000\u0001ဌ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000e<\u0000\u000f<\u0000\u0010<\u0000\u0011<\u0000\u0012<\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000\u0016<\u0000\u0017<\u0000\u0018<\u0000\u0019<\u0000\u001a<\u0000\u001b<\u0000\u001c<\u0000\u001d<\u0000\u001e<\u0000\u001f<\u0000 <\u0000!<\u0000\"<\u0000", new Object[]{"payload_", "payloadCase_", "bitField0_", "type_", MutationPayload$ClipRectCommandPayload.class, MutationPayload$ConcatCommandPayload.class, MutationPayload$Concat44CommandPayload.class, MutationPayload$DrawArcCommandPayload.class, MutationPayload$DrawBehindPaintCommandPayload.class, MutationPayload$DrawDRRectCommandPayload.class, MutationPayload$DrawImageCommandPayload.class, MutationPayload$DrawImageLatticeCommandPayload.class, MutationPayload$DrawImageNineCommandPayload.class, MutationPayload$DrawImageRectCommandPayload.class, MutationPayload$DrawPaintCommandPayload.class, MutationPayload$DrawPathCommandPayload.class, MutationPayload$DrawRectCommandPayload.class, MutationPayload$TranslateCommandPayload.class, MutationPayload$DrawOvalCommandPayload.class, MutationPayload$DrawPointsCommandPayload.class, MutationPayload$DrawRRectCommandPayload.class, MutationPayload$DrawTextBlobCommandPayload.class, MutationPayload$DrawVerticesCommandPayload.class, MutationPayload$SaveCommandPayload.class, MutationPayload$RestoreCommandPayload.class, MutationPayload$SaveBehindCommandPayload.class, MutationPayload$SaveLayerCommandPayload.class, MutationPayload$ScaleCommandPayload.class, MutationPayload$SetMatrixCommandPayload.class, MutationPayload$SetMatrix44CommandPayload.class, MutationPayload$ClipPathCommandPayload.class, MutationPayload$ClipRRectCommandPayload.class, MutationPayload$DrawViewEndAnnotationCommandPayload.class, MutationPayload$DrawViewStartAnnotationCommandPayload.class, MutationPayload$DrawViewContentEndAnnotationCommandPayload.class, MutationPayload$DrawViewContentStartAnnotationCommandPayload.class, MutationPayload$FillViewCommandsAnnotationCommandPayload.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DisplayCommandV2.class) {
                        try {
                            U0 u05 = PARSER;
                            u02 = u05;
                            if (u05 == null) {
                                ? obj3 = new Object();
                                PARSER = obj3;
                                u02 = obj3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    u04 = u02;
                }
                return u04;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public MutationPayload$ClipPathCommandPayload getClipPathPayload() {
        if (this.payloadCase_ == 28) {
            return (MutationPayload$ClipPathCommandPayload) this.payload_;
        }
        return MutationPayload$ClipPathCommandPayload.getDefaultInstance();
    }

    public MutationPayload$ClipRRectCommandPayload getClipRRectPayload() {
        if (this.payloadCase_ == 29) {
            return (MutationPayload$ClipRRectCommandPayload) this.payload_;
        }
        return MutationPayload$ClipRRectCommandPayload.getDefaultInstance();
    }

    public MutationPayload$ClipRectCommandPayload getClipRectPayload() {
        if (this.payloadCase_ == 2) {
            return (MutationPayload$ClipRectCommandPayload) this.payload_;
        }
        return MutationPayload$ClipRectCommandPayload.getDefaultInstance();
    }

    public MutationPayload$Concat44CommandPayload getConcat44Payload() {
        if (this.payloadCase_ == 4) {
            return (MutationPayload$Concat44CommandPayload) this.payload_;
        }
        return MutationPayload$Concat44CommandPayload.getDefaultInstance();
    }

    public MutationPayload$ConcatCommandPayload getConcatPayload() {
        if (this.payloadCase_ == 3) {
            return (MutationPayload$ConcatCommandPayload) this.payload_;
        }
        return MutationPayload$ConcatCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawArcCommandPayload getDrawArcPayload() {
        if (this.payloadCase_ == 5) {
            return (MutationPayload$DrawArcCommandPayload) this.payload_;
        }
        return MutationPayload$DrawArcCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawBehindPaintCommandPayload getDrawBehindPaintPayload() {
        if (this.payloadCase_ == 6) {
            return (MutationPayload$DrawBehindPaintCommandPayload) this.payload_;
        }
        return MutationPayload$DrawBehindPaintCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawDRRectCommandPayload getDrawDRRectPayload() {
        if (this.payloadCase_ == 7) {
            return (MutationPayload$DrawDRRectCommandPayload) this.payload_;
        }
        return MutationPayload$DrawDRRectCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawImageLatticeCommandPayload getDrawImageLatticePayload() {
        if (this.payloadCase_ == 9) {
            return (MutationPayload$DrawImageLatticeCommandPayload) this.payload_;
        }
        return MutationPayload$DrawImageLatticeCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawImageNineCommandPayload getDrawImageNinePayload() {
        if (this.payloadCase_ == 10) {
            return (MutationPayload$DrawImageNineCommandPayload) this.payload_;
        }
        return MutationPayload$DrawImageNineCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawImageCommandPayload getDrawImagePayload() {
        if (this.payloadCase_ == 8) {
            return (MutationPayload$DrawImageCommandPayload) this.payload_;
        }
        return MutationPayload$DrawImageCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawImageRectCommandPayload getDrawImageRectPayload() {
        if (this.payloadCase_ == 11) {
            return (MutationPayload$DrawImageRectCommandPayload) this.payload_;
        }
        return MutationPayload$DrawImageRectCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawOvalCommandPayload getDrawOvalPayload() {
        if (this.payloadCase_ == 16) {
            return (MutationPayload$DrawOvalCommandPayload) this.payload_;
        }
        return MutationPayload$DrawOvalCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawPaintCommandPayload getDrawPaintPayload() {
        if (this.payloadCase_ == 12) {
            return (MutationPayload$DrawPaintCommandPayload) this.payload_;
        }
        return MutationPayload$DrawPaintCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawPathCommandPayload getDrawPathPayload() {
        if (this.payloadCase_ == 13) {
            return (MutationPayload$DrawPathCommandPayload) this.payload_;
        }
        return MutationPayload$DrawPathCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawPointsCommandPayload getDrawPointsPayload() {
        if (this.payloadCase_ == 17) {
            return (MutationPayload$DrawPointsCommandPayload) this.payload_;
        }
        return MutationPayload$DrawPointsCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawRRectCommandPayload getDrawRRectPayload() {
        if (this.payloadCase_ == 18) {
            return (MutationPayload$DrawRRectCommandPayload) this.payload_;
        }
        return MutationPayload$DrawRRectCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawRectCommandPayload getDrawRectPayload() {
        if (this.payloadCase_ == 14) {
            return (MutationPayload$DrawRectCommandPayload) this.payload_;
        }
        return MutationPayload$DrawRectCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawTextBlobCommandPayload getDrawTextBlobPayload() {
        if (this.payloadCase_ == 19) {
            return (MutationPayload$DrawTextBlobCommandPayload) this.payload_;
        }
        return MutationPayload$DrawTextBlobCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawVerticesCommandPayload getDrawVerticesPayload() {
        if (this.payloadCase_ == 20) {
            return (MutationPayload$DrawVerticesCommandPayload) this.payload_;
        }
        return MutationPayload$DrawVerticesCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawViewContentEndAnnotationCommandPayload getDrawViewContentEndAnnotationPayload() {
        if (this.payloadCase_ == 32) {
            return (MutationPayload$DrawViewContentEndAnnotationCommandPayload) this.payload_;
        }
        return MutationPayload$DrawViewContentEndAnnotationCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawViewContentStartAnnotationCommandPayload getDrawViewContentStartAnnotationPayload() {
        if (this.payloadCase_ == 33) {
            return (MutationPayload$DrawViewContentStartAnnotationCommandPayload) this.payload_;
        }
        return MutationPayload$DrawViewContentStartAnnotationCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawViewEndAnnotationCommandPayload getDrawViewEndAnnotationPayload() {
        if (this.payloadCase_ == 30) {
            return (MutationPayload$DrawViewEndAnnotationCommandPayload) this.payload_;
        }
        return MutationPayload$DrawViewEndAnnotationCommandPayload.getDefaultInstance();
    }

    public MutationPayload$DrawViewStartAnnotationCommandPayload getDrawViewStartAnnotationPayload() {
        if (this.payloadCase_ == 31) {
            return (MutationPayload$DrawViewStartAnnotationCommandPayload) this.payload_;
        }
        return MutationPayload$DrawViewStartAnnotationCommandPayload.getDefaultInstance();
    }

    public MutationPayload$FillViewCommandsAnnotationCommandPayload getFillViewCommandsAnnotationPayload() {
        if (this.payloadCase_ == 34) {
            return (MutationPayload$FillViewCommandsAnnotationCommandPayload) this.payload_;
        }
        return MutationPayload$FillViewCommandsAnnotationCommandPayload.getDefaultInstance();
    }

    public C0807q getPayloadCase() {
        int i6 = this.payloadCase_;
        if (i6 == 0) {
            return C0807q.PAYLOAD_NOT_SET;
        }
        switch (i6) {
            case 2:
                return C0807q.CLIPRECTPAYLOAD;
            case 3:
                return C0807q.CONCATPAYLOAD;
            case 4:
                return C0807q.CONCAT44PAYLOAD;
            case 5:
                return C0807q.DRAWARCPAYLOAD;
            case 6:
                return C0807q.DRAWBEHINDPAINTPAYLOAD;
            case 7:
                return C0807q.DRAWDRRECTPAYLOAD;
            case 8:
                return C0807q.DRAWIMAGEPAYLOAD;
            case 9:
                return C0807q.DRAWIMAGELATTICEPAYLOAD;
            case 10:
                return C0807q.DRAWIMAGENINEPAYLOAD;
            case 11:
                return C0807q.DRAWIMAGERECTPAYLOAD;
            case 12:
                return C0807q.DRAWPAINTPAYLOAD;
            case 13:
                return C0807q.DRAWPATHPAYLOAD;
            case 14:
                return C0807q.DRAWRECTPAYLOAD;
            case 15:
                return C0807q.TRANSLATEPAYLOAD;
            case 16:
                return C0807q.DRAWOVALPAYLOAD;
            case 17:
                return C0807q.DRAWPOINTSPAYLOAD;
            case 18:
                return C0807q.DRAWRRECTPAYLOAD;
            case 19:
                return C0807q.DRAWTEXTBLOBPAYLOAD;
            case 20:
                return C0807q.DRAWVERTICESPAYLOAD;
            case 21:
                return C0807q.SAVEPAYLOAD;
            case 22:
                return C0807q.RESTOREPAYLOAD;
            case 23:
                return C0807q.SAVEBEHINDPAYLOAD;
            case 24:
                return C0807q.SAVELAYERPAYLOAD;
            case 25:
                return C0807q.SCALEPAYLOAD;
            case 26:
                return C0807q.SETMATRIXPAYLOAD;
            case 27:
                return C0807q.SETMATRIX44PAYLOAD;
            case 28:
                return C0807q.CLIPPATHPAYLOAD;
            case 29:
                return C0807q.CLIPRRECTPAYLOAD;
            case 30:
                return C0807q.DRAWVIEWENDANNOTATIONPAYLOAD;
            case 31:
                return C0807q.DRAWVIEWSTARTANNOTATIONPAYLOAD;
            case 32:
                return C0807q.DRAWVIEWCONTENTENDANNOTATIONPAYLOAD;
            case 33:
                return C0807q.DRAWVIEWCONTENTSTARTANNOTATIONPAYLOAD;
            case 34:
                return C0807q.FILLVIEWCOMMANDSANNOTATIONPAYLOAD;
            default:
                return null;
        }
    }

    public MutationPayload$RestoreCommandPayload getRestorePayload() {
        if (this.payloadCase_ == 22) {
            return (MutationPayload$RestoreCommandPayload) this.payload_;
        }
        return MutationPayload$RestoreCommandPayload.getDefaultInstance();
    }

    public MutationPayload$SaveBehindCommandPayload getSaveBehindPayload() {
        if (this.payloadCase_ == 23) {
            return (MutationPayload$SaveBehindCommandPayload) this.payload_;
        }
        return MutationPayload$SaveBehindCommandPayload.getDefaultInstance();
    }

    public MutationPayload$SaveLayerCommandPayload getSaveLayerPayload() {
        if (this.payloadCase_ == 24) {
            return (MutationPayload$SaveLayerCommandPayload) this.payload_;
        }
        return MutationPayload$SaveLayerCommandPayload.getDefaultInstance();
    }

    public MutationPayload$SaveCommandPayload getSavePayload() {
        if (this.payloadCase_ == 21) {
            return (MutationPayload$SaveCommandPayload) this.payload_;
        }
        return MutationPayload$SaveCommandPayload.getDefaultInstance();
    }

    public MutationPayload$ScaleCommandPayload getScalePayload() {
        if (this.payloadCase_ == 25) {
            return (MutationPayload$ScaleCommandPayload) this.payload_;
        }
        return MutationPayload$ScaleCommandPayload.getDefaultInstance();
    }

    public MutationPayload$SetMatrix44CommandPayload getSetMatrix44Payload() {
        if (this.payloadCase_ == 27) {
            return (MutationPayload$SetMatrix44CommandPayload) this.payload_;
        }
        return MutationPayload$SetMatrix44CommandPayload.getDefaultInstance();
    }

    public MutationPayload$SetMatrixCommandPayload getSetMatrixPayload() {
        if (this.payloadCase_ == 26) {
            return (MutationPayload$SetMatrixCommandPayload) this.payload_;
        }
        return MutationPayload$SetMatrixCommandPayload.getDefaultInstance();
    }

    public MutationPayload$TranslateCommandPayload getTranslatePayload() {
        if (this.payloadCase_ == 15) {
            return (MutationPayload$TranslateCommandPayload) this.payload_;
        }
        return MutationPayload$TranslateCommandPayload.getDefaultInstance();
    }

    public C0803o getType() {
        C0803o a3 = C0803o.a(this.type_);
        if (a3 == null) {
            return C0803o.UNRECOGNIZED;
        }
        return a3;
    }

    public int getTypeValue() {
        return this.type_;
    }

    public boolean hasClipPathPayload() {
        if (this.payloadCase_ == 28) {
            return true;
        }
        return false;
    }

    public boolean hasClipRRectPayload() {
        if (this.payloadCase_ == 29) {
            return true;
        }
        return false;
    }

    public boolean hasClipRectPayload() {
        if (this.payloadCase_ == 2) {
            return true;
        }
        return false;
    }

    public boolean hasConcat44Payload() {
        if (this.payloadCase_ == 4) {
            return true;
        }
        return false;
    }

    public boolean hasConcatPayload() {
        if (this.payloadCase_ == 3) {
            return true;
        }
        return false;
    }

    public boolean hasDrawArcPayload() {
        if (this.payloadCase_ == 5) {
            return true;
        }
        return false;
    }

    public boolean hasDrawBehindPaintPayload() {
        if (this.payloadCase_ == 6) {
            return true;
        }
        return false;
    }

    public boolean hasDrawDRRectPayload() {
        if (this.payloadCase_ == 7) {
            return true;
        }
        return false;
    }

    public boolean hasDrawImageLatticePayload() {
        if (this.payloadCase_ == 9) {
            return true;
        }
        return false;
    }

    public boolean hasDrawImageNinePayload() {
        if (this.payloadCase_ == 10) {
            return true;
        }
        return false;
    }

    public boolean hasDrawImagePayload() {
        if (this.payloadCase_ == 8) {
            return true;
        }
        return false;
    }

    public boolean hasDrawImageRectPayload() {
        if (this.payloadCase_ == 11) {
            return true;
        }
        return false;
    }

    public boolean hasDrawOvalPayload() {
        if (this.payloadCase_ == 16) {
            return true;
        }
        return false;
    }

    public boolean hasDrawPaintPayload() {
        if (this.payloadCase_ == 12) {
            return true;
        }
        return false;
    }

    public boolean hasDrawPathPayload() {
        if (this.payloadCase_ == 13) {
            return true;
        }
        return false;
    }

    public boolean hasDrawPointsPayload() {
        if (this.payloadCase_ == 17) {
            return true;
        }
        return false;
    }

    public boolean hasDrawRRectPayload() {
        if (this.payloadCase_ == 18) {
            return true;
        }
        return false;
    }

    public boolean hasDrawRectPayload() {
        if (this.payloadCase_ == 14) {
            return true;
        }
        return false;
    }

    public boolean hasDrawTextBlobPayload() {
        if (this.payloadCase_ == 19) {
            return true;
        }
        return false;
    }

    public boolean hasDrawVerticesPayload() {
        if (this.payloadCase_ == 20) {
            return true;
        }
        return false;
    }

    public boolean hasDrawViewContentEndAnnotationPayload() {
        if (this.payloadCase_ == 32) {
            return true;
        }
        return false;
    }

    public boolean hasDrawViewContentStartAnnotationPayload() {
        if (this.payloadCase_ == 33) {
            return true;
        }
        return false;
    }

    public boolean hasDrawViewEndAnnotationPayload() {
        if (this.payloadCase_ == 30) {
            return true;
        }
        return false;
    }

    public boolean hasDrawViewStartAnnotationPayload() {
        if (this.payloadCase_ == 31) {
            return true;
        }
        return false;
    }

    public boolean hasFillViewCommandsAnnotationPayload() {
        if (this.payloadCase_ == 34) {
            return true;
        }
        return false;
    }

    public boolean hasRestorePayload() {
        if (this.payloadCase_ == 22) {
            return true;
        }
        return false;
    }

    public boolean hasSaveBehindPayload() {
        if (this.payloadCase_ == 23) {
            return true;
        }
        return false;
    }

    public boolean hasSaveLayerPayload() {
        if (this.payloadCase_ == 24) {
            return true;
        }
        return false;
    }

    public boolean hasSavePayload() {
        if (this.payloadCase_ == 21) {
            return true;
        }
        return false;
    }

    public boolean hasScalePayload() {
        if (this.payloadCase_ == 25) {
            return true;
        }
        return false;
    }

    public boolean hasSetMatrix44Payload() {
        if (this.payloadCase_ == 27) {
            return true;
        }
        return false;
    }

    public boolean hasSetMatrixPayload() {
        if (this.payloadCase_ == 26) {
            return true;
        }
        return false;
    }

    public boolean hasTranslatePayload() {
        if (this.payloadCase_ == 15) {
            return true;
        }
        return false;
    }

    public boolean hasType() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static C0805p newBuilder(MutationPayload$DisplayCommandV2 mutationPayload$DisplayCommandV2) {
        return (C0805p) DEFAULT_INSTANCE.createBuilder(mutationPayload$DisplayCommandV2);
    }

    public static MutationPayload$DisplayCommandV2 parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(C0691o oVar) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(byte[] bArr) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(InputStream inputStream) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(C0700t tVar) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DisplayCommandV2 parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DisplayCommandV2) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
