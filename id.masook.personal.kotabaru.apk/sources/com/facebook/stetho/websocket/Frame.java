package com.facebook.stetho.websocket;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.j;

class Frame {
    public static final byte OPCODE_BINARY_FRAME = 2;
    public static final byte OPCODE_CONNECTION_CLOSE = 8;
    public static final byte OPCODE_CONNECTION_PING = 9;
    public static final byte OPCODE_CONNECTION_PONG = 10;
    public static final byte OPCODE_TEXT_FRAME = 1;
    public boolean fin;
    public boolean hasMask;
    public byte[] maskingKey;
    public byte opcode;
    public byte[] payloadData;
    public long payloadLen;
    public boolean rsv1;
    public boolean rsv2;
    public boolean rsv3;

    private void decodeFirstByte(byte b9) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if ((b9 & 128) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.fin = z9;
        if ((b9 & 64) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.rsv1 = z10;
        if ((b9 & 32) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.rsv2 = z11;
        if ((b9 & 16) != 0) {
            z12 = true;
        }
        this.rsv3 = z12;
        this.opcode = (byte) (b9 & 15);
    }

    private long decodeLength(byte b9, InputStream inputStream) {
        if (b9 <= 125) {
            return (long) b9;
        }
        if (b9 == 126) {
            return (long) (((readByteOrThrow(inputStream) & 255) << 8) | (readByteOrThrow(inputStream) & 255));
        }
        if (b9 == Byte.MAX_VALUE) {
            long j = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                j = (j << 8) | ((long) (readByteOrThrow(inputStream) & 255));
            }
            return j;
        }
        throw new IOException(j.e(b9, "Unexpected length byte: "));
    }

    private static byte[] decodeMaskingKey(InputStream inputStream) {
        byte[] bArr = new byte[4];
        readBytesOrThrow(inputStream, bArr, 0, 4);
        return bArr;
    }

    private byte encodeFirstByte() {
        byte b9;
        if (this.fin) {
            b9 = (byte) 128;
        } else {
            b9 = 0;
        }
        if (this.rsv1) {
            b9 = (byte) (b9 | 64);
        }
        if (this.rsv2) {
            b9 = (byte) (b9 | 32);
        }
        if (this.rsv3) {
            b9 = (byte) (b9 | 16);
        }
        return (byte) (b9 | (this.opcode & 15));
    }

    private static byte[] encodeLength(long j) {
        long j5 = j;
        if (j5 <= 125) {
            return new byte[]{(byte) ((int) j5)};
        } else if (j5 <= 65535) {
            return new byte[]{126, (byte) ((int) ((j5 >> 8) & 255)), (byte) ((int) (j5 & 255))};
        } else {
            return new byte[]{Byte.MAX_VALUE, (byte) ((int) ((j5 >> 56) & 255)), (byte) ((int) ((j5 >> 48) & 255)), (byte) ((int) ((j5 >> 40) & 255)), (byte) ((int) ((j5 >> 32) & 255)), (byte) ((int) ((j5 >> 24) & 255)), (byte) ((int) ((j5 >> 16) & 255)), (byte) ((int) ((j5 >> 8) & 255)), (byte) ((int) (j5 & 255))};
        }
    }

    private static byte readByteOrThrow(InputStream inputStream) {
        int read = inputStream.read();
        if (read != -1) {
            return (byte) read;
        }
        throw new EOFException();
    }

    private static void readBytesOrThrow(InputStream inputStream, byte[] bArr, int i6, int i9) {
        while (i9 > 0) {
            int read = inputStream.read(bArr, i6, i9);
            if (read != -1) {
                i9 -= read;
                i6 += read;
            } else {
                throw new EOFException();
            }
        }
    }

    public void readFrom(BufferedInputStream bufferedInputStream) {
        boolean z9;
        byte[] bArr;
        decodeFirstByte(readByteOrThrow(bufferedInputStream));
        byte readByteOrThrow = readByteOrThrow(bufferedInputStream);
        if ((readByteOrThrow & 128) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.hasMask = z9;
        this.payloadLen = decodeLength((byte) (readByteOrThrow & -129), bufferedInputStream);
        if (this.hasMask) {
            bArr = decodeMaskingKey(bufferedInputStream);
        } else {
            bArr = null;
        }
        this.maskingKey = bArr;
        long j = this.payloadLen;
        byte[] bArr2 = new byte[((int) j)];
        this.payloadData = bArr2;
        readBytesOrThrow(bufferedInputStream, bArr2, 0, (int) j);
        MaskingHelper.unmask(this.maskingKey, this.payloadData, 0, (int) this.payloadLen);
    }

    public void writeTo(BufferedOutputStream bufferedOutputStream) {
        bufferedOutputStream.write(encodeFirstByte());
        byte[] encodeLength = encodeLength(this.payloadLen);
        if (this.hasMask) {
            encodeLength[0] = (byte) (encodeLength[0] | 128);
        }
        bufferedOutputStream.write(encodeLength, 0, encodeLength.length);
        if (!this.hasMask) {
            bufferedOutputStream.write(this.payloadData, 0, (int) this.payloadLen);
            return;
        }
        throw new UnsupportedOperationException("Writing masked data not implemented");
    }
}
