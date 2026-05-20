package com.example.gramasethu

import android.media.MediaPlayer
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            // DATA MODEL
            data class Bridge(
                val name: String,
                val status: String,
                val updated: String,
                val route: String
            )

            // SCREEN STATE
            var currentScreen by remember {
                mutableStateOf("home")
            }

            // FORM STATES
            var bridgeName by remember {
                mutableStateOf("")
            }

            var selectedStatus by remember {
                mutableStateOf("Open")
            }

            // BRIDGE LIST
            var bridgeList by remember {
                mutableStateOf(
                    mutableListOf(
                        Bridge(
                            "Mandya Bridge",
                            "Open",
                            "5 mins ago",
                            "Road Safe"
                        ),

                        Bridge(
                            "Village River Bridge",
                            "Submerged",
                            "2 mins ago",
                            "Use Taluk Main Road"
                        )
                    )
                )
            }

            // WARNING SOUND
            val mediaPlayer = remember {
                MediaPlayer.create(
                    this,
                    Settings.System.DEFAULT_ALARM_ALERT_URI
                )
            }

            MaterialTheme {

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {

                    // HOME SCREEN
                    if (currentScreen == "home") {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),

                            verticalArrangement =
                                Arrangement.Center,

                            horizontalAlignment =
                                Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = "Grama-Sethu",
                                style = MaterialTheme
                                    .typography
                                    .headlineLarge,

                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(
                                text = "Rural Connectivity Monitor"
                            )

                            Spacer(
                                modifier = Modifier.height(30.dp)
                            )

                            Button(
                                onClick = {
                                    currentScreen = "status"
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Bridge Status Map")
                            }

                            Spacer(
                                modifier = Modifier.height(15.dp)
                            )

                            Button(
                                onClick = {
                                    currentScreen = "report"
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Quick Report")
                            }

                            Spacer(
                                modifier = Modifier.height(15.dp)
                            )

                            Button(
                                onClick = {
                                    currentScreen = "alert"
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Monsoon Alerts")
                            }

                            Spacer(
                                modifier = Modifier.height(15.dp)
                            )

                            Button(
                                onClick = {
                                    currentScreen = "impact"
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Impact Goals")
                            }
                        }
                    }

                    // STATUS SCREEN
                    else if (currentScreen == "status") {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                        ) {

                            Text(
                                text = "Live Bridge Status",
                                style = MaterialTheme
                                    .typography
                                    .headlineMedium
                            )

                            Spacer(
                                modifier = Modifier.height(20.dp)
                            )

                            LazyColumn {

                                items(bridgeList) { bridge ->

                                    val color =
                                        when (bridge.status) {

                                            "Open" -> Color.Green

                                            "Submerged" -> Color.Red

                                            else -> Color.Yellow
                                        }

                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(bottom = 12.dp),

                                        shape = RoundedCornerShape(16.dp)
                                    ) {

                                        Column(
                                            modifier = Modifier
                                                .padding(16.dp)
                                        ) {

                                            Row(
                                                verticalAlignment =
                                                    Alignment.CenterVertically
                                            ) {

                                                Box(
                                                    modifier = Modifier
                                                        .size(16.dp)
                                                        .background(color)
                                                )

                                                Spacer(
                                                    modifier =
                                                        Modifier.width(10.dp)
                                                )

                                                Text(
                                                    text = bridge.name,
                                                    fontWeight =
                                                        FontWeight.Bold
                                                )
                                            }

                                            Spacer(
                                                modifier =
                                                    Modifier.height(10.dp)
                                            )

                                            Text(
                                                text = "Status : ${bridge.status}"
                                            )

                                            Text(
                                                text = "Updated : ${bridge.updated}"
                                            )

                                            Text(
                                                text = "Alternative Route : ${bridge.route}"
                                            )

                                            if (bridge.status == "Submerged") {

                                                mediaPlayer.start()

                                                Spacer(
                                                    modifier =
                                                        Modifier.height(10.dp)
                                                )

                                                Text(
                                                    text = "⚠ Danger: Do Not Cross",

                                                    color = Color.Red
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Button(
                                onClick = {
                                    currentScreen = "home"
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Back")
                            }
                        }
                    }

                    // REPORT SCREEN
                    else if (currentScreen == "report") {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                                .verticalScroll(
                                    rememberScrollState()
                                )
                        ) {

                            Text(
                                text = "Quick Bridge Report",

                                style = MaterialTheme
                                    .typography
                                    .headlineMedium
                            )

                            Spacer(
                                modifier = Modifier.height(20.dp)
                            )

                            OutlinedTextField(
                                value = bridgeName,

                                onValueChange = {
                                    bridgeName = it
                                },

                                label = {
                                    Text("Enter Bridge Name")
                                },

                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(
                                modifier = Modifier.height(20.dp)
                            )

                            Text(
                                text = "Select Status"
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Row(
                                horizontalArrangement =
                                    Arrangement.spacedBy(10.dp)
                            ) {

                                Button(
                                    onClick = {
                                        selectedStatus = "Open"
                                    }
                                ) {

                                    Text("Open")
                                }

                                Button(
                                    onClick = {
                                        selectedStatus = "Submerged"
                                    }
                                ) {

                                    Text("Submerged")
                                }

                                Button(
                                    onClick = {
                                        selectedStatus = "Damaged"
                                    }
                                ) {

                                    Text("Damaged")
                                }
                            }

                            Spacer(
                                modifier = Modifier.height(20.dp)
                            )

                            Text(
                                text = "Selected : $selectedStatus",

                                color = Color.Blue
                            )

                            Spacer(
                                modifier = Modifier.height(20.dp)
                            )

                            Button(
                                onClick = {

                                    if (bridgeName.isNotEmpty()) {

                                        val routeText =
                                            if (selectedStatus == "Submerged") {
                                                "Use Main Road"
                                            } else {
                                                "Road Safe"
                                            }

                                        bridgeList.add(
                                            Bridge(
                                                bridgeName,
                                                selectedStatus,
                                                "Just Now",
                                                routeText
                                            )
                                        )

                                        bridgeList =
                                            bridgeList.toMutableList()

                                        Toast.makeText(
                                            this@MainActivity,
                                            "Bridge Status Updated",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        bridgeName = ""
                                    }
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Submit Report")
                            }

                            Spacer(
                                modifier = Modifier.height(20.dp)
                            )

                            Button(
                                onClick = {
                                    currentScreen = "home"
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Back")
                            }
                        }
                    }

                    // ALERT SCREEN
                    else if (currentScreen == "alert") {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = "Monsoon Alerts",

                                style = MaterialTheme
                                    .typography
                                    .headlineMedium
                            )

                            Spacer(
                                modifier = Modifier.height(30.dp)
                            )

                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.Yellow
                                )
                            ) {

                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {

                                    Text(
                                        text = "⚠ Heavy Rainfall Alert",

                                        color = Color.Red,

                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(
                                        modifier =
                                            Modifier.height(10.dp)
                                    )

                                    Text(
                                        text =
                                            "Possible flooding near rural bridges."
                                    )

                                    Spacer(
                                        modifier =
                                            Modifier.height(10.dp)
                                    )

                                    Text(
                                        text =
                                            "Travel carefully during monsoon."
                                    )
                                }
                            }

                            Spacer(
                                modifier = Modifier.height(30.dp)
                            )

                            Button(
                                onClick = {
                                    currentScreen = "home"
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Back")
                            }
                        }
                    }

                    // IMPACT SCREEN
                    else if (currentScreen == "impact") {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                        ) {

                            Text(
                                text = "Project Impact Goals",

                                style = MaterialTheme
                                    .typography
                                    .headlineMedium
                            )

                            Spacer(
                                modifier = Modifier.height(20.dp)
                            )

                            Text(
                                text =
                                    "• Disaster Resilience"
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(
                                text =
                                    "• Supply Chain Continuity"
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(
                                text =
                                    "• Smart Infrastructure"
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(
                                text =
                                    "• Rural Safety During Floods"
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(
                                text =
                                    "• Emergency Vehicle Support"
                            )

                            Spacer(
                                modifier = Modifier.height(30.dp)
                            )

                            Button(
                                onClick = {
                                    currentScreen = "home"
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Back")
                            }
                        }
                    }
                }
            }
        }
    }
}