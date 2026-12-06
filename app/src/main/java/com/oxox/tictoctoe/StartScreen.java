package com.oxox.tictoctoe;

import static com.unity3d.services.core.properties.ClientProperties.getApplicationContext;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.Image;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.airbnb.lottie.Lottie;
import com.airbnb.lottie.LottieAnimationView;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
//import com.google.android.gms.ads.AdError;
//import com.google.android.gms.ads.AdRequest;
//import com.google.android.gms.ads.AdView;
//import com.google.android.gms.ads.FullScreenContentCallback;
//import com.google.android.gms.ads.LoadAdError;
//import com.google.android.gms.ads.MobileAds;
//import com.google.android.gms.ads.initialization.InitializationStatus;
//import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
//import com.google.android.gms.ads.interstitial.InterstitialAd;
//import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;


public class StartScreen extends AppCompatActivity {
    Button play;
    Button exit, questions, tip, book,trophy,video;
    ImageView gift;
    RelativeLayout relativeLayout;
    ConstraintLayout constraintLayout;
    BannerView bannerView;
    String unityGameID = "5509340";
    Boolean testMode = false;
    String banner_ads_id ="Banner_Android";
    String int_ads_id = "Interstitial_Android";
    String int_ads_id_video = "i_start_screen_video";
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

    //adtest
  //  private InterstitialAd mInterstitialAd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start_screen);
       // this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN); //Top bar hide function.

        play = findViewById(R.id.btnPlay);
        exit = findViewById(R.id.btnExit);
        questions = findViewById(R.id.btnQuestions);
        tip = findViewById(R.id.btnTips);
        constraintLayout = findViewById(R.id.mainLayout);
        book = findViewById(R.id.btnBook);
        trophy = findViewById(R.id.btnTrophy);
        video = findViewById(R.id.btnVideo);
        gift = findViewById(R.id.IvGift);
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
        loadIntVideo();

