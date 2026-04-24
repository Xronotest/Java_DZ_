package com.example.java_dz;

import android.app.Activity;
import android.os.Bundle;
import android.widget.GridView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private GridView gvUsers;
    private ArrayList<User> users;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gvUsers = findViewById(R.id.gvUsers);

        users = new ArrayList<>();

        users.add(new User(101, "Oleg", R.drawable.ic_default_avatar, true));
        users.add(new User(102, "Anton", R.drawable.ic_default_avatar, false));
        users.add(new User(103, "Eto_Hleb", R.drawable.ic_default_avatar, true));
        users.add(new User(104, "Xrono", R.drawable.ic_default_avatar, false));
        users.add(new User(105, "Perforator", R.drawable.ic_default_avatar, true));
        users.add(new User(106, "Ark", R.drawable.ic_default_avatar, true));
        users.add(new User(107, "Tozhe_Hleb", R.drawable.ic_default_avatar, false));
        users.add(new User(108, "IDK", R.drawable.ic_default_avatar, true));

        UserAdapter adapter = new UserAdapter(this, users);

        gvUsers.setNumColumns(2);
        gvUsers.setAdapter(adapter);
    }
}