
package com.example.wisataapp.Model

import android.os.Parcel
import android.os.Parcelable

data class Wisata(
    val id: Int,
    val nama: String,
    val lokasi: String,
    val kategori: String,
    val hargaTiket: String,
    val jamBuka: String,
    val rating: String,
    val jumlahUlasan: String,
    val deskripsi: String,
    val koordinatMaps: String,
    val gambarResId: Int,

    // Foto bawaan aplikasi
    val gambarResIds: ArrayList<Int> = arrayListOf(gambarResId),

    // Path foto galeri pertama (untuk kompatibilitas dengan kode lama)
    val gambarPath: String? = null,

    // Daftar seluruh foto yang dipilih dari galeri
    val gambarPaths: ArrayList<String> = if (!gambarPath.isNullOrEmpty()) {
        arrayListOf(gambarPath)
    } else {
        arrayListOf()
    }

) : Parcelable {

    constructor(parcel: Parcel) : this(
        id = parcel.readInt(),
        nama = parcel.readString().orEmpty(),
        lokasi = parcel.readString().orEmpty(),
        kategori = parcel.readString().orEmpty(),
        hargaTiket = parcel.readString().orEmpty(),
        jamBuka = parcel.readString().orEmpty(),
        rating = parcel.readString().orEmpty(),
        jumlahUlasan = parcel.readString().orEmpty(),
        deskripsi = parcel.readString().orEmpty(),
        koordinatMaps = parcel.readString().orEmpty(),
        gambarResId = parcel.readInt(),
        gambarResIds = parcel.createIntArray()
            ?.toCollection(ArrayList()) ?: arrayListOf(),
        gambarPath = parcel.readString(),
        gambarPaths = parcel.createStringArrayList() ?: arrayListOf()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(id)
        parcel.writeString(nama)
        parcel.writeString(lokasi)
        parcel.writeString(kategori)
        parcel.writeString(hargaTiket)
        parcel.writeString(jamBuka)
        parcel.writeString(rating)
        parcel.writeString(jumlahUlasan)
        parcel.writeString(deskripsi)
        parcel.writeString(koordinatMaps)
        parcel.writeInt(gambarResId)
        parcel.writeIntArray(gambarResIds.toIntArray())
        parcel.writeString(gambarPath)
        parcel.writeStringList(gambarPaths)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Wisata> {

        override fun createFromParcel(parcel: Parcel): Wisata {
            return Wisata(parcel)
        }

        override fun newArray(size: Int): Array<Wisata?> {
            return arrayOfNulls(size)
        }
    }
}
