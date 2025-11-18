package com.zhei.comifarm.data.remote.repository
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.zhei.comifarm.data.remote.model.ClientModel
import com.zhei.comifarm.utils.CLIENT
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ClientRepository {

    private val firestore by lazy { FirebaseFirestore.getInstance() }

    /**
     * Registra el cliente en la colección client de FireStore.
     * */
    suspend fun registerClient(id: String, displayName: String, email: String) {
        withContext(Dispatchers.IO) {

            val client = ClientModel (
                userID = id,
                displayName = displayName,
                email = email,
                registrationDate = Timestamp.now()
            )

            // No agrego validaciones, para determinar si el id ya existe
            // pues google ya realiza, esta tipo de validaciones antes de
            // crear un userUID.
            firestore.collection(CLIENT).document(client.userID).set(client)
        }
    }
}