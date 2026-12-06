package com.oxox.tictoctoe;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

//import com.google.android.gms.ads.AdError;
//import com.google.android.gms.ads.AdRequest;
//import com.google.android.gms.ads.AdView;
//import com.google.android.gms.ads.FullScreenContentCallback;
//import com.google.android.gms.ads.LoadAdError;
//import com.google.android.gms.ads.MobileAds;
//import com.google.android.gms.ads.OnUserEarnedRewardListener;
//import com.google.android.gms.ads.initialization.InitializationStatus;
//import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
//import com.google.android.gms.ads.interstitial.InterstitialAd;
//import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
//import com.google.android.gms.ads.rewarded.RewardItem;
//import com.google.android.gms.ads.rewarded.RewardedAd;
//import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;

public class Tic_Tac_Toe extends AppCompatActivity {
    Button btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, arrow_back, restart, undo, video_game_screen, idea,emergency;
    ImageButton volume;
    TextView player_x, player_y, tv_x_point, tv_y_point,display;
    String b1, b2, b3, b4, b5, b6, b7, b8, b9;
    ConstraintLayout constraintLayout;
    ImageView gift;

    int flag = 0;
    int count = 0;
    int volumeCount = 0;
    int musicOnOff = 1;
    int point_x = 0;
    int point_y = 0;
    RelativeLayout relativeLayout;
    BannerView bannerView;
    String unityGameID = "5509340";
    Boolean testMode = false;
    String banner_ads_id ="Banner_Android";
    String int_ads_id = "i_tic_tac_toe";
    String int_ads_id_video = "i_tic_tac_toe_video";
    String int_ads_id_undo ="i_tic_tac_toe_undo";
    String int_ads_id_emergency = "i_tic_tac_toe_emergency";
    String int_ads_id_idea = "i_tac_tac_toe_idea";
    int background_count = 0;
    // Listener for banner events:
    private BannerView.IListener bannerListener = new BannerView.IListener() {
        @Override
        public void onBannerLoaded(BannerView bannerAdView) {
            // Called when the banner is loaded.

            // Enable the correct button to hide the ad
        }

        @Override
        public void onBannerFailedToLoad(BannerView bannerAdView, BannerErrorInfo errorInfo) {

            // Note that the BannerErrorInfo object can indicate a no fill (refer to the API documentation).
        }

        @Override
        public void onBannerClick(BannerView bannerAdView) {
            // Called when a banner is clicked.
        }

        @Override
        public void onBannerLeftApplication(BannerView bannerAdView) {
            // Called when the banner links out of the application.
        }
    };

    // Context context;
   // private InterstitialAd mInterstitialAd;
  //  private RewardedAd rewardedAd;
   // int idea_plus = 0,emergency_plus = 0,undo_plus = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tic_tac_toe);
       // this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        final MediaPlayer mp = MediaPlayer.create(this, R.raw.smple);
        final MediaPlayer nn = MediaPlayer.create(this,R.raw.pingu_noot_noot);
        final MediaPlayer tie = MediaPlayer.create(this,R.raw.tie);
        init();//All buttons find id.

        //Ad
//        MobileAds.initialize(this, new OnInitializationCompleteListener() {
//            @Override
//            public void onInitializationComplete(InitializationStatus initializationStatus) {
//            }
//        });
//        AdView mAdView = findViewById(R.id.adView);
//        AdRequest adRequest = new AdRequest.Builder().build();
//        mAdView.loadAd(adRequest);
//        load_red();
        relativeLayout = findViewById(R.id.banner);
        bannerView = new BannerView(this, banner_ads_id, new UnityBannerSize(320, 50));
        // Set the listener for banner lifecycle events:
        bannerView.setListener(bannerListener);
        bannerView.load();
        relativeLayout.addView(bannerView);
        UnityAds.initialize(getApplicationContext(), unityGameID, testMode, new IUnityAdsInitializationListener() {
            @Override
            public void onInitializationComplete() {

            }

            @Override
            public void onInitializationFailed(UnityAds.UnityAdsInitializationError error, String message) {

            }
        });
        loadInt();
        loadInt_video();
        loadInt_undo();
        loadInt_emergency();
        loadInt_idea();



        arrow_back =  findViewById(R.id.btnArrowBack);
        restart =  findViewById(R.id.btnRestart);
        volume =  findViewById(R.id.IvVolume);
        undo =  findViewById(R.id.btnUndo);
        video_game_screen = findViewById(R.id.btnVideo);
        idea = findViewById(R.id.btnIdea);
        constraintLayout =  findViewById(R.id.mainLayoutTicTacToeScreen);
        player_x =  findViewById(R.id.tvPlayerX);
        player_y =  findViewById(R.id.tvPlayerY);
        tv_x_point =  findViewById(R.id.tvPlayerPointX);
        tv_y_point =  findViewById(R.id.tvPlayerPointY);
        display = findViewById(R.id.tvDisplay);
        emergency = findViewById(R.id.btnEmergency);
        gift = findViewById(R.id.IvGift);
        String x = getIntent().getStringExtra("Player_x");
        String y = getIntent().getStringExtra("Player_o");
        player_x.setText("X = " + x);
        player_y.setText("O = " + y);
        //  player_y.setText("O = "+computer);
        if (x.equals("")) {
            player_x.setText("X = Player 'X'");
        }
        if (y.equals("")) {
            player_y.setText("O = Player 'O'");
        }
        gift.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isConnected()){
                    loadInt();
                    UnityAds.show(Tic_Tac_Toe.this, int_ads_id, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                        @Override
                        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                            Toast.makeText(getApplicationContext(),"  Try Again!",Toast.LENGTH_SHORT).show();

                        }

                        @Override
                        public void onUnityAdsShowStart(String placementId) {

                        }

                        @Override
                        public void onUnityAdsShowClick(String placementId) {

                        }

                        @Override
                        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                            if(background_count == 0) {
                                constraintLayout.setBackgroundResource(R.drawable.main_background2);
                                background_count = 1;
                            }
                            else if(background_count == 1){
                                constraintLayout.setBackgroundResource(R.drawable.main_background3);
                                background_count = 2;
                            }
                            else if(background_count == 2){
                                constraintLayout.setBackgroundResource(R.drawable.main_background);
                                background_count = 1;
                            }

                        }
                    });
                }else{
                    Toast.makeText(getApplicationContext(),"No Internet Connection!",Toast.LENGTH_SHORT).show();
                }
            }
        });
        Animation move = AnimationUtils.loadAnimation(getApplicationContext(),R.anim.gift);
        gift.startAnimation(move);


        arrow_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent2 = new Intent(getApplicationContext(), StartScreen.class);
                startActivity(intent2);
            }
        });
        restart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clean();

            }
        });
        video_game_screen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isConnected()){
                    loadInt_video();
                    UnityAds.show(Tic_Tac_Toe.this, int_ads_id_video, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                        @Override
                        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                            Toast.makeText(getApplicationContext(),"  Try Again!",Toast.LENGTH_SHORT).show();

                        }

                        @Override
                        public void onUnityAdsShowStart(String placementId) {

                        }

                        @Override
                        public void onUnityAdsShowClick(String placementId) {

                        }

                        @Override
                        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {

                        }
                    });
                }else{
                    Toast.makeText(getApplicationContext(),"No Internet Connection!",Toast.LENGTH_SHORT).show();
                }
            }
        });

        volume.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mp.start();
                volumeCount++;
                if (volumeCount % 2 == 0) {
                    mp.start();
                    volume.setImageResource(R.drawable.baseline_volume_up_24);
                    musicOnOff = 1;

                } else {
                    mp.stop();
                    volume.setImageResource(R.drawable.baseline_volume_off_24);
                    musicOnOff = 0;
                }
            }

        });
//        idea.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if (rewardedAd != null) {
//                    Activity activityContext = Tic_Tac_Toe.this;
//                    rewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
//                        @Override
//                        public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                            // Handle the reward.
////                            Log.d(TAG, "The user earned the reward.");
////                            int rewardAmount = rewardItem.getAmount();
////                            String rewardType = rewardItem.getType();
//                        }
//                    });
//                    rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                        @Override
//                        public void onAdClicked() {
//                            // Called when a click is recorded for an ad.
//                           // Log.d(TAG, "Ad was clicked.");
//                        }
//
//                        @Override
//                        public void onAdDismissedFullScreenContent() {
//                            // Called when ad is dismissed.
//                            // Set the ad reference to null so you don't show the ad a second time.
//                          //  Log.d(TAG, "Ad dismissed fullscreen content.");
//                            rewardedAd = null;
//                            load_red();
//                        }
//
//                        @Override
//                        public void onAdFailedToShowFullScreenContent(AdError adError) {
//                            // Called when ad fails to show.
//                          //  Log.e(TAG, "Ad failed to show fullscreen content.");
//                            rewardedAd = null;
//                        }
//
//                        @Override
//                        public void onAdImpression() {
//                            // Called when an impression is recorded for an ad.
//                           // Log.d(TAG, "Ad recorded an impression.");
//                        }
//
//                        @Override
//                        public void onAdShowedFullScreenContent() {
//                            // Called when ad is shown.
//                           // Log.d(TAG, "Ad showed fullscreen content.");
//                        }
//                    });
//                } else {
////                    Log.d(TAG, "The rewarded ad wasn't ready yet.");
//                }
//            }
//        });
//