        gift.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isConnected()){
                    loadInt();
                    UnityAds.show(StartScreen.this, int_ads_id, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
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
        //adtest
//        MobileAds.initialize(this, new OnInitializationCompleteListener() {
//            @Override
//            public void onInitializationComplete(InitializationStatus initializationStatus) {
//            }
//        });
//        AdView mAdView = findViewById(R.id.adView);
//        AdRequest adRequest = new AdRequest.Builder().build();
//        mAdView.loadAd(adRequest);

        trophy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent_trophy = new Intent(getApplicationContext(),Trophy_Screen.class);
                startActivity(intent_trophy);

            }
        });
        book.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent_book = new Intent(getApplicationContext(),Book_Screen.class);
                startActivity(intent_book);

            }
        });
        tip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent_tip = new Intent(getApplicationContext(), Tip_Screen.class);
                startActivity(intent_tip);

            }
        });
        questions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent_questions = new Intent(getApplicationContext(), Question_Screen.class);
                startActivity(intent_questions);

            }
        });
        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Dialog dialog = new Dialog(StartScreen.this);
                dialog.setContentView(R.layout.dialog_exit);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                dialog.show();
                dialog.setCancelable(false);
                Button no = dialog.findViewById(R.id.btnNo);
                Button yes = dialog.findViewById(R.id.btnYes);
                ImageView close = dialog.findViewById(R.id.close);
                no.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();


                    }
                });
                yes.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        finishAffinity(); //exit app.
                    }
                });
                close.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

            }
        });

        play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Dialog dialogPlayerSelection = new Dialog(StartScreen.this);
                dialogPlayerSelection.setContentView(R.layout.player_selection);
                dialogPlayerSelection.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                dialogPlayerSelection.show();
                dialogPlayerSelection.setCancelable(true);
                LinearLayout singlePlayer = dialogPlayerSelection.findViewById(R.id.cardViewSinglePlayer);
                LinearLayout TwoPlayer = dialogPlayerSelection.findViewById(R.id.cardViewTwoPlayer);
                ImageView close = dialogPlayerSelection.findViewById(R.id.close);
               // singlePlayer.setBackgroundResource(0);
                //TwoPlayer.setBackgroundResource(0);
                LinearLayout linearLayout = dialogPlayerSelection.findViewById(R.id.player_selection_linear_layout);
                linearLayout.setBackgroundResource(0);
                singlePlayer.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialogPlayerSelection.dismiss();
                        Dialog dialogPlayer_single_player_name = new Dialog(StartScreen.this);
                        dialogPlayer_single_player_name.setContentView(R.layout.dialog_single_player_name);
                        dialogPlayer_single_player_name.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                        dialogPlayer_single_player_name.show();
                        dialogPlayer_single_player_name.setCancelable(true);
                        EditText player_x = dialogPlayer_single_player_name.findViewById(R.id.etPlayerX);
                        EditText player_y =  dialogPlayer_single_player_name.findViewById(R.id.etPlayerY);
                        TextView btn_Ok_player_name = dialogPlayer_single_player_name.findViewById(R.id.btnOkPlayerName);
                        TextView btn_Cancel_player_name = dialogPlayer_single_player_name.findViewById(R.id.btnCancelPlayerName);
                        ImageView close = dialogPlayer_single_player_name.findViewById(R.id.close);
                       // RelativeLayout relativeLayout1 = dialogPlayer_single_player_name.findViewById(R.id.dialog_player_name_relativeLayout);
                        btn_Ok_player_name.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                new Handler().postDelayed(new Runnable() {
                                    @Override
                                    public void run() {
                                        String get_player_x = player_x.getText().toString();
                                        String get_player_y = player_y.getText().toString();
                                        String  get_player = "One_Player";
                                        Intent intent = new Intent(getApplicationContext(), Tic_Tac_Toe.class);
                                        intent.putExtra("Player_x",get_player_x);
                                        intent.putExtra("Player_o",get_player_y);
                                        intent.putExtra("Player",get_player);
                                        startActivity(intent);

                                    }
                                },3000);
                                dialogPlayerSelection.dismiss();
                                dialogPlayer_single_player_name.dismiss();
                                Dialog dialogPlayer_single_player_name = new Dialog(StartScreen.this);
                                dialogPlayer_single_player_name.setContentView(R.layout.lottie_animation_enter_playground);
                               // LottieAnimationView lottie = dialogPlayer_single_player_name.findViewById(R.id.lottie);
                               // lottie.setBackgroundResource(0);
                                dialogPlayer_single_player_name.show();
                                dialogPlayer_single_player_name.setCancelable(false);
                                dialogPlayer_single_player_name.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                            }
                        });
                        btn_Cancel_player_name.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialogPlayer_single_player_name.dismiss();

                            }
                        });
                        close.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                dialogPlayer_single_player_name.dismiss();
                            }
                        });


                    }
                });
                TwoPlayer.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialogPlayerSelection.dismiss();
                        Dialog dialogPlayerNameTwoPlayer = new Dialog(StartScreen.this);
                        dialogPlayerNameTwoPlayer.setContentView(R.layout.dialog_player_name);
                        dialogPlayerNameTwoPlayer.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                        dialogPlayerNameTwoPlayer.show();
                        dialogPlayerNameTwoPlayer.setCancelable(true);
                        EditText player_x = dialogPlayerNameTwoPlayer.findViewById(R.id.etPlayerX);
                        EditText player_y =  dialogPlayerNameTwoPlayer.findViewById(R.id.etPlayerY);
                        TextView btn_Ok_player_name = dialogPlayerNameTwoPlayer.findViewById(R.id.btnOkPlayerName);
                        TextView btn_Cancel_player_name = dialogPlayerNameTwoPlayer.findViewById(R.id.btnCancelPlayerName);
                        ImageView close = dialogPlayerNameTwoPlayer.findViewById(R.id.close);
                        btn_Ok_player_name.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                new Handler().postDelayed(new Runnable() {
                                    @Override
                                    public void run() {
                                        String get_player_x = player_x.getText().toString();
                                        String get_player_y = player_y.getText().toString();
                                        String get_Player = "Two_Player";
                                        Intent intent = new Intent(getApplicationContext(), Tic_Tac_Toe.class);
                                        intent.putExtra("Player_x",get_player_x);
                                        intent.putExtra("Player_o",get_player_y);
                                        intent.putExtra("Player",get_Player);
                                        startActivity(intent);

                                    }
                                },3000);
                                dialogPlayerSelection.dismiss();
                                dialogPlayerNameTwoPlayer.dismiss();
                                Dialog dialogPlayer_single_player_name = new Dialog(StartScreen.this);
                                dialogPlayer_single_player_name.setContentView(R.layout.lottie_animation_enter_playground);
                                dialogPlayer_single_player_name.show();
                                dialogPlayer_single_player_name.setCancelable(false);

                            }
                        });
                        btn_Cancel_player_name.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialogPlayerNameTwoPlayer.dismiss();

                            }
                        });
                        close.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                dialogPlayerNameTwoPlayer.dismiss();
                            }
                        });
                    }
                });
                close.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialogPlayerSelection.dismiss();
                    }
                });
            }

        });
        video.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isConnected()){
                    loadIntVideo();
                    UnityAds.show(StartScreen.this, int_ads_id_video, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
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

//ads
//        video.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//
//
//        load_int();
//        if (mInterstitialAd != null) {
//            mInterstitialAd.show(StartScreen.this);
//            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback(){
//                @Override
//                public void onAdClicked() {
//                    // Called when a click is recorded for an ad.
//                  //  Log.d(TAG, "Ad was clicked.");
//                }
//
//                @Override
//                public void onAdDismissedFullScreenContent() {
//                    // Called when ad is dismissed.
//                    // Set the ad reference to null so you don't show the ad a second time.
//                   // Log.d(TAG, "Ad dismissed fullscreen content.");
//                    mInterstitialAd = null;
//                    load_int();
//                }
//
//                @Override
//                public void onAdFailedToShowFullScreenContent(AdError adError) {
//                    // Called when ad fails to show.
//                  //  Log.e(TAG, "Ad failed to show fullscreen content.");
//                    mInterstitialAd = null;
//                }
//
//                @Override
//                public void onAdImpression() {
//                    // Called when an impression is recorded for an ad.
//                  //  Log.d(TAG, "Ad recorded an impression.");
//                }
//
//                @Override
//                public void onAdShowedFullScreenContent() {
//                    // Called when ad is shown.
//                  //  Log.d(TAG, "Ad showed fullscreen content.");
//                }
//            });
//        }
//
//
//        else {
//            Log.d("TAG", "The interstitial ad wasn't ready yet.");
//        }
//            }
//        });


    }

    @Override
    public void onBackPressed(){
        super.onBackPressed();
        Dialog dialog = new Dialog(StartScreen.this);
                dialog.setContentView(R.layout.dialog_exit);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                dialog.show();
                dialog.setCancelable(false);
                Button no = dialog.findViewById(R.id.btnNo);
                Button yes = dialog.findViewById(R.id.btnYes);
                ImageView close = dialog.findViewById(R.id.close);
                no.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                yes.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        finishAffinity();
                    }
                });
                close.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });
}
//load interstitial ad.
//    public void load_int() {
//        MobileAds.initialize(this, new OnInitializationCompleteListener() {
//            @Override
//            public void onInitializationComplete(InitializationStatus initializationStatus) {}
//        });
//        AdRequest adRequest = new AdRequest.Builder().build();
////        ca-app-pub-4081319483932380/5733441319
//        InterstitialAd.load(this,"ca-app-pub-3940256099942544/1033173712", adRequest,
//                new InterstitialAdLoadCallback() {
//                    @Override
//                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
//                        // The mInterstitialAd reference will be null until
//                        // an ad is loaded.
//                        mInterstitialAd = interstitialAd;
//                      //  Log.i(TAG, "onAdLoaded");
//                    }
//
//                    @Override
//                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
//                        // Handle the error
//                      //  Log.d(TAG, loadAdError.toString());
//                        mInterstitialAd = null;
//                    }
//                });
//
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
    public void loadIntVideo(){
        UnityAds.load(int_ads_id_video, new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {

            }

            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {

            }
        });
    }


    private boolean isConnected(){
        ConnectivityManager connectivityManager = (ConnectivityManager) getApplicationContext().getSystemService(CONNECTIVITY_SERVICE);
        return connectivityManager.getActiveNetworkInfo()!=null && connectivityManager.getActiveNetworkInfo().isConnectedOrConnecting();
    }

}