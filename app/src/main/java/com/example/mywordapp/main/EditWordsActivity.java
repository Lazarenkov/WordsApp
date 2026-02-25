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

public class EditWordsActivity extends AppCompatActivity {

    private EditText textField1;
    private EditText textField2;
    private ImageButton btnOk;
    private ImageButton btnDelete;

    WordsManager wordsManager = new WordsManager();

    private Pair currentPair;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_words_activity);

        currentPair = new Pair().fromStringArray(getIntent().getStringArrayExtra("currentPair"));

        textField1 = findViewById(R.id.editTextField1);
        textField2 = findViewById(R.id.editTextField2);
        btnOk = findViewById(R.id.btnOk);
        btnDelete = findViewById(R.id.btnDelete);

        setTextFields();

        btnOk.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Pair newPair = new Pair(textField1.getText().toString().trim(), textField2.getText().toString().trim());
                if (newPair.isEmpty()) {
                    showToast("Both values should be specified");
                } else {
                    wordsManager.replaceEverywhere(currentPair, newPair);
                    showToast("Successfully saved");
                    setResult(RESULT_OK);
                    finish();
                }
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                wordsManager.deleteFromEverywhere(currentPair);
                showToast("Successfully deleted");
                setResult(RESULT_OK);
                finish();
            }
        });
    }

    private void setTextFields() {
        textField1.setText(currentPair.getWord1());
        textField2.setText(currentPair.getWord2());
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}