
package com.example.crm;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Chạy thẳng vào màn hình hiển thị thông tin người liên hệ
        Intent intent = new Intent(MainActivity.this, HienThiNguoiLienHeActivity.class);
        startActivity(intent);
        finish(); // Đóng MainActivity để không quay lại

    }
}
