package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0688m0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.H0;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$ViewHierarchy extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$ViewHierarchy DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int ROOTDELTA_FIELD_NUMBER = 4;
    public static final int ROOT_FIELD_NUMBER = 2;
    public static final int TIMESTAMP_FIELD_NUMBER = 1;
    public static final int VISIBLE_FRAGMENTS_FIELD_NUMBER = 3;
    private int bitField0_;
    private MutationPayload$ViewNodeDelta rootDelta_;
    private MutationPayload$ViewNode root_;
    private double timestamp_;
    private C0688m0 visibleFragments_ = C0656b0.emptyProtobufList();

    static {
        MutationPayload$ViewHierarchy mutationPayload$ViewHierarchy = new MutationPayload$ViewHierarchy();
        DEFAULT_INSTANCE = mutationPayload$ViewHierarchy;
        C0656b0.registerDefaultInstance(MutationPayload$ViewHierarchy.class, mutationPayload$ViewHierarchy);
    }

    private MutationPayload$ViewHierarchy() {
    }

    /* access modifiers changed from: private */
    public void addAllVisibleFragments(Iterable<String> iterable) {
        ensureVisibleFragmentsIsMutable();
        C0658c.addAll(iterable, this.visibleFragments_);
    }

    private void addVisibleFragments(String str) {
        str.getClass();
        ensureVisibleFragmentsIsMutable();
        this.visibleFragments_.add(str);
    }

    private void addVisibleFragmentsBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        ensureVisibleFragmentsIsMutable();
        this.visibleFragments_.add(oVar.m());
    }

    private void clearRoot() {
        this.root_ = null;
        this.bitField0_ &= -3;
    }

    private void clearRootDelta() {
        this.rootDelta_ = null;
        this.bitField0_ &= -5;
    }

    private void clearTimestamp() {
        this.bitField0_ &= -2;
        this.timestamp_ = 0.0d;
    }

    private void clearVisibleFragments() {
        this.visibleFragments_ = C0656b0.emptyProtobufList();
    }

    private void ensureVisibleFragmentsIsMutable() {
        C0688m0 m0Var = this.visibleFragments_;
        if (!((C0661d) m0Var).f14488a) {
            this.visibleFragments_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static MutationPayload$ViewHierarchy getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeRoot(MutationPayload$ViewNode mutationPayload$ViewNode) {
        mutationPayload$ViewNode.getClass();
        MutationPayload$ViewNode mutationPayload$ViewNode2 = this.root_;
        if (mutationPayload$ViewNode2 == null || mutationPayload$ViewNode2 == MutationPayload$ViewNode.getDefaultInstance()) {
            this.root_ = mutationPayload$ViewNode;
        } else {
            this.root_ = (MutationPayload$ViewNode) ((W0) MutationPayload$ViewNode.newBuilder(this.root_).mergeFrom(mutationPayload$ViewNode)).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    private void mergeRootDelta(MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta) {
        mutationPayload$ViewNodeDelta.getClass();
        MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta2 = this.rootDelta_;
        if (mutationPayload$ViewNodeDelta2 == null || mutationPayload$ViewNodeDelta2 == MutationPayload$ViewNodeDelta.getDefaultInstance()) {
            this.rootDelta_ = mutationPayload$ViewNodeDelta;
        } else {
            this.rootDelta_ = (MutationPayload$ViewNodeDelta) ((X0) MutationPayload$ViewNodeDelta.newBuilder(this.rootDelta_).mergeFrom(mutationPayload$ViewNodeDelta)).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    public static V0 newBuilder() {
        return (V0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$ViewHierarchy parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ViewHierarchy parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setRoot(MutationPayload$ViewNode mutationPayload$ViewNode) {
        mutationPayload$ViewNode.getClass();
        this.root_ = mutationPayload$ViewNode;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void setRootDelta(MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta) {
        mutationPayload$ViewNodeDelta.getClass();
        this.rootDelta_ = mutationPayload$ViewNodeDelta;
        this.bitField0_ |= 4;
    }

    /* access modifiers changed from: private */
    public void setTimestamp(double d9) {
        this.bitField0_ |= 1;
        this.timestamp_ = d9;
    }

    private void setVisibleFragments(int i6, String str) {
        str.getClass();
        ensureVisibleFragmentsIsMutable();
        this.visibleFragments_.set(i6, str);
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$ViewHierarchy();
            case 2:
                return new V0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001က\u0000\u0002ဉ\u0001\u0003Ț\u0004ဉ\u0002", new Object[]{"bitField0_", "timestamp_", "root_", "visibleFragments_", "rootDelta_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$ViewHierarchy.class) {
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

    public MutationPayload$ViewNode getRoot() {
        MutationPayload$ViewNode mutationPayload$ViewNode = this.root_;
        if (mutationPayload$ViewNode == null) {
            return MutationPayload$ViewNode.getDefaultInstance();
        }
        return mutationPayload$ViewNode;
    }

    public MutationPayload$ViewNodeDelta getRootDelta() {
        MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta = this.rootDelta_;
        if (mutationPayload$ViewNodeDelta == null) {
            return MutationPayload$ViewNodeDelta.getDefaultInstance();
        }
        return mutationPayload$ViewNodeDelta;
    }

    public double getTimestamp() {
        return this.timestamp_;
    }

    public String getVisibleFragments(int i6) {
        return (String) this.visibleFragments_.get(i6);
    }

    public C0691o getVisibleFragmentsBytes(int i6) {
        return C0691o.f((String) this.visibleFragments_.get(i6));
    }

    public int getVisibleFragmentsCount() {
        return this.visibleFragments_.size();
    }

    public List<String> getVisibleFragmentsList() {
        return this.visibleFragments_;
    }

    public boolean hasRoot() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRootDelta() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasTimestamp() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static V0 newBuilder(MutationPayload$ViewHierarchy mutationPayload$ViewHierarchy) {
        return (V0) DEFAULT_INSTANCE.createBuilder(mutationPayload$ViewHierarchy);
    }

    public static MutationPayload$ViewHierarchy parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ViewHierarchy parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$ViewHierarchy parseFrom(C0691o oVar) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$ViewHierarchy parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$ViewHierarchy parseFrom(byte[] bArr) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$ViewHierarchy parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$ViewHierarchy parseFrom(InputStream inputStream) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ViewHierarchy parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ViewHierarchy parseFrom(C0700t tVar) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$ViewHierarchy parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$ViewHierarchy) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
