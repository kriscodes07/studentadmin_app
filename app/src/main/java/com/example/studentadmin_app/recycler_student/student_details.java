package com.example.studentadmin_app.recycler_student;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.studentadmin_app.R;
import com.google.firestore.v1.Value;

public class student_details extends AppCompatActivity {




    TextView  n,r,m,b,c;

Button bkk;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        n=findViewById(R.id.s_name_d);
        r=findViewById(R.id.s_rollno_d);
        m=findViewById(R.id.s_mobile_d);
        b=findViewById(R.id.s_branch_d);
        c=findViewById(R.id.s_course_d);

        bkk=findViewById(R.id.bakks);


        Intent i= getIntent();

        n.setText(i.getStringExtra("name"));
        r.setText(i.getStringExtra("roll"));
        m.setText(i.getStringExtra("mob"));
        b.setText(i.getStringExtra("bracch"));
        c.setText(i.getStringExtra("course"));





        bkk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {



                Intent k= new Intent(student_details.this,MainActivity3.class);

                finish();
                startActivity(k);



            }
        });


    }
}