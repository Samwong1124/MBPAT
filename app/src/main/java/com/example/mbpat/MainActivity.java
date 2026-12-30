package com.example.mbpat;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private TextView status;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(28, 32, 28, 24);
        page.setBackgroundColor(Color.rgb(18, 22, 29));

        TextView title = new TextView(this);
        title.setText("MBPAT · Player Attribute Toolkit");
        title.setTextColor(Color.WHITE);
        title.setTextSize(21);
        title.setGravity(Gravity.CENTER);
        page.addView(title);

        status = new TextView(this);
        status.setText("\n狀態：待開始\n\n版本：0.1 · 只讀測試框架\n\n此版本只建立測試紀錄，不讀取或寫入 Minecraft 記憶體，也不會修改伺服器玩家資料。");
        status.setTextColor(Color.LTGRAY);
        status.setTextSize(15);
        page.addView(status);

        Button start = new Button(this);
        start.setText("開始測試紀錄");
        start.setOnClickListener(v -> {
            status.setText("狀態：測試紀錄中\n\n請只在世界管理員同意的測試環境使用。");
            log("START");
        });
        page.addView(start);

        Button note = new Button(this);
        note.setText("新增測試紀錄");
        note.setOnClickListener(v -> addNote());
        page.addView(note);

        Button stop = new Button(this);
        stop.setText("停止測試");
        stop.setOnClickListener(v -> {
            status.setText("狀態：已停止\n\n紀錄已保存在應用程式專屬資料夾。");
            log("STOP");
        });
        page.addView(stop);

        setContentView(page);
    }

    private void addNote() {
        EditText input = new EditText(this);
        input.setHint("輸入測試觀察，例如：跳躍測試完成");
        new AlertDialog.Builder(this)
            .setTitle("測試備註")
            .setView(input)
            .setNegativeButton("取消", (d, w) -> {})
            .setPositiveButton("儲存", (d, w) -> log("NOTE " + input.getText().toString()))
            .show();
    }

    private void log(String message) {
        try {
            File f = new File(getExternalFilesDir(null), "mbpat-log.txt");
            FileOutputStream out = new FileOutputStream(f, true);
            String line = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)
                .format(new Date()) + " " + message + "\n";
            out.write(line.getBytes("UTF-8"));
            out.close();
        } catch (Exception e) {
            status.setText("無法儲存紀錄：" + e.getMessage());
        }
    }
}
