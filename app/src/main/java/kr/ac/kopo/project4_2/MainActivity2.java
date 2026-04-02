package kr.ac.kopo.project4_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    Switch sw;

    LinearLayout ll;
    RadioGroup rg;
    RadioButton rb1, rb2, rb3;

    ImageView iv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        sw = findViewById(R.id.sw);

        ll = findViewById(R.id.ll);
        Button btn2 = findViewById(R.id.btn2);
        Button btn1 = findViewById(R.id.btn1);

        rg = findViewById(R.id.rg);
        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);
        iv = findViewById(R.id.iv);


        btn1.setOnClickListener(btnListener);
        btn2.setOnClickListener(btnListener);

        sw.setOnCheckedChangeListener(checklistener);
        rg.setOnCheckedChangeListener(rglistener);



    }

    RadioGroup.OnCheckedChangeListener rglistener = new RadioGroup.OnCheckedChangeListener() {
        @Override
        public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
            int imgRes = 0;
            if(checkedId == R.id.rb1)
                imgRes = R.drawable.dog;
            else if (checkedId == R.id.rb2) {
                imgRes = R.drawable.cat;
            }
            else
                imgRes = R.drawable.rabbit;

            iv.setImageResource((imgRes));
        }
    };
    CompoundButton.OnCheckedChangeListener checklistener = new CompoundButton.OnCheckedChangeListener() {
        @Override
        public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
            if (isChecked)
                ll.setVisibility(View.VISIBLE);
            else
                ll.setVisibility(View.INVISIBLE);
        }
    };

    View.OnClickListener btnListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            int clickId = v.getId();
            if(clickId == R.id.btn1)
                finish();
            else
                sw.setChecked(false);
        }


    };


}







