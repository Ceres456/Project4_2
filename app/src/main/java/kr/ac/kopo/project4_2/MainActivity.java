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
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    CheckBox showbox;

    LinearLayout ll;
    RadioGroup rg;
    RadioButton rb1, rb2, rb3;
    Button btn;
    ImageView iv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        showbox = findViewById(R.id.showbox);

        ll = findViewById(R.id.ll);

        rg = findViewById(R.id.rg);
        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);
        btn = findViewById(R.id.btn);
        iv = findViewById(R.id.iv);



        showbox.setOnCheckedChangeListener(checklistener);


        btn.setOnClickListener(btnListener);
    }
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
            int checkId = rg.getCheckedRadioButtonId();
            int imgRes = 0;
            if(checkId == R.id.rb1)
                imgRes = R.drawable.dog;
            else if (checkId == R.id.rb2) {
                imgRes = R.drawable.cat;
            }
            else
                imgRes = R.drawable.rabbit;

            iv.setImageResource((imgRes));
        }


    };


}







