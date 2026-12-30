package ma.projet.soapclient.ws

import ma.projet.soapclient.beans.Compte
import ma.projet.soapclient.beans.TypeCompte
import org.ksoap2.SoapEnvelope
import org.ksoap2.serialization.SoapObject
import org.ksoap2.serialization.SoapSerializationEnvelope
import org.ksoap2.transport.HttpTransportSE
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class Service {
    companion object {
        private const val NAMESPACE = "http://ws.soapAcount/"
        private const val URL = "http://10.0.2.2:8082/services/ws"
        private const val METHOD_GET_COMPTES = "getComptes"
        private const val METHOD_CREATE_COMPTE = "createCompte"
        private const val METHOD_DELETE_COMPTE = "deleteCompte"
    }

    fun getComptes(): List<Compte> {
        val request = SoapObject(NAMESPACE, METHOD_GET_COMPTES)
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        val transport = HttpTransportSE(URL)
        transport.call("", envelope)

        val response = envelope.bodyIn as SoapObject
        val comptes = mutableListOf<Compte>()
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        for (i in 0 until response.propertyCount) {
            val soapCompte = response.getProperty(i) as SoapObject
            val id = soapCompte.getProperty("id").toString().toLongOrNull()
            val solde = soapCompte.getProperty("solde").toString().toDoubleOrNull() ?: 0.0
            val dateStr = soapCompte.getProperty("dateCreation").toString().take(10)
            val date = runCatching { sdf.parse(dateStr) }.getOrNull() ?: Date()
            val type = TypeCompte.valueOf(soapCompte.getProperty("type").toString())
            comptes.add(Compte(id, solde, date, type))
        }
        return comptes
    }

    fun createCompte(solde: Double, type: TypeCompte): Boolean {
        val request = SoapObject(NAMESPACE, METHOD_CREATE_COMPTE).apply {
            addProperty("solde", solde.toString())
            addProperty("type", type.name)
        }
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        return runCatching {
            HttpTransportSE(URL).call("", envelope)
            true
        }.getOrDefault(false)
    }

    fun deleteCompte(id: Long): Boolean {
        val request = SoapObject(NAMESPACE, METHOD_DELETE_COMPTE).apply {
            addProperty("id", id)
        }
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        return runCatching {
            HttpTransportSE(URL).call("", envelope)
            envelope.response.toString().toBoolean()
        }.getOrDefault(false)
    }
}
