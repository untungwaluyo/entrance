package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0688m0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$ViewNodeDelta extends C0656b0 implements Y0 {
    public static final int BACKGROUNDCOLOR_FIELD_NUMBER = 16;
    public static final int CHILDREN_FIELD_NUMBER = 17;
    public static final int CLICKABLE_FIELD_NUMBER = 13;
    /* access modifiers changed from: private */
    public static final MutationPayload$ViewNodeDelta DEFAULT_INSTANCE;
    public static final int HEIGHT_FIELD_NUMBER = 7;
    public static final int ID_ENTRY_NAME_FIELD_NUMBER = 20;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int IGNORE_CLICKS_FIELD_NUMBER = 14;
    public static final int IS_BACKGROUNDCOLOR_SET_FIELD_NUMBER = 21;
    public static final int IS_MASKED_FIELD_NUMBER = 18;
    public static final int IS_WEB_VIEW_FIELD_NUMBER = 15;
    private static volatile U0 PARSER = null;
    public static final int RENDER_NODE_ID_FIELD_NUMBER = 3;
    public static final int TEXT_FIELD_NUMBER = 19;
    public static final int TYPE_FIELD_NUMBER = 2;
    public static final int VIEW_HEIGHT_FIELD_NUMBER = 11;
    public static final int VIEW_WIDTH_FIELD_NUMBER = 10;
    public static final int VIEW_X_FIELD_NUMBER = 8;
    public static final int VIEW_Y_FIELD_NUMBER = 9;
    public static final int VISIBLE_FIELD_NUMBER = 12;
    public static final int WIDTH_FIELD_NUMBER = 6;
    public static final int X_FIELD_NUMBER = 4;
    public static final int Y_FIELD_NUMBER = 5;
    private int backgroundColor_;
    private int bitField0_;
    private C0688m0 children_ = C0656b0.emptyProtobufList();
    private boolean clickable_;
    private int height_;
    private String idEntryName_ = "";
    private int id_;
    private boolean ignoreClicks_;
    private boolean isBackgroundColorSet_;
    private boolean isMasked_;
    private boolean isWebView_;
    private double renderNodeId_;
    private String text_ = "";
    private String type_ = "";
    private int viewHeight_;
    private int viewWidth_;
    private int viewX_;
    private int viewY_;
    private boolean visible_;
    private int width_;
    private int x_;
    private int y_;

    static {
        MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta = new MutationPayload$ViewNodeDelta();
        DEFAULT_INSTANCE = mutationPayload$ViewNodeDelta;
        C0656b0.registerDefaultInstance(MutationPayload$ViewNodeDelta.class, mutationPayload$ViewNodeDelta);
    }

    private MutationPayload$ViewNodeDelta() {
    }

    /* access modifiers changed from: private */
    public void addAllChildren(Iterable<? extends MutationPayload$ViewNodeDelta> iterable) {
        ensureChildrenIsMutable();
        C0658c.addAll(iterable, this.children_);
    }

    private void addChildren(MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta) {
        mutationPayload$ViewNodeDelta.getClass();
        ensureChildrenIsMutable();
        this.children_.add(mutationPayload$ViewNodeDelta);
    }

    private void clearBackgroundColor() {
        this.bitField0_ &= -32769;
        this.backgroundColor_ = 0;
    }

    private void clearChildren() {
        this.children_ = C0656b0.emptyProtobufList();
    }

    private void clearClickable() {
        this.bitField0_ &= -4097;
        this.clickable_ = false;
    }

    private void clearHeight() {
        this.bitField0_ &= -65;
        this.height_ = 0;
    }

    private void clearId() {
        this.bitField0_ &= -2;
        this.id_ = 0;
    }

    private void clearIdEntryName() {
        this.bitField0_ &= -262145;
        this.idEntryName_ = getDefaultInstance().getIdEntryName();
    }

    private void clearIgnoreClicks() {
        this.bitField0_ &= -8193;
        this.ignoreClicks_ = false;
    }

    private void clearIsBackgroundColorSet() {
        this.bitField0_ &= -524289;
        this.isBackgroundColorSet_ = false;
    }

    private void clearIsMasked() {
        this.bitField0_ &= -65537;
        this.isMasked_ = false;
    }

    private void clearIsWebView() {
        this.bitField0_ &= -16385;
        this.isWebView_ = false;
    }

    private void clearRenderNodeId() {
        this.bitField0_ &= -5;
        this.renderNodeId_ = 0.0d;
    }

    private void clearText() {
        this.bitField0_ &= -131073;
        this.text_ = getDefaultInstance().getText();
    }

    private void clearType() {
        this.bitField0_ &= -3;
        this.type_ = getDefaultInstance().getType();
    }

    private void clearViewHeight() {
        this.bitField0_ &= -1025;
        this.viewHeight_ = 0;
    }

    private void clearViewWidth() {
        this.bitField0_ &= -513;
        this.viewWidth_ = 0;
    }

    private void clearViewX() {
        this.bitField0_ &= -129;
        this.viewX_ = 0;
    }

    private void clearViewY() {
        this.bitField0_ &= -257;
        this.viewY_ = 0;
    }

    private void clearVisible() {
        this.bitField0_ &= -2049;
        this.visible_ = false;
    }

    private void clearWidth() {
        this.bitField0_ &= -33;
        this.width_ = 0;
    }

    private void clearX() {
        this.bitField0_ &= -9;
        this.x_ = 0;
    }

    private void clearY() {
        this.bitField0_ &= -17;
        this.y_ = 0;
    }

    private void ensureChildrenIsMutable() {
        C0688m0 m0Var = this.children_;
        if (!((C0661d) m0Var).f14488a) {
            this.children_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static MutationPayload$ViewNodeDelta getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static X0 newBuilder() {
        return (X0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$ViewNodeDelta parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeChildren(int i6) {
        ensureChildrenIsMutable();
        this.children_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void setBackgroundColor(int i6) {
        this.bitField0_ |= 32768;
        this.backgroundColor_ = i6;
    }

    private void setChildren(int i6, MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta) {
        mutationPayload$ViewNodeDelta.getClass();
        ensureChildrenIsMutable();
        this.children_.set(i6, mutationPayload$ViewNodeDelta);
    }

    /* access modifiers changed from: private */
    public void setClickable(boolean z9) {
        this.bitField0_ |= 4096;
        this.clickable_ = z9;
    }

    /* access modifiers changed from: private */
    public void setHeight(int i6) {
        this.bitField0_ |= 64;
        this.height_ = i6;
    }

    /* access modifiers changed from: private */
    public void setId(int i6) {
        this.bitField0_ |= 1;
        this.id_ = i6;
    }

    /* access modifiers changed from: private */
    public void setIdEntryName(String str) {
        str.getClass();
        this.bitField0_ |= 262144;
        this.idEntryName_ = str;
    }

    private void setIdEntryNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.idEntryName_ = oVar.m();
        this.bitField0_ |= 262144;
    }

    /* access modifiers changed from: private */
    public void setIgnoreClicks(boolean z9) {
        this.bitField0_ |= 8192;
        this.ignoreClicks_ = z9;
    }

    /* access modifiers changed from: private */
    public void setIsBackgroundColorSet(boolean z9) {
        this.bitField0_ |= 524288;
        this.isBackgroundColorSet_ = z9;
    }

    /* access modifiers changed from: private */
    public void setIsMasked(boolean z9) {
        this.bitField0_ |= 65536;
        this.isMasked_ = z9;
    }

    /* access modifiers changed from: private */
    public void setIsWebView(boolean z9) {
        this.bitField0_ |= 16384;
        this.isWebView_ = z9;
    }

    /* access modifiers changed from: private */
    public void setRenderNodeId(double d9) {
        this.bitField0_ |= 4;
        this.renderNodeId_ = d9;
    }

    /* access modifiers changed from: private */
    public void setText(String str) {
        str.getClass();
        this.bitField0_ |= 131072;
        this.text_ = str;
    }

    private void setTextBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.text_ = oVar.m();
        this.bitField0_ |= 131072;
    }

    /* access modifiers changed from: private */
    public void setType(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.type_ = str;
    }

    private void setTypeBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.type_ = oVar.m();
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void setViewHeight(int i6) {
        this.bitField0_ |= 1024;
        this.viewHeight_ = i6;
    }

    /* access modifiers changed from: private */
    public void setViewWidth(int i6) {
        this.bitField0_ |= 512;
        this.viewWidth_ = i6;
    }

    /* access modifiers changed from: private */
    public void setViewX(int i6) {
        this.bitField0_ |= 128;
        this.viewX_ = i6;
    }

    /* access modifiers changed from: private */
    public void setViewY(int i6) {
        this.bitField0_ |= 256;
        this.viewY_ = i6;
    }

    /* access modifiers changed from: private */
    public void setVisible(boolean z9) {
        this.bitField0_ |= 2048;
        this.visible_ = z9;
    }

    /* access modifiers changed from: private */
    public void setWidth(int i6) {
        this.bitField0_ |= 32;
        this.width_ = i6;
    }

    /* access modifiers changed from: private */
    public void setX(int i6) {
        this.bitField0_ |= 8;
        this.x_ = i6;
    }

    /* access modifiers changed from: private */
    public void setY(int i6) {
        this.bitField0_ |= 16;
        this.y_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$ViewNodeDelta();
            case 2:
                return new X0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0001\u0000\u0001င\u0000\u0002ለ\u0001\u0003က\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nင\t\u000bင\n\fဇ\u000b\rဇ\f\u000eဇ\r\u000fဇ\u000e\u0010င\u000f\u0011\u001b\u0012ဇ\u0010\u0013ለ\u0011\u0014ለ\u0012\u0015ဇ\u0013", new Object[]{"bitField0_", "id_", "type_", "renderNodeId_", "x_", "y_", "width_", "height_", "viewX_", "viewY_", "viewWidth_", "viewHeight_", "visible_", "clickable_", "ignoreClicks_", "isWebView_", "backgroundColor_", "children_", MutationPayload$ViewNodeDelta.class, "isMasked_", "text_", "idEntryName_", "isBackgroundColorSet_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$ViewNodeDelta.class) {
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

    public int getBackgroundColor() {
        return this.backgroundColor_;
    }

    public MutationPayload$ViewNodeDelta getChildren(int i6) {
        return (MutationPayload$ViewNodeDelta) this.children_.get(i6);
    }

    public int getChildrenCount() {
        return this.children_.size();
    }

    public List<MutationPayload$ViewNodeDelta> getChildrenList() {
        return this.children_;
    }

    public Y0 getChildrenOrBuilder(int i6) {
        return (Y0) this.children_.get(i6);
    }

    public List<? extends Y0> getChildrenOrBuilderList() {
        return this.children_;
    }

    public boolean getClickable() {
        return this.clickable_;
    }

    public int getHeight() {
        return this.height_;
    }

    public int getId() {
        return this.id_;
    }

    public String getIdEntryName() {
        return this.idEntryName_;
    }

    public C0691o getIdEntryNameBytes() {
        return C0691o.f(this.idEntryName_);
    }

    public boolean getIgnoreClicks() {
        return this.ignoreClicks_;
    }

    public boolean getIsBackgroundColorSet() {
        return this.isBackgroundColorSet_;
    }

    public boolean getIsMasked() {
        return this.isMasked_;
    }

    public boolean getIsWebView() {
        return this.isWebView_;
    }

    public double getRenderNodeId() {
        return this.renderNodeId_;
    }

    public String getText() {
        return this.text_;
    }

    public C0691o getTextBytes() {
        return C0691o.f(this.text_);
    }

    public String getType() {
        return this.type_;
    }

    public C0691o getTypeBytes() {
        return C0691o.f(this.type_);
    }

    public int getViewHeight() {
        return this.viewHeight_;
    }

    public int getViewWidth() {
        return this.viewWidth_;
    }

    public int getViewX() {
        return this.viewX_;
    }

    public int getViewY() {
        return this.viewY_;
    }

    public boolean getVisible() {
        return this.visible_;
    }

    public int getWidth() {
        return this.width_;
    }

    public int getX() {
        return this.x_;
    }

    public int getY() {
        return this.y_;
    }

    public boolean hasBackgroundColor() {
        if ((this.bitField0_ & 32768) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasClickable() {
        if ((this.bitField0_ & 4096) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasHeight() {
        if ((this.bitField0_ & 64) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasId() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasIdEntryName() {
        if ((this.bitField0_ & 262144) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasIgnoreClicks() {
        if ((this.bitField0_ & 8192) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasIsBackgroundColorSet() {
        if ((this.bitField0_ & 524288) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasIsMasked() {
        if ((this.bitField0_ & 65536) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasIsWebView() {
        if ((this.bitField0_ & 16384) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRenderNodeId() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasText() {
        if ((this.bitField0_ & 131072) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasType() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasViewHeight() {
        if ((this.bitField0_ & 1024) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasViewWidth() {
        if ((this.bitField0_ & 512) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasViewX() {
        if ((this.bitField0_ & 128) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasViewY() {
        if ((this.bitField0_ & 256) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasVisible() {
        if ((this.bitField0_ & 2048) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasWidth() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasX() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasY() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public static X0 newBuilder(MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta) {
        return (X0) DEFAULT_INSTANCE.createBuilder(mutationPayload$ViewNodeDelta);
    }

    public static MutationPayload$ViewNodeDelta parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(C0691o oVar) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    private void addChildren(int i6, MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta) {
        mutationPayload$ViewNodeDelta.getClass();
        ensureChildrenIsMutable();
        this.children_.add(i6, mutationPayload$ViewNodeDelta);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(byte[] bArr) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(InputStream inputStream) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(C0700t tVar) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$ViewNodeDelta parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$ViewNodeDelta) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
