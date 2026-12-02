package com.example.hamburgueriaz;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private int quantidade = 1;
    private EditText nome;
    private CheckBox bacon, queijo, onion;
    private TextView qtd, total, resumo;
    private final NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    @Override protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        setContentView(R.layout.activity_main);
        View raiz = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(raiz, (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });
        nome = findViewById(R.id.nomeCliente);
        bacon = findViewById(R.id.checkBacon);
        queijo = findViewById(R.id.checkQueijo);
        onion = findViewById(R.id.checkOnion);
        qtd = findViewById(R.id.txtQuantidade);
        total = findViewById(R.id.txtTotal);
        resumo = findViewById(R.id.txtResumo);
        findViewById(R.id.btnSomar).setOnClickListener(v -> somar());
        findViewById(R.id.btnSubtrair).setOnClickListener(v -> subtrair());
        findViewById(R.id.btnEnviar).setOnClickListener(v -> enviarPedido());
        bacon.setOnCheckedChangeListener((v,c) -> atualizar());
        queijo.setOnCheckedChangeListener((v,c) -> atualizar());
        onion.setOnCheckedChangeListener((v,c) -> atualizar());
        if (estado != null) quantidade = estado.getInt("quantidade", 1);
        atualizar();
    }

    @Override protected void onSaveInstanceState(Bundle out) {
        out.putInt("quantidade", quantidade);
        super.onSaveInstanceState(out);
    }
    private void somar() { if (quantidade < 999) quantidade++; atualizar(); }
    private void subtrair() { if (quantidade > 0) quantidade--; atualizar(); }
    private int calcularTotal() {
        return quantidade * (20 + (bacon.isChecked()?2:0)
            + (queijo.isChecked()?2:0) + (onion.isChecked()?3:0));
    }
    private void atualizar() {
        qtd.setText(String.valueOf(quantidade));
        total.setText(moeda.format(calcularTotal()));
        resumo.setText("");
    }
    private String simNao(boolean valor) { return valor ? "Sim" : "Não"; }
    private void enviarPedido() {
        String cliente = nome.getText().toString().trim();
        if (cliente.isEmpty()) { nome.setError("Informe o nome"); return; }
        if (quantidade == 0) { Toast.makeText(this,"Selecione pelo menos um hambúrguer",Toast.LENGTH_SHORT).show(); return; }
        String mensagem = "Nome do cliente: " + cliente
            + "\nTem Bacon? " + simNao(bacon.isChecked())
            + "\nTem Queijo? " + simNao(queijo.isChecked())
            + "\nTem Onion Rings? " + simNao(onion.isChecked())
            + "\nQuantidade: " + quantidade
            + "\nPreço final: " + moeda.format(calcularTotal());
        resumo.setText(mensagem);
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + cliente);
        intent.putExtra(Intent.EXTRA_TEXT, mensagem);
        try { startActivity(intent); }
        catch (ActivityNotFoundException e) {
            Toast.makeText(this,"Nenhum aplicativo de e-mail disponível",Toast.LENGTH_LONG).show();
        }
    }
}