//        video_game_screen.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                load_int();
//                if (mInterstitialAd != null) {
//                    mInterstitialAd.show(Tic_Tac_Toe.this);
//                    mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback(){
//                        @Override
//                        public void onAdClicked() {
//                            // Called when a click is recorded for an ad.
//                            //  Log.d(TAG, "Ad was clicked.");
//                        }
//
//                        @Override
//                        public void onAdDismissedFullScreenContent() {
//                            // Called when ad is dismissed.
//                            // Set the ad reference to null so you don't show the ad a second time.
//                            // Log.d(TAG, "Ad dismissed fullscreen content.");
//                            mInterstitialAd = null;
//                            load_int();
//                        }
//
//                        @Override
//                        public void onAdFailedToShowFullScreenContent(AdError adError) {
//                            // Called when ad fails to show.
//                            //  Log.e(TAG, "Ad failed to show fullscreen content.");
//                            mInterstitialAd = null;
//                        }
//
//                        @Override
//                        public void onAdImpression() {
//                            // Called when an impression is recorded for an ad.
//                            //  Log.d(TAG, "Ad recorded an impression.");
//                        }
//
//                        @Override
//                        public void onAdShowedFullScreenContent() {
//                            // Called when ad is shown.
//                            //  Log.d(TAG, "Ad showed fullscreen content.");
//                        }
//                    });
//                }
//
//
//                else {
//                    Log.d("TAG", "The interstitial ad wasn't ready yet.");
//                }
//            }
//        });
    }

    private void init() {
        btn1 = (Button) findViewById(R.id.btn1);
        btn2 = (Button) findViewById(R.id.btn2);
        btn3 = (Button) findViewById(R.id.btn3);
        btn4 = (Button) findViewById(R.id.btn4);
        btn5 = (Button) findViewById(R.id.btn5);
        btn6 = (Button) findViewById(R.id.btn6);
        btn7 = (Button) findViewById(R.id.btn7);
        btn8 = (Button) findViewById(R.id.btn8);
        btn9 = (Button) findViewById(R.id.btn9);
    }


    //Function to get values of all buttons.
    private void get_values() {
        b1 = btn1.getText().toString();
        b2 = btn2.getText().toString();
        b3 = btn3.getText().toString();
        b4 = btn4.getText().toString();
        b5 = btn5.getText().toString();
        b6 = btn6.getText().toString();
        b7 = btn7.getText().toString();
        b8 = btn8.getText().toString();
        b9 = btn9.getText().toString();
    }
    private void checking(View view) {
        Button btnCurrent = (Button) view;
        btnCurrent.setText("X");
        if (count <= 4){
            if (btnCurrent.equals(btn1)) {
                if (b2.equals("X")) { //#1 (# about information in note.)
                    if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                } else if (b3.equals("X")) { //#2
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                } else if (b5.equals("X")) { //#3
                    if (b9.equals("")) {
                        handler(btn9);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                } else if (b9.equals("X")) {
                    if (b5.equals("")) {
                        handler(btn5);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                } else if (b4.equals("X")) {
                    if (b7.equals("")) {
                        handler(btn7);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b7.equals("X")) {
                    if (b4.equals("")) {
                        handler(btn4);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                }
            }
            //btnCurrent.btn2

            else if (btnCurrent.equals(btn2)) {
                if (b1.equals("X")) {
                    if (b3.equals("")) {
                        handler(btn3);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b3.equals("X")) {
                    if (b1.equals("")) {
                        handler(btn1);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b5.equals("X")) {
                    if (b8.equals("")) {
                        handler(btn8);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b8.equals("X")) {
                    if (b5.equals("")) {
                        handler(btn5);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    if (b1.equals("")) {
                        handler(btn1);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                }

            }

            //btnCurrent.btn3
            else if (btnCurrent.equals(btn3)) {
                if (b1.equals("X")) {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b2.equals("X")) {
                    if (b1.equals("")) {
                        handler(btn1);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b6.equals("X")) {
                    if (b9.equals("")) {
                        handler(btn9);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b9.equals("X")) {
                    if (b6.equals("")) {
                        handler(btn6);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b5.equals("X")) {
                    if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b7.equals("X")) {
                    if (b5.equals("")) {
                        handler(btn5);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            //btnCurrent.btn4

            else if (btnCurrent.equals(btn4)) {
                if (b5.equals("X")) {
                    if (b6.equals("")) {
                        handler(btn6);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b6.equals("X")) {
                    if (b5.equals("")) {
                        handler(btn5);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b1.equals("X")) {
                    if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b7.equals("X")) {
                    if (b1.equals("")) {
                        handler(btn1);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                }
            }


            //btnCurrent.btn5
            else if (btnCurrent.equals(btn5)) {
                if (b1.equals("X")) {
                    if (b9.equals("")) {
                        handler(btn9);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b9.equals("X")) {
                    if (b1.equals("")) {
                        handler(btn1);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b3.equals("X")) {
                    if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b7.equals("X")) {
                    if (b3.equals("")) {
                        handler(btn3);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b2.equals("X")) {
                    if (b8.equals("")) {
                        handler(btn8);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b8.equals("X")) {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                } else if (b4.equals("X")) {
                    if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b6.equals("X")) {
                    if (b4.equals("")) {
                        handler(btn4);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            //btnCurrent.btn6
            else if (btnCurrent.equals(btn6)) {
                if (b5.equals("X")) {
                    if (b4.equals("")) {
                        handler(btn4);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b4.equals("X")) {
                    if (b5.equals("")) {
                        handler(btn5);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b3.equals("X")) {
                    if (b9.equals("")) {
                        handler(btn9);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b9.equals("X")) {
                    if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            //btnCurrent.btn7
            else if (btnCurrent.equals(btn7)) {
                if (b4.equals("X")) {
                    if (b1.equals("")) {
                        handler(btn1);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b1.equals("X")) {
                    if (b4.equals("")) {
                        handler(btn4);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b8.equals("X")) {
                    if (b9.equals("")) {
                        handler(btn9);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b9.equals("X")) {
                    if (b8.equals("")) {
                        handler(btn8);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                } else if (b3.equals("X")) {
                    if (b5.equals("")) {
                        handler(btn5);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b5.equals("X")) {
                    if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            //btnCurrent.btn8
            else if (btnCurrent.equals(btn8)) {
                if (b2.equals("X")) {
                    if (b5.equals("")) {
                        handler(btn5);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b5.equals("X")) {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                } else if (b7.equals("X")) {
                    if (b9.equals("")) {
                        handler(btn9);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                } else if (b9.equals("X")) {
                    if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                }

            }

            //btnCurrent.btn9
            else if (btnCurrent.equals(btn9)) {
                if (b1.equals("X")) {
                    if (b5.equals("")) {
                        handler(btn5);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b5.equals("X")) {
                    if (b1.equals("")) {
                        handler(btn1);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b3.equals("X")) {
                    if (b6.equals("")) {
                        handler(btn6);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b6.equals("X")) {
                    if (b3.equals("")) {
                        handler(btn3);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b7.equals("X")) {
                    if (b8.equals("")) {
                        handler(btn8);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else if (b8.equals("X")) {
                    if (b7.equals("")) {
                        handler(btn7);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b9.equals("")) {
                        handler(btn9);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    if (b2.equals("")) {
                        handler(btn2);
                    } else if (b1.equals("")) {
                        handler(btn1);
                    } else if (b3.equals("")) {
                        handler(btn3);
                    } else if (b4.equals("")) {
                        handler(btn4);
                    } else if (b6.equals("")) {
                        handler(btn6);
                    } else if (b7.equals("")) {
                        handler(btn7);
                    } else if (b5.equals("")) {
                        handler(btn5);
                    } else if (b8.equals("")) {
                        handler(btn8);
                    } else {
                        Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                    }
                }

            }

            //Parent else.
            else {
                Toast.makeText(getApplicationContext(), "  Error!  ", Toast.LENGTH_SHORT).show();
            }
        }
    }

    //Function - Winning_check
    private void winning_check(View view){
        final MediaPlayer nn = MediaPlayer.create(this,R.raw.pingu_noot_noot);
        get_values();
        if((b1.equals("O")) && (b1.equals(b2)) && b3.equals("")){
                handler_last_move(btn3);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                         winner_name(b1);
                         clean();
                         btn1.setBackgroundResource(R.drawable.radius);
                         btn2.setBackgroundResource(R.drawable.radius);
                         btn3.setBackgroundResource(R.drawable.radius);

                    }
                },250);
                btn1.setBackgroundResource(R.drawable.new_radius);
                btn2.setBackgroundResource(R.drawable.new_radius);
                btn3.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b1.equals("O")) && (b1.equals(b3)) && b2.equals("")){
                handler_last_move(btn2);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b1);
                        clean();
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn2.setBackgroundResource(R.drawable.radius);
                        btn3.setBackgroundResource(R.drawable.radius);

                    }
                },250);
                btn1.setBackgroundResource(R.drawable.new_radius);
                btn2.setBackgroundResource(R.drawable.new_radius);
                btn3.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);
        }
        else if((b2.equals("O")) && (b2.equals(b3)) && b1.equals("")){
                handler_last_move(btn1);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b1);
                        clean();
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn2.setBackgroundResource(R.drawable.radius);
                        btn3.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn1.setBackgroundResource(R.drawable.new_radius);
                btn2.setBackgroundResource(R.drawable.new_radius);
                btn3.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b1.equals("O")) && (b1.equals(b4)) && b7.equals("")){
                handler_last_move(btn7);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b1);
                        clean();
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn4.setBackgroundResource(R.drawable.radius);
                        btn7.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn1.setBackgroundResource(R.drawable.new_radius);
                btn4.setBackgroundResource(R.drawable.new_radius);
                btn7.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);


        }
        else if((b1.equals("O")) && (b1.equals(b7)) && b4.equals("")){
                handler_last_move(btn4);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b1);
                        clean();
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn7.setBackgroundResource(R.drawable.radius);
                        btn4.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn1.setBackgroundResource(R.drawable.new_radius);
                btn7.setBackgroundResource(R.drawable.new_radius);
                btn4.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b4.equals("O")) && (b4.equals(b7)) && b1.equals("")){
                handler_last_move(btn1);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b1);
                        clean();
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn7.setBackgroundResource(R.drawable.radius);
                        btn4.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn1.setBackgroundResource(R.drawable.new_radius);
                btn7.setBackgroundResource(R.drawable.new_radius);
                btn4.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);
        }
        else if((b1.equals("O")) && (b1.equals(b5)) && b9.equals("")){
                handler_last_move(btn9);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b1);
                        clean();
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn1.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn9.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b1.equals("O")) && (b1.equals(b9)) && b5.equals("")){
                handler_last_move(btn5);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b1);
                        clean();
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn1.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn9.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b5.equals("O")) && (b5.equals(b9)) && b1.equals("")){
                handler_last_move(btn1);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b1);
                        clean();
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn1.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn9.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if(b2.equals("O") && b2.equals(b5) && b8.equals("")){
                handler_last_move(btn8);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b2);
                        clean();
                        btn2.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn8.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn2.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn8.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);
        }
        else if((b2.equals("O")) && (b2.equals(b8)) && b5.equals("")){
                handler_last_move(btn5);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b2);
                        clean();
                        btn2.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn8.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn2.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn8.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);
        }
        else if((b5.equals("O")) && (b5.equals(b8)) && b2.equals("")){
                handler_last_move(btn2);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b2);
                        clean();
                        btn2.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn8.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn2.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn8.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b3.equals("O")) && (b3.equals(b5)) && b7.equals("")){
                handler_last_move(btn7);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b3);
                        clean();
                        btn3.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn7.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn3.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn7.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b3.equals("O")) && (b3.equals(b7)) && b5.equals("")){
                handler_last_move(btn5);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b3);
                        clean();
                        btn3.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn7.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn3.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn7.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b5.equals("O")) && (b5.equals(b7)) && b3.equals("")){
                handler_last_move(btn3);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b3);
                        clean();
                        btn3.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn7.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn3.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn7.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b3.equals("O")) && (b3.equals(b6)) && b9.equals("")){
                handler_last_move(btn9);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b3);
                        clean();
                        btn3.setBackgroundResource(R.drawable.radius);
                        btn6.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn3.setBackgroundResource(R.drawable.new_radius);
                btn6.setBackgroundResource(R.drawable.new_radius);
                btn9.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b3.equals("O")) && (b3.equals(b9)) && b6.equals("")){
                handler_last_move(btn6);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b3);
                        clean();
                        btn3.setBackgroundResource(R.drawable.radius);
                        btn6.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn3.setBackgroundResource(R.drawable.new_radius);
                btn6.setBackgroundResource(R.drawable.new_radius);
                btn9.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b6.equals("O")) && (b6.equals(b9)) && b3.equals("")){
                handler_last_move(btn3);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b3);
                        clean();
                        btn3.setBackgroundResource(R.drawable.radius);
                        btn6.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn3.setBackgroundResource(R.drawable.new_radius);
                btn6.setBackgroundResource(R.drawable.new_radius);
                btn9.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b4.equals("O")) && (b4.equals(b5)) && b6.equals("")){
                handler_last_move(btn6);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b4);
                        clean();
                        btn4.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn6.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn4.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn6.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b4.equals("O")) && (b4.equals(b6)) && b5.equals("")){
                handler_last_move(btn5);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b4);
                        clean();
                        btn4.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn6.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn4.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn6.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b5.equals("O")) && (b5.equals(b6)) && b4.equals("")){
                handler_last_move(btn4);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b4);
                        clean();
                        btn4.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn6.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn4.setBackgroundResource(R.drawable.new_radius);
                btn5.setBackgroundResource(R.drawable.new_radius);
                btn6.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b7.equals("O")) && (b7.equals(b8)) && b9.equals("")){
                handler_last_move(btn9);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b7);
                        clean();
                        btn7.setBackgroundResource(R.drawable.radius);
                        btn8.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn7.setBackgroundResource(R.drawable.new_radius);
                btn8.setBackgroundResource(R.drawable.new_radius);
                btn9.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b7.equals("O")) && (b7.equals(b9)) && b8.equals("")){
                handler_last_move(btn8);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b7);
                        clean();
                        btn7.setBackgroundResource(R.drawable.radius);
                        btn8.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn7.setBackgroundResource(R.drawable.new_radius);
                btn8.setBackgroundResource(R.drawable.new_radius);
                btn9.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else if((b8.equals("O")) && (b8.equals(b9)) && b7.equals("")){
                handler_last_move(btn7);
                nn.start();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        winner_name(b7);
                        clean();
                        btn7.setBackgroundResource(R.drawable.radius);
                        btn8.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);

                    }
                },200);
                btn7.setBackgroundResource(R.drawable.new_radius);
                btn8.setBackgroundResource(R.drawable.new_radius);
                btn9.setBackgroundResource(R.drawable.new_radius);
                point_y++;
                tv_y_point.setText("Score: " + point_y);

        }
        else{
            checking(view);
        }
    }
    private void handler(Button bn) { //bn = button name;
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                bn.setText("O");
                btn1.setEnabled(true);
                btn2.setEnabled(true);
                btn3.setEnabled(true);
                btn4.setEnabled(true);
                btn5.setEnabled(true);
                btn6.setEnabled(true);
                btn7.setEnabled(true);
                btn8.setEnabled(true);
                btn9.setEnabled(true);
            }
        }, 200);
        btn1.setEnabled(false);
        btn2.setEnabled(false);
        btn3.setEnabled(false);
        btn4.setEnabled(false);
        btn5.setEnabled(false);
        btn6.setEnabled(false);
        btn7.setEnabled(false);
        btn8.setEnabled(false);
        btn9.setEnabled(false);

    }
    private void handler_last_move(Button bn) { //bn = button name;
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                bn.setText("O");
            }
        },1);
    }


    //Function for flag == 1
    private void second_rule(View view) {
        final MediaPlayer tie = MediaPlayer.create(this,R.raw.tie);
        get_values();
        Button btnCurrent = (Button) view;
        count++;
        btnCurrent.setText("X");        //btn1.
        if (count <= 4) {
//            if ((b1.equals("X") && b2.equals("X") && btnCurrent.equals(btn3) || btnCurrent.equals(btn1) || btnCurrent.equals(btn2)) || (b1.equals("X") && b4.equals("X") && btnCurrent.equals(btn7) || btnCurrent.equals(btn1) || btnCurrent.equals(btn4)) || (b1.equals("X") && b5.equals("X") && b9.equals("X")) || (b2.equals("X") && b5.equals("X") && b8.equals("X")) || (b3.equals("X") && b6.equals("X") && b9.equals("X")) || (b3.equals("X") && b5.equals("X") && b7.equals("X")) || (b4.equals("X") && b5.equals("X") && b6.equals("X")) || (b7.equals("X") && b8.equals("X") && b9.equals("X"))) {
//            }
                if (btnCurrent.equals(btn1)) {
                    if((b2.equals("X") && b3.equals(b2)) || (b4.equals("X") && b7.equals(b4)) || (b5.equals("X") && b9.equals(b5))){}
                    else {
                        if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals("")) || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals("")) || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals("")) || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals("")) || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals("")) || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals("")) || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals("")) || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals("")) || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals("")) || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals("")) || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals("")) || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {
                            winning_check(view);
                        } else {
                            if (b2.equals("X") && b3.equals("")) { //#1 (# about information in note.)
                                if (b3.equals("")) {
                                    handler(btn3);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            } else if (b3.equals("X") && b2.equals("")) { //#2
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            } else if (b5.equals("X") && b9.equals("")) { //#3
                                if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            } else if (b9.equals("X") && b5.equals("")) {
                                if (b5.equals("")) {
                                    handler(btn5);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            } else if (b4.equals("X") && b7.equals("")) {
                                if (b7.equals("")) {
                                    handler(btn7);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b7.equals("X") && b4.equals("")) {
                                if (b4.equals("")) {
                                    handler(btn4);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else if (b3.equals("")) {
                                    handler(btn3);
                                } else if (b4.equals("")) {
                                    handler(btn4);
                                } else if (b5.equals("")) {
                                    handler(btn5);
                                } else if (b6.equals("")) {
                                    handler(btn6);
                                } else if (b7.equals("")) {
                                    handler(btn7);
                                } else if (b8.equals("")) {
                                    handler(btn8);
                                } else if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                    }

                }
                //btnCurrent.btn2

                else if (btnCurrent.equals(btn2)) {
                    if((b1.equals("X") && b3.equals(b1)) || (b5.equals("X") && b8.equals(b5))) {
                    }
                    else {
                        if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals("")) || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals("")) || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals("")) || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals("")) || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals("")) || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals("")) || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals("")) || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals("")) || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals("")) || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals("")) || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals("")) || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {
                            winning_check(view);
                        } else {
                            if (b1.equals("X") && b3.equals("")) {
                                if (b3.equals("")) {
                                    handler(btn3);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b3.equals("X") && b1.equals("")) {
                                if (b1.equals("")) {
                                    handler(btn1);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b5.equals("X") && b8.equals("")) {
                                if (b8.equals("")) {
                                    handler(btn8);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b8.equals("X") && b5.equals("")) {
                                if (b5.equals("")) {
                                    handler(btn5);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                if (b1.equals("")) {
                                    handler(btn1);
                                } else if (b3.equals("")) {
                                    handler(btn3);
                                } else if (b4.equals("")) {
                                    handler(btn4);
                                } else if (b5.equals("")) {
                                    handler(btn5);
                                } else if (b6.equals("")) {
                                    handler(btn6);
                                } else if (b7.equals("")) {
                                    handler(btn7);
                                } else if (b8.equals("")) {
                                    handler(btn8);
                                } else if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            }

                        }
                    }
                }
                //btnCurrent.btn3
                else if (btnCurrent.equals(btn3)) {
                    if((b1.equals("X") && b2.equals(b1)) || (b5.equals("X") && b7.equals(b5)) ||(b6.equals("X") && b9.equals(b6))){}
                    else {
                        if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals("")) || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals("")) || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals("")) || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals("")) || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals("")) || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals("")) || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals("")) || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals("")) || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals("")) || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals("")) || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals("")) || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {
                            winning_check(view);
                        } else {
                            if (b1.equals("X") && b2.equals("")) {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b2.equals("X") && b1.equals("")) {
                                if (b1.equals("")) {
                                    handler(btn1);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b6.equals("X") && b9.equals("")) {
                                if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b9.equals("X") && b6.equals("")) {
                                if (b6.equals("")) {
                                    handler(btn6);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b5.equals("X") && b7.equals("")) {
                                if (b7.equals("")) {
                                    handler(btn7);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b7.equals("X") && b5.equals("")) {
                                if (b5.equals("")) {
                                    handler(btn5);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else if (b1.equals("")) {
                                    handler(btn1);
                                } else if (b4.equals("")) {
                                    handler(btn4);
                                } else if (b5.equals("")) {
                                    handler(btn5);
                                } else if (b6.equals("")) {
                                    handler(btn6);
                                } else if (b7.equals("")) {
                                    handler(btn7);
                                } else if (b8.equals("")) {
                                    handler(btn8);
                                } else if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                    }
                }
                //btnCurrent.btn4

                else if (btnCurrent.equals(btn4)) {
                    if((b1.equals("X") && b7.equals(b1)) || (b5.equals("X") && b6.equals(b5))){}
                    else {
                        if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals("")) || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals("")) || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals("")) || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals("")) || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals("")) || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals("")) || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals("")) || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals("")) || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals("")) || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals("")) || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals("")) || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {
                            winning_check(view);
                        } else {
                            if (b5.equals("X") && b6.equals("")) {
                                if (b6.equals("")) {
                                    handler(btn6);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b6.equals("X") && b5.equals("")) {
                                if (b5.equals("")) {
                                    handler(btn5);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b1.equals("X") && b7.equals("")) {
                                if (b7.equals("")) {
                                    handler(btn7);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b7.equals("X") && b1.equals("")) {
                                if (b1.equals("")) {
                                    handler(btn1);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else if (b1.equals("")) {
                                    handler(btn1);
                                } else if (b3.equals("")) {
                                    handler(btn3);
                                } else if (b5.equals("")) {
                                    handler(btn5);
                                } else if (b6.equals("")) {
                                    handler(btn6);
                                } else if (b7.equals("")) {
                                    handler(btn7);
                                } else if (b8.equals("")) {
                                    handler(btn8);
                                } else if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                    }
                }

                //btnCurrent.btn5
                else if (btnCurrent.equals(btn5)) {
                    if((b1.equals("X") && b9.equals(b1)) || (b3.equals("X") && b7.equals(b3)) || (b2.equals("X") && b8.equals(b2)) ||(b4.equals("X") && b6.equals(b4))){}
                    else {
                        if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals("")) || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals("")) || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals("")) || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals("")) || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals("")) || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals("")) || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals("")) || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals("")) || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals("")) || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals("")) || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals("")) || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {
                            winning_check(view);
                        } else {
                            if (b1.equals("X") && b9.equals("")) {
                                if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b9.equals("X") && b1.equals("")) {
                                if (b1.equals("")) {
                                    handler(btn1);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b3.equals("X") && b7.equals("")) {
                                if (b7.equals("")) {
                                    handler(btn7);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b7.equals("X") && b3.equals("")) {
                                if (b3.equals("")) {
                                    handler(btn3);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b2.equals("X") && b8.equals("")) {
                                if (b8.equals("")) {
                                    handler(btn8);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b8.equals("X") && b2.equals("")) {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            } else if (b4.equals("X") && b6.equals("")) {
                                if (b6.equals("")) {
                                    handler(btn6);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b6.equals("X") && b4.equals("")) {
                                if (b4.equals("")) {
                                    handler(btn4);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else if (b1.equals("")) {
                                    handler(btn1);
                                } else if (b3.equals("")) {
                                    handler(btn3);
                                } else if (b4.equals("")) {
                                    handler(btn4);
                                } else if (b6.equals("")) {
                                    handler(btn6);
                                } else if (b7.equals("")) {
                                    handler(btn7);
                                } else if (b8.equals("")) {
                                    handler(btn8);
                                } else if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                    }
                }
                //btnCurrent.btn6
                else if (btnCurrent.equals(btn6)) {
                    if((b3.equals("X") && b9.equals(b3)) || (b4.equals("X") && b5.equals(b4))){}
                    else {
                        if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals("")) || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals("")) || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals("")) || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals("")) || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals("")) || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals("")) || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals("")) || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals("")) || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals("")) || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals("")) || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals("")) || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {
                            winning_check(view);
                        } else {
                            if (b5.equals("X") && b4.equals("")) {
                                if (b4.equals("")) {
                                    handler(btn4);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b4.equals("X") && b5.equals("")) {
                                if (b5.equals("")) {
                                    handler(btn5);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b3.equals("X") && b9.equals("")) {
                                if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b9.equals("X") && b3.equals("")) {
                                if (b3.equals("")) {
                                    handler(btn3);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else if (b3.equals("")) {
                                    handler(btn3);
                                } else if (b4.equals("")) {
                                    handler(btn4);
                                } else if (b5.equals("")) {
                                    handler(btn5);
                                } else if (b1.equals("")) {
                                    handler(btn1);
                                } else if (b7.equals("")) {
                                    handler(btn7);
                                } else if (b8.equals("")) {
                                    handler(btn8);
                                } else if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                    }
                }

                //btnCurrent.btn7
                else if (btnCurrent.equals(btn7)) {
                    if((b1.equals("X") && b4.equals(b1)) || (b3.equals("X") && b5.equals(b3)) || (b8.equals("X") && b9.equals(b8))){}
                    else {
                        if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals("")) || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals("")) || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals("")) || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals("")) || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals("")) || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals("")) || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals("")) || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals("")) || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals("")) || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals("")) || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals("")) || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {
                            winning_check(view);
                        } else {
                            if (b4.equals("X") && b1.equals("")) {
                                if (b1.equals("")) {
                                    handler(btn1);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b1.equals("X") && b4.equals("")) {
                                if (b4.equals("")) {
                                    handler(btn4);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b8.equals("X") && b9.equals("")) {
                                if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b9.equals("X") && b8.equals("")) {
                                if (b8.equals("")) {
                                    handler(btn8);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            } else if (b3.equals("X") && b5.equals("")) {
                                if (b5.equals("")) {
                                    handler(btn5);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b5.equals("X") && b3.equals("")) {
                                if (b3.equals("")) {
                                    handler(btn3);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                if (b1.equals("")) {
                                    handler(btn1);
                                } else if (b2.equals("")) {
                                    handler(btn2);
                                } else if (b3.equals("")) {
                                    handler(btn3);
                                } else if (b4.equals("")) {
                                    handler(btn4);
                                } else if (b5.equals("")) {
                                    handler(btn5);
                                } else if (b6.equals("")) {
                                    handler(btn6);
                                } else if (b8.equals("")) {
                                    handler(btn8);
                                } else if (b9.equals("")) {
                                    handler(btn9);
                                } else if (b7.equals("")) {
                                    handler(btn7);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                    }
                }
                //btnCurrent.btn8
                else if (btnCurrent.equals(btn8)) {
                    if((b2.equals("X") && b5.equals(b2)) || (b7.equals("X") && b9.equals(b7))){}
                    else {
                        if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals("")) || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals("")) || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals("")) || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals("")) || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals("")) || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals("")) || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals("")) || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals("")) || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals("")) || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals("")) || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals("")) || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {
                            winning_check(view);
                        } else {
                            if (b2.equals("X") && b5.equals("")) {
                                if (b5.equals("")) {
                                    handler(btn5);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b5.equals("X") && b2.equals("")) {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            } else if (b7.equals("X") && b9.equals("")) {
                                if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            } else if (b9.equals("X") && b7.equals("")) {
                                if (b7.equals("")) {
                                    handler(btn7);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else if (b1.equals("")) {
                                    handler(btn1);
                                } else if (b3.equals("")) {
                                    handler(btn3);
                                } else if (b4.equals("")) {
                                    handler(btn4);
                                } else if (b6.equals("")) {
                                    handler(btn6);
                                } else if (b7.equals("")) {
                                    handler(btn7);
                                } else if (b5.equals("")) {
                                    handler(btn5);
                                } else if (b9.equals("")) {
                                    handler(btn9);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            }

                        }
                    }
                }

                //btnCurrent.btn9
                else if (btnCurrent.equals(btn9)) {
                    if((b1.equals("X") && b5.equals(b1)) || (b3.equals("X") && b6.equals(b3)) || (b7.equals("X") && b8.equals(b7))){}
                    else {
                        if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals("")) || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals("")) || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals("")) || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals("")) || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals("")) || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals("")) || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals("")) || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals("")) || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals("")) || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals("")) || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals("")) || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {
                            winning_check(view);
                        } else {
                            if (b1.equals("X") && b5.equals("")) {
                                if (b5.equals("")) {
                                    handler(btn5);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b5.equals("X") && b1.equals("")) {
                                if (b1.equals("")) {
                                    handler(btn1);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b3.equals("X") && b6.equals("")) {
                                if (b6.equals("")) {
                                    handler(btn6);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b6.equals("X") && b3.equals("")) {
                                if (b3.equals("")) {
                                    handler(btn3);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b7.equals("X") && b8.equals("")) {
                                if (b8.equals("")) {
                                    handler(btn8);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else if (b8.equals("X") && b7.equals("")) {
                                if (b7.equals("")) {
                                    handler(btn7);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                if (b2.equals("")) {
                                    handler(btn2);
                                } else if (b1.equals("")) {
                                    handler(btn1);
                                } else if (b3.equals("")) {
                                    handler(btn3);
                                } else if (b4.equals("")) {
                                    handler(btn4);
                                } else if (b6.equals("")) {
                                    handler(btn6);
                                } else if (b7.equals("")) {
                                    handler(btn7);
                                } else if (b5.equals("")) {
                                    handler(btn5);
                                } else if (b8.equals("")) {
                                    handler(btn8);
                                } else {
                                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                                }
                            }

                        }
                    }
                }
                //Parent else.
                else {
                    Toast.makeText(getApplicationContext(), "  Restart the Game!  ", Toast.LENGTH_SHORT).show();
                }

        }
    }
    private void winner_name(String b1_b9){
        String x = getIntent().getStringExtra("Player_x");
        String y = getIntent().getStringExtra("Player_o");

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
               display.setText("Waiting for Winner...");
            }
        },1000);
        if(b1_b9.equals("X")) {
            if (x.equals("")) {
                display.setText("Winner Player 'X'");
            } else {
                display.setText("Winner " + x);
            }
        }
        else {
            if (y.equals("")) {
                display.setText("Winner Player 'O'");
            } else {
                display.setText("Winner " + y);
            }
        }
    }

    public void Check(View view) {
        String put_player = getIntent().getStringExtra("Player");
        get_values(); // Function to get values of all buttons.
        String x = getIntent().getStringExtra("Player_x");
        String y = getIntent().getStringExtra("Player_o");
        final MediaPlayer mp = MediaPlayer.create(getApplicationContext(), R.raw.smple);
        final MediaPlayer nn = MediaPlayer.create(this,R.raw.pingu_noot_noot);
        final MediaPlayer tie = MediaPlayer.create(this, R.raw.tie);
        final String[] idea_plus = {idea.getText().toString()};
        final String[] undo_plus = {undo.getText().toString()};
        final String[] emergency_plus = {emergency.getText().toString()};
        //Duplicates..
        if (put_player.equals("One_Player")) {

            //  final Dialog dialog = new Dialog(Tic_Tac_Toe.this, R.style.NewDialog);
            if (musicOnOff == 0) {
                mp.stop();
            }
            else{
                mp.start();
            }
                Button btnCurrent = (Button) view;
                if (btnCurrent.getText().toString().equals("")) {
                    if (flag == 0) {
                            count++;
                            btnCurrent.setText("X");
                            if (btnCurrent.equals(btn1)) {
                                handler(btn5);
                            } else if (btnCurrent.equals(btn2)) {
                                handler(btn5);

                            } else if (btnCurrent.equals(btn3)) {
                                handler(btn5);

                            } else if (btnCurrent.equals(btn4)) {
                                handler(btn5);

                            } else if (btnCurrent.equals(btn5)) {
                                handler(btn3);

                            } else if (btnCurrent.equals(btn6)) {
                                handler(btn5);

                            } else if (btnCurrent.equals(btn7)) {
                                handler(btn5);

                            } else if (btnCurrent.equals(btn8)) {
                                handler(btn5);

                            } else if (btnCurrent.equals(btn9)) {
                                handler(btn5);

                            } else {
                                Toast.makeText(getApplicationContext(), "  Error!  ", Toast.LENGTH_SHORT).show();
                            }
                            flag = 1;
                        }
                    else if (flag == 1) {
                        if(count <= 4) {
                            second_rule(view); //Function for flag == 1
                        }
                    }
                    else{
                        Toast.makeText(getApplicationContext(),"  Restart the Game!  ",Toast.LENGTH_SHORT).show();
                    }
                    if (count > 2) { //Winning and Tie Conditions.
                        get_values();
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                if (b1.equals("X") && b1.equals(b2) && b1.equals(b3)) { // Line 1 (Horizontal)
                                    winner_name(b1);
                                    clean();
                                    btn1.setBackgroundResource(R.drawable.radius);
                                    btn2.setBackgroundResource(R.drawable.radius);
                                    btn3.setBackgroundResource(R.drawable.radius);
                                } else if (b4.equals("X") && b4.equals(b5) && b4.equals(b6)) { // Line 2 (Horizontal)
                                    winner_name(b4);
                                    clean();
                                    btn4.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn6.setBackgroundResource(R.drawable.radius);
                                } else if (b7.equals("X") && b7.equals(b8) && b7.equals(b9)) { // Line 3 (Horizontal)
                                    winner_name(b7);
                                    clean();
                                    btn7.setBackgroundResource(R.drawable.radius);
                                    btn8.setBackgroundResource(R.drawable.radius);
                                    btn9.setBackgroundResource(R.drawable.radius);
                                } else if (b1.equals("X") && b1.equals(b4) && b1.equals(b7)) { //Line 1 (Vertical)
                                   winner_name(b1);
                                    clean();
                                    btn1.setBackgroundResource(R.drawable.radius);
                                    btn4.setBackgroundResource(R.drawable.radius);
                                    btn7.setBackgroundResource(R.drawable.radius);
                                } else if (b2.equals("X") && b2.equals(b5) && b2.equals(b8)) {  //Line 2 (Vertical)
                                  winner_name(b2);
                                    clean();
                                    btn2.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn8.setBackgroundResource(R.drawable.radius);
                                } else if (b3.equals("X") && b3.equals(b6) && b3.equals(b9)) {  //Line 3 (Vertical)
                                   winner_name(b3);
                                    clean();
                                    btn3.setBackgroundResource(R.drawable.radius);
                                    btn6.setBackgroundResource(R.drawable.radius);
                                    btn9.setBackgroundResource(R.drawable.radius);
                                } else if (b1.equals("X") && b1.equals(b5) && b1.equals(b9)) { // 1 diagonal
                                   winner_name(b1);
                                    clean();
                                    btn1.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn9.setBackgroundResource(R.drawable.radius);
                                } else if (b3.equals("X") && b3.equals(b5) && b3.equals(b7)) { // 2 diagonal
                                   winner_name(b3);
                                    clean();
                                    btn3.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn7.setBackgroundResource(R.drawable.radius);
                                } else if (count > 4) {
                                    clean();
                                    btn1.setBackgroundResource(R.drawable.radius);
                                    btn2.setBackgroundResource(R.drawable.radius);
                                    btn3.setBackgroundResource(R.drawable.radius);
                                    btn4.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn6.setBackgroundResource(R.drawable.radius);
                                    btn7.setBackgroundResource(R.drawable.radius);
                                    btn8.setBackgroundResource(R.drawable.radius);
                                    btn9.setBackgroundResource(R.drawable.radius);
                                    new Handler().postDelayed(new Runnable() {
                                        @Override
                                        public void run() {
                                            display.setText("Waiting for Winner...");
                                        }
                                    },1000);
                                    display.setText("Don't play like it!");
                                }

//                                if (b1.equals("X") && b1.equals(b2) && b1.equals(b3)) {
////                                    btn1.setBackgroundResource(R.drawable.radius);
////                                    btn2.setBackgroundResource(R.drawable.radius);
////                                    btn3.setBackgroundResource(R.drawable.radius);
//                                } else if (b4.equals("X") && b4.equals(b5) && b4.equals(b6)) {
////                                    btn4.setBackgroundResource(R.drawable.radius);
////                                    btn5.setBackgroundResource(R.drawable.radius);
////                                    btn6.setBackgroundResource(R.drawable.radius);
//                                } else if (b7.equals("X") && b7.equals(b8) && b7.equals(b9)) {
////                                    btn7.setBackgroundResource(R.drawable.radius);
////                                    btn8.setBackgroundResource(R.drawable.radius);
////                                    btn9.setBackgroundResource(R.drawable.radius);
//                                } else if (b1.equals("X") && b1.equals(b4) && b1.equals(b7)) {
////                                    btn1.setBackgroundResource(R.drawable.radius);
////                                    btn4.setBackgroundResource(R.drawable.radius);
////                                    btn7.setBackgroundResource(R.drawable.radius);
//                                } else if (b2.equals("X") && b2.equals(b5) && b2.equals(b8)) {
////                                    btn2.setBackgroundResource(R.drawable.radius);
////                                    btn5.setBackgroundResource(R.drawable.radius);
////                                    btn8.setBackgroundResource(R.drawable.radius);
//                                } else if (b3.equals("X") && b3.equals(b6) && b3.equals(b9)) {
////                                    btn3.setBackgroundResource(R.drawable.radius);
////                                    btn6.setBackgroundResource(R.drawable.radius);
////                                    btn9.setBackgroundResource(R.drawable.radius);
//                                } else if (b1.equals("X") && b1.equals(b5) && b1.equals(b9)) {
////                                    btn1.setBackgroundResource(R.drawable.radius);
////                                    btn5.setBackgroundResource(R.drawable.radius);
////                                    btn9.setBackgroundResource(R.drawable.radius);
//                                } else if (b3.equals("X") && b3.equals(b5) && b3.equals(b7)) {
////                                    btn3.setBackgroundResource(R.drawable.radius);
////                                    btn5.setBackgroundResource(R.drawable.radius);
////                                    btn7.setBackgroundResource(R.drawable.radius);
//                                }
//                                else if(count == 5){
////                                    btn1.setBackgroundResource(R.drawable.radius);
////                                    btn2.setBackgroundResource(R.drawable.radius);
////                                    btn3.setBackgroundResource(R.drawable.radius);
////                                    btn4.setBackgroundResource(R.drawable.radius);
////                                    btn5.setBackgroundResource(R.drawable.radius);
////                                    btn6.setBackgroundResource(R.drawable.radius);
////                                    btn7.setBackgroundResource(R.drawable.radius);
////                                    btn8.setBackgroundResource(R.drawable.radius);
////                                    btn9.setBackgroundResource(R.drawable.radius);
//                                }
                                btn1.setEnabled(true);
                                btn2.setEnabled(true);
                                btn3.setEnabled(true);
                                btn4.setEnabled(true);
                                btn5.setEnabled(true);
                                btn6.setEnabled(true);
                                btn7.setEnabled(true);
                                btn8.setEnabled(true);
                                btn9.setEnabled(true);
                            }
                        }, 200);
                        if (b1.equals("X") && b1.equals(b2) && b1.equals(b3)) {
                            nn.start();
                            btn1.setBackgroundResource(R.drawable.new_radius);
                            btn2.setBackgroundResource(R.drawable.new_radius);
                            btn3.setBackgroundResource(R.drawable.new_radius);
                            if (b1.equals("X")) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            }
                        } else if (b4.equals("X") && b4.equals(b5) && b4.equals(b6)) {
                            nn.start();
                            btn4.setBackgroundResource(R.drawable.new_radius);
                            btn5.setBackgroundResource(R.drawable.new_radius);
                            btn6.setBackgroundResource(R.drawable.new_radius);
                            if (b4.equals("X") && b4.equals(b5) && b5.equals(b6)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            }
                        } else if (b7.equals("X") && b7.equals(b8) && b7.equals(b9)) {
                            nn.start();
                            btn7.setBackgroundResource(R.drawable.new_radius);
                            btn8.setBackgroundResource(R.drawable.new_radius);
                            btn9.setBackgroundResource(R.drawable.new_radius);
                            if (b7.equals("X") && b7.equals(b8) && b8.equals(b9)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            }
                        } else if (b1.equals("X") && b1.equals(b4) && b1.equals(b7)) {
                            nn.start();
                            btn1.setBackgroundResource(R.drawable.new_radius);
                            btn4.setBackgroundResource(R.drawable.new_radius);
                            btn7.setBackgroundResource(R.drawable.new_radius);
                            if (b1.equals("X") && b1.equals(b4) && b4.equals(b7)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            }
                        } else if (b2.equals("X") && b2.equals(b5) && b2.equals(b8)) {
                            nn.start();
                            btn2.setBackgroundResource(R.drawable.new_radius);
                            btn5.setBackgroundResource(R.drawable.new_radius);
                            btn8.setBackgroundResource(R.drawable.new_radius);
                            if (b2.equals("X") && b2.equals(b5) && b5.equals(b8)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            }
                        } else if (b3.equals("X") && b3.equals(b6) && b3.equals(b9)) {
                            nn.start();
                            btn3.setBackgroundResource(R.drawable.new_radius);
                            btn6.setBackgroundResource(R.drawable.new_radius);
                            btn9.setBackgroundResource(R.drawable.new_radius);
                            if (b3.equals("X") && b3.equals(b6) && b6.equals(b9)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            }
                        } else if (b1.equals("X") && b1.equals(b5) && b1.equals(b9)) {
                            nn.start();
                            btn1.setBackgroundResource(R.drawable.new_radius);
                            btn5.setBackgroundResource(R.drawable.new_radius);
                            btn9.setBackgroundResource(R.drawable.new_radius);
                            if (b1.equals("X") && b1.equals(b5) && b5.equals(b9)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            }
                        } else if (b3.equals("X") && b3.equals(b5) && b3.equals(b7)) {
                            nn.start();
                            btn3.setBackgroundResource(R.drawable.new_radius);
                            btn5.setBackgroundResource(R.drawable.new_radius);
                            btn7.setBackgroundResource(R.drawable.new_radius);
                            if (b3.equals("X") && b3.equals(b5) && b5.equals(b7)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            }
                        }
                            if(count > 4){
                                tie.start();
                                btn1.setBackgroundResource(R.drawable.new_radius);
                                btn2.setBackgroundResource(R.drawable.new_radius);
                                btn3.setBackgroundResource(R.drawable.new_radius);
                                btn4.setBackgroundResource(R.drawable.new_radius);
                                btn5.setBackgroundResource(R.drawable.new_radius);
                                btn6.setBackgroundResource(R.drawable.new_radius);
                                btn7.setBackgroundResource(R.drawable.new_radius);
                                btn8.setBackgroundResource(R.drawable.new_radius);
                                btn9.setBackgroundResource(R.drawable.new_radius);

                            }


                        btn1.setEnabled(false);
                        btn2.setEnabled(false);
                        btn3.setEnabled(false);
                        btn4.setEnabled(false);
                        btn5.setEnabled(false);
                        btn6.setEnabled(false);
                        btn7.setEnabled(false);
                        btn8.setEnabled(false);
                        btn9.setEnabled(false);


                    }
                    emergency.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            loadInt_emergency();
                            if (isConnected()){
                                if (emergency_plus[0].equals("1")) {
                                    clean();
                                    Toast.makeText(getApplicationContext(), "  Play Again!  ", Toast.LENGTH_SHORT).show();
                                    emergency_plus[0] ="0";
                                    emergency.setText("0");
                                }
                                else {
                                    UnityAds.show(Tic_Tac_Toe.this, int_ads_id_emergency, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                                        @Override
                                        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                                            Toast.makeText(getApplicationContext(), "Try Again!", Toast.LENGTH_SHORT).show();

                                        }

                                        @Override
                                        public void onUnityAdsShowStart(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowClick(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                                            emergency_plus[0] = "1";
                                            emergency.setText("1");
                                        }
                                    });
                                }
                            }else{
                                Toast.makeText(getApplicationContext(),"No Internet Connection!",Toast.LENGTH_SHORT).show();
                            }
                        }
                    });


