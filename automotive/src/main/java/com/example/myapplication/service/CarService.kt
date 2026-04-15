package com.example.myapplication.service

import android.app.Service
import android.content.Intent
import android.car.Car
import android.car.hardware.property.CarPropertyManager
import android.os.Binder
import android.os.IBinder
import android.util.Log

class CarService : Service() {
    private val TAG = "CarService"
    private var car: Car? = null
    private var carPropertyManager: CarPropertyManager? = null

    private val binder = LocalBinder()

    inner class LocalBinder : Binder() {
        fun getService(): CarService = this@CarService
    }

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "onCreate")
        initCar()
    }

    private fun initCar() {
        if (car != null && car?.isConnected) {
            return
        }
        
        car = Car.createCar(this, object : Car.CarServiceLifecycleListener {
            override fun onLifecycleChanged(car: Car, ready: Boolean) {
                if (ready) {
                    Log.d(TAG, "Car service is ready")
                    carPropertyManager = car.getCarManager(Car.PROPERTY_SERVICE) as CarPropertyManager
                    // You can now use carPropertyManager to listen for vehicle properties
                } else {
                    Log.d(TAG, "Car service is not ready")
                    carPropertyManager = null
                }
            }
        })
    }

    override fun onBind(intent: Intent?): IBinder {
        return binder
    }

    override fun onDestroy() {
        super.onDestroy()
        car?.disconnect()
    }

    fun getCarPropertyManager(): CarPropertyManager? = carPropertyManager
}
