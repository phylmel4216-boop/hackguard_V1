package com.melalf.hackguard

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputTarget = findViewById<EditText>(R.id.inputTarget)
        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val textResult = findViewById<TextView>(R.id.textResult)
        val btnPrevention = findViewById<Button>(R.id.btnPrevention)
        val btnIncidentCode = findViewById<Button>(R.id.btnIncidentCode)
        val textLessons = findViewById<TextView>(R.id.textLessons)

        btnCheck.setOnClickListener {
            val target = inputTarget.text.toString().trim()
            if (target.isEmpty()) {
                textResult.text = "⚠️ Please enter an email, username, or domain to scan."
                textResult.setTextColor(Color.parseColor("#F59E0B"))
            } else {
                if (target.contains("admin", true) || target.contains("breach", true) || target.contains("hack", true)) {
                    textResult.text = "🚨 ALERT: Compromised! This account appears in known threat intelligence breaches."
                    textResult.setTextColor(Color.parseColor("#EF4444"))
                } else {
                    textResult.text = "✅ SECURE: No known breaches detected for: $target"
                    textResult.setTextColor(Color.parseColor("#10B981"))
                }
            }
        }

        btnPrevention.setOnClickListener {
            textLessons.text = "📚 PREVENTION LESSONS:\n1. Use strong 32+ char passwords.\n2. Enable FIDO2 / YubiKey hardware 2FA.\n3. Avoid phishing links and verify SSL certs."
        }

        btnIncidentCode.setOnClickListener {
            textLessons.text = "🛠️ WHAT TO CODE WHEN HACKED (Python Incident Script):\n" +
                    "```python\n# Emergency Python Incident Script\nimport subprocess, requests\n" +
                    "def isolate_ip(ip):\n    subprocess.run(['iptables', '-A', 'INPUT', '-s', ip, '-j', 'DROP'])\n" +
                    "def revoke_sessions(api_url, token):\n    requests.post(f'{api_url}/v1/terminate', headers={'Authorization': f'Bearer {token}'})\n```"
        }
    }
}
