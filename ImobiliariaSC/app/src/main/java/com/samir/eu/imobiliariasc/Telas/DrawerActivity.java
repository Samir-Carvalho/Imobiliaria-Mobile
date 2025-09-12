package com.samir.eu.imobiliariasc.Telas;

import static java.util.ResourceBundle.clearCache;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;

import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;


import com.google.android.material.navigation.NavigationView;
import com.samir.eu.imobiliariasc.MainActivity;
import com.samir.eu.imobiliariasc.R;


/**
 * Created by Samir on 16/09/2022.
 */

public class DrawerActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    //icons https://material.io/tools/icons/?style=baseline

    private DrawerLayout drawer;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;
    private AlertDialog alerta;
    private MainActivity mapaActivity;

    //Activity context;


    Menu menu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drawer);
        mapaActivity = new MainActivity();
        //predefinido
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Rádio Comunidade FM");
        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.setDrawerListener(toggle);
        toggle.syncState();

        navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        //predefinido
        mapaActivity = new MainActivity();
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.flContent, mapaActivity)
                .addToBackStack(null)
                .commit();


    }


    @Override
    public void onBackPressed() {

        super.onBackPressed();
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
            navigationView.setCheckedItem(R.id.nav_main);
        } else {

        }
    }

    /*
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.drawer, menu);
        this.menu = menu;
        return true;
    } */

    public void showOverflowMenu(boolean showMenu) {
        if (menu == null)
            return;
        menu.setGroupVisible(R.id.main_menu_group, showMenu);
    }

    /*
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            //exibir_mensagem(mapaActivity.retornaMap());
            return true;
        }

        return super.onOptionsItemSelected(item);
    }*/

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {

        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.nav_main) {
            // Handle the camera action
            getSupportActionBar().setTitle("Imobiliária SC");
            mapaActivity = new MainActivity();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.flContent, mapaActivity)
                    .addToBackStack(null)
                    .commit();


        }else if (id == R.id.nav_redesocial) {

            /*
            getSupportActionBar().setTitle("Rede Social");
            RedeSocialActivity listaActivity = new RedeSocialActivity();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.flContent, listaActivity)
                    .addToBackStack(null)
                    .commit();

             */


        }else if (id == R.id.nav_share) {
            //exibir_ajuda();
        }


        else if (id == R.id.nav_sair) {

            /*
            Alerts alerts = new Alerts(this);
            alerts.confirma_saida();
            */

        }


        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }


}