//                    emergency.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            get_values();
//                            if (isConnected()){
//                                if (emergency_plus[0].equals("1")) {
//                                    clean();
//                                    Toast.makeText(getApplicationContext(), "  Play Again!  ", Toast.LENGTH_SHORT).show();
//                                    emergency.setText("0");
//                                } else {
//                                    if (rewardedAd != null) {
//                                        Activity activityContext = Tic_Tac_Toe.this;
//                                        rewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
//                                            @Override
//                                            public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                                                // Handle the reward.
////                                       Log.d(TAG, "The user earned the reward.");
////                                      int rewardAmount = rewardItem.getAmount();
////                                       String rewardType = rewardItem.getType();
//                                                emergency_plus[0] = "1";
//                                                emergency.setText("1");
//                                            }
//                                        });
//                                        rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                                            @Override
//                                            public void onAdClicked() {
//                                                // Called when a click is recorded for an ad.
//                                                // Log.d(TAG, "Ad was clicked.");
//                                            }
//
//                                            @Override
//                                            public void onAdDismissedFullScreenContent() {
//                                                // Called when ad is dismissed.
//                                                // Set the ad reference to null so you don't show the ad a second time.
//                                                //  Log.d(TAG, "Ad dismissed fullscreen content.");
//                                                rewardedAd = null;
//                                                load_red_emergency();
//                                            }
//
//                                            @Override
//                                            public void onAdFailedToShowFullScreenContent(AdError adError) {
//                                                // Called when ad fails to show.
//                                                //  Log.e(TAG, "Ad failed to show fullscreen content.");
//                                                rewardedAd = null;
//                                            }
//
//                                            @Override
//                                            public void onAdImpression() {
//                                                // Called when an impression is recorded for an ad.
//                                                // Log.d(TAG, "Ad recorded an impression.");
//
//                                            }
//
//                                            @Override
//                                            public void onAdShowedFullScreenContent() {
//                                                // Called when ad is shown.
//                                                // Log.d(TAG, "Ad showed fullscreen content.");
//
//                                            }
//                                        });
//                                    } else {
////                                      Log.d(TAG, "The rewarded ad wasn't ready yet.");
//                                    }
//                                }
//                        }else{
//                                Toast.makeText(Tic_Tac_Toe.this, "No Internet Connection!", Toast.LENGTH_SHORT).show();
//                            }
//
//                        }
//                    });
                    undo.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            loadInt_undo();
                            if (isConnected()){
                                if (undo_plus[0].equals("1")) {
                                    if (count == 1) {
                                    clean();
                                } else {
                                    Toast.makeText(getApplicationContext(),"  Invalid Time!  ",Toast.LENGTH_SHORT).show();
                                }
                                    undo.setText("0");
                                    undo_plus[0] = "0";

                                }
                                else {
                                    UnityAds.show(Tic_Tac_Toe.this, int_ads_id_undo, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                                        @Override
                                        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                                            Toast.makeText(getApplicationContext(), "Try Again!", Toast.LENGTH_SHORT).show();

                                        }

                                        @Override
                                        public void onUnityAdsShowStart(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowClick(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                                            undo_plus[0] = "1";
                                            undo.setText("1");
                                        }
                                    });
                                }
                            }else{
                                Toast.makeText(getApplicationContext(),"No Internet Connection!",Toast.LENGTH_SHORT).show();
                            }
                        }
                    });


