@file:OptIn(ExperimentalTime::class)

package com.coffeetrainlabs.typeparcelerbug

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parceler
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.TypeParceler
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Parcelize
@TypeParceler<Instant, InstantParceler>
data class MyParcelableThing(
    val id: String,
    val timestamp: Instant?
) : Parcelable

object InstantParceler : Parceler<Instant> {
    override fun create(parcel: Parcel) =
        Instant.fromEpochMilliseconds(parcel.readLong())

    override fun Instant.write(parcel: Parcel, flags: Int) {
        parcel.writeLong(toEpochMilliseconds())
    }
}
