package com.example.mywordapp.main;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mywordapp.R;
import com.example.mywordapp.core.WordsManager;
import com.example.mywordapp.data.Pair;
import com.example.mywordapp.props.Props;

import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    final static int REQUEST_CODE = 1001;
    private ImageButton btnNext;
    private ImageButton btnReload;
    private ImageButton btnSettings;
    private ImageButton btnAdd;
    private ImageButton btnEdit;
    private ImageButton btnLearned;
    private EditText textViewFirst;
    private EditText textViewSecond;

    WordsManager wordsManager = new WordsManager();

    private List<Pair> selected;
    private Pair currentPair;
    private boolean isPartialView;
    private int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        checkManageExternalStoragePermission();

        btnSettings = findViewById(R.id.btnSettings);
        btnNext = findViewById(R.id.btnNext);
        btnReload = findViewById(R.id.btnReload);
        btnAdd = findViewById(R.id.btnAdd);
        btnEdit = findViewById(R.id.btnEdit);
        textViewFirst = findViewById(R.id.textViewFirst);
        textViewSecond = findViewById(R.id.textViewSecond);

        btnLearned = findViewById(R.id.btnLearned);
        updateBtnLearnedIcon();

        selected = wordsManager.getSelected();
        showNext();

        btnAdd.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddWordsActivity.class);
                startActivity(intent);
            }
        });

        btnSettings.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
                startActivity(intent);
            }
        });

        btnEdit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (currentPair == null) {
                    showToast("Noting to edit");
                    return;
                }
                Intent intent = new Intent(MainActivity.this, EditWordsActivity.class);
                intent.putExtra("currentPair", currentPair.toStringArray());
                startActivityForResult(intent, REQUEST_CODE);
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (checkFirstField()) {
                    showNext();
                }
            }
        });

        btnReload.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                selected = wordsManager.getNewSelected();
                clearAllTextView();
                isPartialView = false;
                showNext();
            }
        });

        btnLearned.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (Props.isRepeatLearned()) {
                    if (currentPair == null) {
                        showToast("Noting to return");
                        return;
                    }
                    wordsManager.returnFromLearned(currentPair);
                    showToast("Returned to learning");
                } else {
                    if (currentPair == null) {
                        showToast("Noting to add");
                        return;
                    }
                    wordsManager.setAsLearned(currentPair);
                    showToast("Added to learned");
                }
                selected = wordsManager.getSelected();
                isPartialView = false;
                clearAllTextView();
                currentPair = null;
                index--;
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE && resultCode == RESULT_OK) {
            selected = wordsManager.getSelected();
            clearAllTextView();
            currentPair = null;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (Props.wasChanges()) {
            updateBtnLearnedIcon();
            selected = wordsManager.getNewSelected();
            index = 0;
            isPartialView = false;
            clearAllTextView();
            currentPair = null;
        }
    }

    private void updateBtnLearnedIcon() {
        int buttonIconResId;
        if (Props.isRepeatLearned()) {
            buttonIconResId = R.drawable.back;
        } else {
            buttonIconResId = R.drawable.ok;
        }
        btnLearned.setImageResource(buttonIconResId);
    }

    private void checkManageExternalStoragePermission() {
        if (!Environment.isExternalStorageManager()) {
            Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
            Uri uri = Uri.fromParts("package", getPackageName(), null);
            intent.setData(uri);
            startActivity(intent);
        }
    }

    private void showNext() {
        if (selected.isEmpty()) {
            return;
        }

        if (isPartialView) {
            textViewFirst.setText(currentPair.getWord1());
            textViewSecond.setText(currentPair.getWord2());
            isPartialView = false;
        } else {
            clearAllTextView();
            currentPair = selected.get(++index % selected.size());
            if (new Random().nextBoolean()) {
                textViewFirst.setText(currentPair.getWord1());
            } else {
                textViewSecond.setText(currentPair.getWord2());
            }
            isPartialView = true;
        }
    }

    private boolean checkFirstField() {
        if (currentPair == null) {
            return true;
        }
        String originalText = currentPair.getWord1().trim().toLowerCase();
        String wroteText = textViewFirst.getText().toString().trim().toLowerCase();
        if (wroteText.isBlank() || wroteText.equals(originalText)) {
            textViewFirst.setTextColor(0xFFFFFFFF);
            return true;
        } else {
            textViewFirst.setTextColor(Color.RED);
            return false;
        }
    }

    private void clearAllTextView() {
        textViewFirst.setText("");
        textViewSecond.setText("");
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}