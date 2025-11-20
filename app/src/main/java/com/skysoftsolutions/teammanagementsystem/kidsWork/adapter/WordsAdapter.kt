import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import com.bumptech.glide.Glide
import com.skysoftsolutions.teammanagementsystem.R
import com.skysoftsolutions.teammanagementsystem.kidsWork.model.BilingualWord
class WordsAdapter(
    private val context: Context,
    private val words: List<BilingualWord>,
    private val isSpeakingProvider: () -> Boolean,
    private val getCurrentSpellingPosition: () -> Int,
    private val onItemClick: (BilingualWord, View) -> Unit
) : BaseAdapter() {

    private var speakingPosition = -1

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_word_card, parent, false)

        val word = words[position]
        val cardView = view.findViewById<CardView>(R.id.cardView)
        val imageView = view.findViewById<ImageView>(R.id.imgWord)
        val englishText = view.findViewById<TextView>(R.id.txtEnglish)
        val hindiText = view.findViewById<TextView>(R.id.txtHindi)
        val completedText = view.findViewById<TextView>(R.id.txtCompleted)

        // Set text data
        englishText.text = word.english
        hindiText.text = word.hindi

        // Show completed status
        completedText.visibility = if (word.completed) View.VISIBLE else View.GONE

        // Load image with Glide - THIS IS CRITICAL
        Glide.with(context)
            .load(word.imageRes)
            .placeholder(R.drawable.loading_placeholder) // shows while loading
            .error(R.drawable.no_image) // shows if loading fails
            .centerCrop()
            .into(imageView)

        // Handle speaking state
        val isSpeaking = isSpeakingProvider()
        val currentSpellingPos = getCurrentSpellingPosition()
        val isCurrentSpeaking = speakingPosition == position || currentSpellingPos == position

        if (isSpeaking && isCurrentSpeaking) {
            // Highlight current speaking word
            cardView.isActivated = true
            cardView.cardElevation = 12f
        } else if (isSpeaking) {
            // Dim other words when speaking
            cardView.isActivated = false
            cardView.alpha = 0.6f
            cardView.cardElevation = 2f
        } else {
            // Normal state
            cardView.isActivated = false
            cardView.alpha = 1.0f
            cardView.cardElevation = 6f
        }

        view.setOnClickListener {
            speakingPosition = position
            onItemClick(word, view)
        }

        return view
    }


    // Reset speaking state
    fun resetSpeakingState() {
        speakingPosition = -1
        notifyDataSetChanged()
    }

    // Set speaking position externally
    fun setSpeakingPosition(position: Int) {
        speakingPosition = position
        notifyDataSetChanged()
    }

    override fun getCount(): Int = words.size
    override fun getItem(position: Int): BilingualWord = words[position]
    override fun getItemId(position: Int): Long = position.toLong()
}