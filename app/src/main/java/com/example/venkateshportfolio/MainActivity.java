package com.example.venkateshportfolio;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnProjects, btnSkills, btnGithub, btnLinkedIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnProjects = findViewById(R.id.btnProjects);
        btnSkills = findViewById(R.id.btnSkills);
        btnGithub = findViewById(R.id.btnGithub);
        btnLinkedIn = findViewById(R.id.btnLinkedIn);

        btnProjects.setOnClickListener(v ->
                startActivity(new Intent(this, ProjectsActivity.class)));

        btnSkills.setOnClickListener(v ->
                startActivity(new Intent(this, SkillsActivity.class)));

        // 🔗 CHANGE LINKS TO YOUR REAL PROFILES
        btnGithub.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://github.com/venkykurumalla"));
            startActivity(intent);
        });

        btnLinkedIn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.linkedin.com/in/kurumalla-venkatesh-551171383"));
            startActivity(intent);
        });
    }
}