//                    undo.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            get_values();
//                            if(undo_plus[0].equals("1")){
//                                if (count == 1) {
//                                    clean();
//                                } else {
//                                    Toast.makeText(getApplicationContext(),"  Invalid Time!  ",Toast.LENGTH_SHORT).show();
//                                }
//                                undo.setText("0");
//                            }
//                            else {
//                                if (rewardedAd != null) {
//                                    Activity activityContext = Tic_Tac_Toe.this;
//                                    rewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
//                                        @Override
//                                        public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                                            // Handle the reward.
////                                       Log.d(TAG, "The user earned the reward.");
////                                      int rewardAmount = rewardItem.getAmount();
////                                       String rewardType = rewardItem.getType();
//                                            undo_plus[0] = "1";
//                                            undo.setText("1");
//                                        }
//                                    });
//                                    rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                                        @Override
//                                        public void onAdClicked() {
//                                            // Called when a click is recorded for an ad.
//                                            // Log.d(TAG, "Ad was clicked.");
//                                        }
//
//                                        @Override
//                                        public void onAdDismissedFullScreenContent() {
//                                            // Called when ad is dismissed.
//                                            // Set the ad reference to null so you don't show the ad a second time.
//                                            //  Log.d(TAG, "Ad dismissed fullscreen content.");
//                                            rewardedAd = null;
//                                            load_red_undo();
//                                        }
//
//                                        @Override
//                                        public void onAdFailedToShowFullScreenContent(AdError adError) {
//                                            // Called when ad fails to show.
//                                            //  Log.e(TAG, "Ad failed to show fullscreen content.");
//                                            rewardedAd = null;
//                                        }
//
//                                        @Override
//                                        public void onAdImpression() {
//                                            // Called when an impression is recorded for an ad.
//                                            // Log.d(TAG, "Ad recorded an impression.");
//
//                                        }
//
//                                        @Override
//                                        public void onAdShowedFullScreenContent() {
//                                            // Called when ad is shown.
//                                            // Log.d(TAG, "Ad showed fullscreen content.");
//
//                                        }
//                                    });
//                                } else {
////                           Log.d(TAG, "The rewarded ad wasn't ready yet.");
//                                }
//                            }
//
//                        }
//                    });


