package com.example.syncavideo;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import android.content.pm.PackageManager;

import android.net.wifi.WifiManager;

import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.SwitchCompat;
import android.view.Menu;

import android.view.MenuItem;

import android.widget.Button;

import android.widget.ImageView;
import android.widget.Toast;


public class MainActivity extends AppCompatActivity
{

    Button btnHost;
    Button btnJoin;
    SwitchCompat switchCompat;
    ImageView imageView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    SharedPreferences sharedPrefs = getSharedPreferences(getString(R.string.sharedPrefsKey), MODE_PRIVATE);
        boolean isFirstRun = sharedPrefs.getBoolean(getString(R.string.isFirstRunSharedPrefsKey), true);
        if (isFirstRun) {
            Intent intent = new Intent(MainActivity.this, SignUpActivity.class);
            intent.setFlags(intent.getFlags() | Intent.FLAG_ACTIVITY_NO_HISTORY);
            startActivity(intent);
        }
        GlobalData.nick = sharedPrefs.getString("nickSyncAVideoUser", "NoNick");

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE}, 12);
        }


        btnHost = findViewById(R.id.btn_host);
        btnJoin = findViewById(R.id.btn_join);

        btnHost.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HostActivity.class);
            startActivity(intent);
        });

        btnJoin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ClientActivity.class);
            startActivity(intent);
        });

        switchCompat = findViewById(R.id.switch_button);
        imageView = findViewById(R.id.image_view);
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.wifi_off));
        switchCompat.setOnClickListener(v -> {
            if (switchCompat.isChecked()) {
                imageView.setImageDrawable(getResources().getDrawable(R.drawable.wifi_on));
                WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
                wifiManager.setWifiEnabled(true);
            } else {
                imageView.setImageDrawable(getResources().getDrawable(R.drawable.wifi_off));
                WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
                wifiManager.setWifiEnabled(false);
            }
        });



    }




    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
       getMenuInflater().inflate(R.menu.my_menu,menu);
       return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch(item.getItemId()){
            case R.id.share:
                Intent myIntent=new Intent(Intent.ACTION_SEND);
                myIntent.setType("text/plain");
                String shareBody="Click here DOWNLOAD!";
                String shareSub="https://drive.google.com/folderview?id=1B0VUE4DTv-4k5UIz3DZZ67Av05BywH0s";
                myIntent.putExtra(Intent.EXTRA_SUBJECT,shareBody);
                myIntent.putExtra(Intent.EXTRA_TEXT,shareSub);
                startActivity(Intent.createChooser(myIntent,"Share Via"));

                break;
            case R.id.about:
                Intent intent=new Intent(MainActivity.this,AboutActivity.class);
                startActivity(intent);
                break;

            case R.id.contact:
                 intent=new Intent(MainActivity.this,ContactActivity.class);
                 startActivity(intent);
                 break;
            case R.id.help:
                intent= new Intent(MainActivity.this,HelpActivity.class);
                startActivity(intent);
                break;
            case R.id.more:
                Toast.makeText(MainActivity.this,"More",Toast.LENGTH_SHORT).show();
                break;
            case R.id.privacy:
                intent=new Intent(MainActivity.this,PrivacyActivity.class);
                startActivity(intent);


            default:
                return true;
        }
        return true;
    }

}
