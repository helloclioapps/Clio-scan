package app.mondoyot.scan

import android.app.Application
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader

class MondoyotApp : Application() {
    override fun onCreate() {
        super.onCreate()
        PDFBoxResourceLoader.init(applicationContext)
    }
}
