package com.example.mywordapp.main;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mywordapp.R;
import com.example.mywordapp.core.WordsManager;

public class EditWordsActivity extends AppCompatActivity {

    private EditText textField1;
    private EditText textField2;
    private ImageButton btnOk;
    private ImageButton btnDelete;

    WordsManager wordsManager = new WordsManager();

    private String[] currentPair;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_words_activity);

        currentPair = getIntent().getStringArrayExtra("currentPair");

        textField1 = findViewById(R.id.editTextField1);
        textField2 = findViewById(R.id.editTextField2);
        btnOk = findViewById(R.id.btnOk);
        btnDelete = findViewById(R.id.btnDelete);

        setTextFields();

        btnOk.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String[] newPair = new String[]{textField1.getText().toString(), textField2.getText().toString()};
                if (newPair[0].isBlank() | newPair[1].isBlank()) {
                    showToast("Both values should be specified ");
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
        textField1.setText(currentPair[0]);
        textField2.setText(currentPair[1]);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}