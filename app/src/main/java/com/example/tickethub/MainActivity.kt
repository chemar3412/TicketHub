// File: app/src/main/java/com/example/tickethub/MainActivity.kt
package com.example.tickethub

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView

//Name: Chelsea Martin
//Date 2/14/2026
//Assignment: Performance Assessment Ticket Hub

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val actionBar = supportActionBar
        if (actionBar != null) {
            actionBar.setIcon(R.mipmap.ic_launcher_foreground)
            actionBar.setDisplayUseLogoEnabled(true)
            actionBar.setDisplayShowHomeEnabled(true)
        }

        val musicEvents = findViewById<Spinner>(R.id.MusicEvents)
        val numberTickets = findViewById<EditText>(R.id.TicketNumber)
        val calculateCost = findViewById<Button>(R.id.btn_Cost)
        val txtTotal = findViewById<TextView>(R.id.txt_Total)

        // Ensure these keys match the Spinner entries exactly
        val ticketPrices = mapOf(
            "Pop Music Festival - $49.99 per ticket" to 49.99,
            "Jazz Music Festival - $45.99 per ticket" to 45.99,
            "Country Music Festival - $42.99 per ticket" to 42.99
        )

        calculateCost.setOnClickListener {
            val selectedEvent = musicEvents.selectedItem?.toString()?.trim() ?: ""
            val ticketsStr = numberTickets.text.toString()

            if (selectedEvent.isEmpty()) {
                txtTotal.text = "Please select a festival."
                return@setOnClickListener
            }

            if (ticketsStr.isEmpty()) {
                txtTotal.text = "Please enter the number of tickets."
                return@setOnClickListener
            }

            val tickets = ticketsStr.toIntOrNull()
            if (tickets == null || tickets <= 0) {
                txtTotal.text = "Enter a valid ticket number."
                return@setOnClickListener
            }

            val pricePerTicket = ticketPrices[selectedEvent]
            if (pricePerTicket == null) {
                txtTotal.text = "Festival not found in price list."
                return@setOnClickListener
            }

            val totalCost = tickets * pricePerTicket
            txtTotal.text = "Total: $%.2f".format(totalCost)
        }
    }
}