//                    undo.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            if (count == 1) {
//                                clean();
//                            }
//                        }
//
//                    });
//                    emergency.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                           clean();
//                           Toast.makeText(getApplicationContext(),"  Play Again!  ",Toast.LENGTH_SHORT).show();
//                        }
//                    });
                    idea.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            get_values();
                            loadInt_idea();
                            if (isConnected()){
                            if(idea_plus[0].equals("1")){
                                idea_function_single_player();
                                idea.setText("0");
                                idea_plus[0] = "0";
                            }
                                else {
                                    UnityAds.show(Tic_Tac_Toe.this, int_ads_id_idea, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                                        @Override
                                        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                                            Toast.makeText(getApplicationContext(), "Try Again!", Toast.LENGTH_SHORT).show();

                                        }

                                        @Override
                                        public void onUnityAdsShowStart(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowClick(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                                            idea_plus[0] = "1";
                                            idea.setText("1");
                                        }
                                    });
                                }
                            }else{
                                Toast.makeText(getApplicationContext(),"No Internet Connection!",Toast.LENGTH_SHORT).show();
                            }
                        }
                    });



//                    idea.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            get_values();
//                            if(idea_plus[0].equals("1")){
//                                idea_function_single_player();
//                                idea.setText("0");
//                            }
//                            else {
//                                if (rewardedAd != null) {
//                                    Activity activityContext = Tic_Tac_Toe.this;
//                                    rewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
//                                        @Override
//                                        public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                                            // Handle the reward.
////                                       Log.d(TAG, "The user earned the reward.");
////                                      int rewardAmount = rewardItem.getAmount();
////                                       String rewardType = rewardItem.getType();
//                                            idea_plus[0] = "1";
//                                            idea.setText("1");
//                                        }
//                                    });
//                                    rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                                        @Override
//                                        public void onAdClicked() {
//                                            // Called when a click is recorded for an ad.
//                                            // Log.d(TAG, "Ad was clicked.");
//                                        }
//
//                                        @Override
//                                        public void onAdDismissedFullScreenContent() {
//                                            // Called when ad is dismissed.
//                                            // Set the ad reference to null so you don't show the ad a second time.
//                                            //  Log.d(TAG, "Ad dismissed fullscreen content.");
//                                            rewardedAd = null;
//                                            load_red();
//                                        }
//
//                                        @Override
//                                        public void onAdFailedToShowFullScreenContent(AdError adError) {
//                                            // Called when ad fails to show.
//                                            //  Log.e(TAG, "Ad failed to show fullscreen content.");
//                                            rewardedAd = null;
//                                        }
//
//                                        @Override
//                                        public void onAdImpression() {
//                                            // Called when an impression is recorded for an ad.
//                                            // Log.d(TAG, "Ad recorded an impression.");
//
//                                        }
//
//                                        @Override
//                                        public void onAdShowedFullScreenContent() {
//                                            // Called when ad is shown.
//                                            // Log.d(TAG, "Ad showed fullscreen content.");
//
//                                        }
//                                    });
//                                } else {
////                           Log.d(TAG, "The rewarded ad wasn't ready yet.");
//                                }
//                            }
//
//                        }
//                    });


                }
        }

            //Two_Player
        else if (put_player.equals("Two_Player")) {
            if (musicOnOff == 1) {
                mp.start();
            }
            else{
                mp.stop();
                nn.stop();
                tie.stop();
            }
                Button btnCurrent = (Button) view;
                if (btnCurrent.getText().toString().equals("")) {
                    count++;
                    if (flag == 0) {
                        btnCurrent.setText("X");
                        flag = 1;
                    } else {
                        btnCurrent.setText("O");
                        flag = 0;
                    }
                    if (count > 4) {
                        get_values(); // All Button Values.
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                if (b1.equals(b2) && b2.equals(b3) && !b1.equals("")) { // Line 1 (Horizontal)
                                    winner_name(b1);
                                    clean();
                                } else if (b4.equals(b5) && b5.equals(b6) && !b4.equals("")) { // Line 2 (Horizontal)
                                    winner_name(b4);
                                    clean();
                                } else if (b7.equals(b8) && b8.equals(b9) && !b7.equals("")) { // Line 3 (Horizontal)
                                    winner_name(b7);
                                    clean();
                                } else if (b1.equals(b4) && b4.equals(b7) && !b1.equals("")) { //Line 1 (Vertical)
                                   winner_name(b1);
                                    clean();
                                } else if (b2.equals(b5) && b5.equals(b8) && !b2.equals("")) {  //Line 2 (Vertical)
                                   winner_name(b2);
                                    clean();
                                } else if (b3.equals(b6) && b6.equals(b9) && !b3.equals("")) {  //Line 3 (Vertical)
                                    winner_name(b3);
                                    clean();
                                } else if (b1.equals(b5) && b5.equals(b9) && !b1.equals("")) { // 1 diagonal
                                    winner_name(b1);
                                    clean();
                                } else if (b3.equals(b5) && b5.equals(b7) && !b3.equals("")) { // 2 diagonal
                                    winner_name(b3);
                                    clean();
                                } else if (count == 9) {
                                    new Handler().postDelayed(new Runnable() {
                                        @Override
                                        public void run() {
                                            display.setText("Waiting for Winner...");
                                        }
                                    },1000);
                                    display.setText("Don't play like it!");
                                    clean();
                                }


                                if (b1.equals(b2) && b2.equals(b3) && !b1.equals("")) {
                                    btn1.setBackgroundResource(R.drawable.radius);
                                    btn2.setBackgroundResource(R.drawable.radius);
                                    btn3.setBackgroundResource(R.drawable.radius);
                                } else if (b4.equals(b5) && b5.equals(b6) && !b4.equals("")) {
                                    btn4.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn6.setBackgroundResource(R.drawable.radius);
                                } else if (b7.equals(b8) && b8.equals(b9) && !b7.equals("")) {
                                    btn7.setBackgroundResource(R.drawable.radius);
                                    btn8.setBackgroundResource(R.drawable.radius);
                                    btn9.setBackgroundResource(R.drawable.radius);
                                } else if (b1.equals(b4) && b4.equals(b7) && !b1.equals("")) {
                                    btn1.setBackgroundResource(R.drawable.radius);
                                    btn4.setBackgroundResource(R.drawable.radius);
                                    btn7.setBackgroundResource(R.drawable.radius);
                                } else if (b2.equals(b5) && b5.equals(b8) && !b2.equals("")) {
                                    btn2.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn8.setBackgroundResource(R.drawable.radius);
                                } else if (b3.equals(b6) && b6.equals(b9) && !b3.equals("")) {
                                    btn3.setBackgroundResource(R.drawable.radius);
                                    btn6.setBackgroundResource(R.drawable.radius);
                                    btn9.setBackgroundResource(R.drawable.radius);
                                } else if (b1.equals(b5) && b5.equals(b9) && !b1.equals("")) {
                                    btn1.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn9.setBackgroundResource(R.drawable.radius);
                                } else if (b3.equals(b5) && b5.equals(b7) && !b3.equals("")) {
                                    btn3.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn7.setBackgroundResource(R.drawable.radius);
                                }
                                else if(count == 9){
                                    btn1.setBackgroundResource(R.drawable.radius);
                                    btn2.setBackgroundResource(R.drawable.radius);
                                    btn3.setBackgroundResource(R.drawable.radius);
                                    btn4.setBackgroundResource(R.drawable.radius);
                                    btn5.setBackgroundResource(R.drawable.radius);
                                    btn6.setBackgroundResource(R.drawable.radius);
                                    btn7.setBackgroundResource(R.drawable.radius);
                                    btn8.setBackgroundResource(R.drawable.radius);
                                    btn9.setBackgroundResource(R.drawable.radius);
                                }
                                btn1.setEnabled(true);
                                btn2.setEnabled(true);
                                btn3.setEnabled(true);
                                btn4.setEnabled(true);
                                btn5.setEnabled(true);
                                btn6.setEnabled(true);
                                btn7.setEnabled(true);
                                btn8.setEnabled(true);
                                btn9.setEnabled(true);


                            }
                        }, 200);
                        btn1.setEnabled(false);
                        btn2.setEnabled(false);
                        btn3.setEnabled(false);
                        btn4.setEnabled(false);
                        btn5.setEnabled(false);
                        btn6.setEnabled(false);
                        btn7.setEnabled(false);
                        btn8.setEnabled(false);
                        btn9.setEnabled(false);
                        if (b1.equals(b2) && b2.equals(b3) && !b1.equals("")) {
                            nn.start();
                            btn1.setBackgroundResource(R.drawable.new_radius);
                            btn2.setBackgroundResource(R.drawable.new_radius);
                            btn3.setBackgroundResource(R.drawable.new_radius);
                            if (b1.equals("X")) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            } else if (b1.equals("O")) {
                                point_y++;
                                tv_y_point.setText("Score: " + point_y);
                            }

                        } else if (b4.equals(b5) && b5.equals(b6) && !b4.equals("")) {
                            nn.start();
                            btn4.setBackgroundResource(R.drawable.new_radius);
                            btn5.setBackgroundResource(R.drawable.new_radius);
                            btn6.setBackgroundResource(R.drawable.new_radius);
                            if (b4.equals("X") && b4.equals(b5) && b5.equals(b6)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            } else if (b4.equals("O") && b4.equals(b5) && b5.equals(b6)) {
                                point_y++;
                                tv_y_point.setText("Score: " + point_y);
                            }
                        } else if (b7.equals(b8) && b8.equals(b9) && !b7.equals("")) {
                            nn.start();
                            btn7.setBackgroundResource(R.drawable.new_radius);
                            btn8.setBackgroundResource(R.drawable.new_radius);
                            btn9.setBackgroundResource(R.drawable.new_radius);
                            if (b7.equals("X") && b7.equals(b8) && b8.equals(b9)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            } else if (b7.equals("O") && b7.equals(b8) && b8.equals(b9)) {
                                point_y++;
                                tv_y_point.setText("Score: " + point_y);
                            }
                        } else if (b1.equals(b4) && b4.equals(b7) && !b1.equals("")) {
                            nn.start();
                            btn1.setBackgroundResource(R.drawable.new_radius);
                            btn4.setBackgroundResource(R.drawable.new_radius);
                            btn7.setBackgroundResource(R.drawable.new_radius);
                            if (b1.equals("X") && b1.equals(b4) && b4.equals(b7)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            } else if (b1.equals("O") && b1.equals(b7) && b4.equals(b7)) {
                                point_y++;
                                tv_y_point.setText("Score: " + point_y);
                            }
                        } else if (b2.equals(b5) && b5.equals(b8) && !b2.equals("")) {
                            nn.start();
                            btn2.setBackgroundResource(R.drawable.new_radius);
                            btn5.setBackgroundResource(R.drawable.new_radius);
                            btn8.setBackgroundResource(R.drawable.new_radius);
                            if (b2.equals("X") && b2.equals(b5) && b5.equals(b8)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            } else if (b2.equals("O") && b2.equals(b5) && b5.equals(b8)) {
                                point_y++;
                                tv_y_point.setText("Score: " + point_y);
                            }
                        } else if (b3.equals(b6) && b6.equals(b9) && !b3.equals("")) {
                            nn.start();
                            btn3.setBackgroundResource(R.drawable.new_radius);
                            btn6.setBackgroundResource(R.drawable.new_radius);
                            btn9.setBackgroundResource(R.drawable.new_radius);
                            if (b3.equals("X") && b3.equals(b6) && b6.equals(b9)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            } else if (b3.equals("O") && b3.equals(b6) && b6.equals(b9)) {
                                point_y++;
                                tv_y_point.setText("Score: " + point_y);
                            }
                        } else if (b1.equals(b5) && b5.equals(b9) && !b1.equals("")) {
                            nn.start();
                            btn1.setBackgroundResource(R.drawable.new_radius);
                            btn5.setBackgroundResource(R.drawable.new_radius);
                            btn9.setBackgroundResource(R.drawable.new_radius);
                            if (b1.equals("X") && b1.equals(b5) && b5.equals(b9)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            } else if (b1.equals("O") && b1.equals(b5) && b5.equals(b9)) {
                                point_y++;
                                tv_y_point.setText("Score: " + point_y);
                            }
                        } else if (b3.equals(b5) && b5.equals(b7) && !b3.equals("")) {
                            nn.start();
                            btn3.setBackgroundResource(R.drawable.new_radius);
                            btn5.setBackgroundResource(R.drawable.new_radius);
                            btn7.setBackgroundResource(R.drawable.new_radius);
                            if (b3.equals("X") && b3.equals(b5) && b5.equals(b7)) {
                                point_x++;
                                tv_x_point.setText("Score: " + point_x);
                            } else if (b3.equals("O") && b3.equals(b5) && b5.equals(b7)) {
                                point_y++;
                                tv_y_point.setText("Score: " + point_y);
                            }
                        }
                        else if(count == 9){
                            tie.start();
                            btn1.setBackgroundResource(R.drawable.new_radius);
                            btn2.setBackgroundResource(R.drawable.new_radius);
                            btn3.setBackgroundResource(R.drawable.new_radius);
                            btn4.setBackgroundResource(R.drawable.new_radius);
                            btn5.setBackgroundResource(R.drawable.new_radius);
                            btn6.setBackgroundResource(R.drawable.new_radius);
                            btn7.setBackgroundResource(R.drawable.new_radius);
                            btn8.setBackgroundResource(R.drawable.new_radius);
                            btn9.setBackgroundResource(R.drawable.new_radius);
                        }



                    }

