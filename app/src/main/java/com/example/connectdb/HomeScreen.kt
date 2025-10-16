
package com.example.connectdb

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.google.firebase.Firebase
import com.google.firebase.database.database
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.TextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.util.Log // Thêm import này để dùng Log

@Composable
fun HomeScreen() {
    val database = Firebase.database
    Log.d("HomeScreen", "Firebase Database đã khởi tạo") // Log kiểm tra kết nối

    val myRef = database.getReference("message")

    var text by remember { mutableStateOf("") }
    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = text,
            onValueChange = { newtext -> text = newtext },
            label = { Text(text = "enter your data") }
        )
        Button(
            onClick = {
                Log.d("HomeScreen", "Giá trị gửi lên: $text")
                myRef.setValue(text)
                    .addOnSuccessListener {
                        Log.d("HomeScreen", "Gửi dữ liệu thành công: $text")
                    }
                    .addOnFailureListener { exception ->
                        Log.e("HomeScreen", "Lỗi khi gửi dữ liệu: ${exception.message}")
                    }
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "Submit")
        }
    }
}