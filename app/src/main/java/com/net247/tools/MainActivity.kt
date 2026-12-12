package com.net247.tools

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.net.wifi.WifiManager
import android.os.Build
import android.os.Bundle
import android.text.format.Formatter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var wifi: WifiManager
    private lateinit var panel: LinearLayout
    private val fields = linkedMapOf<String, TextView>()
    private val purple = Color.rgb(160, 130, 255)
    private val muted = Color.rgb(172, 180, 207)
    private val requestCode = 247

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        wifi = applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(24), dp(18), dp(18))
            setBackgroundColor(Color.rgb(15, 18, 38))
        }
        val scroll = ScrollView(this)
        panel = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scroll.addView(panel)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        panel.addView(text("◈  NET247", 27f, Color.WHITE, true))
        panel.addView(text("WI-FI & NETWORK TOOLS  ·  ANDROID", 11f, Color.CYAN, true))
        panel.addView(text("Phân tích mạng trên thiết bị", 21f, Color.WHITE, true).apply { setPadding(0, dp(20), 0, dp(5)) })
        panel.addView(text("Dữ liệu được đọc trực tiếp từ hệ thống Android.", 13f, muted, false))

        section("KẾT NỐI HIỆN TẠI")
        field("Wi-Fi", "wifi")
        field("Tên mạng (SSID)", "ssid")
        field("BSSID", "bssid")
        field("Cường độ tín hiệu", "signal")
        field("Tần số / tốc độ liên kết", "radio")

        section("MẠNG NỘI BỘ")
        field("Địa chỉ IPv4", "ip")
        field("Gateway / Router", "gateway")
        field("DNS", "dns")

        val refresh = Button(this).apply {
            text = "LÀM MỚI THÔNG TIN"
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(105, 82, 218))
            setOnClickListener { refreshData() }
        }
        panel.addView(refresh, LinearLayout.LayoutParams(-1, dp(54)).apply { topMargin = dp(18) })
        panel.addView(text("Android có thể ẩn SSID/BSSID nếu chưa cấp quyền vị trí hoặc dịch vụ vị trí đang tắt. Net247 không thu thập mật khẩu Wi-Fi.", 12f, muted, false).apply { setPadding(2, dp(16), 2, dp(16)) })
        setContentView(root)
        refreshData()
        askPermission()
    }

    private fun section(title: String) {
        panel.addView(text(title, 11f, purple, true).apply { setPadding(2, dp(22), 2, dp(10)) })
    }

    private fun field(title: String, key: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(12), dp(14), dp(12))
            setBackgroundColor(Color.rgb(30, 35, 62))
        }
        card.addView(text(title, 12f, muted, false))
        val value = text("Đang đọc…", 16f, Color.WHITE, true).apply { setPadding(0, dp(4), 0, 0) }
        card.addView(value)
        fields[key] = value
        panel.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(8) })
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }

    @Suppress("DEPRECATION")
    private fun refreshData() {
        fields["wifi"]?.text = if (wifi.isWifiEnabled) "Đã bật Wi-Fi" else "Wi-Fi đang tắt"
        val info = runCatching { wifi.connectionInfo }.getOrNull()
        val ssid = info?.ssid?.takeIf { it != WifiManager.UNKNOWN_SSID && it != "<unknown ssid>" }?.trim('"')
        fields["ssid"]?.text = ssid ?: "Android chưa cho phép đọc SSID"
        fields["bssid"]?.text = info?.bssid?.takeIf { it != "02:00:00:00:00:00" } ?: "Đã bị Android ẩn"
        val rssi = info?.rssi ?: -127
        fields["signal"]?.text = if (rssi > -127) "$rssi dBm · " + signalLabel(rssi) else "Chưa có dữ liệu"
        val frequency = info?.frequency ?: 0
        val band = when (frequency) {
            in 2400..2500 -> "2.4 GHz"
            in 4900..5900 -> "5 GHz"
            in 5925..7125 -> "6 GHz"
            else -> "Không rõ băng tần"
        }
        fields["radio"]?.text = if (frequency > 0) "$band · $frequency MHz · " + (info?.linkSpeed ?: 0) + " Mbps" else "Chưa có dữ liệu"

        val dhcp = runCatching { wifi.dhcpInfo }.getOrNull()
        fields["ip"]?.text = dhcp?.ipAddress?.takeIf { it != 0 }?.let { Formatter.formatIpAddress(it) } ?: "Không lấy được IP Wi-Fi"
        fields["gateway"]?.text = dhcp?.gateway?.takeIf { it != 0 }?.let { Formatter.formatIpAddress(it) } ?: "Không lấy được gateway"
        val dns = listOfNotNull(dhcp?.dns1, dhcp?.dns2).filter { it != 0 }.distinct()
            .joinToString(" · ") { Formatter.formatIpAddress(it) }
        fields["dns"]?.text = dns.ifBlank { "Không lấy được DNS" }
    }

    private fun signalLabel(rssi: Int) = when {
        rssi >= -55 -> "Rất mạnh"
        rssi >= -67 -> "Tốt"
        rssi >= -75 -> "Trung bình"
        else -> "Yếu"
    }

    private fun askPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M &&
            checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), requestCode)
        }
    }

    override fun onRequestPermissionsResult(code: Int, permissions: Array<out String>, results: IntArray) {
        super.onRequestPermissionsResult(code, permissions, results)
        if (code == requestCode) refreshData()
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()
}
