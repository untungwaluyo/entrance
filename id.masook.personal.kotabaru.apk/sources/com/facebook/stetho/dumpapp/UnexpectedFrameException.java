package com.facebook.stetho.dumpapp;

class UnexpectedFrameException extends DumpappFramingException {
    public UnexpectedFrameException(byte b9, byte b10) {
        super("Expected '" + b9 + "', got: '" + b10 + "'");
    }
}
