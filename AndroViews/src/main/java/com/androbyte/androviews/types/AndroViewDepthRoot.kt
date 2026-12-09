package com.androbyte.androviews.types

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.AndroViewGroup

class AndroViewDepthRoot(override val view: DepthFrameLayout) : AndroViewGroup(view) { //TODO: View görünümlerinde gerçekçilik algısı arttırılacak, gittikçe derinleşen duvarlar vb

    fun sensitivity(factor: Float): AndroViewDepthRoot {
        view.sensitivity = factor
        return this
    }

    fun enableTilt3D(enable: Boolean): AndroViewDepthRoot {
        view.enable3DTilt = enable
        return this
    }

    fun <T : AndroView> registerDepth(androView: T, depth: Float): T {
        view.registerChildDepth(androView.view, depth)
        return androView
    }
}

fun <T : AndroView> T.depth(value: Float): T {
    var parentView: View? = view.parent as? View
    while (parentView != null) {
        if (parentView is DepthFrameLayout) {
            parentView.registerChildDepth(view, value)
            break
        }
        parentView = parentView.parent as? View
    }
    return this
}

class DepthFrameLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr), SensorEventListener {

    var sensitivity: Float = 1.0f
    var enable3DTilt: Boolean = true

    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
    private val rotationSensor = sensorManager?.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
        ?: sensorManager?.getDefaultSensor(Sensor.TYPE_ORIENTATION)

    private val childDepths = mutableMapOf<View, Float>()

    private val rotationMatrix = FloatArray(9)
    private val orientationAngles = FloatArray(3)

    private var initialRoll = 0f
    private var initialPitch = 0f
    private var isBaselineSet = false

    init {
        cameraDistance = context.resources.displayMetrics.density * 10000f
    }

    fun registerChildDepth(child: View, depth: Float) {
        childDepths[child] = depth
        child.cameraDistance = context.resources.displayMetrics.density * 8000f
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        rotationSensor?.let {
            sensorManager?.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        sensorManager?.unregisterListener(this)
        isBaselineSet = false
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null) return

        var pitch = 0f
        var roll = 0f

        if (event.sensor.type == Sensor.TYPE_ROTATION_VECTOR) {
            SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
            SensorManager.getOrientation(rotationMatrix, orientationAngles)
            pitch = Math.toDegrees(orientationAngles[1].toDouble()).toFloat()
            roll = Math.toDegrees(orientationAngles[2].toDouble()).toFloat()
        } else if (event.sensor.type == Sensor.TYPE_ORIENTATION) {
            pitch = event.values[1]
            roll = event.values[2]
        }

        if (!isBaselineSet) {
            initialPitch = pitch
            initialRoll = roll
            isBaselineSet = true
        }

        val deltaRoll = (roll - initialRoll).coerceIn(-45f, 45f)
        val deltaPitch = (pitch - initialPitch).coerceIn(-45f, 45f)

        if (enable3DTilt) {
            rotationY = deltaRoll * 0.15f * sensitivity
            rotationX = -deltaPitch * 0.15f * sensitivity
        }

        childDepths.forEach { (childView, depth) ->
            val transX = deltaRoll * depth * 0.8f * sensitivity
            val transY = deltaPitch * depth * 0.8f * sensitivity

            childView.translationX = transX
            childView.translationY = transY

            if (enable3DTilt && depth != 0f) {
                childView.rotationY = deltaRoll * 0.1f * (depth / 10f)
                childView.rotationX = -deltaPitch * 0.1f * (depth / 10f)
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
