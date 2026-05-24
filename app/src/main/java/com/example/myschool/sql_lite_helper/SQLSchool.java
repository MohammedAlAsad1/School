package com.example.myschool.sql_lite_helper;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SQLSchool {
    private Context context;  // هنا علشان نعرف المتغير الذي يحدد في الواجهة الحالية التي تريد استخدام قواعد البيانات
    private SQLiteDatabase db; // هنا علشان نعرف المتغير الذي يخزن قواعد البيانات
    private String SCHOOL_TABLE = "school_tbl"; // هنا علشان نعرف المتغير الذي يعرف جدول قواعد البيانات

    private List<SCHOOL> schoolList = new ArrayList<>(); // هنا لتعريف المصفوفه التي سيتم اداراجها للجدول
    private Object name;

    public SQLSchool(Context context) { // هنا نعمل كونستركسر ويكون اسمه مثل اسم الكلاس
        this.context = context;
        // انشاء مجلد الذي ستحفظ به قاعدة البيانات
        String path = context.getExternalCacheDir() + "/databases/";
        File folder = new File(path);
        if (!folder.exists()) {
            folder.mkdir();
        }
        // هنا مسار لقاعدة البيانات داخل المجلد
        String pathDatabase = context.getExternalCacheDir() + "/databases/data.db";
        // هنا إنشاء قاعدة البيانات  داخل مسار قاعدة البيانات
        this.db = context.openOrCreateDatabase(pathDatabase, 0, null);
        // هنا
        createNoteTable();
    }

    private void createNoteTable() {
    }

    // انشاء الجدول الذي ستحفظ به قاعدة البيانات حسب المغيرات في المجلد modle الكلاس Note
    public void createSchoolTable() {

        db.execSQL("create table if not exists " + SCHOOL_TABLE +
                "( name VARCHAR," +
                " address VARCHAR," +
                " phoneNumber VARCHAR" +
                ")");

    }

    // انشاء دالة الادخال
    public void insertNote(SCHOOL school) {
        db.execSQL("insert into " + SCHOOL_TABLE + " values ('" +
                school.getName() + "','" +
                school.getAddress() + "','" +
                school.getPhoneNumber() + "','" +
                "');");
    }

    // انشاء دالة الحذف حسب رقم الملاحظة
    public void deleteNote(String id) {
        db.execSQL("delete from " + SCHOOL_TABLE + " where id='" + id + "';");
    }

    // انشاء دالة التعديل
    public void updateNote(String id, String title, String text) {
        db.execSQL("update " + SCHOOL_TABLE + " set title='" + title + "', text='" + text + "' where id='" + id + "';");
    }

    //مصفوفه استدعاء كل النصوص من الجدول
    @SuppressLint("Range")
    public List<SCHOOL> getAllNotes() {
        schoolList.clear();  // هنا من أجل منع تكرار العناصر
        String query = "select * from " + SCHOOL_TABLE + ";";     // انشاء متغير يعرض كل بيانات الجدول
        Cursor cursor = db.rawQuery(query, null);     // انشاء مؤشر يؤشر الى مصفوفة الجدول
        if (cursor.getCount() > 0) {      // شرط اذا كان يوجد بيانات
            cursor.moveToFirst();    // مؤشر لأول عنصر
            do {                       // يمرر الؤشر على جميع العناصر
                String id = cursor.getString(cursor.getColumnIndex("id"));
                String title = cursor.getString(cursor.getColumnIndex("title"));
                String text = cursor.getString(cursor.getColumnIndex("text"));
                String dateCreated = cursor.getString(cursor.getColumnIndex("date_created"));
                String dateUpdated = cursor.getString(cursor.getColumnIndex("date_updated"));

                SCHOOL note = new SCHOOL(
                ) {
                    @Override
                    public String getName() {
                        return null;
                    }

                    @Override
                    public String getAddress() {
                        return null;
                    }

                    @Override
                    public String getPhoneNumber() {
                        return null;
                    }
                };
                schoolList.add(note);


            } while (cursor.moveToNext());    // كلما كان المؤشر يوجد بعده سجل يستمر في التأشير
            cursor.close();                  // اغلاق المؤشر
        }
        return schoolList;
    }


}
