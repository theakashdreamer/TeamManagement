package com.skysoftsolutions.teammanagementsystem.enrollments.repo

import com.google.firebase.firestore.FirebaseFirestore
import com.skysoftsolutions.teammanagementsystem.enrollments.model.Registration
import kotlinx.coroutines.tasks.await

class RegistrationRepository(
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    suspend fun getRegistrationsOnce(): List<Registration> {
        return try {
            val snapshot = db.collection("registrations")   // <- yaha apna collection name
                .get()
                .await()

            snapshot.documents.map { doc ->
                Registration(
                    id = doc.id,
                    name = doc.getString("name") ?: "",
                    email = doc.getString("email") ?: "",
                    gender = doc.getString("gender") ?: "",
                    address = doc.getString("address") ?: "",
                    amountPayable = doc.getLong("amountPayable") ?: 0L,
                    couponCode = doc.getString("couponCode") ?: "",
                    paymentMethod = doc.getString("paymentMethod") ?: "",
                    status = doc.getString("status") ?: "",
                    timestamp = doc.getString("timestamp") ?: "",
                    transactionId = doc.getString("transactionId") ?: ""
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
