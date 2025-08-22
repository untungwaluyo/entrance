package com.facebook.stetho.inspector.database;

import android.database.sqlite.SQLiteDatabase;

public abstract class SQLiteDatabaseCompat {
    public static final int ENABLE_FOREIGN_KEY_CONSTRAINTS = 2;
    public static final int ENABLE_WRITE_AHEAD_LOGGING = 1;
    private static final SQLiteDatabaseCompat sInstance = new JellyBeanAndBeyondImpl();

    public static class IceCreamSandwichImpl extends SQLiteDatabaseCompat {
        private IceCreamSandwichImpl() {
        }

        public void enableFeatures(int i6, SQLiteDatabase sQLiteDatabase) {
            if ((i6 & 1) != 0) {
                sQLiteDatabase.enableWriteAheadLogging();
            }
            if ((i6 & 2) != 0) {
                sQLiteDatabase.execSQL("PRAGMA foreign_keys = ON");
            }
        }

        public int provideOpenFlags(int i6) {
            return 0;
        }
    }

    public static class JellyBeanAndBeyondImpl extends SQLiteDatabaseCompat {
        private JellyBeanAndBeyondImpl() {
        }

        public void enableFeatures(int i6, SQLiteDatabase sQLiteDatabase) {
            if ((i6 & 2) != 0) {
                sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
            }
        }

        public int provideOpenFlags(int i6) {
            return (i6 & 1) != 0 ? 536870912 : 0;
        }
    }

    public @interface SQLiteOpenOptions {
    }

    public static SQLiteDatabaseCompat getInstance() {
        return sInstance;
    }

    public abstract void enableFeatures(int i6, SQLiteDatabase sQLiteDatabase);

    public abstract int provideOpenFlags(int i6);
}
