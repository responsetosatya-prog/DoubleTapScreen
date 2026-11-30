package com.example.doubletapscreen

import android.app.Activity
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.GestureDetector
import android.view.Gravity
import android.view.MotionEvent
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var policyManager: DevicePolicyManager
    private lateinit var adminComponent: ComponentName
    private lateinit var statusText: TextView
    private lateinit var gestureDetector: GestureDetector

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        policyManager = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        adminComponent = ComponentName(this, LockAdminReceiver::class.java)

        gestureDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onDown(e: MotionEvent): Boolean = true
            override fun onDoubleTap(e: MotionEvent): Boolean {
                lockScreen()
                return true
            }
        })
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(Color.rgb(13, 18, 32))
        }
        val title = TextView(this).apply {
            text = "DoubleTap Screen"
            textSize = 28f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }
        root.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "A simple home screen for your OPPO"
            textSize = 15f
            setTextColor(Color.rgb(180, 190, 210))
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }
        root.addView(subtitle, matchWrap())

        val instruction = TextView(this).apply {
            text = "DOUBLE-TAP TO LOCK\n\nDouble-tap an empty area of this home screen to turn the display off."
            textSize = 19f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(22, 30, 22, 30)
            setBackgroundColor(Color.rgb(31, 42, 65))
        }
        root.addView(instruction, LinearLayout.LayoutParams(-1, 0, 1f))

        statusText = TextView(this).apply {
            text = adminStatus()
            textSize = 14f
            setTextColor(Color.rgb(180, 190, 210))
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 12)
        }
        root.addView(statusText, matchWrap())

        val adminButton = Button(this).apply {
            text = "Enable screen lock permission"
            setOnClickListener { requestAdmin() }
        }
        root.addView(adminButton, matchWrap())

        val wakeButton = Button(this).apply {
            text = "How to enable double-tap wake"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Open Settings > Gesture & Motion > Screen-off Gesture and enable Double-tap to Turn Screen On, if your ColorOS version offers it.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
        root.addView(wakeButton, matchWrap())

        val hint = TextView(this).apply {
            text = "Set DoubleTap Screen as your default Home app to double-tap the home screen to lock."
            textSize = 13f
            setTextColor(Color.rgb(180, 190, 210))
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 0)
        }
        root.addView(hint, matchWrap())
        setContentView(root)
    }

    private fun adminStatus(): String =
        if (policyManager.isAdminActive(adminComponent)) "Screen lock permission: enabled"
        else "Screen lock permission: not enabled"

    private fun matchWrap() = LinearLayout.LayoutParams(-1, -2)

    private fun requestAdmin() {
        if (policyManager.isAdminActive(adminComponent)) {
            Toast.makeText(this, "Screen lock permission is already enabled.", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN).apply {
            putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, adminComponent)
            putExtra(
                DevicePolicyManager.EXTRA_ADD_EXPLANATION,
                "This permission lets DoubleTap Screen lock your phone when you double-tap its home screen."
            )
        }
        startActivity(intent)
    }

    private fun lockScreen() {
        if (policyManager.isAdminActive(adminComponent)) {
            policyManager.lockNow()
        } else {
            Toast.makeText(this, "First enable the screen lock permission.", Toast.LENGTH_LONG).show()
            requestAdmin()
        }
    }

    override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        gestureDetector.onTouchEvent(event)
        return super.dispatchTouchEvent(event)
    }

    override fun onResume() {
        super.onResume()
        if (::statusText.isInitialized) statusText.text = adminStatus()
    }
}
