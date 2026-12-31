package com.ivy.exchange.fawazahmed0

import com.google.gson.annotations.SerializedName

data class EcbRatesResponse(
    @SerializedName("rates")
    val rates: Map<String, Double>,
)
