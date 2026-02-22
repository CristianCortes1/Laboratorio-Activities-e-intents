package unipiloto.edu.co.mymessenger

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter
import android.widget.Spinner
//Client
class CreateMessageActivity : AppCompatActivity() {
    companion object { const val EXTRA_MESSAGE: String = "message"}
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_message)
        val intent: Intent= getIntent()
        val messageText = intent.getStringExtra(ReceiveMessageActivity.Companion.EXTRA_MESSAGE)
        val messageView: TextView = findViewById(R.id.messages)
        if (messageText != null) {
            messageView.append(messageText + "\n")
        }
        val spinner: Spinner = findViewById(R.id.spinnerOptions)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.client_options,
            android.R.layout.simple_spinner_item
        )

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    fun onSendMessage(view: View){

        val editText: EditText = findViewById(R.id.message)
        val spinner: Spinner = findViewById(R.id.spinnerOptions)
        val messagesView: TextView = findViewById(R.id.messages)

        val spinnerSelection = spinner.selectedItem.toString()
        val manualText = editText.text.toString().trim()

        var finalMessage = ""

        if (spinnerSelection != "Generic Messages") {

            finalMessage = when (spinnerSelection) {
                "Check price" ->
                    "Client: I request information about the current fuel price."
                
                "Check availability" ->
                    "Client: I want to know the fuel availability."

                "Place order" ->
                    "Client: I'd like to place a fuel order."

                else -> ""
            }

        } else if (manualText.isNotBlank()) {
            finalMessage = "Client: $manualText"
        } else {
            return
        }

        val fullConversation =
            messagesView.text.toString() + "$finalMessage\n"

        val intent = Intent(this, ReceiveMessageActivity::class.java)
        intent.putExtra(ReceiveMessageActivity.EXTRA_MESSAGE, fullConversation)
        startActivity(intent)

        editText.text.clear()
        spinner.setSelection(0)
    }

}