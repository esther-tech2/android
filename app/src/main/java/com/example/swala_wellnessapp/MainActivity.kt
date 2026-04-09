package com.example.swala_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.annotation.BinderThread
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    //create a private variable to hold the interstitial ad
    private var mInterstitialAd : InterstitialAd?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        //initialize admob ads
        MobileAds.initialize(this)
        val AdView=findViewById<AdView>(R.id.Adview)
        val adRequest= AdRequest.Builder().build()
        //load
        AdView.loadAd(adRequest)
        //load the interstitial ad

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find views by id
        val healthy_tips=findViewById<Button>(R.id.healthy_tips)
        val nutrition_advice =findViewById<Button>(R.id.nutrition_advice)
        val meditation=findViewById<Button>(R.id.Mediation)
        val hydration = findViewById<Button>(R.id.hydration_alert)
        val startExercise=findViewById<Button>(R.id.start_exercise)
        val dailyMotivation=findViewById<Button>(R.id.Daily_motivation)
        val weeklyGoods=findViewById<Button>(R.id.Weakly_Goals)
        val checkProgress=findViewById<Button>(R.id.check_progress)

        healthy_tips.setOnClickListener {
            val intent= Intent(applicationContext, Healthy_tips::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
        //second intent
        nutrition_advice.setOnClickListener {
            val intent= Intent(applicationContext, Nutrition_Advice::class.java)
            startActivity(intent)

        }
        //third intent
        meditation.setOnClickListener {
            val intent= Intent(applicationContext, Meditation::class.java)
            startActivity(intent)
        }
        //fourth intent
        hydration.setOnClickListener{
            val intent = Intent(applicationContext, Hydration::class.java)
            startActivity(intent)
        }
        //fifth intent
        startExercise.setOnClickListener {
            val intent = Intent(applicationContext, Start_Exercise::class.java)
            startActivity(intent)
        }
        dailyMotivation.setOnClickListener{
            val intent= Intent(applicationContext, Daily_Motivation::class.java)
            startActivity(intent)
        }
        weeklyGoods.setOnClickListener{
            val intent= Intent(applicationContext, Weekly_Goods::class.java)
            startActivity(intent)
        }
        checkProgress.setOnClickListener{
            val intent= Intent(applicationContext, Weekly_Goods::class.java)
            startActivity(intent)
        }
    }
    //load the interstitial
    fun loadInterstitialAd(){
        //requesting the ad from admob
        val adRequest = AdRequest.Builder().build()
        //loading
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",//test id
            adRequest,
            object : InterstitialAdLoadCallback(){
                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd=ad//load the ad and store it in our member
                }//end
                //set the ad to null if it fails e.g network failure
                override fun onAdFailedToLoad(p0: LoadAdError) {
                    mInterstitialAd=null
                }
            }
        )
    }
    //display the ad in this activity
    fun showInterstitialAd(){
        if (mInterstitialAd !=null){
            mInterstitialAd?.show(this)
        }
    }
}