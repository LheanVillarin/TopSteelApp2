package com.example.topsteelapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvCategories, rvProjects;
    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvCategories = findViewById(R.id.rvCategories);
        rvProjects = findViewById(R.id.rvProjects);
        bottomNav = findViewById(R.id.bottom_navigation);

        // Categories (horizontal)
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Prefabricated Container", R.drawable.prefab_container));
        categories.add(new Category("Prefabricated Booth", R.drawable.prefab_booth));
        categories.add(new Category("Prefabricated Toilet", R.drawable.prefab_toilet));

        LinearLayoutManager lm = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvCategories.setLayoutManager(lm);
        rvCategories.setAdapter(new CategoryAdapter(categories));

        // Projects (grid 2 columns)
        List<Project> projects = new ArrayList<>();
        projects.add(new Project("Custom-Built Modular House", R.drawable.custom));

        GridLayoutManager gm = new GridLayoutManager(this, 2);
        rvProjects.setLayoutManager(gm);
        rvProjects.setAdapter(new ProjectAdapter(projects));

        // Bottom nav actions
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            // Check login state
            SharedPreferences prefs = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
            boolean isLoggedIn = prefs.getBoolean("isLoggedIn", false);

            if (id == R.id.nav_home) {
                return true; // already here
            } else if (id == R.id.nav_cart) {
                if (isLoggedIn) {
                    startActivity(new Intent(MainActivity.this, CartActivity.class));
                } else {
                    startActivity(new Intent(MainActivity.this, LoginActivity.class));
                }
                return true;
            } else if (id == R.id.nav_messages) {
                if (isLoggedIn) {
                    startActivity(new Intent(MainActivity.this, MessagesActivity.class));
                } else {
                    startActivity(new Intent(MainActivity.this, LoginActivity.class));
                }
                return true;
            } else if (id == R.id.nav_profile) {
                if (isLoggedIn) {
                    startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                } else {
                    startActivity(new Intent(MainActivity.this, LoginActivity.class));
                }
                return true;
            }
            return false;
        });
    }

    /* --- Models --- */
    static class Category {
        String title;
        int imageRes;
        Category(String t, int i){ title = t; imageRes = i;}
    }

    static class Project {
        String title;
        int imageRes;
        Project(String t, int i){ title = t; imageRes = i;}
    }

    /* --- Adapters --- */
    private class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.VH> {
        private final List<Category> items;
        CategoryAdapter(List<Category> list){ items = list; }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Category c = items.get(position);
            holder.title.setText(c.title);
            holder.img.setImageResource(c.imageRes);
            holder.itemView.setOnClickListener(v ->
                    Toast.makeText(MainActivity.this, c.title, Toast.LENGTH_SHORT).show()
            );
        }

        @Override
        public int getItemCount() { return items.size(); }

        class VH extends RecyclerView.ViewHolder {
            ImageView img;
            TextView title;
            VH(@NonNull View itemView) {
                super(itemView);
                img = itemView.findViewById(R.id.imgCat);
                title = itemView.findViewById(R.id.tvCatTitle);
            }
        }
    }

    private class ProjectAdapter extends RecyclerView.Adapter<ProjectAdapter.VH> {
        private final List<Project> items;
        ProjectAdapter(List<Project> list){ items = list; }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_project, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Project p = items.get(position);
            holder.title.setText(p.title);
            holder.img.setImageResource(p.imageRes);
            holder.itemView.setOnClickListener(v ->
                    Toast.makeText(MainActivity.this, p.title, Toast.LENGTH_SHORT).show()
            );
        }

        @Override
        public int getItemCount() { return items.size(); }

        class VH extends RecyclerView.ViewHolder {
            ImageView img;
            TextView title;
            VH(@NonNull View itemView) {
                super(itemView);
                img = itemView.findViewById(R.id.imgProj);
                title = itemView.findViewById(R.id.tvProjTitle);
            }
        }
    }
}
