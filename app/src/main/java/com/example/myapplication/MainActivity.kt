package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.myapplication.R
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // ViewBinding (backing property)
    private lateinit var binding: ActivityMainBinding

    // Текущие выбранные валюты (по умолчанию RUB → USD)
    private var fromCurrency = "RUB"
    private var toCurrency = "USD"

    // Жёстко заданные курсы к рублю (mock)
    private val ratesToRub = mapOf(
        "RUB" to 1.0,
        "USD" to 90.0,
        "EUR" to 100.0,
        "CNY" to 12.5
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCurrencyButtons()
        updateSelectedButtons()
        updateCurrencyIcon()

        // Кнопка «Рассчитать»: считает и меняет текст + иконку
        binding.btnCalculate.setOnClickListener {
            calculate()
        }

        // Явный Intent → AuthorActivity
        binding.btnAuthor.setOnClickListener {
            startActivity(Intent(this, AuthorActivity::class.java))
        }
    }

    // Навешиваем обработчики на все 8 кнопок валют
    private fun setupCurrencyButtons() {
        binding.btnFromRub.setOnClickListener { fromCurrency = "RUB"; updateSelectedButtons() }
        binding.btnFromUsd.setOnClickListener { fromCurrency = "USD"; updateSelectedButtons() }
        binding.btnFromEur.setOnClickListener { fromCurrency = "EUR"; updateSelectedButtons() }
        binding.btnFromCny.setOnClickListener { fromCurrency = "CNY"; updateSelectedButtons() }

        binding.btnToRub.setOnClickListener { toCurrency = "RUB"; updateSelectedButtons(); updateCurrencyIcon() }
        binding.btnToUsd.setOnClickListener { toCurrency = "USD"; updateSelectedButtons(); updateCurrencyIcon() }
        binding.btnToEur.setOnClickListener { toCurrency = "EUR"; updateSelectedButtons(); updateCurrencyIcon() }
        binding.btnToCny.setOnClickListener { toCurrency = "CNY"; updateSelectedButtons(); updateCurrencyIcon() }
    }

    // Подсветка выбранных валют (смена фона кнопок)
    private fun updateSelectedButtons() {
        val allFrom = listOf(
            "RUB" to binding.btnFromRub,
            "USD" to binding.btnFromUsd,
            "EUR" to binding.btnFromEur,
            "CNY" to binding.btnFromCny
        )
        val allTo = listOf(
            "RUB" to binding.btnToRub,
            "USD" to binding.btnToUsd,
            "EUR" to binding.btnToEur,
            "CNY" to binding.btnToCny
        )

        allFrom.forEach { (code, btn) ->
            btn.setBackgroundResource(
                if (code == fromCurrency) R.drawable.bg_button
                else R.drawable.bg_button_inactive
            )
        }
        allTo.forEach { (code, btn) ->
            btn.setBackgroundResource(
                if (code == toCurrency) R.drawable.bg_button
                else R.drawable.bg_button_inactive
            )
        }
    }

    // Меняет иконку валюты в блоке результата
    private fun updateCurrencyIcon() {
        val icon = when (toCurrency) {
            "RUB" -> R.drawable.ic_rub
            "USD" -> R.drawable.ic_usd
            "EUR" -> R.drawable.ic_eur
            else -> R.drawable.ic_cny
        }
        binding.ivCurrency.setImageResource(icon)
    }

    // Основная логика конвертации
    private fun calculate() {
        val input = binding.etAmount.text.toString().trim()
        if (input.isEmpty()) {
            binding.tvResult.text = getString(R.string.error_empty)
            return
        }
        val amount = input.toDoubleOrNull()
        if (amount == null) {
            binding.tvResult.text = getString(R.string.error_invalid)
            return
        }

        // Пересчёт через рубль: amount * rateFrom / rateTo
        val rateFrom = ratesToRub[fromCurrency] ?: 1.0
        val rateTo = ratesToRub[toCurrency] ?: 1.0
        val result = amount * rateFrom / rateTo

        // Меняем итоговый текст и иконку
        binding.tvResult.text = String.format("%.2f %s", result, toCurrency)
        updateCurrencyIcon()

        // Меняем цвет StatusBar при успешном расчёте
        window.statusBarColor = ContextCompat.getColor(this, R.color.status_bar_active)
    }
}