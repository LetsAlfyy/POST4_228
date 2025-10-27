package com.example.post4_228;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "DataWarga.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_WARGA = "warga";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAMA = "nama";
    private static final String COLUMN_NIK = "nik";
    private static final String COLUMN_KABUPATEN = "kabupaten";
    private static final String COLUMN_KECAMATAN = "kecamatan";
    private static final String COLUMN_DESA = "desa";
    private static final String COLUMN_RT = "rt";
    private static final String COLUMN_RW = "rw";
    private static final String COLUMN_JENIS_KELAMIN = "jenis_kelamin";
    private static final String COLUMN_STATUS_PERNIKAHAN = "status_pernikahan";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE_WARGA = "CREATE TABLE " + TABLE_WARGA + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_NAMA + " TEXT,"
                + COLUMN_NIK + " TEXT UNIQUE,"
                + COLUMN_KABUPATEN + " TEXT,"
                + COLUMN_KECAMATAN + " TEXT,"
                + COLUMN_DESA + " TEXT,"
                + COLUMN_RT + " TEXT,"
                + COLUMN_RW + " TEXT,"
                + COLUMN_JENIS_KELAMIN + " TEXT,"
                + COLUMN_STATUS_PERNIKAHAN + " TEXT"
                + ")";
        db.execSQL(CREATE_TABLE_WARGA);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_WARGA);
        onCreate(db);
    }

    // Tambah data warga
    public long addWarga(Warga warga) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_NAMA, warga.getNama());
        values.put(COLUMN_NIK, warga.getNik());
        values.put(COLUMN_KABUPATEN, warga.getKabupaten());
        values.put(COLUMN_KECAMATAN, warga.getKecamatan());
        values.put(COLUMN_DESA, warga.getDesa());
        values.put(COLUMN_RT, warga.getRt());
        values.put(COLUMN_RW, warga.getRw());
        values.put(COLUMN_JENIS_KELAMIN, warga.getJenisKelamin());
        values.put(COLUMN_STATUS_PERNIKAHAN, warga.getStatusPernikahan());

        long id = db.insert(TABLE_WARGA, null, values);
        db.close();
        return id;
    }

    // Ambil semua data warga
    public List<Warga> getAllWarga() {
        List<Warga> wargaList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_WARGA + " ORDER BY " + COLUMN_ID + " DESC";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Warga warga = new Warga();
                warga.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                warga.setNama(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAMA)));
                warga.setNik(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NIK)));
                warga.setKabupaten(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_KABUPATEN)));
                warga.setKecamatan(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_KECAMATAN)));
                warga.setDesa(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESA)));
                warga.setRt(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RT)));
                warga.setRw(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RW)));
                warga.setJenisKelamin(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_JENIS_KELAMIN)));
                warga.setStatusPernikahan(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS_PERNIKAHAN)));

                wargaList.add(warga);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return wargaList;
    }

    // Hapus semua data
    public void deleteAllWarga() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_WARGA, null, null);
        db.close();
    }

    // Cek apakah tabel kosong
    public boolean isTableEmpty() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_WARGA, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count == 0;
    }

    // Get database instance untuk App Inspection
    public SQLiteDatabase getReadableDatabase() {
        return super.getReadableDatabase();
    }

    public SQLiteDatabase getWritableDatabase() {
        return super.getWritableDatabase();
    }
}