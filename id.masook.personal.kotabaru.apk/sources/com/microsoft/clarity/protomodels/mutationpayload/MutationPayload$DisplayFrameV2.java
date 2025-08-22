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

public final class MutationPayload$DisplayFrameV2 extends C0656b0 implements C0816v {
    public static final int ACTIVITY_ID_FIELD_NUMBER = 12;
    public static final int ACTIVITY_NAME_FIELD_NUMBER = 11;
    public static final int COMMANDS_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final MutationPayload$DisplayFrameV2 DEFAULT_INSTANCE;
    public static final int DENSITY_FIELD_NUMBER = 15;
    public static final int IMAGES_FIELD_NUMBER = 3;
    public static final int KEYBOARD_HEIGHT_FIELD_NUMBER = 16;
    public static final int PAINTS_FIELD_NUMBER = 6;
    private static volatile U0 PARSER = null;
    public static final int PATHS_FIELD_NUMBER = 7;
    public static final int SCREEN_HEIGHT_FIELD_NUMBER = 14;
    public static final int SCREEN_WIDTH_FIELD_NUMBER = 13;
    public static final int SUB_PICTURES_FIELD_NUMBER = 8;
    public static final int SYSTEM_BACKGROUND_COLOR_FIELD_NUMBER = 17;
    public static final int TEXT_BLOBS_FIELD_NUMBER = 4;
    public static final int TIMESTAMP_FIELD_NUMBER = 10;
    public static final int TYPEFACES_FIELD_NUMBER = 2;
    public static final int VERTICES_FIELD_NUMBER = 5;
    public static final int VIEW_HIERARCHY_FIELD_NUMBER = 9;
    private int activityId_;
    private String activityName_ = "";
    private int bitField0_;
    private C0688m0 commands_ = C0656b0.emptyProtobufList();
    private float density_;
    private C0688m0 images_ = C0656b0.emptyProtobufList();
    private int keyboardHeight_;
    private C0688m0 paints_ = C0656b0.emptyProtobufList();
    private C0688m0 paths_ = C0656b0.emptyProtobufList();
    private int screenHeight_;
    private int screenWidth_;
    private C0688m0 subPictures_ = C0656b0.emptyProtobufList();
    private int systemBackgroundColor_;
    private C0688m0 textBlobs_ = C0656b0.emptyProtobufList();
    private double timestamp_;
    private C0688m0 typefaces_ = C0656b0.emptyProtobufList();
    private C0688m0 vertices_ = C0656b0.emptyProtobufList();
    private MutationPayload$ViewHierarchy viewHierarchy_;

    static {
        MutationPayload$DisplayFrameV2 mutationPayload$DisplayFrameV2 = new MutationPayload$DisplayFrameV2();
        DEFAULT_INSTANCE = mutationPayload$DisplayFrameV2;
        C0656b0.registerDefaultInstance(MutationPayload$DisplayFrameV2.class, mutationPayload$DisplayFrameV2);
    }

    private MutationPayload$DisplayFrameV2() {
    }

    /* access modifiers changed from: private */
    public void addAllCommands(Iterable<? extends MutationPayload$DisplayCommandV2> iterable) {
        ensureCommandsIsMutable();
        C0658c.addAll(iterable, this.commands_);
    }

    /* access modifiers changed from: private */
    public void addAllImages(Iterable<? extends MutationPayload$Image> iterable) {
        ensureImagesIsMutable();
        C0658c.addAll(iterable, this.images_);
    }

    /* access modifiers changed from: private */
    public void addAllPaints(Iterable<? extends MutationPayload$Paint> iterable) {
        ensurePaintsIsMutable();
        C0658c.addAll(iterable, this.paints_);
    }

    /* access modifiers changed from: private */
    public void addAllPaths(Iterable<? extends MutationPayload$Path> iterable) {
        ensurePathsIsMutable();
        C0658c.addAll(iterable, this.paths_);
    }

    /* access modifiers changed from: private */
    public void addAllSubPictures(Iterable<? extends MutationPayload$DisplayFrameV2> iterable) {
        ensureSubPicturesIsMutable();
        C0658c.addAll(iterable, this.subPictures_);
    }

