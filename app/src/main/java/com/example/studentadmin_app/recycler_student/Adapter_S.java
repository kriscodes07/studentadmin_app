package com.example.studentadmin_app.recycler_student;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studentadmin_app.R;

import java.util.ArrayList;

public class Adapter_S extends RecyclerView.Adapter<Adapter_S.myviewholder>{


    ArrayList<Model> datalist;


    public Adapter_S(ArrayList<Model> datalist) {
        this.datalist = datalist;
    }

    @NonNull
    @Override
    public myviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.student_card_design,parent,false);




        return new myviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull myviewholder holder, int position) {


        Model m=datalist.get(position);

        holder.sname_v.setText(m.getSTUDENT_NAME());
        holder.srollno_v.setText(m.getSTUDENT_ROLL_NO());
        holder.course_v.setText(m.getCOURSE());

        holder.view_v.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent i= new Intent(v.getContext(), student_details.class);

                i.putExtra("name",m.getSTUDENT_NAME());
                i.putExtra("roll",m.getSTUDENT_ROLL_NO());
                i.putExtra("mob",String.valueOf(m.getSTUDENT_MOBILE_NO()));
                i.putExtra("course",m.getCOURSE());
                i.putExtra("bracch",m.getBRANCH());



                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);


                v.getContext().startActivity(i);





            }
        });




    }

    @Override
    public int getItemCount() {
        return datalist.size();
    }

    class myviewholder extends RecyclerView.ViewHolder{

TextView sname_v,srollno_v,course_v;
Button view_v;


        public myviewholder(@NonNull View itemView) {
            super(itemView);

        sname_v=itemView.findViewById(R.id.name);
        srollno_v=itemView.findViewById(R.id.rollno_c);
        course_v=itemView.findViewById(R.id.cource_C);
        view_v=itemView.findViewById(R.id.view_c);




        }
    }
}
