package com.example.salonview

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Views
    private lateinit var etName: EditText
    private lateinit var etAge: EditText
    private lateinit var etPromoCode: EditText
    private lateinit var cbHaircut: CheckBox
    private lateinit var cbHairColor: CheckBox
    private lateinit var cbFacial: CheckBox
    private lateinit var cbManicure: CheckBox
    private lateinit var cbPedicure: CheckBox
    private lateinit var cbShampoo: CheckBox
    private lateinit var cbConditioner: CheckBox
    private lateinit var cbMask: CheckBox
    private lateinit var rgServiceType: RadioGroup
    private lateinit var btnCalculateBill: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        etName = findViewById(R.id.etName)
        etAge = findViewById(R.id.etAge)
        etPromoCode = findViewById(R.id.etPromoCode)

        cbHaircut = findViewById(R.id.cbHaircut)
        cbHairColor = findViewById(R.id.cbHairColor)
        cbFacial = findViewById(R.id.cbFacial)
        cbManicure = findViewById(R.id.cbManicure)
        cbPedicure = findViewById(R.id.cbPedicure)

        cbShampoo = findViewById(R.id.cbShampoo)
        cbConditioner = findViewById(R.id.cbConditioner)
        cbMask = findViewById(R.id.cbMask)

        rgServiceType = findViewById(R.id.rgServiceType)
        btnCalculateBill = findViewById(R.id.btnCalculateBill)

        // Button click listener
        btnCalculateBill.setOnClickListener {
            calculateBill()
        }
    }

    private fun calculateBill() {
        val name = etName.text.toString().trim()
        val ageStr = etAge.text.toString().trim()
        val promoCode = etPromoCode.text.toString().trim()

        if (name.isEmpty() || ageStr.isEmpty()) {
            Toast.makeText(this, "Please enter Name and Age", Toast.LENGTH_SHORT).show()
            return
        }

        val age = ageStr.toIntOrNull() ?: 0

        // Base service costs
        val serviceCosts = mapOf(
            "Haircut" to 500,
            "Hair Color" to 1500,
            "Facial" to 1000,
            "Manicure" to 700,
            "Pedicure" to 800
        )

        val productCosts = mapOf(
            "Shampoo" to 300,
            "Conditioner" to 350,
            "Mask" to 400
        )

        // Calculate total
        var total = 0
        if (cbHaircut.isChecked) total += serviceCosts["Haircut"] ?: 0
        if (cbHairColor.isChecked) total += serviceCosts["Hair Color"] ?: 0
        if (cbFacial.isChecked) total += serviceCosts["Facial"] ?: 0
        if (cbManicure.isChecked) total += serviceCosts["Manicure"] ?: 0
        if (cbPedicure.isChecked) total += serviceCosts["Pedicure"] ?: 0

        if (cbShampoo.isChecked) total += productCosts["Shampoo"] ?: 0
        if (cbConditioner.isChecked) total += productCosts["Conditioner"] ?: 0
        if (cbMask.isChecked) total += productCosts["Mask"] ?: 0

        // Service Type Surcharge
        val selectedTypeId = rgServiceType.checkedRadioButtonId
        var surcharge = 0.0
        if (selectedTypeId != -1) {
            val selectedType = findViewById<RadioButton>(selectedTypeId).text.toString()
            surcharge = when (selectedType) {
                "Urgent" -> total * 0.15
                "Premium" -> total * 0.25
                else -> 0.0
            }
        }

        // Promotional Code Discount
        val discount = if (promoCode.equals("BEAUTY10", ignoreCase = true)) total * 0.10 else 0.0

        // GST 18%
        val gst = (total - discount + surcharge) * 0.18

        // Final Amount
        val finalAmount = total - discount + surcharge + gst

        // Show final bill
        Toast.makeText(
            this,
            "Final Bill for $name: ₹${String.format("%.2f", finalAmount)}",
            Toast.LENGTH_LONG
        ).show()
    }
}
