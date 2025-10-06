package com.example.studentadmin_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class add_Students extends AppCompatActivity {


    FirebaseFirestore ff= FirebaseFirestore.getInstance();



    EditText name,roll,mobileno;
    Spinner sp_branch,sp_course;

    Button add_student,Back_to_Admin;





    String[] course={"BCA","BCA AI & ML","B.Tech In Cybersecurity","Law","B.COM","BBA Aviation"};
String selected_course;
String selected_branch;
    String[] branch={"SOIS","CSE","SOM","School OF Law","SODesign"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_students);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        name=findViewById(R.id.sname);
        roll=findViewById(R.id.srollno);
        mobileno=findViewById(R.id.smobileno);

        sp_branch=findViewById(R.id.branch);
        sp_course=findViewById(R.id.course);

        add_student=findViewById(R.id.add);
        Back_to_Admin=findViewById(R.id.back);

        ArrayAdapter<String> ap1= new ArrayAdapter<>(this, android.R.layout.simple_expandable_list_item_1,course);
        sp_course.setAdapter(ap1);



        sp_course.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                selected_course=course[position];

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {


            }
        });

        ArrayAdapter<String> ap2= new ArrayAdapter<>(this, android.R.layout.simple_expandable_list_item_1,branch);
        sp_branch.setAdapter(ap2);



        sp_branch.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                selected_branch=branch[position];


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });





add_student.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {

        Map<String,Object> item= new HashMap<>();

        String student_name=name.getText().toString().toUpperCase().trim();
        String student_roll_no=roll.getText().toString().trim().toUpperCase();
        long studnet_mobile_nmo= Long.parseLong(mobileno.getText().toString());

        String selected_c=selected_course.trim().toUpperCase();
        String selected_b=selected_branch.trim().toUpperCase();


        if (student_name.isEmpty() || student_roll_no.isEmpty() || mobileno.getText().toString().isEmpty()){
            Toast.makeText(add_Students.this, "All feilds are required", Toast.LENGTH_SHORT).show();
            return;
        }



        item.put("STUDENT_NAME",student_name);
        item.put("STUDENT_ROLL_NO",student_roll_no);
        item.put("STUDENT_MOBILE_NO",studnet_mobile_nmo);
        item.put("COURSE",selected_c);
        item.put("BRANCH",selected_b);


        ff.collection("student_info").document(student_roll_no).set(item).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {

                name.setText("");
                roll.setText("");
                mobileno.setText("");

                Toast.makeText(add_Students.this, "Data added successfully", Toast.LENGTH_SHORT).show();



            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {


                Toast.makeText(add_Students.this, "Failed to add Data", Toast.LENGTH_SHORT).show();

            }
        });











    }
});

Back_to_Admin.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {

        Intent i= new Intent(add_Students.this, MainActivity.class);
        finish();

startActivity(i);
    }
});






    }
}