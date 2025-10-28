package util

import android.app.Activity
import android.content.Intent

fun Activity.navigateTo(destination: Class<*>, finish: Boolean = true) {
    val intent = Intent(this, destination)
    startActivity(intent)
    if (finish) {
        this.finish()
    }
}