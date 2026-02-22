package unipiloto.edu.co.mymessenger

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter
import android.widget.Spinner
// Employee
class ReceiveMessageActivity : AppCompatActivity() {

    companion object { const val EXTRA_MESSAGE: String = "message" }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_receive_message)

        val messageText = intent.getStringExtra(EXTRA_MESSAGE)
        val messageView: TextView = findViewById(R.id.messages)

        if (messageText != null) {
            messageView.text = messageText
        }
        val spinner: Spinner = findViewById(R.id.spinnerResponses)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.employee_responses,
            android.R.layout.simple_spinner_item
        )

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    fun onSendMessage(view: View){

        val editText: EditText = findViewById(R.id.message)
        val spinner: Spinner = findViewById(R.id.spinnerResponses)
        val messagesView: TextView = findViewById(R.id.messages)

        val manualText = editText.text.toString().trim()
        val selectedOption = spinner.selectedItem.toString()

        var response = ""

        if (selectedOption != "Generic Messages") {

            response = when(selectedOption) {

                "Send current price" ->
                    "Employee: The current price is $15,200 per gallon."

                "Confirm availability" ->
                    "Employee: Yes, fuel is available."

                "Process order" ->
                    """
Employee: Order received.
Employee: Sending request to the distributor...
Distributor: Order confirmed.
Distributor: Truck en route.
Employee: The order will arrive tomorrow.
                """.trimIndent()

                else -> ""
            }

        } else if (manualText.isNotBlank()) {
            response = "Employee: $manualText"
        } else {
            return
        }

        val fullConversation =
            messagesView.text.toString() + "\n$response\n"

        val intent = Intent(this, CreateMessageActivity::class.java)
        intent.putExtra(CreateMessageActivity.EXTRA_MESSAGE, fullConversation)
        startActivity(intent)

        editText.text.clear()
        spinner.setSelection(0)
    }

}