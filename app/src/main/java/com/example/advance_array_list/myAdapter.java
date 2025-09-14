package com.example.advance_array_list;

import android.app.Person;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class myAdapter extends BaseAdapter {

    public Context context;
    public ArrayList<P> datalist;

    public myAdapter(Context context,ArrayList<P> datalist){
        this.context = context;
        this.datalist = datalist;
    }

    @Override
    public int getCount() {
        return datalist.size();
    }

    @Override
    public Object getItem(int i) {
        return datalist.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {

        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.adapter_view,viewGroup,false);
        }
        P p = datalist.get(i);

        TextView name = view.findViewById(R.id.name);
        TextView email= view.findViewById(R.id.email);
        TextView phone = view.findViewById(R.id.phone);

        name.setText(p.name);
        email.setText(p.email);
        phone.setText(p.phone+"|"+p.pass);



        return view;
    }
}
