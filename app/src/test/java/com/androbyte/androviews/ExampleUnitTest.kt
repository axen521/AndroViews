package com.androbyte.androviews

import org.junit.Test
import org.junit.Assert.*
import kotlin.math.roundToInt

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    val list = arrayListOf(0,1,2)
    @Test
    fun addition_isCorrect() {
        val list2 = arrayListOf(0,1)
        list2.add(2)
        assertEquals(list,list2)
    }
    @Test
    fun addition_isCorrect2() {
        val list2 = arrayListOf(8,0,1,2)
        list2.removeAt(0)
        assertEquals(list,list2)
    }
}






object XmlParts{
    val const = "--------------XmlFile---------------"
    val top = """
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:aapt="http://schemas.android.com/aapt"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">

    <path
        android:pathData="
            M31,31
            L31,77
            L77,77
            L77,31
            z
        "
        android:strokeWidth="0.5"
        android:strokeColor="@color/black"
        />
    <path
        android:fillColor="#FFFFFF"
        android:fillType="nonZero"
        android:pathData="
    """
    val Aafter= """
        " />
    <path
        android:pathData="
    """
    val Vafter= """
        "
        android:strokeWidth="0.5"
        android:strokeColor="@color/white"
        />
    """
    val end = "</vector>"
}

class PathTests {
    data class X(val int:Int)
    data class Y(val int:Int)

    fun Int.Y() = Y(this)
    fun Int.X() = X(this)

    val screen = 108
    val safeMax = (screen/108F*77).roundToInt()
    val safeMin = screen-safeMax
    val center = screen/2

    fun X.goLeft(value:Int) = this.int-value
    fun X.goRight(value:Int) = this.int+value
    fun X.goCenter(value: Int) = if (this.int > center) { goLeft(value) } else { goRight(value) }
    fun X.goOut(value: Int) = if (this.int < center) { goLeft(value) } else { goRight(value) }
    fun X.symetry() = screen-this.int

    fun Y.goUp(value:Int) = this.int-value
    fun Y.goDown(value:Int) = this.int+value
    fun Y.goCenter(value: Int) = if (this.int > center) { goUp(value) } else { goDown(value) }
    fun Y.goOut(value: Int) = if (this.int < center) { goUp(value) } else { goDown(value) }
    fun Y.symetry() = screen-this.int

    val Aleft = X(center-10)
    val Atop = Y(center-24)
    val Aright = Aleft.symetry()

    @Test
    fun pathA(){

        val pathStr = """
            M$Aleft,$center
            L$center,$Atop
            L$Aright,$center
        """


        println(XmlParts.const)
        println(XmlParts.top)
        println(pathStr)
        pathV()
    }

    fun pathV(){
        val path = """

        """

        println(XmlParts.Aafter)
        println(path)
        println(XmlParts.Vafter)
        println(XmlParts.end)
        println(XmlParts.const)
    }
}
