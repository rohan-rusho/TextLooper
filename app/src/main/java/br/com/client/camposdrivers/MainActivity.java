package br.com.client.camposdrivers;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private EditText inputTextLooper, inputCountLooper;
    private CheckBox checkNewLineLooper;
    private Button btnGenerateLooper, btnCopyLooper, btnShareLooper, btnResetLooper;
    private CardView resultCardTextLooper;
    private TextView textLooperResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputTextLooper = findViewById(R.id.inputTextLooper);
        inputCountLooper = findViewById(R.id.inputCountLooper);
        checkNewLineLooper = findViewById(R.id.checkNewLineLooper);
        btnGenerateLooper = findViewById(R.id.btnGenerateLooper);
        btnCopyLooper = findViewById(R.id.btnCopyLooper);
        btnShareLooper = findViewById(R.id.btnShareLooper);
        btnResetLooper = findViewById(R.id.btnResetLooper);
        resultCardTextLooper = findViewById(R.id.resultCardTextLooper);
        textLooperResult = findViewById(R.id.textLooperResult);

        btnGenerateLooper.setOnClickListener(v -> {
            String text = inputTextLooper.getText().toString();
            String countStr = inputCountLooper.getText().toString();
            boolean newLine = checkNewLineLooper.isChecked();

            if (TextUtils.isEmpty(text)) {
                inputTextLooper.setError("Enter text to repeat");
                return;
            }
            if (TextUtils.isEmpty(countStr)) {
                inputCountLooper.setError("Enter number of repetitions");
                return;
            }

            int count;
            try {
                count = Integer.parseInt(countStr);
            } catch (NumberFormatException e) {
                inputCountLooper.setError("Invalid number");
                return;
            }
            if (count < 1 || count > 1000) {
                inputCountLooper.setError("Enter number between 1 and 1000");
                return;
            }

            StringBuilder sb = new StringBuilder();
            String sep = newLine ? "\n" : " ";
            for (int i = 0; i < count; i++) {
                if (i > 0) sb.append(sep);
                sb.append(text);
            }
            textLooperResult.setText(sb.toString());
            resultCardTextLooper.setVisibility(View.VISIBLE);
            btnCopyLooper.setVisibility(View.VISIBLE);
            btnShareLooper.setVisibility(View.VISIBLE);
        });

        btnResetLooper.setOnClickListener(v -> {
            inputTextLooper.setText("");
            inputCountLooper.setText("");
            resultCardTextLooper.setVisibility(View.GONE);
            btnCopyLooper.setVisibility(View.GONE);
            btnShareLooper.setVisibility(View.GONE);
            checkNewLineLooper.setChecked(false);
        });

        btnCopyLooper.setOnClickListener(v -> {
            String payload = textLooperResult.getText().toString();
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null) {
                ClipData clip = ClipData.newPlainText("TextLooper Result", payload);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(MainActivity.this, "Copied!", Toast.LENGTH_SHORT).show();
            }
        });

        btnShareLooper.setOnClickListener(v -> {
            String payload = textLooperResult.getText().toString();
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, payload);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });
    }
}