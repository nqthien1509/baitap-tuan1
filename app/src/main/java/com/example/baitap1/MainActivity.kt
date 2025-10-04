package com.example.baitap1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.baitap1.ui.theme.BaiTap1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BaiTap1Theme {
                // Thay thế Scaffold và Greeting bằng ProfileScreen
                ProfileScreen()
            }
        }
    }
}

// ==========================================================
// CÁC HÀM COMPOSABLE MỚI: PROFILE SCREEN
// ==========================================================

@Composable
fun ProfileScreen() {
    // Column dùng để xếp chồng các thành phần theo chiều dọc
    Column(
        modifier = Modifier
            .fillMaxSize() // Chiếm toàn bộ màn hình
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally // Căn giữa theo chiều ngang
    ) {
        // --- 1. Header (Nút Quay lại và Chỉnh sửa) ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween, // Đẩy 2 nút ra 2 góc
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Nút Quay lại
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Quay lại",
                modifier = Modifier.size(32.dp)
            )
            // Khoảng trống
            Spacer(modifier = Modifier.width(1.dp))
            // Nút Chỉnh sửa
            Icon(
                Icons.Filled.Edit,
                contentDescription = "Chỉnh sửa",
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(modifier = Modifier.height(64.dp)) // Khoảng cách từ trên xuống

        // --- 2. Ảnh đại diện Tròn ---
        Image(
            // CẦN PHẢI THÊM ẢNH my_profile_photo VÀO res/drawable
            painter = painterResource(id = R.drawable.my_profile_photo),
            contentDescription = "Ảnh đại diện",
            contentScale = ContentScale.Crop, // Cắt ảnh để vừa vặn với hình tròn
            modifier = Modifier
                .size(120.dp) // Kích thước ảnh
                .clip(CircleShape) // TẠO HÌNH TRÒN
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- 3. Tên của bạn ---
        Text(
            text = "Nguyen Quoc Thien", // <--- THAY TÊN CỦA BẠN VÀO ĐÂY
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(8.dp))

        // --- 4. Mã số sinh viên (MSSV) ---
        Text(
            text = "MSSV: 064205004659", // <--- THAY MSSV CỦA BẠN VÀO ĐÂY
            fontSize = 18.sp,
            color = Color.Gray
        )
    }
}

// ==========================================================
// HÀM PREVIEW MỚI (THAY THẾ GreetingPreview)
// ==========================================================

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    BaiTap1Theme { // Giữ nguyên tên Theme của bạn
        ProfileScreen()
    }
}

// XÓA HÀM GỐC: Xóa hàm "fun Greeting(...)"