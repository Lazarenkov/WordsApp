package com.example.mywordapp.main;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mywordapp.R;
import com.example.mywordapp.core.WordsManager;
import com.example.mywordapp.data.Pair;

public class AddWordsActivity extends AppCompatActivity {

    private EditText editForeign;
    private EditText editVernacular;
    private ImageButton btnAdd;

    WordsManager wordsManager = new WordsManager();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_words_activity);

        editForeign = findViewById(R.id.editForeign);
        editVernacular = findViewById(R.id.editVernacular);
        btnAdd = findViewById(R.id.btnSave);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Pair pair = new Pair(editForeign.getText().toString(), editVernacular.getText().toString());

                if (pair.isEmpty()) {
                    showToast("Noting to add");
                    return;
                }
                if (pair.isPartlyEmpty()) {
                    showToast("Specify both values");
                    return;
                }
                if (wordsManager.isAlreadyExists(pair.getForeign())) {
                    showToast("Already exists");
                    return;
                }

                wordsManager.addToCurrent(pair);
                showToast("Successfully added");
                editForeign.setText("");
                editVernacular.setText("");
            }
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}