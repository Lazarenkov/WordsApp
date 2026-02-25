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

    private EditText editTextField1;
    private EditText editTextField2;
    private ImageButton btnAdd;

    WordsManager wordsManager = new WordsManager();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_words_activity);

        editTextField1 = findViewById(R.id.editTextField1);
        editTextField2 = findViewById(R.id.editTextField2);
        btnAdd = findViewById(R.id.btnSave);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String word1 = editTextField1.getText().toString().trim();
                String word2 = editTextField2.getText().toString().trim();
                Pair pair = new Pair(word1, word2);

                if (pair.isEmpty()) {
                    showToast("Noting to add");
                    return;
                }

                if (wordsManager.isAlreadyExists(pair)) {
                    showToast("Already exists");
                    return;
                }

                wordsManager.addToCurrent(pair);
                showToast("Successfully added");
                editTextField1.setText("");
                editTextField2.setText("");
            }
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}