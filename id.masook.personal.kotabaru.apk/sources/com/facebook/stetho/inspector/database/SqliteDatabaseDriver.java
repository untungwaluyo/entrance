package com.facebook.stetho.inspector.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver;
import com.facebook.stetho.inspector.protocol.module.DatabaseDescriptor;
import com.facebook.stetho.inspector.protocol.module.DatabaseDriver2;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class SqliteDatabaseDriver extends DatabaseDriver2<SqliteDatabaseDescriptor> {
    private static final String[] UNINTERESTING_FILENAME_SUFFIXES = {"-journal", "-shm", "-uid", "-wal"};
    private final DatabaseConnectionProvider mDatabaseConnectionProvider;
    private final DatabaseFilesProvider mDatabaseFilesProvider;

    public static class SqliteDatabaseDescriptor implements DatabaseDescriptor {
        public final File file;

        public SqliteDatabaseDescriptor(File file2) {
            this.file = file2;
        }

        public String name() {
            return this.file.getName();
        }
    }

    @Deprecated
    public SqliteDatabaseDriver(Context context) {
        this(context, new DefaultDatabaseFilesProvider(context), new DefaultDatabaseConnectionProvider());
    }

    private <T> T executeInsert(SQLiteDatabase sQLiteDatabase, String str, BaseDatabaseDriver.ExecuteResultHandler<T> executeResultHandler) {
        return executeResultHandler.handleInsert(sQLiteDatabase.compileStatement(str).executeInsert());
    }

    private <T> T executeRawQuery(SQLiteDatabase sQLiteDatabase, String str, BaseDatabaseDriver.ExecuteResultHandler<T> executeResultHandler) {
        sQLiteDatabase.execSQL(str);
        return executeResultHandler.handleRawQuery();
    }

    private <T> T executeSelect(SQLiteDatabase sQLiteDatabase, String str, BaseDatabaseDriver.ExecuteResultHandler<T> executeResultHandler) {
        Cursor rawQuery = sQLiteDatabase.rawQuery(str, (String[]) null);
        try {
            return executeResultHandler.handleSelect(rawQuery);
        } finally {
            rawQuery.close();
        }
    }

    private <T> T executeUpdateDelete(SQLiteDatabase sQLiteDatabase, String str, BaseDatabaseDriver.ExecuteResultHandler<T> executeResultHandler) {
        return executeResultHandler.handleUpdateDelete(sQLiteDatabase.compileStatement(str).executeUpdateDelete());
    }

    private static String getFirstWord(String str) {
        String trim = str.trim();
        int indexOf = trim.indexOf(32);
        if (indexOf >= 0) {
            return trim.substring(0, indexOf);
        }
        return trim;
    }

    private SQLiteDatabase openDatabase(SqliteDatabaseDescriptor sqliteDatabaseDescriptor) {
        Util.throwIfNull(sqliteDatabaseDescriptor);
        return this.mDatabaseConnectionProvider.openDatabase(sqliteDatabaseDescriptor.file);
    }

    private static String removeSuffix(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.endsWith(str2)) {
                return str.substring(0, str.length() - str2.length());
            }
        }
        return str;
    }

    public static List<File> tidyDatabaseList(List<File> list) {
        HashSet hashSet = new HashSet(list);
        ArrayList arrayList = new ArrayList();
        for (File next : list) {
            String path = next.getPath();
            String removeSuffix = removeSuffix(path, UNINTERESTING_FILENAME_SUFFIXES);
            if (removeSuffix.equals(path) || !hashSet.contains(new File(removeSuffix))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<SqliteDatabaseDescriptor> getDatabaseNames() {
        ArrayList arrayList = new ArrayList();
        List<File> databaseFiles = this.mDatabaseFilesProvider.getDatabaseFiles();
        Collections.sort(databaseFiles);
        for (File sqliteDatabaseDescriptor : tidyDatabaseList(databaseFiles)) {
            arrayList.add(new SqliteDatabaseDescriptor(sqliteDatabaseDescriptor));
        }
        return arrayList;
    }

    @Deprecated
    public SqliteDatabaseDriver(Context context, DatabaseFilesProvider databaseFilesProvider) {
        this(context, databaseFilesProvider, new DefaultDatabaseConnectionProvider());
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:35:0x0074=Splitter:B:35:0x0074, B:43:0x0088=Splitter:B:43:0x0088} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse executeSQL(com.facebook.stetho.inspector.database.SqliteDatabaseDriver.SqliteDatabaseDescriptor r8, java.lang.String r9, com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver.ExecuteResultHandler<com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse> r10) {
        /*
            r7 = this;
            com.facebook.stetho.common.Util.throwIfNull(r9)
            com.facebook.stetho.common.Util.throwIfNull(r10)
            android.database.sqlite.SQLiteDatabase r8 = r7.openDatabase(r8)
            java.lang.String r0 = getFirstWord(r9)     // Catch:{ all -> 0x0029 }
            java.lang.String r0 = r0.toUpperCase()     // Catch:{ all -> 0x0029 }
            int r1 = r0.hashCode()     // Catch:{ all -> 0x0029 }
            r2 = 2
            r3 = 4
            r4 = 3
            r5 = 5
            r6 = 1
            switch(r1) {
                case -2130463047: goto L_0x0053;
                case -1926899396: goto L_0x0049;
                case -1852692228: goto L_0x003f;
                case -1785516855: goto L_0x0035;
                case -591179561: goto L_0x002b;
                case 2012838315: goto L_0x001f;
                default: goto L_0x001e;
            }     // Catch:{ all -> 0x0029 }
        L_0x001e:
            goto L_0x005d
        L_0x001f:
            java.lang.String r1 = "DELETE"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x005d
            r0 = 1
            goto L_0x005e
        L_0x0029:
            r9 = move-exception
            goto L_0x0092
        L_0x002b:
            java.lang.String r1 = "EXPLAIN"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x005d
            r0 = 5
            goto L_0x005e
        L_0x0035:
            java.lang.String r1 = "UPDATE"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x005d
            r0 = 0
            goto L_0x005e
        L_0x003f:
            java.lang.String r1 = "SELECT"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x005d
            r0 = 3
            goto L_0x005e
        L_0x0049:
            java.lang.String r1 = "PRAGMA"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x005d
            r0 = 4
            goto L_0x005e
        L_0x0053:
            java.lang.String r1 = "INSERT"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x005d
            r0 = 2
            goto L_0x005e
        L_0x005d:
            r0 = -1
        L_0x005e:
            if (r0 == 0) goto L_0x0088
            if (r0 == r6) goto L_0x0088
            if (r0 == r2) goto L_0x007e
            if (r0 == r4) goto L_0x0074
            if (r0 == r3) goto L_0x0074
            if (r0 == r5) goto L_0x0074
            java.lang.Object r9 = r7.executeRawQuery(r8, r9, r10)     // Catch:{ all -> 0x0029 }
            com.facebook.stetho.inspector.protocol.module.Database$ExecuteSQLResponse r9 = (com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse) r9     // Catch:{ all -> 0x0029 }
            r8.close()
            return r9
        L_0x0074:
            java.lang.Object r9 = r7.executeSelect(r8, r9, r10)     // Catch:{ all -> 0x0029 }
            com.facebook.stetho.inspector.protocol.module.Database$ExecuteSQLResponse r9 = (com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse) r9     // Catch:{ all -> 0x0029 }
            r8.close()
            return r9
        L_0x007e:
            java.lang.Object r9 = r7.executeInsert(r8, r9, r10)     // Catch:{ all -> 0x0029 }
            com.facebook.stetho.inspector.protocol.module.Database$ExecuteSQLResponse r9 = (com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse) r9     // Catch:{ all -> 0x0029 }
            r8.close()
            return r9
        L_0x0088:
            java.lang.Object r9 = r7.executeUpdateDelete(r8, r9, r10)     // Catch:{ all -> 0x0029 }
            com.facebook.stetho.inspector.protocol.module.Database$ExecuteSQLResponse r9 = (com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse) r9     // Catch:{ all -> 0x0029 }
            r8.close()
            return r9
        L_0x0092:
            r8.close()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.inspector.database.SqliteDatabaseDriver.executeSQL(com.facebook.stetho.inspector.database.SqliteDatabaseDriver$SqliteDatabaseDescriptor, java.lang.String, com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver$ExecuteResultHandler):com.facebook.stetho.inspector.protocol.module.Database$ExecuteSQLResponse");
    }

    public List<String> getTableNames(SqliteDatabaseDescriptor sqliteDatabaseDescriptor) {
        Cursor rawQuery;
        SQLiteDatabase openDatabase = openDatabase(sqliteDatabaseDescriptor);
        try {
            rawQuery = openDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type IN (?, ?)", new String[]{"table", "view"});
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                arrayList.add(rawQuery.getString(0));
            }
            rawQuery.close();
            openDatabase.close();
            return arrayList;
        } catch (Throwable th) {
            openDatabase.close();
            throw th;
        }
    }

    public SqliteDatabaseDriver(Context context, DatabaseFilesProvider databaseFilesProvider, DatabaseConnectionProvider databaseConnectionProvider) {
        super(context);
        this.mDatabaseFilesProvider = databaseFilesProvider;
        this.mDatabaseConnectionProvider = databaseConnectionProvider;
    }
}
