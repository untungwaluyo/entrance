package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite$ExtendableMessage;
import java.util.ArrayList;
import java.util.List;

public abstract class GeneratedMessageLite$ExtendableMessage<MessageType extends GeneratedMessageLite$ExtendableMessage<MessageType, BuilderType>, BuilderType> extends C0656b0 implements H0 {
    protected P extensions = P.f14431c;

    private void eagerlyMergeMessageSetExtension(C0700t tVar, Z z9, H h5, int i6) {
        parseExtension(tVar, h5, z9, (i6 << 3) | 2, i6);
    }

    private void mergeMessageSetExtensionFromBytes(C0691o oVar, H h5, Z z9) {
        F0 f02;
        P p5 = this.extensions;
        G0 g0 = (G0) p5.f14432a.get(z9.f14467d);
        if (g0 != null) {
            f02 = g0.toBuilder();
        } else {
            f02 = null;
        }
        if (f02 == null) {
            f02 = z9.f14466c.newBuilderForType();
        }
        f02.mergeFrom(oVar, h5);
        ensureExtensionsAreMutable().p(z9.f14467d, z9.b(f02.build()));
    }

    private <MessageType extends G0> void mergeMessageSetExtensionFromCodedStream(MessageType messagetype, C0700t tVar, H h5) {
        int i6 = 0;
        C0689n nVar = null;
        Z z9 = null;
        while (true) {
            int E9 = tVar.E();
            if (E9 == 0) {
                break;
            } else if (E9 == 16) {
                i6 = tVar.F();
                if (i6 != 0) {
                    z9 = h5.a(i6, messagetype);
                }
            } else if (E9 == 26) {
                if (i6 == 0 || z9 == null) {
                    nVar = tVar.m();
                } else {
                    eagerlyMergeMessageSetExtension(tVar, z9, h5, i6);
                    nVar = null;
                }
            } else if (!tVar.H(E9)) {
                break;
            }
        }
        tVar.a(12);
        if (nVar != null && i6 != 0) {
            if (z9 != null) {
                mergeMessageSetExtensionFromBytes(nVar, h5, z9);
            } else {
                mergeLengthDelimitedField(i6, nVar);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean parseExtension(com.google.protobuf.C0700t r8, com.google.protobuf.H r9, com.google.protobuf.Z r10, int r11, int r12) {
        /*
            r7 = this;
            r12 = 7
            r0 = 0
            r1 = r11 & 7
            r2 = 1
            r3 = 0
            if (r10 != 0) goto L_0x000b
        L_0x0008:
            r1 = 0
            r3 = 1
            goto L_0x0025
        L_0x000b:
            com.google.protobuf.Y r4 = r10.f14467d
            com.google.protobuf.J1 r5 = r4.f14457b
            com.google.protobuf.P r6 = com.google.protobuf.P.f14431c
            int r6 = r5.f14389b
            if (r1 != r6) goto L_0x0017
            r1 = 0
            goto L_0x0025
        L_0x0017:
            boolean r4 = r4.f14458c
            if (r4 == 0) goto L_0x0008
            boolean r4 = r5.a()
            if (r4 == 0) goto L_0x0008
            r4 = 2
            if (r1 != r4) goto L_0x0008
            r1 = 1
        L_0x0025:
            if (r3 == 0) goto L_0x002c
            boolean r8 = r7.parseUnknownField(r11, r8)
            return r8
        L_0x002c:
            r7.ensureExtensionsAreMutable()
            if (r1 == 0) goto L_0x0064
            int r9 = r8.w()
            int r9 = r8.k(r9)
            com.google.protobuf.Y r10 = r10.f14467d
            com.google.protobuf.J1 r11 = r10.f14457b
            com.google.protobuf.J1 r12 = com.google.protobuf.J1.ENUM
            if (r11 != r12) goto L_0x004c
            int r10 = r8.e()
            if (r10 > 0) goto L_0x0048
            goto L_0x0060
        L_0x0048:
            r8.o()
            throw r0
        L_0x004c:
            int r11 = r8.e()
            if (r11 <= 0) goto L_0x0060
            com.google.protobuf.J1 r11 = r10.f14457b
            com.google.protobuf.P r12 = com.google.protobuf.P.f14431c
            java.lang.Object r11 = com.google.protobuf.C0676i.Y(r8, r11, r2)
            com.google.protobuf.P r12 = r7.extensions
            r12.a(r10, r11)
            goto L_0x004c
        L_0x0060:
            r8.j(r9)
            goto L_0x00c5
        L_0x0064:
            com.google.protobuf.Y r11 = r10.f14467d
            com.google.protobuf.J1 r11 = r11.f14457b
            com.google.protobuf.K1 r11 = r11.f14388a
            int r11 = r11.ordinal()
            com.google.protobuf.Y r1 = r10.f14467d
            if (r11 == r12) goto L_0x00c6
            r12 = 8
            if (r11 == r12) goto L_0x007f
            com.google.protobuf.J1 r9 = r1.f14457b
            com.google.protobuf.P r11 = com.google.protobuf.P.f14431c
            java.lang.Object r8 = com.google.protobuf.C0676i.Y(r8, r9, r2)
            goto L_0x00ae
        L_0x007f:
            boolean r11 = r1.f14458c
            if (r11 != 0) goto L_0x0093
            com.google.protobuf.P r11 = r7.extensions
            com.google.protobuf.b1 r11 = r11.f14432a
            java.lang.Object r11 = r11.get(r1)
            com.google.protobuf.G0 r11 = (com.google.protobuf.G0) r11
            if (r11 == 0) goto L_0x0093
            com.google.protobuf.F0 r0 = r11.toBuilder()
        L_0x0093:
            if (r0 != 0) goto L_0x009b
            com.google.protobuf.G0 r11 = r10.f14466c
            com.google.protobuf.F0 r0 = r11.newBuilderForType()
        L_0x009b:
            com.google.protobuf.G1 r11 = com.google.protobuf.J1.GROUP
            com.google.protobuf.J1 r12 = r1.f14457b
            if (r12 != r11) goto L_0x00a7
            int r11 = r1.f14456a
            r8.s(r11, r0, r9)
            goto L_0x00aa
        L_0x00a7:
            r8.v(r0, r9)
        L_0x00aa:
            com.google.protobuf.G0 r8 = r0.build()
        L_0x00ae:
            boolean r9 = r1.f14458c
            if (r9 == 0) goto L_0x00bc
            com.google.protobuf.P r9 = r7.extensions
            java.lang.Object r8 = r10.b(r8)
            r9.a(r1, r8)
            goto L_0x00c5
        L_0x00bc:
            com.google.protobuf.P r9 = r7.extensions
            java.lang.Object r8 = r10.b(r8)
            r9.p(r1, r8)
        L_0x00c5:
            return r2
        L_0x00c6:
            r8.o()
            r1.getClass()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.GeneratedMessageLite$ExtendableMessage.parseExtension(com.google.protobuf.t, com.google.protobuf.H, com.google.protobuf.Z, int, int):boolean");
    }

    private void verifyExtensionContainingType(Z z9) {
        if (z9.f14464a != getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    public P ensureExtensionsAreMutable() {
        P p5 = this.extensions;
        if (p5.f14433b) {
            this.extensions = p5.clone();
        }
        return this.extensions;
    }

    public boolean extensionsAreInitialized() {
        return this.extensions.j();
    }

    public int extensionsSerializedSize() {
        return this.extensions.h();
    }

    public int extensionsSerializedSizeAsMessageSet() {
        return this.extensions.f();
    }

    public /* bridge */ /* synthetic */ G0 getDefaultInstanceForType() {
        return getDefaultInstanceForType();
    }

    public final <Type> Type getExtension(E e9) {
        Z access$000 = C0656b0.access$000(e9);
        verifyExtensionContainingType(access$000);
        P p5 = this.extensions;
        Type type = p5.f14432a.get(access$000.f14467d);
        if (type == null) {
            return access$000.f14465b;
        }
        Y y8 = access$000.f14467d;
        if (!y8.f14458c) {
            return access$000.a(type);
        }
        if (y8.f14457b.f14388a != K1.ENUM) {
            return type;
        }
        Type arrayList = new ArrayList();
        for (Object a3 : (List) type) {
            arrayList.add(access$000.a(a3));
        }
        return arrayList;
    }

    public final <Type> int getExtensionCount(E e9) {
        Z access$000 = C0656b0.access$000(e9);
        verifyExtensionContainingType(access$000);
        P p5 = this.extensions;
        Y y8 = access$000.f14467d;
        p5.getClass();
        if (y8.f14458c) {
            Object obj = p5.f14432a.get(y8);
            if (obj == null) {
                return 0;
            }
            return ((List) obj).size();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public final <Type> boolean hasExtension(E e9) {
        Z access$000 = C0656b0.access$000(e9);
        verifyExtensionContainingType(access$000);
        P p5 = this.extensions;
        Y y8 = access$000.f14467d;
        p5.getClass();
        if (y8.f14458c) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        } else if (p5.f14432a.get(y8) != null) {
            return true;
        } else {
            return false;
        }
    }

    public final void mergeExtensionFields(MessageType messagetype) {
        P p5 = this.extensions;
        if (p5.f14433b) {
            this.extensions = p5.clone();
        }
        this.extensions.n(messagetype.extensions);
    }

    public /* bridge */ /* synthetic */ F0 newBuilderForType() {
        return newBuilderForType();
    }

    public X newExtensionWriter() {
        return new X(this);
    }

    public X newMessageSetExtensionWriter() {
        return new X(this);
    }

    public <MessageType extends G0> boolean parseUnknownField(MessageType messagetype, C0700t tVar, H h5, int i6) {
        int i9 = i6 >>> 3;
        return parseExtension(tVar, h5, h5.a(i9, messagetype), i6, i9);
    }

    public <MessageType extends G0> boolean parseUnknownFieldAsMessageSet(MessageType messagetype, C0700t tVar, H h5, int i6) {
        if (i6 == 11) {
            mergeMessageSetExtensionFromCodedStream(messagetype, tVar, h5);
            return true;
        } else if ((i6 & 7) == 2) {
            return parseUnknownField(messagetype, tVar, h5, i6);
        } else {
            return tVar.H(i6);
        }
    }

    public /* bridge */ /* synthetic */ F0 toBuilder() {
        return toBuilder();
    }

    public final <Type> Type getExtension(E e9, int i6) {
        Z access$000 = C0656b0.access$000(e9);
        verifyExtensionContainingType(access$000);
        P p5 = this.extensions;
        Y y8 = access$000.f14467d;
        p5.getClass();
        if (y8.f14458c) {
            Object obj = p5.f14432a.get(y8);
            if (obj != null) {
                return access$000.a(((List) obj).get(i6));
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }
}
