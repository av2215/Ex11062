package com.example.ex11062;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustAdapt extends BaseAdapter {
    private Context context;
    private Costume stringsList[];
    private LayoutInflater inflater;

    public CustAdapt(Context context, Costume[] stringsList) {
        this.context = context;
        this.stringsList = stringsList;
        inflater = (LayoutInflater.from(context));
    }

    @Override
    public int getCount() {
        return stringsList.length;
    }

    @Override
    public Object getItem(int i) {
        return stringsList[i];
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        view = inflater.inflate(R.layout.cust_row, viewGroup, false);
        ImageView imageOfCostume = (ImageView) view.findViewById(R.id.imageOfCostume);
        TextView costumeName = (TextView) view.findViewById(R.id.textName);
        TextView category = (TextView) view.findViewById(R.id.textCategory);
        TextView difficultByLevel = (TextView) view.findViewById(R.id.textDifficultByLevel);
        if (i!=0) {
            imageOfCostume.setImageResource(stringsList[i].getImage());
            costumeName.setText(stringsList[i].getName());
            category.setText(stringsList[i].getCategory());
            difficultByLevel.setText(stringsList[i].getLevel()+"");
        }
        else
        {
            costumeName.setText(stringsList[i].getName());
        }
        return view;
    }
}
