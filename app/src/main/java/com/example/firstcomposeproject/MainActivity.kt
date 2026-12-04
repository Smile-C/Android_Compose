package com.example.firstcomposeproject

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Switch

import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Column 表示垂直排列，第4讲详细学
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp, 30.dp)
            ) {
                PlayDemo()
                Zwj()
                StateDemo1()
                DemoTest3()
                DemoTest4()
                DemoTest5()
                InputTest()
            }
        }
    }

    /**
     * 1. @Composable 表示这个函数用来化界面的
     * 2. setContent{} 这个里面写的就是Compose界面
     * 3. Text(),显示一段文字组件
     */
    @Composable
    fun Greeting(name: String) {
        Text(text = "hello $name")
    }

    /**
     * 4. 第一个预览功能: 使用Preview(showBackground = true)可以直接在右边看运行效果，实时的
     */
    @Composable
    fun GreetPreview() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Greeting2("Hello")
        }
    }

    /**
     * 5. 把大函数拆成小函数
     */

    @Composable
    fun UserInfo(username: String, age: Int) {
        Text("姓名：$username")
        Text("年龄：$age")
    }

    /**
     * 6.Text常用参数
     */

    @Composable
    fun StyledText() {
        Text(
            text = "你好，Compose",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Blue,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }

    /**
     * 练习1:
     *  写一个 Greeting2 函数，接收 name 和 slogan 两个参数，用两个 Text 显示（重叠先不管）
     *  给其中一个 Text 设置 fontSize = 30.sp、fontWeight = FontWeight.Bold、color = Color.Red
     */

    @Composable
    fun Greeting2(name: String = "zjc", slogan: String = "zwj") {
        Text(
            text = "name: $name",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Red
        )
        Text("slogan1: $slogan")
    }

    /**
     * 7. 布局基础
     */

    @Composable
    fun RowDemo() {
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("左")
            Text("中")
            Text("右")
        }
    }

    @Composable
    fun ColumnDemo() {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .background(Color.Red)

        ) {
            Text("上")
            Text("中")
            Text("下")
        }
    }

    @Composable
    fun BoxDemo() {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {
            Text(
                text = "左上角",
                modifier = Modifier.align(Alignment.TopStart)
            )
            Text(
                text = "正中间",
                modifier = Modifier.align(Alignment.Center)
            )
            Text(
                text = "右下角",
                modifier = Modifier.align(Alignment.BottomEnd)
            )
        }
    }

    /**
     * Demo 小练习
     */

    @Composable
    fun DemoTest(name: String = "Smile", age: Int = 20) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Green)
                .padding(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.Red)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.height(100.dp)
            ) {
                Text(text = name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = "age: $age")
            }
        }
    }

    /**
     * 作业题
     */

    @Composable
    fun DemoTest2(name: String = "smile", zhiye: String = "chengxuyuan", jianji: String = "mo") {
        Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.Center) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.Red)
            )
            Column(
                modifier = Modifier
                    .width(200.dp)
                    .background(Color.Blue)
            ) {
                Text("姓名: $name")
                Text("职业: $zhiye")
                Text("简介: $jianji")
            }
        }
    }


    /**
     * 8. 基础组件
     */

    @Composable
    fun ButtonTest() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Gray)
        ) {
            androidx.compose.material3.Button(onClick = { Log.d("Smile", "ButtonTest: xxx") }) {
                Text("主要按钮")
            }
            FilledTonalButton(onClick = { }) { Text("次要按钮") }
            OutlinedButton(onClick = { }) { Text("描边按钮") }
            TextButton(onClick = { }) { Text("文字按钮") }      // 最轻量，如"取消"
            Image(
                painter = painterResource(id = R.drawable.pic),
                contentDescription = "用户头像",
                modifier = Modifier.size(100.dp)
            )
            Card(
                modifier = Modifier
                    .padding(10.dp)
                    .size(200.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 14.dp)
            ) { }
            HorizontalDivider()// 一条横向分割线
            Spacer(modifier = Modifier.height(16.dp))   // 垂直方向的空白

        }
    }


    /**
     * Demo：个人资料卡
     */

    @Composable
    @Preview(showBackground = true)
    fun Zwj() {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            DemoTest2(name = "Smile", job = "Android工程师") {
                Log.d("Smile", "Zwj: Thank you")
            }
        }
    }

    @Composable
    fun DemoTest2(name: String = "smile", job: String = "com", onFollowClick: () -> Unit) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)

        ) {
            Image(
                painter = painterResource(id = R.drawable.zwj),
                contentDescription = "头像",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(job, color = Color.Gray)
            }
            Button(onClick = onFollowClick) {
                Text("关注")
            }
        }
    }

    /**
     * 第三课练习Demo1
     */

    @Composable
    @Preview(showBackground = true)
    fun DemoTest3() {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {
                        Log.d("Smile", "Button")
                    }, modifier = Modifier
                        .width(80.dp)
                        .height(40.dp)
                ) {
                    Text("按钮1", fontSize = 12.sp)
                }
                FilledTonalButton(
                    onClick = {
                        Log.d("Smile", "FilledTonalButton")
                    }, modifier = Modifier
                        .width(80.dp)
                        .height(40.dp)
                ) {
                    Text("按钮2", fontSize = 12.sp)
                }
                OutlinedButton(
                    onClick = {
                        Log.d("Smile", "OutlinedButton")
                    }, modifier = Modifier
                        .width(80.dp)
                        .height(40.dp)
                ) {
                    Text("按钮3", fontSize = 12.sp)
                }
                TextButton(
                    onClick = {
                        Log.d("Smile", "TextButton")
                    }, modifier = Modifier
                        .width(80.dp)
                        .height(40.dp)
                ) {
                    Text("按钮4", fontSize = 12.sp)
                }
            }
        }
    }

    /**
     * 第三课练习Demo2
     */

    @Composable
    @Preview(showBackground = true)
    fun DemoTest4() {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(15.dp),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                IconButton(
                    onClick = {
                        Log.d("Smile", "IconButton 1")
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Hotel,
                        contentDescription = "首页"
                    )
                }

                IconButton(
                    onClick = {
                        Log.d("Smile", "IconButton 2")
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "搜索"
                    )
                }

                IconButton(
                    onClick = {
                        Log.d("Smile", "IconButton 1")
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "点赞"
                    )
                }
            }
        }
    }

    @Composable
    @Preview(showBackground = true)
    fun DemoTest5() {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier
                        .width(150.dp)
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2196F3)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))

                    Text("添加")
                }
            }
        }
    }

    /**
     * 9. 状态管理
     */

    @Composable
    @Preview(showBackground = true)
    fun StateDemo1() {
        var count by remember {
            mutableStateOf(0)
        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("当前: $count", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Button(onClick = {
                    count++
                }, modifier = Modifier.padding(20.dp, 0.dp, 0.dp, 0.dp)) {
                    Text("+1")
                }
            }
        }
    }

    @Composable
    @Preview(showBackground = true)
    fun InputTest() {
        var name by remember {
            mutableStateOf("")
        }
        Column(modifier = Modifier.padding(16.dp)) {
            OutlinedTextField(
                value = name,
                onValueChange = { newText -> name = newText },
                label = { Text("请输入姓名") }
            )
            Text("你好，$name")
        }
    }

    @Composable
    fun SmileNum(count: Int, sub: () -> Unit, add: () -> Unit) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = sub) {
                    Text("-")
                }
                Text("当前：$count")
                Button(onClick = add) {
                    Text("+")
                }
            }
        }
    }

    @Composable
    @Preview(showBackground = true)
    fun PlayDemo() {
        var count by remember {
            mutableStateOf(0)
        }
        var message by remember {
            mutableStateOf("hello")
        }
        var check by remember {
            mutableStateOf(true)
        }
        Column(modifier = Modifier.fillMaxSize()) {
            // 题目一调用
            StateHomeWork1(count, sub = { count-- }, add = { count++ }, reset = { count = 0 })

            // 题目二调用
            StateHomeWork2(message) { newValue -> message = newValue }

            // 题目三调用
            StateHomeWork3(check) {newValue -> check = newValue}
        }

    }

    /**
     * 第一道作业：写一个计数器：显示数字，下面有"+1"、"-1"、"重置"三个按钮
     */
    @Composable
    fun StateHomeWork1(count: Int, sub: () -> Unit, add: () -> Unit, reset: () -> Unit) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .height(100.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("$count", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(onClick = sub) {
                        Text("-1")
                    }
                    Button(onClick = add) {
                        Text("+1")
                    }
                    Button(onClick = reset) {
                        Text("重置")
                    }
                }
            }
        }
    }

    /**
     * 第二道作业：写一个输入框，输入的文字实时显示在下方，再加一行显示"字数：N"
     */
    @Composable
    fun StateHomeWork2(message: String, change: (newValue: String) -> Unit) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .height(150.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = message,
                    onValueChange = change,
                    label = {
                        Text("请输入内容")
                    }
                )
                Text("输入框的内容是： $message", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("字数:${message.length}")
            }
        }
    }

    /**
     * 第三道作业：写一个开关：用 Switch(checked = ..., onCheckedChange = ...)，旁边的文字根据状态显示"已开启"或"已关闭"
     */
    @Composable
    fun StateHomeWork3(checked: Boolean, onCheckedChange: (newValue: Boolean) -> Unit) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .height(150.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Switch(checked = checked, onCheckedChange = onCheckedChange)
                Text(text = if (checked) "已开启" else "已关闭")
            }
        }
    }
}