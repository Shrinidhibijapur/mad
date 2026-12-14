package com.example.prg2prog;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0, bdot, bcl, bplus, bminus, bmulti, bdiv, beql;
    EditText ET_Result;
    float v1 = 0f, v2 = 0f;
    boolean add = false, sub = false, multi = false, div = false;
    boolean isNewOp = true;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.btn_one);
        b2 = findViewById(R.id.btn_two);
        b3 = findViewById(R.id.btn_three);
        b4 = findViewById(R.id.btn_four);
        b5 = findViewById(R.id.btn_five);
        b6 = findViewById(R.id.btn_six);
        b7 = findViewById(R.id.btn_seven);
        b8 = findViewById(R.id.btn_eight);
        b9 = findViewById(R.id.btn_nine);
        b0 = findViewById(R.id.btn_zero);
        bdot = findViewById(R.id.btn_dot);
        bcl = findViewById(R.id.btn_clear);
        bplus = findViewById(R.id.btn_plus);
        bminus = findViewById(R.id.btn_minus);
        bmulti = findViewById(R.id.btn_multi);
        bdiv = findViewById(R.id.btn_divide);
        beql = findViewById(R.id.btn_eql);
        ET_Result = findViewById(R.id.ET_Result);

        // Prevent soft keyboard from popping up over calculator buttons
        ET_Result.setShowSoftInputOnFocus(false);

        View.OnClickListener numberListener = view -> {
            Button b = (Button) view;
            String text = ET_Result.getText().toString();
            if (isNewOp || text.equals("Error")) {
                ET_Result.setText(b.getText().toString());
                isNewOp = false;
            } else {
                ET_Result.setText(text + b.getText().toString());
            }
        };

        b1.setOnClickListener(numberListener);
        b2.setOnClickListener(numberListener);
        b3.setOnClickListener(numberListener);
        b4.setOnClickListener(numberListener);
        b5.setOnClickListener(numberListener);
        b6.setOnClickListener(numberListener);
        b7.setOnClickListener(numberListener);
        b8.setOnClickListener(numberListener);
        b9.setOnClickListener(numberListener);
        b0.setOnClickListener(numberListener);

        bdot.setOnClickListener(view -> {
            String current = ET_Result.getText().toString();
            if (isNewOp || current.equals("Error")) {
                ET_Result.setText("0.");
                isNewOp = false;
            } else if (!current.contains(".")) {
                ET_Result.setText(current.isEmpty() ? "0." : current + ".");
            }
        });

        bcl.setOnClickListener(view -> {
            ET_Result.setText("");
            v1 = 0f;
            v2 = 0f;
            add = sub = multi = div = false;
            isNewOp = true;
        });

        bplus.setOnClickListener(view -> setOperator(true, false, false, false));
        bminus.setOnClickListener(view -> setOperator(false, true, false, false));
        bmulti.setOnClickListener(view -> setOperator(false, false, true, false));
        bdiv.setOnClickListener(view -> setOperator(false, false, false, true));

        beql.setOnClickListener(view -> calculateResult());
    }

    private void setOperator(boolean isAdd, boolean isSub, boolean isMulti, boolean isDiv) {
        String text = ET_Result.getText().toString().trim();
        if (text.equals("Error")) return;

        // If an operator is already active and user typed a new number, calculate intermediate result first
        if ((add || sub || multi || div) && !isNewOp && !text.isEmpty() && !text.equals(".")) {
            calculateResult();
            text = ET_Result.getText().toString().trim();
        }

        if (!text.isEmpty() && !text.equals(".") && !text.equals("Error")) {
            v1 = Float.parseFloat(text);
        }

        add = isAdd;
        sub = isSub;
        multi = isMulti;
        div = isDiv;
        isNewOp = true;
    }

    private void calculateResult() {
        String text = ET_Result.getText().toString().trim();
        if (text.isEmpty() || text.equals(".") || text.equals("Error")) return;
        if (!add && !sub && !multi && !div) return;

        v2 = Float.parseFloat(text);
        float result = 0f;
        boolean error = false;

        if (add) {
            result = v1 + v2;
            add = false;
        } else if (sub) {
            result = v1 - v2;
            sub = false;
        } else if (multi) {
            result = v1 * v2;
            multi = false;
        } else if (div) {
            if (v2 == 0f) {
                error = true;
            } else {
                result = v1 / v2;
            }
            div = false;
        }

        if (error) {
            ET_Result.setText("Error");
        } else {
            ET_Result.setText(formatValue(result));
            v1 = result;
        }
        isNewOp = true;
    }

    private String formatValue(float val) {
        if (val == (long) val) {
            return String.valueOf((long) val);
        }
        return String.valueOf(val);
    }
}
