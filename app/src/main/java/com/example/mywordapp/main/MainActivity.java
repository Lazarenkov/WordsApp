package com.example.mywordapp.main;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mywordapp.R;
import com.example.mywordapp.core.WordsManager;

import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    final static int REQUEST_CODE = 1001;
    private ImageButton btnNext;
    private ImageButton btnReload;
    private ImageButton btnAdd;
    private ImageButton btnEdit;
    private ImageButton btnLearned;
    private TextView textViewFirst;
    private TextView textViewSecond;
    WordsManager wordsManager = new WordsManager();
    private List<String[]> selected;
    private String[] currentPair;
    private boolean isPartialView;
    private int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        checkManageExternalStoragePermission();

        btnNext = findViewById(R.id.btnNext);
        btnReload = findViewById(R.id.btnReload);
        btnAdd = findViewById(R.id.btnAdd);
        btnEdit = findViewById(R.id.btnEdit);
        btnLearned = findViewById(R.id.btnLearned);
        textViewFirst = findViewById(R.id.textViewFirst);
        textViewSecond = findViewById(R.id.textViewSecond);

        selected = wordsManager.getSelected();
        showNext();

        btnAdd.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddWordsActivity.class);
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
                intent.putExtra("currentPair", currentPair);
                startActivityForResult(intent, REQUEST_CODE);
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                showNext();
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
                if (currentPair == null) {
                    showToast("Noting to add");
                    return;
                }
                wordsManager.setAsLearned(currentPair);
                selected = wordsManager.getSelected();
                index = 0;
                isPartialView = false;
                clearAllTextView();
                currentPair = null;
                showToast("Added to learned");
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
            textViewFirst.setText(currentPair[0]);
            textViewSecond.setText(currentPair[1]);
            isPartialView = false;
            index++;
        } else {
            clearAllTextView();
            currentPair = selected.get(index % selected.size());
            if (new Random().nextInt(2) == 0) {
                textViewFirst.setText(currentPair[0]);
            } else {
                textViewSecond.setText(currentPair[1]);
            }
            isPartialView = true;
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