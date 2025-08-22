package com.facebook.stetho.websocket;

import com.facebook.stetho.common.Utf8Charset;

class FrameHelper {
    public static Frame createBinaryFrame(byte[] bArr) {
        return createSimpleFrame((byte) 2, bArr);
    }

    public static Frame createCloseFrame(int i6, String str) {
        byte[] bArr;
        int i9;
        if (str != null) {
            bArr = Utf8Charset.encodeUTF8(str);
            i9 = bArr.length + 2;
        } else {
            bArr = null;
            i9 = 2;
        }
        byte[] bArr2 = new byte[i9];
        bArr2[0] = (byte) ((i6 >> 8) & 255);
        bArr2[1] = (byte) (i6 & 255);
        if (bArr != null) {
            System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        }
        return createSimpleFrame((byte) 8, bArr2);
    }

    public static Frame createPingFrame(byte[] bArr, int i6) {
        return createSimpleFrame((byte) 9, bArr, i6);
    }

    public static Frame createPongFrame(byte[] bArr, int i6) {
        return createSimpleFrame((byte) 10, bArr, i6);
    }

    private static Frame createSimpleFrame(byte b9, byte[] bArr) {
        return createSimpleFrame(b9, bArr, bArr.length);
    }

    public static Frame createTextFrame(String str) {
        return createSimpleFrame((byte) 1, Utf8Charset.encodeUTF8(str));
    }

    private static Frame createSimpleFrame(byte b9, byte[] bArr, int i6) {
        Frame frame = new Frame();
        frame.fin = true;
        frame.hasMask = false;
        frame.opcode = b9;
        frame.payloadLen = (long) i6;
        frame.payloadData = bArr;
        return frame;
    }
}