//                    undo.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            if (flag == 1) {
//                                btnCurrent.setText("");
//                                flag = 0;
//                                count--;
//                            } else {
//                                btnCurrent.setText("");
//                                flag = 1;
//                                count--;
//                            }
//                        }
//                    });
                    undo.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            loadInt_undo();
                            get_values();
                            if (isConnected()){
                                if(undo_plus[0].equals("1")){
                                if (flag == 1) {
                                    btnCurrent.setText("");
                                    flag = 0;
                                    count--;
                                } else {
                                    btnCurrent.setText("");
                                    flag = 1;
                                    count--;
                                }
                                undo.setText("0");
                                undo_plus[0] = "0";
                            }
                                else {
                                    UnityAds.show(Tic_Tac_Toe.this, int_ads_id_undo, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                                        @Override
                                        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                                            Toast.makeText(getApplicationContext(), "Try Again!", Toast.LENGTH_SHORT).show();

                                        }

                                        @Override
                                        public void onUnityAdsShowStart(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowClick(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                                            undo_plus[0] = "1";
                                            undo.setText("1");
                                        }
                                    });
                                }
                            }else{
                                Toast.makeText(getApplicationContext(),"No Internet Connection!",Toast.LENGTH_SHORT).show();
                            }
                        }
                    });


//                    undo.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            get_values();
//                            if(undo_plus[0].equals("1")){
//                                if (flag == 1) {
//                                    btnCurrent.setText("");
//                                    flag = 0;
//                                    count--;
//                                } else {
//                                    btnCurrent.setText("");
//                                    flag = 1;
//                                    count--;
//                                }
//                                undo.setText("0");
//                            }
//                            else {
//                                if (rewardedAd != null) {
//                                    Activity activityContext = Tic_Tac_Toe.this;
//                                    rewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
//                                        @Override
//                                        public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                                            // Handle the reward.
////                                       Log.d(TAG, "The user earned the reward.");
////                                      int rewardAmount = rewardItem.getAmount();
////                                       String rewardType = rewardItem.getType();
//                                            undo_plus[0] = "1";
//                                            undo.setText("1");
//                                        }
//                                    });
//                                    rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                                        @Override
//                                        public void onAdClicked() {
//                                            // Called when a click is recorded for an ad.
//                                            // Log.d(TAG, "Ad was clicked.");
//                                        }
//
//                                        @Override
//                                        public void onAdDismissedFullScreenContent() {
//                                            // Called when ad is dismissed.
//                                            // Set the ad reference to null so you don't show the ad a second time.
//                                            //  Log.d(TAG, "Ad dismissed fullscreen content.");
//                                            rewardedAd = null;
//                                            load_red_undo();
//                                        }
//
//                                        @Override
//                                        public void onAdFailedToShowFullScreenContent(AdError adError) {
//                                            // Called when ad fails to show.
//                                            //  Log.e(TAG, "Ad failed to show fullscreen content.");
//                                            rewardedAd = null;
//                                        }
//
//                                        @Override
//                                        public void onAdImpression() {
//                                            // Called when an impression is recorded for an ad.
//                                            // Log.d(TAG, "Ad recorded an impression.");
//
//                                        }
//
//                                        @Override
//                                        public void onAdShowedFullScreenContent() {
//                                            // Called when ad is shown.
//                                            // Log.d(TAG, "Ad showed fullscreen content.");
//
//                                        }
//                                    });
//                                } else {
////                           Log.d(TAG, "The rewarded ad wasn't ready yet.");
//                                }
//                            }
//
//                        }
//                    });

//                    emergency.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            clean();
//                            Toast.makeText(getApplicationContext(),"  Play Again!  ",Toast.LENGTH_SHORT).show();
//                        }
//                    });
                    emergency.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            loadInt_emergency();
                            get_values();
                            if (isConnected()){
                            if(emergency_plus[0].equals("1")){
                                clean();
                                Toast.makeText(getApplicationContext(),"  Play Again!  ",Toast.LENGTH_SHORT).show();
                                emergency.setText("0");
                            }
                                else {
                                    UnityAds.show(Tic_Tac_Toe.this, int_ads_id_emergency, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                                        @Override
                                        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                                            Toast.makeText(getApplicationContext(), "Try Again!", Toast.LENGTH_SHORT).show();

                                        }

                                        @Override
                                        public void onUnityAdsShowStart(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowClick(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                                            emergency_plus[0] = "1";
                                            emergency.setText("1");
                                        }
                                    });
                                }
                            }else{
                                Toast.makeText(getApplicationContext(),"No Internet Connection!",Toast.LENGTH_SHORT).show();
                            }
                        }
                    });

//                    emergency.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            get_values();
//                            if(emergency_plus[0].equals("1")){
//                                clean();
//                                Toast.makeText(getApplicationContext(),"  Play Again!  ",Toast.LENGTH_SHORT).show();
//                                emergency.setText("0");
//                            }
//                            else {
//                                if (rewardedAd != null) {
//                                    Activity activityContext = Tic_Tac_Toe.this;
//                                    rewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
//                                        @Override
//                                        public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                                            // Handle the reward.
////                                       Log.d(TAG, "The user earned the reward.");
////                                      int rewardAmount = rewardItem.getAmount();
////                                       String rewardType = rewardItem.getType();
//                                            emergency_plus[0] = "1";
//                                            emergency.setText("1");
//                                        }
//                                    });
//                                    rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                                        @Override
//                                        public void onAdClicked() {
//                                            // Called when a click is recorded for an ad.
//                                            // Log.d(TAG, "Ad was clicked.");
//                                        }
//
//                                        @Override
//                                        public void onAdDismissedFullScreenContent() {
//                                            // Called when ad is dismissed.
//                                            // Set the ad reference to null so you don't show the ad a second time.
//                                            //  Log.d(TAG, "Ad dismissed fullscreen content.");
//                                            rewardedAd = null;
//                                            load_red_emergency();
//                                        }
//
//                                        @Override
//                                        public void onAdFailedToShowFullScreenContent(AdError adError) {
//                                            // Called when ad fails to show.
//                                            //  Log.e(TAG, "Ad failed to show fullscreen content.");
//                                            rewardedAd = null;
//                                        }
//
//                                        @Override
//                                        public void onAdImpression() {
//                                            // Called when an impression is recorded for an ad.
//                                            // Log.d(TAG, "Ad recorded an impression.");
//
//                                        }
//
//                                        @Override
//                                        public void onAdShowedFullScreenContent() {
//                                            // Called when ad is shown.
//                                            // Log.d(TAG, "Ad showed fullscreen content.");
//
//                                        }
//                                    });
//                                } else {
////                           Log.d(TAG, "The rewarded ad wasn't ready yet.");
//                                }
//                            }
//
//                        }
//                    });

                    idea.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            get_values();
                            loadInt_idea();
                            if (isConnected()){
                                if(idea_plus[0].equals("1")){
                                    idea_function();
                                    idea.setText("0");
                                }
                                else {
                                    UnityAds.show(Tic_Tac_Toe.this, int_ads_id_idea, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
                                        @Override
                                        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                                            Toast.makeText(getApplicationContext(), "Try Again!", Toast.LENGTH_SHORT).show();

                                        }

                                        @Override
                                        public void onUnityAdsShowStart(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowClick(String placementId) {

                                        }

                                        @Override
                                        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                                            idea_plus[0] = "1";
                                            idea.setText("1");
                                        }
                                    });
                                }
                            }else{
                                Toast.makeText(getApplicationContext(),"No Internet Connection!",Toast.LENGTH_SHORT).show();
                            }
                        }
                    });



                }