    /* access modifiers changed from: private */
    public void addAllTextBlobs(Iterable<? extends MutationPayload$TextBlob> iterable) {
        ensureTextBlobsIsMutable();
        C0658c.addAll(iterable, this.textBlobs_);
    }

    /* access modifiers changed from: private */
    public void addAllTypefaces(Iterable<? extends MutationPayload$Typeface> iterable) {
        ensureTypefacesIsMutable();
        C0658c.addAll(iterable, this.typefaces_);
    }

    /* access modifiers changed from: private */
    public void addAllVertices(Iterable<? extends MutationPayload$Vertices> iterable) {
        ensureVerticesIsMutable();
        C0658c.addAll(iterable, this.vertices_);
    }

    private void addCommands(MutationPayload$DisplayCommandV2 mutationPayload$DisplayCommandV2) {
        mutationPayload$DisplayCommandV2.getClass();
        ensureCommandsIsMutable();
        this.commands_.add(mutationPayload$DisplayCommandV2);
    }

    private void addImages(MutationPayload$Image mutationPayload$Image) {
        mutationPayload$Image.getClass();
        ensureImagesIsMutable();
        this.images_.add(mutationPayload$Image);
    }

    private void addPaints(MutationPayload$Paint mutationPayload$Paint) {
        mutationPayload$Paint.getClass();
        ensurePaintsIsMutable();
        this.paints_.add(mutationPayload$Paint);
    }

    private void addPaths(MutationPayload$Path mutationPayload$Path) {
        mutationPayload$Path.getClass();
        ensurePathsIsMutable();
        this.paths_.add(mutationPayload$Path);
    }

    private void addSubPictures(MutationPayload$DisplayFrameV2 mutationPayload$DisplayFrameV2) {
        mutationPayload$DisplayFrameV2.getClass();
        ensureSubPicturesIsMutable();
        this.subPictures_.add(mutationPayload$DisplayFrameV2);
    }

    private void addTextBlobs(MutationPayload$TextBlob mutationPayload$TextBlob) {
        mutationPayload$TextBlob.getClass();
        ensureTextBlobsIsMutable();
        this.textBlobs_.add(mutationPayload$TextBlob);
    }

    private void addTypefaces(MutationPayload$Typeface mutationPayload$Typeface) {
        mutationPayload$Typeface.getClass();
        ensureTypefacesIsMutable();
        this.typefaces_.add(mutationPayload$Typeface);
    }

    private void addVertices(MutationPayload$Vertices mutationPayload$Vertices) {
        mutationPayload$Vertices.getClass();
        ensureVerticesIsMutable();
        this.vertices_.add(mutationPayload$Vertices);
    }

    private void clearActivityId() {
        this.bitField0_ &= -9;
        this.activityId_ = 0;
    }

    private void clearActivityName() {
        this.bitField0_ &= -5;
        this.activityName_ = getDefaultInstance().getActivityName();
    }

    private void clearCommands() {
        this.commands_ = C0656b0.emptyProtobufList();
    }

    private void clearDensity() {
        this.bitField0_ &= -65;
        this.density_ = 0.0f;
    }

    private void clearImages() {
        this.images_ = C0656b0.emptyProtobufList();
    }

    private void clearKeyboardHeight() {
        this.bitField0_ &= -129;
        this.keyboardHeight_ = 0;
    }

    private void clearPaints() {
        this.paints_ = C0656b0.emptyProtobufList();
    }

    private void clearPaths() {
        this.paths_ = C0656b0.emptyProtobufList();
    }

    private void clearScreenHeight() {
        this.bitField0_ &= -33;
        this.screenHeight_ = 0;
    }

    private void clearScreenWidth() {
        this.bitField0_ &= -17;
        this.screenWidth_ = 0;
    }

    private void clearSubPictures() {
        this.subPictures_ = C0656b0.emptyProtobufList();
    }

    private void clearSystemBackgroundColor() {
        this.bitField0_ &= -257;
        this.systemBackgroundColor_ = 0;
    }

    private void clearTextBlobs() {
        this.textBlobs_ = C0656b0.emptyProtobufList();
    }

