package com.example.calculadora;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;
import android.view.View;
public class MainActivity extends AppCompatActivity {
    private TextView tela;
    private String numeroAtual = "";
    private double primeiroNumero = 0;
    private String operacao = "";
    private boolean esperandoNumero = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tela= findViewById(R.id.tela);
        int[] botoesNumeros = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, };
        for (int id : botoesNumeros) {
            Button botao = findViewById(id);
            botao.setOnClickListener(v -> {
                if (esperandoNumero) {
                    numeroAtual ="";
                    esperandoNumero = false;
                }
                numeroAtual += botao.getText().toString();
                tela.setText(numeroAtual);
            });

        }
        Button btnPonto = findViewById(R.id.btnPonto);
        btnPonto.setOnClickListener(v -> {
            if(esperandoNumero) {
                numeroAtual = "0";
                esperandoNumero = false;
            }
            if (!numeroAtual.contains(".")) {
                if (numeroAtual.isEmpty()) {
                    numeroAtual ="0";
                }
                numeroAtual += ".";
                tela.setText(numeroAtual);
            }
        });
        Button btnSomar = findViewById(R.id.btnSomar);
        btnSomar.setOnClickListener(v -> escolherOperacao("+"));
        Button btnSubtrair = findViewById(R.id.btnSubtrair);
        btnSubtrair.setOnClickListener(v -> escolherOperacao("-"));
        Button btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnMultiplicar.setOnClickListener(v -> escolherOperacao("X"));
        Button btnDividir = findViewById(R.id.btnDividir);
        btnDividir.setOnClickListener(v -> escolherOperacao("/"));
        Button btnIgual = findViewById(R.id.btnIgual);
        btnIgual.setOnClickListener(v -> calcular());
        Button btnDel = findViewById(R.id.btnDel);
        btnDel.setOnClickListener(v -> {
            numeroAtual ="";
            primeiroNumero = 0;
            operacao = "";
            esperandoNumero = false;
            tela.setText("0");
        });
    }
    private void escolherOperacao(String novaOperacao) {
        if(!numeroAtual.isEmpty() && !esperandoNumero) {
            if(!operacao.isEmpty()) { calcular(); }
            else {
                primeiroNumero = Double.parseDouble(numeroAtual); }
            }
        operacao = novaOperacao;
        esperandoNumero = true;}

    private void  calcular() {
        if (operacao.isEmpty() || numeroAtual.isEmpty()) {
            return; }
        double segundoNumero = Double.parseDouble(numeroAtual);
        double resultado = 0;
        switch (operacao) {
            case "+":
                resultado = primeiroNumero + segundoNumero; break;
            case "-":
                resultado= primeiroNumero - segundoNumero; break;
            case "X":
                resultado= primeiroNumero * segundoNumero; break;
            case "/":
                if (segundoNumero ==0) {
                    tela.setText("Não é possível dividir por zero.");
                    numeroAtual = "";
                    primeiroNumero = 0;
                    operacao = "";
                    esperandoNumero = true;
                    return; }
                resultado = primeiroNumero / segundoNumero;
                break;
                }
                DecimalFormat formato = new DecimalFormat("#.##");
        numeroAtual = formato.format(resultado).replace(",", ".");
        tela.setText(numeroAtual);
        primeiroNumero = resultado;
        operacao = "";
        esperandoNumero = true;
        }
    }




