package com.example.workerapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "HiringDB";
    private static final int DATABASE_VERSION = 3; // bumped version

    // Hiring Person Table
    private static final String TABLE_USERS = "hiring_person";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_MOBILE = "mobile";
    private static final String COLUMN_ADDRESS = "address";

    // Worker Table
    private static final String TABLE_WORKERS = "workers";
    private static final String WORKER_ID = "id";
    private static final String WORKER_NAME = "name";
    private static final String WORKER_EMAIL = "email";
    private static final String WORKER_PASSWORD = "password";  //  added
    private static final String WORKER_MOBILE = "mobile";
    private static final String WORKER_AGE = "age";
    private static final String WORKER_ADDRESS = "address";
    private static final String WORKER_EDUCATION = "education";
    private static final String WORKER_SKILLS = "skills";
    private static final String WORKER_EXPERIENCE = "experience";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Hiring Person Table
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_NAME + " TEXT,"
                + COLUMN_EMAIL + " TEXT,"
                + COLUMN_PASSWORD + " TEXT,"
                + COLUMN_MOBILE + " TEXT,"
                + COLUMN_ADDRESS + " TEXT" + ")";
        db.execSQL(CREATE_USERS_TABLE);

        // Worker Table
        String CREATE_WORKERS_TABLE = "CREATE TABLE " + TABLE_WORKERS + "("
                + WORKER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + WORKER_NAME + " TEXT,"
                + WORKER_EMAIL + " TEXT,"
                + WORKER_PASSWORD + " TEXT,"   // included
                + WORKER_MOBILE + " TEXT,"
                + WORKER_AGE + " TEXT,"
                + WORKER_ADDRESS + " TEXT,"
                + WORKER_EDUCATION + " TEXT,"
                + WORKER_SKILLS + " TEXT,"
                + WORKER_EXPERIENCE + " TEXT" + ")";
        db.execSQL(CREATE_WORKERS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_WORKERS);
        onCreate(db);
    }

    // ==================== Hiring Person ====================
    public boolean insertUser(String name, String email, String password, String mobile, String address) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_MOBILE, mobile);
        values.put(COLUMN_ADDRESS, address);
        long result = db.insert(TABLE_USERS, null, values);
        db.close();
        return result != -1;
    }


    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_NAME + "=? AND " + COLUMN_PASSWORD + "=?", new String[]{username, password});
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        db.close();
        return exists;
    }

    // ==================== Worker ====================
    public boolean insertWorker(String name, String email, String password, String mobile, String age,
                                String address, String education, String skills, String experience) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(WORKER_NAME, name);
        values.put(WORKER_EMAIL, email);
        values.put(WORKER_PASSWORD, password);
        values.put(WORKER_MOBILE, mobile);
        values.put(WORKER_AGE, age);
        values.put(WORKER_ADDRESS, address);
        values.put(WORKER_EDUCATION, education);
        values.put(WORKER_SKILLS, skills);
        values.put(WORKER_EXPERIENCE, experience);
        long result = db.insert(TABLE_WORKERS, null, values);
        db.close();
        return result != -1;
    }


    public Cursor getUserByName(String Username) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_NAME + "=?", new String[]{Username});
    }

    public Cursor getWorkerByName(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_WORKERS + " WHERE " + WORKER_NAME + "=?", new String[]{username});
    }


    public Cursor searchAll(String query) {
        SQLiteDatabase db = this.getReadableDatabase();

        String sql = "SELECT name, mobile, age, address, skills, experience, 'worker' as type FROM " + TABLE_WORKERS +
                " WHERE " + WORKER_NAME + " LIKE ? OR " + WORKER_MOBILE + " LIKE ? OR " + WORKER_SKILLS + " LIKE ? " +
                " UNION " +
                "SELECT name, mobile, NULL as age, address, NULL as skills, NULL as experience, 'user' as type FROM " + TABLE_USERS +
                " WHERE " + COLUMN_NAME + " LIKE ? OR " + COLUMN_MOBILE + " LIKE ?";

        return db.rawQuery(sql,
                new String[]{
                        "%" + query + "%", "%" + query + "%", "%" + query + "%",   // workers
                        "%" + query + "%", "%" + query + "%"                      // users
                });
    }


    // ==================== Get Agriculture Workers ====================
    public Cursor getAgricultureWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        // search by skills column
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Agriculture%"}
        );
    }

    // ==================== Get Plumber Workers ====================
    public Cursor getPlumberWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Plumber%"}
        );
    }

    // ==================== Get Electrician Workers ====================
    public Cursor getElectricianWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Electrician%"}
        );
    }

    // ==================== Get Painter Workers ====================
    public Cursor getPainterWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Painter%"}
        );
    }

    // ==================== Get Mehendi Artist Workers ====================
    public Cursor getMehendiWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Mehendi Artist%"}
        );
    }


    // ==================== Get Event Manager Workers ====================
    public Cursor getEventManagerWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Event Manager%"}
        );
    }

    // ==================== Get Security Guard Workers ====================
    public Cursor getSecurityWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Security Guard%"}
        );
    }


    // ==================== Get Maid Workers ====================
    public Cursor getMaidWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Maid%"}
        );
    }

    // ==================== Get Sweeper Workers ====================
    public Cursor getSweeperWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Sweeper%"}
        );
    }

    // ==================== Get Cook Workers ====================
    public Cursor getCookWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Cook%"}
        );
    }

    // ==================== Get Pest Control Workers ====================
    public Cursor getPestControlWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Pest Control%"}
        );
    }

    // ==================== Get Gardener Workers ====================
    public Cursor getGardenerWorkers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, mobile, age, address, education, skills, experience " +
                        "FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_SKILLS + " LIKE ?",
                new String[]{"%Gardener%"}
        );
    }










    // ==================== Login Check ====================

    public String checkLogin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        // Check user login
        Cursor cursorUser = db.rawQuery("SELECT * FROM " + TABLE_USERS +
                        " WHERE " + COLUMN_NAME + "=? AND " + COLUMN_PASSWORD + "=?",
                new String[]{username, password});
        if (cursorUser.moveToFirst()) {
            cursorUser.close();
            return "user";
        }

        // Check worker login
        Cursor cursorWorker = db.rawQuery("SELECT * FROM " + TABLE_WORKERS +
                        " WHERE " + WORKER_NAME + "=? AND " + WORKER_PASSWORD + "=?",
                new String[]{username, password});
        if (cursorWorker.moveToFirst()) {
            cursorWorker.close();
            return "worker";
        }

        return "invalid";
    }
}
