package com.example.mynotes;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;

public class NoteAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Note> notes;

    public NoteAdapter(Context context, ArrayList<Note> notes) {
        this.context = context;
        this.notes = notes;
    }

    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_note, parent, false);
        }

        TextView textName = convertView.findViewById(R.id.textName);
        TextView textDate = convertView.findViewById(R.id.textDate);
        View priorityIndicator = convertView.findViewById(R.id.priorityIndicator);

        Note note = notes.get(position);
        textName.setText(note.getName());
        textDate.setText(note.getDate());
        priorityIndicator.setBackgroundColor(note.getPriorityColor());

        return convertView;
    }
}