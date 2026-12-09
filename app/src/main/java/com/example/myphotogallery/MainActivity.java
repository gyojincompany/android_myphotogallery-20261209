package com.example.myphotogallery;


import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    //화면 위젯(widget) 변수
    private ImageView imageView;
    private Button btnSelect;
    private TextView txtInfo;

    //사진 선택 기능을 실행하는 객체
    ActivityResultLauncher<PickVisualMediaRequest> pickMedia;
    //사진 선택화면 실행->선택한 결과를 전달 받는 객체


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        //activity_main.xml에 만들어 놓은 위젯과 JAVA 변수를 연결
        imageView = findViewById(R.id.imageView);
        btnSelect = findViewById(R.id.btnSelect);
        txtInfo = findViewById(R.id.txtInfo);

        //선택된 사진 결과 처리 등록
        pickMedia = registerForActivityResult(
                new ActivityResultContracts.PickVisualMedia(),
                uri -> {
                    if(uri !=null) {
                        //선택한 사진을 ImageView에 표시
                        imageView.setImageURI(uri);

                        txtInfo.setText("사진을 선택했습니다.");
                    } else {
                        txtInfo.setText("사진을 선택하지 않았습니다.");
                    }
                }
        );

        //사진 선택 버튼 클릭 이벤트 처리
        btnSelect.setOnClickListener(v->{
            //이미지 선택기 실행
            pickMedia.launch(
                    new PickVisualMediaRequest.Builder()
                            .setMediaType(
                                    ActivityResultContracts
                                            .PickVisualMedia.ImageOnly.INSTANCE
                            ).build()

            );
        });


    }
}