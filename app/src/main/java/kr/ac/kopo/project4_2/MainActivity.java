package kr.ac.kopo.project4_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    CheckBox cbStart;
    LinearLayout layoutSelect;
    RadioGroup rg;
    Button btnOk;
    TextView textResult;
    ImageView imgv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 위젯 연결
        cbStart = findViewById(R.id.cb_start);
        layoutSelect = findViewById(R.id.layout_select);
        rg = findViewById(R.id.rg);
        btnOk = findViewById(R.id.btn_ok);
        textResult = findViewById(R.id.text_result);
        imgv = findViewById(R.id.imgv);

        // 1. 체크박스 이벤트: 체크 여부에 따라 레이아웃 표시/숨김
        cbStart.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                layoutSelect.setVisibility(View.VISIBLE);
            } else {
                layoutSelect.setVisibility(View.INVISIBLE);
                // 체크 해제 시 초기화 작업 (선택사항)
                rg.clearCheck();
                imgv.setImageResource(0);
                textResult.setText("결과가 여기에 표시됩니다.");
            }
        });

        // 2. 선택 완료 버튼 이벤트: 클릭 시 결과 출력
        btnOk.setOnClickListener(v -> {
            int checkedId = rg.getCheckedRadioButtonId();
            String result = "";
            int imgRes = 0;

            if (checkedId == R.id.rb_dog) {
                result = "강아지";
                imgRes = R.drawable.dog;
            } else if (checkedId == R.id.rb_cat) {
                result = "고양이";
                imgRes = R.drawable.cat;
            } else if (checkedId == R.id.rb_rabbit) {
                result = "토끼";
                imgRes = R.drawable.rabbit;
            } else {
                Toast.makeText(getApplicationContext(), "동물을 먼저 선택하세요!", Toast.LENGTH_SHORT).show();
                return;
            }

            textResult.setText(result + "를 선택하였습니다.");
            imgv.setImageResource(imgRes);
        });
    }
}