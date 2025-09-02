package com.example.e2145162_assignment2;


import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.e2145162_assignment2.Model.ToDoModel;

import java.util.ArrayList;
import java.util.List;

public class DbHelper extends SQLiteOpenHelper {

    public static final String databaseName = "Signup.db";
    private static final String TABLE_NAME = "TODO_TABLE";
    private static final String COL_1 = "ID";
    private static final String COL_2 = "TASK";
    private static final String COL_3= "STATUS";

    public DbHelper(@Nullable Context context) {
        super(context,"Signup.db", null,1);
    }

    @Override
    public void onCreate(SQLiteDatabase MyDatabase) {
        MyDatabase.execSQL("create Table allusers(email TEXT primary key, password TEXT)");
        MyDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "(ID INTEGER PRIMARY KEY AUTOINCREMENT , TASK TEXT , STATUS INTEGER)");


    }

    @Override
    public void onUpgrade(SQLiteDatabase MyDatabase, int oldVersion, int newVersion) {
        MyDatabase.execSQL("drop Table if exists allusers");
        MyDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME );
        onCreate(MyDatabase);

    }
    public Boolean insertData(String email,String password){
        SQLiteDatabase MyDatabase=this.getWritableDatabase();
        ContentValues contentValues=new ContentValues();
        contentValues.put("email",email);
        contentValues.put("password",password);
        long result=MyDatabase.insert("allusers",null,contentValues);
          if(result == -1) {
              return false;
          } else{
              return true;
          }

    }

    public Boolean checkEmail(String email){
        SQLiteDatabase MyDatabase=this.getWritableDatabase();
        Cursor cursor=MyDatabase.rawQuery("Select * from allusers where email = ?", new String[]{email});

        if (cursor.getCount() >0){
            return true;
        }else{
            return false;
        }
    }
    public Boolean checkEmailPassword(String email,String password){
        SQLiteDatabase MyDatabase=this.getWritableDatabase();
        Cursor cursor=MyDatabase.rawQuery("Select * from allusers where email = ? and password = ?", new String[]{email, password});

        if (cursor.getCount() > 0){
            return true;
        }else{
            return false;
        }
    }

    public void insertTask(ToDoModel model){
        SQLiteDatabase MyDatabase = this.getWritableDatabase();
        ContentValues values=new ContentValues();
        values.put(COL_2 , model.getTask());
        values.put(COL_3, model.getStatus());
        MyDatabase.insert(TABLE_NAME,null,values);
    }


    public  void update_task(int id ,String task){
        SQLiteDatabase MyDatabase = this.getWritableDatabase();
        ContentValues values=new ContentValues();
        values.put(COL_2 , task);
        MyDatabase.update(TABLE_NAME , values , "ID=?" , new String[]{String.valueOf(id)});
    }

public void updateStatus(int id ,int status){
    SQLiteDatabase MyDatabase = this.getWritableDatabase();
    ContentValues values=new ContentValues();
    values.put(COL_3 , status);
    MyDatabase.update(TABLE_NAME , values , "ID=?" , new String[]{String.valueOf(id)});
}

public void deleteTask(int id){
    SQLiteDatabase MyDatabase = this.getWritableDatabase();
    MyDatabase.delete(TABLE_NAME , "ID=?" , new String[]{String.valueOf(id)});
}

@SuppressLint("Range")
public List<ToDoModel> getAllTasks() {
    SQLiteDatabase MyDatabase = this.getWritableDatabase();

    List<ToDoModel> modelList = new ArrayList<>();


    Cursor cursor = null;
    try {
        cursor = MyDatabase.query(TABLE_NAME, null, null, null, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            if (cursor.moveToFirst()) {
                do {
                    ToDoModel task = new ToDoModel();
                    task.setId(cursor.getInt(cursor.getColumnIndex(COL_1)));
                    task.setTask(cursor.getString(cursor.getColumnIndex(COL_2)));
                    task.setStatus(cursor.getInt(cursor.getColumnIndex(COL_3)));
                    modelList.add(task);
                } while (cursor.moveToNext());
            }
        }


    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        if (cursor != null) {
            cursor.close();
        }
        MyDatabase.close();
    }
    return modelList;
}}