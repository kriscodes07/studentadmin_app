package com.example.studentadmin_app.recycler_student;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studentadmin_app.MainActivity;
import com.example.studentadmin_app.R;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class MainActivity3 extends AppCompatActivity {

FirebaseFirestore fb= FirebaseFirestore.getInstance();
    RecyclerView rv;

    Button b;

    Adapter_S ads;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

b=findViewById(R.id.backtoadmin);
        ArrayList<Model> datalist= new ArrayList<>();


        rv=findViewById(R.id.rv);

        ads= new Adapter_S(datalist);

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(ads);



        fb.collection("student_info").orderBy("STUDENT_NAME", Query.Direction.ASCENDING)
                .get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {

                List<DocumentSnapshot> d= queryDocumentSnapshots.getDocuments();

                datalist.clear();

                for (DocumentSnapshot ds:d){

                    Model obj=ds.toObject(Model.class);
                    datalist.add(obj);


                }

                ads.notifyDataSetChanged();




            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {


                Toast.makeText(MainActivity3.this, "Unable to Fetch data", Toast.LENGTH_SHORT).show();

            }
        });

b.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {


        Intent i= new Intent(MainActivity3.this, MainActivity.class);
        finish();
        startActivity(i);

    }
});




    }
}