package com.example.lab2
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Gọi hàm chính để hiển thị
            BusinessCardApp()
        }
    }
}

@Composable
fun BusinessCardApp() {
    // Column lớn bao phủ toàn màn hình
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD2E8D4)), // Màu xanh nhạt đặc trưng của Android
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween // Đẩy phần liên hệ xuống dưới cùng
    ) {
        Spacer(modifier = Modifier.height(1.dp)) // Tạo khoảng trống giả ở trên

        // PHẦN 1: THÔNG TIN CHÍNH (Nằm giữa màn hình)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.weight(1f) // Chiếm không gian để đẩy phần kia xuống
        ) {
            // Bạn nhớ bỏ ảnh vào thư mục res/drawable và đổi tên 'android_logo' ở đây nhé
            Image(
                painter = painterResource(id = R.drawable.android_logo),
                contentDescription = null,
                modifier = Modifier
                    .width(120.dp)
                    .background(Color(0xFF073042))
                    .padding(8.dp)
            )
            Text(
                text = "Phạm Thái Bảo",
                fontSize = 45.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier.padding(top = 10.dp)
            )
            Text(
                text = "Android Developer",
                color = Color(0xFF006D3B),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

        // PHẦN 2: THÔNG TIN LIÊN HỆ (Nằm sát đáy)
        Column(
            modifier = Modifier.padding(bottom = 50.dp)
        ) {
            ContactRow(icon = Icons.Default.Phone, text = "+84 02041978")
            ContactRow(icon = Icons.Default.Share, text = "@baopt_it")
            ContactRow(icon = Icons.Default.Email, text = "bao@gmail.com")
        }
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String) {
    Row(
        modifier = Modifier
            .padding(8.dp)
            .width(250.dp), // Cố định chiều rộng để các icon thẳng hàng dọc
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF006D3B),
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(20.dp))
        Text(
            text = text,
            fontSize = 16.sp,
            color = Color(0xFF073042)
        )
    }
}