//            idea.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    get_values();
//                    if(idea_plus[0].equals("1")){
//                        idea_function();
//                        idea.setText("0");
//                    }
//                    else {
//                        if (rewardedAd != null) {
//                            Activity activityContext = Tic_Tac_Toe.this;
//                            rewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
//                                @Override
//                                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                                    // Handle the reward.
////                                       Log.d(TAG, "The user earned the reward.");
////                                      int rewardAmount = rewardItem.getAmount();
////                                       String rewardType = rewardItem.getType();
//                                    idea_plus[0] = "1";
//                                    idea.setText("1");
//                                }
//                            });
//                            rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                                @Override
//                                public void onAdClicked() {
//                                    // Called when a click is recorded for an ad.
//                                    // Log.d(TAG, "Ad was clicked.");
//                                }
//
//                                @Override
//                                public void onAdDismissedFullScreenContent() {
//                                    // Called when ad is dismissed.
//                                    // Set the ad reference to null so you don't show the ad a second time.
//                                    //  Log.d(TAG, "Ad dismissed fullscreen content.");
//                                    rewardedAd = null;
//                                    load_red();
//                                }
//
//                                @Override
//                                public void onAdFailedToShowFullScreenContent(AdError adError) {
//                                    // Called when ad fails to show.
//                                    //  Log.e(TAG, "Ad failed to show fullscreen content.");
//                                    rewardedAd = null;
//                                }
//
//                                @Override
//                                public void onAdImpression() {
//                                    // Called when an impression is recorded for an ad.
//                                    // Log.d(TAG, "Ad recorded an impression.");
//
//                                }
//
//                                @Override
//                                public void onAdShowedFullScreenContent() {
//                                    // Called when ad is shown.
//                                    // Log.d(TAG, "Ad showed fullscreen content.");
//
//                                }
//                            });
//                        } else {
////                           Log.d(TAG, "The rewarded ad wasn't ready yet.");
//                        }
//                    }
//
//                }
//            });
        }


    }
    private void idea_function_single_player(){
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn1.setBackgroundResource(R.drawable.radius);
                        btn2.setBackgroundResource(R.drawable.radius);
                        btn3.setBackgroundResource(R.drawable.radius);
                        btn4.setBackgroundResource(R.drawable.radius);
                        btn5.setBackgroundResource(R.drawable.radius);
                        btn6.setBackgroundResource(R.drawable.radius);
                        btn7.setBackgroundResource(R.drawable.radius);
                        btn8.setBackgroundResource(R.drawable.radius);
                        btn9.setBackgroundResource(R.drawable.radius);
                        btn1.setEnabled(true);
                        btn2.setEnabled(true);
                        btn3.setEnabled(true);
                        btn4.setEnabled(true);
                        btn5.setEnabled(true);
                        btn6.setEnabled(true);
                        btn7.setEnabled(true);
                        btn8.setEnabled(true);
                        btn9.setEnabled(true);
                    }
                }, 500);
                btn1.setEnabled(false);
                btn2.setEnabled(false);
                btn3.setEnabled(false);
                btn4.setEnabled(false);
                btn5.setEnabled(false);
                btn6.setEnabled(false);
                btn7.setEnabled(false);
                btn8.setEnabled(false);
                btn9.setEnabled(false);
                //---------------------
                if ((b1.equals("X") && b1.equals(b2) && b3.equals("")) || (b1.equals("X") && b1.equals(b3) && b2.equals(""))
                        || (b2.equals("X") && b2.equals(b3) && b1.equals("")) || (b1.equals("X") && b1.equals(b4) && b7.equals(""))
                        || (b1.equals("X") && b1.equals(b7) && b4.equals("")) || (b4.equals("X") && b4.equals(b7) && b1.equals(""))
                        || (b1.equals("X") && b1.equals(b5) && b9.equals("")) || (b1.equals("X") && b1.equals(b9) && b5.equals(""))
                        || (b5.equals("X") && b5.equals(b9) && b1.equals("")) || (b2.equals("X") && b2.equals(b5) && b8.equals(""))
                        || (b2.equals("X") && b2.equals(b8) && b5.equals("")) || (b5.equals("X") && b5.equals(b8) && b2.equals(""))
                        || (b3.equals("X") && b3.equals(b6) && b9.equals("")) || (b3.equals("X") && b3.equals(b9) && b6.equals(""))
                        || (b6.equals("X") && b6.equals(b9) && b3.equals("")) || (b3.equals("X") && b3.equals(b5) && b7.equals(""))
                        || (b3.equals("X") && b3.equals(b7) && b5.equals("")) || (b5.equals("X") && b5.equals(b7) && b3.equals(""))
                        || (b4.equals("X") && b4.equals(b5) && b6.equals("")) || (b4.equals("X") && b4.equals(b6) && b5.equals(""))
                        || (b5.equals("X") && b5.equals(b6) && b4.equals("")) || (b7.equals("X") && b7.equals(b8) && b9.equals(""))
                        || (b7.equals("X") && b7.equals(b9) && b8.equals("")) || (b8.equals("X") && b8.equals(b9) && b7.equals(""))) {

                    if ((b1.equals("X")) && (b1.equals(b2)) && b3.equals("")) {
                        btn3.setBackgroundResource(R.drawable.idea_button_formating);
                    } else if ((b1.equals("X")) && (b1.equals(b3)) && b2.equals("")) {
                        btn2.setBackgroundResource(R.drawable.idea_button_formating);
                    } else if ((b2.equals("X")) && (b2.equals(b3)) && b1.equals("")) {
                        btn1.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b1.equals("X")) && (b1.equals(b4)) && b7.equals("")) {
                        btn7.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b1.equals("X")) && (b1.equals(b7)) && b4.equals("")) {
                        btn4.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b4.equals("X")) && (b4.equals(b7)) && b1.equals("")) {
                        btn1.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b1.equals("X")) && (b1.equals(b5)) && b9.equals("")) {
                        btn9.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b1.equals("X")) && (b1.equals(b9)) && b5.equals("")) {
                        btn5.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b5.equals("X")) && (b5.equals(b9)) && b1.equals("")) {
                        btn1.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b2.equals("X")) && (b2.equals(b5)) && b8.equals("")) {
                        btn8.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b2.equals("X")) && (b2.equals(b8)) && b5.equals("")) {
                        btn5.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b5.equals("X")) && (b5.equals(b8)) && b2.equals("")) {
                        btn2.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b3.equals("X")) && (b3.equals(b5)) && b7.equals("")) {
                        btn7.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b3.equals("X")) && (b3.equals(b7)) && b5.equals("")) {
                        btn5.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b5.equals("X")) && (b5.equals(b7)) && b3.equals("")) {
                        btn3.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b3.equals("X")) && (b3.equals(b6)) && b9.equals("")) {
                        btn9.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b3.equals("X")) && (b3.equals(b9)) && b6.equals("")) {
                        btn6.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b6.equals("X")) && (b6.equals(b9)) && b3.equals("")) {
                        btn3.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b4.equals("X")) && (b4.equals(b5)) && b6.equals("")) {
                        btn6.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b4.equals("X")) && (b4.equals(b6)) && b5.equals("")) {
                        btn5.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b5.equals("X")) && (b5.equals(b6)) && b4.equals("")) {
                        btn4.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b7.equals("X")) && (b7.equals(b8)) && b9.equals("")) {
                        btn9.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b7.equals("X")) && (b7.equals(b9)) && b8.equals("")) {
                        btn8.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b8.equals("X")) && (b8.equals(b9)) && b7.equals("")) {
                        btn7.setBackgroundResource(R.drawable.idea_button_formating);

                    }

                } else if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals(""))
                        || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals(""))
                        || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals(""))
                        || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals(""))
                        || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals(""))
                        || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals(""))
                        || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals(""))
                        || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals(""))
                        || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals(""))
                        || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals(""))
                        || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals(""))
                        || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {

                    if ((b1.equals("O")) && (b1.equals(b2)) && b3.equals("")) {
                        btn3.setBackgroundResource(R.drawable.idea_button_formating);
                    } else if ((b1.equals("O")) && (b1.equals(b3)) && b2.equals("")) {
                        btn2.setBackgroundResource(R.drawable.idea_button_formating);
                    } else if ((b2.equals("O")) && (b2.equals(b3)) && b1.equals("")) {
                        btn1.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b1.equals("O")) && (b1.equals(b4)) && b7.equals("")) {
                        btn7.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b1.equals("O")) && (b1.equals(b7)) && b4.equals("")) {
                        btn4.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b4.equals("O")) && (b4.equals(b7)) && b1.equals("")) {
                        btn1.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b1.equals("O")) && (b1.equals(b5)) && b9.equals("")) {
                        btn9.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b1.equals("O")) && (b1.equals(b9)) && b5.equals("")) {
                        btn5.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b5.equals("O")) && (b5.equals(b9)) && b1.equals("")) {
                        btn1.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b2.equals("O")) && (b2.equals(b5)) && b8.equals("")) {
                        btn8.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b2.equals("O")) && (b2.equals(b8)) && b5.equals("")) {
                        btn5.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b5.equals("O")) && (b5.equals(b8)) && b2.equals("")) {
                        btn2.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b3.equals("O")) && (b3.equals(b5)) && b7.equals("")) {
                        btn7.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b3.equals("O")) && (b3.equals(b7)) && b5.equals("")) {
                        btn5.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b5.equals("O")) && (b5.equals(b7)) && b3.equals("")) {
                        btn3.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b3.equals("O")) && (b3.equals(b6)) && b9.equals("")) {
                        btn9.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b3.equals("O")) && (b3.equals(b9)) && b6.equals("")) {
                        btn6.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b6.equals("O")) && (b6.equals(b9)) && b3.equals("")) {
                        btn3.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b4.equals("O")) && (b4.equals(b5)) && b6.equals("")) {
                        btn6.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b4.equals("O")) && (b4.equals(b6)) && b5.equals("")) {
                        btn5.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b5.equals("O")) && (b5.equals(b6)) && b4.equals("")) {
                        btn4.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b7.equals("O")) && (b7.equals(b8)) && b9.equals("")) {
                        btn9.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b7.equals("O")) && (b7.equals(b9)) && b8.equals("")) {
                        btn8.setBackgroundResource(R.drawable.idea_button_formating);

                    } else if ((b8.equals("O")) && (b8.equals(b9)) && b7.equals("")) {
                        btn7.setBackgroundResource(R.drawable.idea_button_formating);

                    }

                }
                else{
                    Toast.makeText(getApplicationContext(),"  Invalid Time!  ",Toast.LENGTH_SHORT).show();
                }


    }
    private void idea_function(){
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                btn1.setBackgroundResource(R.drawable.radius);
                btn1.setBackgroundResource(R.drawable.radius);
                btn2.setBackgroundResource(R.drawable.radius);
                btn3.setBackgroundResource(R.drawable.radius);
                btn4.setBackgroundResource(R.drawable.radius);
                btn5.setBackgroundResource(R.drawable.radius);
                btn6.setBackgroundResource(R.drawable.radius);
                btn7.setBackgroundResource(R.drawable.radius);
                btn8.setBackgroundResource(R.drawable.radius);
                btn9.setBackgroundResource(R.drawable.radius);
            }
        }, 500);
        //---------------------
        if(flag == 1) {
            if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals(""))
                    || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals(""))
                    || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals(""))
                    || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals(""))
                    || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals(""))
                    || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals(""))
                    || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals(""))
                    || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals(""))
                    || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals(""))
                    || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals(""))
                    || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals(""))
                    || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {

                if ((b1.equals("O")) && (b1.equals(b2)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);
                } else if ((b1.equals("O")) && (b1.equals(b3)) && b2.equals("")) {
                    btn2.setBackgroundResource(R.drawable.idea_button_formating);
                } else if ((b2.equals("O")) && (b2.equals(b3)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("O")) && (b1.equals(b4)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("O")) && (b1.equals(b7)) && b4.equals("")) {
                    btn4.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("O")) && (b4.equals(b7)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("O")) && (b1.equals(b5)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("O")) && (b1.equals(b9)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("O")) && (b5.equals(b9)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b2.equals("O")) && (b2.equals(b5)) && b8.equals("")) {
                    btn8.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b2.equals("O")) && (b2.equals(b8)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("O")) && (b5.equals(b8)) && b2.equals("")) {
                    btn2.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("O")) && (b3.equals(b5)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("O")) && (b3.equals(b7)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("O")) && (b5.equals(b7)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("O")) && (b3.equals(b6)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("O")) && (b3.equals(b9)) && b6.equals("")) {
                    btn6.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b6.equals("O")) && (b6.equals(b9)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("O")) && (b4.equals(b5)) && b6.equals("")) {
                    btn6.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("O")) && (b4.equals(b6)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("O")) && (b5.equals(b6)) && b4.equals("")) {
                    btn4.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b7.equals("O")) && (b7.equals(b8)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b7.equals("O")) && (b7.equals(b9)) && b8.equals("")) {
                    btn8.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b8.equals("O")) && (b8.equals(b9)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                }

            } else if ((b1.equals("X") && b1.equals(b2) && b3.equals("")) || (b1.equals("X") && b1.equals(b3) && b2.equals(""))
                    || (b2.equals("X") && b2.equals(b3) && b1.equals("")) || (b1.equals("X") && b1.equals(b4) && b7.equals(""))
                    || (b1.equals("X") && b1.equals(b7) && b4.equals("")) || (b4.equals("X") && b4.equals(b7) && b1.equals(""))
                    || (b1.equals("X") && b1.equals(b5) && b9.equals("")) || (b1.equals("X") && b1.equals(b9) && b5.equals(""))
                    || (b5.equals("X") && b5.equals(b9) && b1.equals("")) || (b2.equals("X") && b2.equals(b5) && b8.equals(""))
                    || (b2.equals("X") && b2.equals(b8) && b5.equals("")) || (b5.equals("X") && b5.equals(b8) && b2.equals(""))
                    || (b3.equals("X") && b3.equals(b6) && b9.equals("")) || (b3.equals("X") && b3.equals(b9) && b6.equals(""))
                    || (b6.equals("X") && b6.equals(b9) && b3.equals("")) || (b3.equals("X") && b3.equals(b5) && b7.equals(""))
                    || (b3.equals("X") && b3.equals(b7) && b5.equals("")) || (b5.equals("X") && b5.equals(b7) && b3.equals(""))
                    || (b4.equals("X") && b4.equals(b5) && b6.equals("")) || (b4.equals("X") && b4.equals(b6) && b5.equals(""))
                    || (b5.equals("X") && b5.equals(b6) && b4.equals("")) || (b7.equals("X") && b7.equals(b8) && b9.equals(""))
                    || (b7.equals("X") && b7.equals(b9) && b8.equals("")) || (b8.equals("X") && b8.equals(b9) && b7.equals(""))) {

                if ((b1.equals("X")) && (b1.equals(b2)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);
                } else if ((b1.equals("X")) && (b1.equals(b3)) && b2.equals("")) {
                    btn2.setBackgroundResource(R.drawable.idea_button_formating);
                } else if ((b2.equals("X")) && (b2.equals(b3)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("X")) && (b1.equals(b4)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("X")) && (b1.equals(b7)) && b4.equals("")) {
                    btn4.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("X")) && (b4.equals(b7)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("X")) && (b1.equals(b5)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("X")) && (b1.equals(b9)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("X")) && (b5.equals(b9)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b2.equals("X")) && (b2.equals(b5)) && b8.equals("")) {
                    btn8.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b2.equals("X")) && (b2.equals(b8)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("X")) && (b5.equals(b8)) && b2.equals("")) {
                    btn2.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("X")) && (b3.equals(b5)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("X")) && (b3.equals(b7)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("X")) && (b5.equals(b7)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("X")) && (b3.equals(b6)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("X")) && (b3.equals(b9)) && b6.equals("")) {
                    btn6.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b6.equals("X")) && (b6.equals(b9)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("X")) && (b4.equals(b5)) && b6.equals("")) {
                    btn6.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("X")) && (b4.equals(b6)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("X")) && (b5.equals(b6)) && b4.equals("")) {
                    btn4.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b7.equals("X")) && (b7.equals(b8)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b7.equals("X")) && (b7.equals(b9)) && b8.equals("")) {
                    btn8.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b8.equals("X")) && (b8.equals(b9)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                }

            }
        }

        if(flag == 0) {
            if ((b1.equals("X") && b1.equals(b2) && b3.equals("")) || (b1.equals("X") && b1.equals(b3) && b2.equals(""))
                    || (b2.equals("X") && b2.equals(b3) && b1.equals("")) || (b1.equals("X") && b1.equals(b4) && b7.equals(""))
                    || (b1.equals("X") && b1.equals(b7) && b4.equals("")) || (b4.equals("X") && b4.equals(b7) && b1.equals(""))
                    || (b1.equals("X") && b1.equals(b5) && b9.equals("")) || (b1.equals("X") && b1.equals(b9) && b5.equals(""))
                    || (b5.equals("X") && b5.equals(b9) && b1.equals("")) || (b2.equals("X") && b2.equals(b5) && b8.equals(""))
                    || (b2.equals("X") && b2.equals(b8) && b5.equals("")) || (b5.equals("X") && b5.equals(b8) && b2.equals(""))
                    || (b3.equals("X") && b3.equals(b6) && b9.equals("")) || (b3.equals("X") && b3.equals(b9) && b6.equals(""))
                    || (b6.equals("X") && b6.equals(b9) && b3.equals("")) || (b3.equals("X") && b3.equals(b5) && b7.equals(""))
                    || (b3.equals("X") && b3.equals(b7) && b5.equals("")) || (b5.equals("X") && b5.equals(b7) && b3.equals(""))
                    || (b4.equals("X") && b4.equals(b5) && b6.equals("")) || (b4.equals("X") && b4.equals(b6) && b5.equals(""))
                    || (b5.equals("X") && b5.equals(b6) && b4.equals("")) || (b7.equals("X") && b7.equals(b8) && b9.equals(""))
                    || (b7.equals("X") && b7.equals(b9) && b8.equals("")) || (b8.equals("X") && b8.equals(b9) && b7.equals(""))) {

                if ((b1.equals("X")) && (b1.equals(b2)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);
                } else if ((b1.equals("X")) && (b1.equals(b3)) && b2.equals("")) {
                    btn2.setBackgroundResource(R.drawable.idea_button_formating);
                } else if ((b2.equals("X")) && (b2.equals(b3)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("X")) && (b1.equals(b4)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("X")) && (b1.equals(b7)) && b4.equals("")) {
                    btn4.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("X")) && (b4.equals(b7)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("X")) && (b1.equals(b5)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("X")) && (b1.equals(b9)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("X")) && (b5.equals(b9)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b2.equals("X")) && (b2.equals(b5)) && b8.equals("")) {
                    btn8.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b2.equals("X")) && (b2.equals(b8)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("X")) && (b5.equals(b8)) && b2.equals("")) {
                    btn2.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("X")) && (b3.equals(b5)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("X")) && (b3.equals(b7)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("X")) && (b5.equals(b7)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("X")) && (b3.equals(b6)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("X")) && (b3.equals(b9)) && b6.equals("")) {
                    btn6.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b6.equals("X")) && (b6.equals(b9)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("X")) && (b4.equals(b5)) && b6.equals("")) {
                    btn6.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("X")) && (b4.equals(b6)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("X")) && (b5.equals(b6)) && b4.equals("")) {
                    btn4.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b7.equals("X")) && (b7.equals(b8)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b7.equals("X")) && (b7.equals(b9)) && b8.equals("")) {
                    btn8.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b8.equals("X")) && (b8.equals(b9)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                }

            }
            else if ((b1.equals("O") && b1.equals(b2) && b3.equals("")) || (b1.equals("O") && b1.equals(b3) && b2.equals(""))
                    || (b2.equals("O") && b2.equals(b3) && b1.equals("")) || (b1.equals("O") && b1.equals(b4) && b7.equals(""))
                    || (b1.equals("O") && b1.equals(b7) && b4.equals("")) || (b4.equals("O") && b4.equals(b7) && b1.equals(""))
                    || (b1.equals("O") && b1.equals(b5) && b9.equals("")) || (b1.equals("O") && b1.equals(b9) && b5.equals(""))
                    || (b5.equals("O") && b5.equals(b9) && b1.equals("")) || (b2.equals("O") && b2.equals(b5) && b8.equals(""))
                    || (b2.equals("O") && b2.equals(b8) && b5.equals("")) || (b5.equals("O") && b5.equals(b8) && b2.equals(""))
                    || (b3.equals("O") && b3.equals(b6) && b9.equals("")) || (b3.equals("O") && b3.equals(b9) && b6.equals(""))
                    || (b6.equals("O") && b6.equals(b9) && b3.equals("")) || (b3.equals("O") && b3.equals(b5) && b7.equals(""))
                    || (b3.equals("O") && b3.equals(b7) && b5.equals("")) || (b5.equals("O") && b5.equals(b7) && b3.equals(""))
                    || (b4.equals("O") && b4.equals(b5) && b6.equals("")) || (b4.equals("O") && b4.equals(b6) && b5.equals(""))
                    || (b5.equals("O") && b5.equals(b6) && b4.equals("")) || (b7.equals("O") && b7.equals(b8) && b9.equals(""))
                    || (b7.equals("O") && b7.equals(b9) && b8.equals("")) || (b8.equals("O") && b8.equals(b9) && b7.equals(""))) {

                if ((b1.equals("O")) && (b1.equals(b2)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);
                } else if ((b1.equals("O")) && (b1.equals(b3)) && b2.equals("")) {
                    btn2.setBackgroundResource(R.drawable.idea_button_formating);
                } else if ((b2.equals("O")) && (b2.equals(b3)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("O")) && (b1.equals(b4)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("O")) && (b1.equals(b7)) && b4.equals("")) {
                    btn4.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("O")) && (b4.equals(b7)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("O")) && (b1.equals(b5)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b1.equals("O")) && (b1.equals(b9)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("O")) && (b5.equals(b9)) && b1.equals("")) {
                    btn1.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b2.equals("O")) && (b2.equals(b5)) && b8.equals("")) {
                    btn8.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b2.equals("O")) && (b2.equals(b8)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("O")) && (b5.equals(b8)) && b2.equals("")) {
                    btn2.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("O")) && (b3.equals(b5)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("O")) && (b3.equals(b7)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("O")) && (b5.equals(b7)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("O")) && (b3.equals(b6)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b3.equals("O")) && (b3.equals(b9)) && b6.equals("")) {
                    btn6.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b6.equals("O")) && (b6.equals(b9)) && b3.equals("")) {
                    btn3.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("O")) && (b4.equals(b5)) && b6.equals("")) {
                    btn6.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b4.equals("O")) && (b4.equals(b6)) && b5.equals("")) {
                    btn5.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b5.equals("O")) && (b5.equals(b6)) && b4.equals("")) {
                    btn4.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b7.equals("O")) && (b7.equals(b8)) && b9.equals("")) {
                    btn9.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b7.equals("O")) && (b7.equals(b9)) && b8.equals("")) {
                    btn8.setBackgroundResource(R.drawable.idea_button_formating);

                } else if ((b8.equals("O")) && (b8.equals(b9)) && b7.equals("")) {
                    btn7.setBackgroundResource(R.drawable.idea_button_formating);

                }

            }
        }


        else{
            Toast.makeText(getApplicationContext(),"  Invalid Time!  ",Toast.LENGTH_SHORT).show();
        }

    }

    private void clean() {
//        final MediaPlayer mp = MediaPlayer.create(this, R.raw.smple);
//        final MediaPlayer nn = MediaPlayer.create(this,R.raw.pingu_noot_noot);
//        final MediaPlayer tie = MediaPlayer.create(this,R.raw.tie);
//        mp.release();
//        nn.release();
//        tie.release();
        btn1.setText("");
        btn2.setText("");
        btn3.setText("");
        btn4.setText("");
        btn5.setText("");
        btn6.setText("");
        btn7.setText("");
        btn8.setText("");
        btn9.setText("");
        flag = 0;
        count = 0;
        undo.setEnabled(true);
        //Important for glitches protection.
        btn1.setBackgroundResource(R.drawable.radius);
        btn2.setBackgroundResource(R.drawable.radius);
        btn3.setBackgroundResource(R.drawable.radius);
        btn4.setBackgroundResource(R.drawable.radius);
        btn5.setBackgroundResource(R.drawable.radius);
        btn6.setBackgroundResource(R.drawable.radius);
        btn7.setBackgroundResource(R.drawable.radius);
        btn8.setBackgroundResource(R.drawable.radius);
        btn9.setBackgroundResource(R.drawable.radius);

    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(getApplicationContext(), StartScreen.class);
        startActivity(intent);
    }
    //ad
