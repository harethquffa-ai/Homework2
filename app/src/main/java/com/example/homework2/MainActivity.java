package com.example.homework2;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "UserPrefs";
    private static final String KEY_LANG = "language";
    private static final String KEY_SIZE = "text_size";

    private TextView tvTitle, tvLangLabel, tvSizeLabel, tvContentTitle, tvPartLabel, tvContentBody;
    private Button btnEn, btnAr, btnSmall, btnMedium, btnLarge, btnPart1, btnPart2;

    private String currentLang = "en";
    private String currentSize = "Medium";
    private int currentPart = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTitle = findViewById(R.id.tvTitle);
        tvLangLabel = findViewById(R.id.tvLangLabel);
        tvSizeLabel = findViewById(R.id.tvSizeLabel);
        tvContentTitle = findViewById(R.id.tvContentTitle);
        tvPartLabel = findViewById(R.id.tvPartLabel);
        tvContentBody = findViewById(R.id.tvContentBody);

        btnEn = findViewById(R.id.btnEn);
        btnAr = findViewById(R.id.btnAr);
        btnSmall = findViewById(R.id.btnSmall);
        btnMedium = findViewById(R.id.btnMedium);
        btnLarge = findViewById(R.id.btnLarge);
        btnPart1 = findViewById(R.id.btnPart1);
        btnPart2 = findViewById(R.id.btnPart2);

        loadPreferences();
        applyPreferences();

        btnEn.setOnClickListener(v -> {
            currentLang = "en";
            savePreferences();
            applyPreferences();
        });

        btnAr.setOnClickListener(v -> {
            currentLang = "ar";
            savePreferences();
            applyPreferences();
        });

        btnSmall.setOnClickListener(v -> {
            currentSize = "Small";
            savePreferences();
            applyPreferences();
        });

        btnMedium.setOnClickListener(v -> {
            currentSize = "Medium";
            savePreferences();
            applyPreferences();
        });

        btnLarge.setOnClickListener(v -> {
            currentSize = "Large";
            savePreferences();
            applyPreferences();
        });

        btnPart1.setOnClickListener(v -> {
            currentPart = 1;
            applyPreferences();
        });

        btnPart2.setOnClickListener(v -> {
            currentPart = 2;
            applyPreferences();
        });
    }

    private void savePreferences() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_LANG, currentLang);
        editor.putString(KEY_SIZE, currentSize);
        editor.apply();
    }

    private void loadPreferences() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        currentLang = prefs.getString(KEY_LANG, "en");
        currentSize = prefs.getString(KEY_SIZE, "Medium");
    }

    private void applyPreferences() {
        float bodySize = 18f;
        if (currentSize.equals("Small")) {
            bodySize = 14f;
        } else if (currentSize.equals("Large")) {
            bodySize = 22f;
        }

        tvContentBody.setTextSize(TypedValue.COMPLEX_UNIT_SP, bodySize);
        tvPartLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, bodySize);
        tvContentTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, bodySize + 2f);

        if (currentLang.equals("ar")) {
            tvTitle.setText("التطبيق التعليمي");
            tvLangLabel.setText("اللغة:");
            tvSizeLabel.setText("حجم النص (" + currentSize + "):");
            tvContentTitle.setText("حفظ البيانات في التطبيق");
            btnPart1.setText("الجزء 1");
            btnPart2.setText("الجزء 2");

            if (currentPart == 1) {
                tvPartLabel.setText("الجزء 1: أهمية حفظ الشغل والإعدادات");
                tvContentBody.setText("عندما يختار الطالب لغة أو حجم خط مناسب أو يعمل داخل التطبيق، فإن حفظ هذه البيانات محلياً يمنع ضياعها عند إغلاق التطبيق ويجعل تجربة الاستخدام أريح في كل مرة يفتح فيها التطبيق.");
            } else {
                tvPartLabel.setText("الجزء 2: آلية عمل دالة الحفظ والاسترجاع");
                tvContentBody.setText("نستخدم SharedPreferences مع Editor لحفظ القيم على شكل مفتاح وقيمة عبر putString و apply، ثم نقرأها في loadPreferences عند تشغيل التطبيق باستخدام getString لاسترجاعها تلقائياً.");
            }
        } else {
            tvTitle.setText("Educational App");
            tvLangLabel.setText("Language:");
            tvSizeLabel.setText("Text Size (" + currentSize + "):");
            tvContentTitle.setText("Saving App Data");
            btnPart1.setText("Part 1");
            btnPart2.setText("Part 2");

            if (currentPart == 1) {
                tvPartLabel.setText("Part 1: Saving Work and Preferences");
                tvContentBody.setText("When a learner selects a preferred language or text size, saving these settings locally prevents losing them when the app closes and makes returning to study smoother.");
            } else {
                tvPartLabel.setText("Part 2: Save and Load Logic");
                tvContentBody.setText("SharedPreferences and Editor store key-value pairs using putString and apply, while loadPreferences reads them back with getString when the app starts.");
            }
        }
    }
}