package com.facebook.stetho.websocket;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.j;

class WebSocketSession implements SimpleSession {
    /* access modifiers changed from: private */
    public final SimpleEndpoint mEndpoint;
    private final WriteCallback mErrorForwardingWriteCallback = new WriteCallback() {
        public void onFailure(IOException iOException) {
            WebSocketSession.this.signalError(iOException);
        }

        public void onSuccess() {
        }
    };
    private AtomicBoolean mIsOpen = new AtomicBoolean(false);
    private final ReadCallback mReadCallback = new ReadCallback() {
        private void handleBinaryFrame(byte[] bArr, int i6) {
            WebSocketSession.this.mEndpoint.onMessage(WebSocketSession.this, bArr, i6);
        }

        private void handleClose(byte[] bArr, int i6) {
            String str;
            byte b9;
            if (i6 >= 2) {
                b9 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
                if (i6 > 2) {
                    str = new String(bArr, 2, i6 - 2);
                } else {
                    str = null;
                }
            } else {
                b9 = 1006;
                str = "Unparseable close frame";
            }
            if (!WebSocketSession.this.mSentClose) {
                WebSocketSession.this.sendClose(CloseCodes.NORMAL_CLOSURE, "Received close frame");
            }
            WebSocketSession.this.markAndSignalClosed(b9, str);
        }

        private void handlePing(byte[] bArr, int i6) {
            WebSocketSession.this.doWrite(FrameHelper.createPongFrame(bArr, i6));
        }

        private void handlePong(byte[] bArr, int i6) {
        }

        private void handleTextFrame(byte[] bArr, int i6) {
            WebSocketSession.this.mEndpoint.onMessage(WebSocketSession.this, new String(bArr, 0, i6));
        }

        public void onCompleteFrame(byte b9, byte[] bArr, int i6) {
            if (b9 == 1) {
                handleTextFrame(bArr, i6);
            } else if (b9 != 2) {
                switch (b9) {
                    case 8:
                        handleClose(bArr, i6);
                        return;
                    case 9:
                        handlePing(bArr, i6);
                        return;
                    case 10:
                        handlePong(bArr, i6);
                        return;
                    default:
                        WebSocketSession.this.signalError(new IOException(j.e(b9, "Unsupported frame opcode=")));
                        return;
                }
            } else {
                handleBinaryFrame(bArr, i6);
            }
        }
    };
    private final ReadHandler mReadHandler;
    /* access modifiers changed from: private */
    public volatile boolean mSentClose;
    private final WriteHandler mWriteHandler;

    public WebSocketSession(InputStream inputStream, OutputStream outputStream, SimpleEndpoint simpleEndpoint) {
        this.mReadHandler = new ReadHandler(inputStream, simpleEndpoint);
        this.mWriteHandler = new WriteHandler(outputStream);
        this.mEndpoint = simpleEndpoint;
    }

    /* access modifiers changed from: private */
    public void doWrite(Frame frame) {
        if (!signalErrorIfNotOpen()) {
            this.mWriteHandler.write(frame, this.mErrorForwardingWriteCallback);
        }
    }

    /* access modifiers changed from: private */
    public void sendClose(int i6, String str) {
        doWrite(FrameHelper.createCloseFrame(i6, str));
        markSentClose();
    }

    /* access modifiers changed from: private */
    public void signalError(IOException iOException) {
        this.mEndpoint.onError(this, iOException);
    }

    private boolean signalErrorIfNotOpen() {
        if (isOpen()) {
            return false;
        }
        signalError(new IOException("Session is closed"));
        return true;
    }

    public void close(int i6, String str) {
        sendClose(i6, str);
        markAndSignalClosed(i6, str);
    }

    public void handle() {
        markAndSignalOpen();
        try {
            this.mReadHandler.readLoop(this.mReadCallback);
        } catch (EOFException unused) {
            markAndSignalClosed(CloseCodes.UNEXPECTED_CONDITION, "EOF while reading");
        } catch (IOException e9) {
            markAndSignalClosed(CloseCodes.CLOSED_ABNORMALLY, (String) null);
            throw e9;
        }
    }

    public boolean isOpen() {
        return this.mIsOpen.get();
    }

    public void markAndSignalClosed(int i6, String str) {
        if (this.mIsOpen.getAndSet(false)) {
            this.mEndpoint.onClose(this, i6, str);
        }
    }

    public void markAndSignalOpen() {
        if (!this.mIsOpen.getAndSet(true)) {
            this.mEndpoint.onOpen(this);
        }
    }

    public void markSentClose() {
        this.mSentClose = true;
    }

    public void sendBinary(byte[] bArr) {
        doWrite(FrameHelper.createBinaryFrame(bArr));
    }

    public void sendText(String str) {
        doWrite(FrameHelper.createTextFrame(str));
    }
}