    private void clearTimestamp() {
        this.bitField0_ &= -3;
        this.timestamp_ = 0.0d;
    }

    private void clearTypefaces() {
        this.typefaces_ = C0656b0.emptyProtobufList();
    }

    private void clearVertices() {
        this.vertices_ = C0656b0.emptyProtobufList();
    }

    private void clearViewHierarchy() {
        this.viewHierarchy_ = null;
        this.bitField0_ &= -2;
    }

    private void ensureCommandsIsMutable() {
        C0688m0 m0Var = this.commands_;
        if (!((C0661d) m0Var).f14488a) {
            this.commands_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureImagesIsMutable() {
        C0688m0 m0Var = this.images_;
        if (!((C0661d) m0Var).f14488a) {
            this.images_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensurePaintsIsMutable() {
        C0688m0 m0Var = this.paints_;
        if (!((C0661d) m0Var).f14488a) {
            this.paints_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensurePathsIsMutable() {
        C0688m0 m0Var = this.paths_;
        if (!((C0661d) m0Var).f14488a) {
            this.paths_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureSubPicturesIsMutable() {
        C0688m0 m0Var = this.subPictures_;
        if (!((C0661d) m0Var).f14488a) {
            this.subPictures_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureTextBlobsIsMutable() {
        C0688m0 m0Var = this.textBlobs_;
        if (!((C0661d) m0Var).f14488a) {
            this.textBlobs_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureTypefacesIsMutable() {
        C0688m0 m0Var = this.typefaces_;
        if (!((C0661d) m0Var).f14488a) {
            this.typefaces_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureVerticesIsMutable() {
        C0688m0 m0Var = this.vertices_;
        if (!((C0661d) m0Var).f14488a) {
            this.vertices_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static MutationPayload$DisplayFrameV2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeViewHierarchy(MutationPayload$ViewHierarchy mutationPayload$ViewHierarchy) {
        mutationPayload$ViewHierarchy.getClass();
        MutationPayload$ViewHierarchy mutationPayload$ViewHierarchy2 = this.viewHierarchy_;
        if (mutationPayload$ViewHierarchy2 == null || mutationPayload$ViewHierarchy2 == MutationPayload$ViewHierarchy.getDefaultInstance()) {
            this.viewHierarchy_ = mutationPayload$ViewHierarchy;
        } else {
            this.viewHierarchy_ = (MutationPayload$ViewHierarchy) ((V0) MutationPayload$ViewHierarchy.newBuilder(this.viewHierarchy_).mergeFrom(mutationPayload$ViewHierarchy)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static C0814u newBuilder() {
        return (C0814u) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DisplayFrameV2 parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeCommands(int i6) {
        ensureCommandsIsMutable();
        this.commands_.remove(i6);
    }

    private void removeImages(int i6) {
        ensureImagesIsMutable();
        this.images_.remove(i6);
    }

    private void removePaints(int i6) {
        ensurePaintsIsMutable();
        this.paints_.remove(i6);
    }

    private void removePaths(int i6) {
        ensurePathsIsMutable();
        this.paths_.remove(i6);
    }

    private void removeSubPictures(int i6) {
        ensureSubPicturesIsMutable();
        this.subPictures_.remove(i6);
    }

    private void removeTextBlobs(int i6) {
        ensureTextBlobsIsMutable();
        this.textBlobs_.remove(i6);
    }

    private void removeTypefaces(int i6) {
        ensureTypefacesIsMutable();
        this.typefaces_.remove(i6);
    }

    private void removeVertices(int i6) {
        ensureVerticesIsMutable();
        this.vertices_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void setActivityId(int i6) {
        this.bitField0_ |= 8;
        this.activityId_ = i6;
    }

    /* access modifiers changed from: private */
    public void setActivityName(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.activityName_ = str;
    }

    private void setActivityNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.activityName_ = oVar.m();
        this.bitField0_ |= 4;
    }

    private void setCommands(int i6, MutationPayload$DisplayCommandV2 mutationPayload$DisplayCommandV2) {
        mutationPayload$DisplayCommandV2.getClass();
        ensureCommandsIsMutable();
        this.commands_.set(i6, mutationPayload$DisplayCommandV2);
    }

    /* access modifiers changed from: private */
    public void setDensity(float f9) {
        this.bitField0_ |= 64;
        this.density_ = f9;
    }

    private void setImages(int i6, MutationPayload$Image mutationPayload$Image) {
        mutationPayload$Image.getClass();
        ensureImagesIsMutable();
        this.images_.set(i6, mutationPayload$Image);
    }

    /* access modifiers changed from: private */
    public void setKeyboardHeight(int i6) {
        this.bitField0_ |= 128;
        this.keyboardHeight_ = i6;
    }

    private void setPaints(int i6, MutationPayload$Paint mutationPayload$Paint) {
        mutationPayload$Paint.getClass();
        ensurePaintsIsMutable();
        this.paints_.set(i6, mutationPayload$Paint);
    }

    private void setPaths(int i6, MutationPayload$Path mutationPayload$Path) {
        mutationPayload$Path.getClass();
        ensurePathsIsMutable();
        this.paths_.set(i6, mutationPayload$Path);
    }

    /* access modifiers changed from: private */
    public void setScreenHeight(int i6) {
        this.bitField0_ |= 32;
        this.screenHeight_ = i6;
    }

    /* access modifiers changed from: private */
    public void setScreenWidth(int i6) {
        this.bitField0_ |= 16;
        this.screenWidth_ = i6;
    }

    private void setSubPictures(int i6, MutationPayload$DisplayFrameV2 mutationPayload$DisplayFrameV2) {
        mutationPayload$DisplayFrameV2.getClass();
        ensureSubPicturesIsMutable();
        this.subPictures_.set(i6, mutationPayload$DisplayFrameV2);
    }

    /* access modifiers changed from: private */
    public void setSystemBackgroundColor(int i6) {
        this.bitField0_ |= 256;
        this.systemBackgroundColor_ = i6;
    }

    private void setTextBlobs(int i6, MutationPayload$TextBlob mutationPayload$TextBlob) {
        mutationPayload$TextBlob.getClass();
        ensureTextBlobsIsMutable();
        this.textBlobs_.set(i6, mutationPayload$TextBlob);
    }

    /* access modifiers changed from: private */
    public void setTimestamp(double d9) {
        this.bitField0_ |= 2;
        this.timestamp_ = d9;
    }

    private void setTypefaces(int i6, MutationPayload$Typeface mutationPayload$Typeface) {
        mutationPayload$Typeface.getClass();
        ensureTypefacesIsMutable();
        this.typefaces_.set(i6, mutationPayload$Typeface);
    }

    private void setVertices(int i6, MutationPayload$Vertices mutationPayload$Vertices) {
        mutationPayload$Vertices.getClass();
        ensureVerticesIsMutable();
        this.vertices_.set(i6, mutationPayload$Vertices);
    }

    /* access modifiers changed from: private */
    public void setViewHierarchy(MutationPayload$ViewHierarchy mutationPayload$ViewHierarchy) {
        mutationPayload$ViewHierarchy.getClass();
        this.viewHierarchy_ = mutationPayload$ViewHierarchy;
        this.bitField0_ |= 1;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DisplayFrameV2();
            case 2:
                return new C0814u();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0011\u0000\u0001\u0001\u0011\u0011\u0000\b\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b\b\u001b\tဉ\u0000\nက\u0001\u000bለ\u0002\fင\u0003\rင\u0004\u000eင\u0005\u000fခ\u0006\u0010င\u0007\u0011င\b", new Object[]{"bitField0_", "commands_", MutationPayload$DisplayCommandV2.class, "typefaces_", MutationPayload$Typeface.class, "images_", MutationPayload$Image.class, "textBlobs_", MutationPayload$TextBlob.class, "vertices_", MutationPayload$Vertices.class, "paints_", MutationPayload$Paint.class, "paths_", MutationPayload$Path.class, "subPictures_", MutationPayload$DisplayFrameV2.class, "viewHierarchy_", "timestamp_", "activityName_", "activityId_", "screenWidth_", "screenHeight_", "density_", "keyboardHeight_", "systemBackgroundColor_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DisplayFrameV2.class) {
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

    public int getActivityId() {
        return this.activityId_;
    }

    public String getActivityName() {
        return this.activityName_;
    }

    public C0691o getActivityNameBytes() {
        return C0691o.f(this.activityName_);
    }

    public MutationPayload$DisplayCommandV2 getCommands(int i6) {
        return (MutationPayload$DisplayCommandV2) this.commands_.get(i6);
    }

    public int getCommandsCount() {
        return this.commands_.size();
    }

    public List<MutationPayload$DisplayCommandV2> getCommandsList() {
        return this.commands_;
    }

    public r getCommandsOrBuilder(int i6) {
        return (r) this.commands_.get(i6);
    }

    public List<? extends r> getCommandsOrBuilderList() {
        return this.commands_;
    }

    public float getDensity() {
        return this.density_;
    }

    public MutationPayload$Image getImages(int i6) {
        return (MutationPayload$Image) this.images_.get(i6);
    }

    public int getImagesCount() {
        return this.images_.size();
    }

    public List<MutationPayload$Image> getImagesList() {
        return this.images_;
    }

    public Z getImagesOrBuilder(int i6) {
        return (Z) this.images_.get(i6);
    }

    public List<? extends Z> getImagesOrBuilderList() {
        return this.images_;
    }

    public int getKeyboardHeight() {
        return this.keyboardHeight_;
    }

    public MutationPayload$Paint getPaints(int i6) {
        return (MutationPayload$Paint) this.paints_.get(i6);
    }

    public int getPaintsCount() {
        return this.paints_.size();
    }

    public List<MutationPayload$Paint> getPaintsList() {
        return this.paints_;
    }

    public C0800m0 getPaintsOrBuilder(int i6) {
        return (C0800m0) this.paints_.get(i6);
    }

    public List<? extends C0800m0> getPaintsOrBuilderList() {
        return this.paints_;
    }

    public MutationPayload$Path getPaths(int i6) {
        return (MutationPayload$Path) this.paths_.get(i6);
    }

    public int getPathsCount() {
        return this.paths_.size();
    }

    public List<MutationPayload$Path> getPathsList() {
        return this.paths_;
    }

    public C0809r0 getPathsOrBuilder(int i6) {
        return (C0809r0) this.paths_.get(i6);
    }

    public List<? extends C0809r0> getPathsOrBuilderList() {
        return this.paths_;
    }

    public int getScreenHeight() {
        return this.screenHeight_;
    }

    public int getScreenWidth() {
        return this.screenWidth_;
    }

    public MutationPayload$DisplayFrameV2 getSubPictures(int i6) {
        return (MutationPayload$DisplayFrameV2) this.subPictures_.get(i6);
    }

    public int getSubPicturesCount() {
        return this.subPictures_.size();
    }

    public List<MutationPayload$DisplayFrameV2> getSubPicturesList() {
        return this.subPictures_;
    }

    public C0816v getSubPicturesOrBuilder(int i6) {
        return (C0816v) this.subPictures_.get(i6);
    }

    public List<? extends C0816v> getSubPicturesOrBuilderList() {
        return this.subPictures_;
    }

    public int getSystemBackgroundColor() {
        return this.systemBackgroundColor_;
    }

    public MutationPayload$TextBlob getTextBlobs(int i6) {
        return (MutationPayload$TextBlob) this.textBlobs_.get(i6);
    }

    public int getTextBlobsCount() {
        return this.textBlobs_.size();
    }

    public List<MutationPayload$TextBlob> getTextBlobsList() {
        return this.textBlobs_;
    }

    public N0 getTextBlobsOrBuilder(int i6) {
        return (N0) this.textBlobs_.get(i6);
    }

    public List<? extends N0> getTextBlobsOrBuilderList() {
        return this.textBlobs_;
    }

    public double getTimestamp() {
        return this.timestamp_;
    }

    public MutationPayload$Typeface getTypefaces(int i6) {
        return (MutationPayload$Typeface) this.typefaces_.get(i6);
    }

    public int getTypefacesCount() {
        return this.typefaces_.size();
    }

    public List<MutationPayload$Typeface> getTypefacesList() {
        return this.typefaces_;
    }

    public S0 getTypefacesOrBuilder(int i6) {
        return (S0) this.typefaces_.get(i6);
    }

    public List<? extends S0> getTypefacesOrBuilderList() {
        return this.typefaces_;
    }

    public MutationPayload$Vertices getVertices(int i6) {
        return (MutationPayload$Vertices) this.vertices_.get(i6);
    }

    public int getVerticesCount() {
        return this.vertices_.size();
    }

    public List<MutationPayload$Vertices> getVerticesList() {
        return this.vertices_;
    }

    public U0 getVerticesOrBuilder(int i6) {
        return (U0) this.vertices_.get(i6);
    }

    public List<? extends U0> getVerticesOrBuilderList() {
        return this.vertices_;
    }

    public MutationPayload$ViewHierarchy getViewHierarchy() {
        MutationPayload$ViewHierarchy mutationPayload$ViewHierarchy = this.viewHierarchy_;
        if (mutationPayload$ViewHierarchy == null) {
            return MutationPayload$ViewHierarchy.getDefaultInstance();
        }
        return mutationPayload$ViewHierarchy;
    }

    public boolean hasActivityId() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasActivityName() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasDensity() {
        if ((this.bitField0_ & 64) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasKeyboardHeight() {
        if ((this.bitField0_ & 128) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasScreenHeight() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasScreenWidth() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSystemBackgroundColor() {
        if ((this.bitField0_ & 256) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasTimestamp() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasViewHierarchy() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static C0814u newBuilder(MutationPayload$DisplayFrameV2 mutationPayload$DisplayFrameV2) {
        return (C0814u) DEFAULT_INSTANCE.createBuilder(mutationPayload$DisplayFrameV2);
    }

    public static MutationPayload$DisplayFrameV2 parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(C0691o oVar) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    private void addCommands(int i6, MutationPayload$DisplayCommandV2 mutationPayload$DisplayCommandV2) {
        mutationPayload$DisplayCommandV2.getClass();
        ensureCommandsIsMutable();
        this.commands_.add(i6, mutationPayload$DisplayCommandV2);
    }

    private void addImages(int i6, MutationPayload$Image mutationPayload$Image) {
        mutationPayload$Image.getClass();
        ensureImagesIsMutable();
        this.images_.add(i6, mutationPayload$Image);
    }

    private void addPaints(int i6, MutationPayload$Paint mutationPayload$Paint) {
        mutationPayload$Paint.getClass();
        ensurePaintsIsMutable();
        this.paints_.add(i6, mutationPayload$Paint);
    }

    private void addPaths(int i6, MutationPayload$Path mutationPayload$Path) {
        mutationPayload$Path.getClass();
        ensurePathsIsMutable();
        this.paths_.add(i6, mutationPayload$Path);
    }

    private void addSubPictures(int i6, MutationPayload$DisplayFrameV2 mutationPayload$DisplayFrameV2) {
        mutationPayload$DisplayFrameV2.getClass();
        ensureSubPicturesIsMutable();
        this.subPictures_.add(i6, mutationPayload$DisplayFrameV2);
    }

    private void addTextBlobs(int i6, MutationPayload$TextBlob mutationPayload$TextBlob) {
        mutationPayload$TextBlob.getClass();
        ensureTextBlobsIsMutable();
        this.textBlobs_.add(i6, mutationPayload$TextBlob);
    }

    private void addTypefaces(int i6, MutationPayload$Typeface mutationPayload$Typeface) {
        mutationPayload$Typeface.getClass();
        ensureTypefacesIsMutable();
        this.typefaces_.add(i6, mutationPayload$Typeface);
    }

    private void addVertices(int i6, MutationPayload$Vertices mutationPayload$Vertices) {
        mutationPayload$Vertices.getClass();
        ensureVerticesIsMutable();
        this.vertices_.add(i6, mutationPayload$Vertices);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(byte[] bArr) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(InputStream inputStream) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(C0700t tVar) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DisplayFrameV2 parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DisplayFrameV2) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
