package com.example.topsteelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvCategories, rvProjects;
    BottomNavigationView bottomNav;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    ImageButton btnMenu;
    TextView seeMoreText; // "See more..." reference
    MaterialButton btnContactUs; // ✅ Contact Us button

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvCategories = findViewById(R.id.rvCategories);
        rvProjects = findViewById(R.id.rvProjects);
        bottomNav = findViewById(R.id.bottom_navigation);
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        btnMenu = findViewById(R.id.btnMenu);
        seeMoreText = findViewById(R.id.seeMoreText);
        btnContactUs = findViewById(R.id.btnContactUs); // ✅ init

        // Hamburger button open drawer
        btnMenu.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        // Navigation drawer item clicks
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_about) {
                startActivity(new Intent(MainActivity.this, AboutUsActivity.class));
            } else if (id == R.id.nav_products) {
                Toast.makeText(this, "Products", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_contact) {
                startActivity(new Intent(MainActivity.this, ContactUsActivity.class));
            } else if (id == R.id.nav_gallery) {
                Toast.makeText(this, "Project Gallery", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_policies) {
                Toast.makeText(this, "Policies & Terms", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_login) {
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // "See more..." text opens About Us
        seeMoreText.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AboutUsActivity.class);
            startActivity(intent);
        });

        // ✅ CONTACT US button click
        btnContactUs.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ContactUsActivity.class);
            startActivity(intent);
        });

        // Categories (horizontal)
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Prefabricated Container", R.drawable.prefab_container));
        categories.add(new Category("Prefabricated Booth", R.drawable.prefab_booth));
        categories.add(new Category("Prefabricated Toilet", R.drawable.prefab_toilet));
        categories.add(new Category("Fiber Glass Septic Tank", R.drawable.septic));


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
            if (id == R.id.nav_home) {
                return true; // already here
            } else if (id == R.id.nav_cart || id == R.id.nav_messages || id == R.id.nav_profile) {
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
                return true;
            }
            return false;
        });
    }

    /* --- Models --- */
    static class Category {
        String title;
        int imageRes;
        Category(String t, int i) { title = t; imageRes = i; }
    }

    static class Project {
        String title;
        int imageRes;
        Project(String t, int i) { title = t; imageRes = i; }
    }

    /* --- Adapters --- */
    private class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.VH> {
        private final List<Category> items;
        CategoryAdapter(List<Category> list) { items = list; }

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
        ProjectAdapter(List<Project> list) { items = list; }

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