//    public void load_int() {
//        MobileAds.initialize(this, new OnInitializationCompleteListener() {
//            @Override
//            public void onInitializationComplete(InitializationStatus initializationStatus) {}
//        });
//        AdRequest adRequest = new AdRequest.Builder().build();
//       // ca-app-pub-4081319483932380/4518747787
//        InterstitialAd.load(this,"ca-app-pub-3940256099942544/1033173712", adRequest,
//                new InterstitialAdLoadCallback() {
//                    @Override
//                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
//                        // The mInterstitialAd reference will be null until
//                        // an ad is loaded.
//                        mInterstitialAd = interstitialAd;
//                        //  Log.i(TAG, "onAdLoaded");
//                    }
//
//                    @Override
//                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
//                        // Handle the error
//                        //  Log.d(TAG, loadAdError.toString());
//                        mInterstitialAd = null;
//                    }
//                });
//
//    }
//    public void load_red(){
//      //  ca-app-pub-4081319483932380/3313531222
//        AdRequest adRequest = new AdRequest.Builder().build();
//        RewardedAd.load(this, "ca-app-pub-3940256099942544/5224354917",
//                adRequest, new RewardedAdLoadCallback() {
//                    @Override
//                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
//                        // Handle the error.
////                        Log.d(TAG, loadAdError.toString());
//                        rewardedAd = null;
//                    }
//
//                    @Override
//                    public void onAdLoaded(@NonNull RewardedAd ad) {
//                        rewardedAd = ad;
////                        Log.d(TAG, "Ad was loaded.");
//                    }
//                });
//    }
//    public void load_red_undo(){
//        //  ca-app-pub-4081319483932380/3313531222
//        AdRequest adRequest = new AdRequest.Builder().build();
//        RewardedAd.load(this, "ca-app-pub-3940256099942544/5224354917", //change
//                adRequest, new RewardedAdLoadCallback() {
//                    @Override
//                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
//                        // Handle the error.
////                        Log.d(TAG, loadAdError.toString());
//                        rewardedAd = null;
//                    }
//
//                    @Override
//                    public void onAdLoaded(@NonNull RewardedAd ad) {
//                        rewardedAd = ad;
////                        Log.d(TAG, "Ad was loaded.");
//                    }
//                });
//    }
//    public void load_red_emergency(){
//        //  ca-app-pub-4081319483932380/3313531222
//        AdRequest adRequest = new AdRequest.Builder().build();
//        RewardedAd.load(this, "ca-app-pub-3940256099942544/5224354917", //change
//                adRequest, new RewardedAdLoadCallback() {
//                    @Override
//                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
//                        // Handle the error.
////                        Log.d(TAG, loadAdError.toString());
//                        rewardedAd = null;
//                    }
//
//                    @Override
//                    public void onAdLoaded(@NonNull RewardedAd ad) {
//                        rewardedAd = ad;
////                        Log.d(TAG, "Ad was loaded.");
//                    }
//                });
//    }
    public void loadInt(){
        UnityAds.load(int_ads_id, new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {

            }

            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {

            }
        });
    }
    public void loadInt_video(){
        UnityAds.load(int_ads_id_video, new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {

            }

            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {

            }
        });
    }
    public void loadInt_undo(){
        UnityAds.load(int_ads_id_undo, new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {

            }

            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {

            }
        });
    }
    public void loadInt_emergency(){
        UnityAds.load(int_ads_id_emergency, new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {

            }

            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {

            }
        });
    }
    public void loadInt_idea(){
        UnityAds.load(int_ads_id_idea, new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {

            }

            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {

            }
        });
    }





    //Internet checking for ad.
    private boolean isConnected(){
        ConnectivityManager connectivityManager = (ConnectivityManager) getApplicationContext().getSystemService(CONNECTIVITY_SERVICE);
        return connectivityManager.getActiveNetworkInfo()!=null && connectivityManager.getActiveNetworkInfo().isConnectedOrConnecting();
    }



}