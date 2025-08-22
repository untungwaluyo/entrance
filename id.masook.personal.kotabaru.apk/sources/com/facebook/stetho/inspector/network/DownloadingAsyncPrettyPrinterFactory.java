package com.facebook.stetho.inspector.network;

import android.support.v4.media.session.h;
import com.facebook.stetho.common.Util;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import z.e;

public abstract class DownloadingAsyncPrettyPrinterFactory implements AsyncPrettyPrinterFactory {

    public class MatchResult {
        private final PrettyPrinterDisplayType mDisplayType;
        private final String mSchemaUri;

        public MatchResult(String str, PrettyPrinterDisplayType prettyPrinterDisplayType) {
            this.mSchemaUri = str;
            this.mDisplayType = prettyPrinterDisplayType;
        }

        public PrettyPrinterDisplayType getDisplayType() {
            return this.mDisplayType;
        }

        public String getSchemaUri() {
            return this.mSchemaUri;
        }
    }

    public static class Request implements Callable<String> {
        private URL url;

        public Request(URL url2) {
            this.url = url2;
        }

        public String call() {
            HttpURLConnection httpURLConnection = (HttpURLConnection) this.url.openConnection();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    return Util.readAsUTF8(inputStream);
                } finally {
                    inputStream.close();
                }
            } else {
                StringBuilder r7 = h.r(responseCode, "Got status code: ", " while downloading schema with url: ");
                r7.append(this.url.toString());
                throw new IOException(r7.toString());
            }
        }
    }

    /* access modifiers changed from: private */
    public static void doErrorPrint(PrintWriter printWriter, InputStream inputStream, String str) {
        StringBuilder c9 = e.c(str, "\n");
        c9.append(Util.readAsUTF8(inputStream));
        printWriter.print(c9.toString());
    }

    private static AsyncPrettyPrinter getErrorAsyncPrettyPrinter(final String str, final String str2) {
        return new AsyncPrettyPrinter() {
            public PrettyPrinterDisplayType getPrettifiedType() {
                return PrettyPrinterDisplayType.TEXT;
            }

            public void printTo(PrintWriter printWriter, InputStream inputStream) {
                DownloadingAsyncPrettyPrinterFactory.doErrorPrint(printWriter, inputStream, "[Failed to parse header: " + str + " : " + str2 + " ]");
            }
        };
    }

    private static URL parseURL(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public abstract void doPrint(PrintWriter printWriter, InputStream inputStream, String str);

    public AsyncPrettyPrinter getInstance(String str, String str2) {
        final MatchResult matchAndParseHeader = matchAndParseHeader(str, str2);
        if (matchAndParseHeader == null) {
            return null;
        }
        URL parseURL = parseURL(matchAndParseHeader.getSchemaUri());
        if (parseURL == null) {
            return getErrorAsyncPrettyPrinter(str, str2);
        }
        ExecutorService executorService = AsyncPrettyPrinterExecutorHolder.getExecutorService();
        if (executorService == null) {
            return null;
        }
        final Future submit = executorService.submit(new Request(parseURL));
        return new AsyncPrettyPrinter() {
            public PrettyPrinterDisplayType getPrettifiedType() {
                return matchAndParseHeader.getDisplayType();
            }

            /* JADX WARNING: Code restructure failed: missing block: B:17:0x003f, code lost:
                com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory.access$000(r5, r6, "Encountered spurious interrupt while downloading schema for pretty printing: " + r0.getMessage());
             */
            /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
                return;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:7:0x0012, code lost:
                r0 = move-exception;
             */
            /* JADX WARNING: Removed duplicated region for block: B:7:0x0012 A[Catch:{ ExecutionException -> 0x0014, InterruptedException -> 0x0012, InterruptedException -> 0x0012, ExecutionException -> 0x0010 }, ExcHandler: InterruptedException (r0v3 'e' java.lang.InterruptedException A[CUSTOM_DECLARE, Catch:{  }]), Splitter:B:1:0x0002] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void printTo(java.io.PrintWriter r5, java.io.InputStream r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "Cannot successfully download schema: "
                    java.util.concurrent.Future r1 = r4     // Catch:{ ExecutionException -> 0x0014, InterruptedException -> 0x0012 }
                    java.lang.Object r1 = r1.get()     // Catch:{ ExecutionException -> 0x0014, InterruptedException -> 0x0012 }
                    java.lang.String r1 = (java.lang.String) r1     // Catch:{ ExecutionException -> 0x0014, InterruptedException -> 0x0012 }
                    com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory r0 = com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory.this     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    r0.doPrint(r5, r6, r1)     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    goto L_0x0054
                L_0x0010:
                    r5 = move-exception
                    goto L_0x0036
                L_0x0012:
                    r0 = move-exception
                    goto L_0x003f
                L_0x0014:
                    r1 = move-exception
                    java.lang.Throwable r2 = r1.getCause()     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    java.lang.Class<java.io.IOException> r3 = java.io.IOException.class
                    boolean r2 = r3.isInstance(r2)     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    if (r2 == 0) goto L_0x0035
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    r2.<init>(r0)     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    java.lang.String r0 = r1.getMessage()     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    r2.append(r0)     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    java.lang.String r0 = r2.toString()     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory.doErrorPrint(r5, r6, r0)     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                    return
                L_0x0035:
                    throw r1     // Catch:{ InterruptedException -> 0x0012, ExecutionException -> 0x0010 }
                L_0x0036:
                    java.lang.Throwable r5 = r5.getCause()
                    java.lang.RuntimeException r5 = com.facebook.stetho.common.ExceptionUtil.propagate(r5)
                    throw r5
                L_0x003f:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r2 = "Encountered spurious interrupt while downloading schema for pretty printing: "
                    r1.<init>(r2)
                    java.lang.String r0 = r0.getMessage()
                    r1.append(r0)
                    java.lang.String r0 = r1.toString()
                    com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory.doErrorPrint(r5, r6, r0)
                L_0x0054:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory.AnonymousClass1.printTo(java.io.PrintWriter, java.io.InputStream):void");
            }
        };
    }

    public abstract MatchResult matchAndParseHeader(String str, String str2);
}
