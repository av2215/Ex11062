package com.example.ex11062;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    private Costume costumes[];
    private Spinner spinner;
    private CustAdapt adapter;
    private TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        spinner = findViewById(R.id.spinner);
        tv = findViewById(R.id.textView);
        spinner.setOnItemSelectedListener(this);
        costumes = new Costume[8];
        costumes[0] = new Costume(0,"chose:","",0,"");
        costumes[1] = new Costume(R.drawable.z, "Zombie", "Night", 3, "brain, severed body parts, teeth");
        costumes[2] = new Costume(R.drawable.s, "Policeman", "Rescue man", 2, "gun, hat, uniform");
        costumes[3] = new Costume(R.drawable.c, "Fireman", "Rescue man", 2, "fire hydrant, hat, uniform");
        costumes[4] = new Costume(R.drawable.a, "Bunny", "Animal", 1, "bunny ears, fur");
        costumes[5] = new Costume(R.drawable.g, "Hero", "Legend", 1, "musk, mantle");
        costumes[6] = new Costume(R.drawable.villen, "Villain", "Legend", 2, "musk, makeup");
        costumes[7] = new Costume(R.drawable.l, "Clown", "Fun", 1, "a colorful wig, red nose, outfit");
        adapter = new CustAdapt(this, costumes);
        spinner.setAdapter(adapter);
    }

    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        if (i!=0)
        {
            tv.setText("Accessories: "+costumes[i].getAccessories());
        }
        else
        {
            tv.setText("");
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }
}