package com.skysoftsolutions.teammanagementsystem.kidsWork

import WordsAdapter
import com.skysoftsolutions.teammanagementsystem.R
import com.skysoftsolutions.teammanagementsystem.kidsWork.model.WordCategory
import android.media.MediaPlayer
import android.media.SoundPool
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.view.MotionEvent
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.skysoftsolutions.teammanagementsystem.databinding.ActivityKidsWordsBinding
import com.skysoftsolutions.teammanagementsystem.kidsWork.model.BilingualWord
import com.skysoftsolutions.teammanagementsystem.kidswords.viewmodel.WordsViewModel
import java.util.Locale

class KidsWordsActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var binding: ActivityKidsWordsBinding
    private lateinit var viewModel: WordsViewModel
    private var tts: TextToSpeech? = null

    private var stars = 0
    private var isSpeaking = false

    private var soundPool: SoundPool? = null
    private var dingSoundId = 0
    private var yaySoundId = 0

    // Add these variables at the top of your activity class
    private var currentSpellingWord: String? = null
    private var currentSpellingPosition: Int = -1
    private var pendingBatchChange = false

    // Swipe detection variables
    private var startX = 0f
    private var startY = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityKidsWordsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        tts = TextToSpeech(this, this)
        viewModel = ViewModelProvider(this)[WordsViewModel::class.java]

        // Initialize SoundPool
        soundPool = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            SoundPool.Builder().setMaxStreams(2).build()
        } else {
            SoundPool(2, android.media.AudioManager.STREAM_MUSIC, 0)
        }

        dingSoundId = soundPool?.load(this, R.raw.ding_dong, 1) ?: 0
        yaySoundId = soundPool?.load(this, R.raw.ding_dong, 1) ?: 0

        // 👇 read category from intent and set in ViewModel
        val categoryName = intent.getStringExtra("category")
        if (categoryName != null) {
            val category = try {
                WordCategory.valueOf(categoryName)
            } catch (e: IllegalArgumentException) {
                WordCategory.ANIMALS
            }
            viewModel.setCategory(category)
        }

        // Category title
        viewModel.categoryTitle.observe(this) { title ->
            binding.txtSubTitle.text = title
        }

        // Current batch (5 at a time)
        viewModel.currentBatch.observe(this) { list ->
            val adapter = WordsAdapter(
                this,
                list,
                { isSpeaking },
                { currentSpellingPosition }, // Pass current spelling position
                { word, view -> onWordClicked(word, view) }
            )
            binding.gridWords.adapter = adapter
        }

        // Batch information observer
        viewModel.batchInfo.observe(this) { (current, total) ->
            updateBatchInfo(current, total)
        }

        // Celebration when all words in category done
        viewModel.allDone.observe(this) { done ->
            if (done == true) {
                showCelebration()
            } else {
                hideCelebration()
            }
        }

        // Setup swipe detection
        setupSwipeDetection()
        setupCategoryButtons()
    }

    private fun setupSwipeDetection() {
        // Simple and reliable touch-based swipe detection
        binding.gridWords.setOnTouchListener { _, event ->
            handleSwipe(event)
        }

        // Also enable for the main content area
        binding.mainContent.setOnTouchListener { _, event ->
            handleSwipe(event)
        }
    }

    private fun handleSwipe(event: MotionEvent): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                startX = event.x
                startY = event.y
                return true
            }
            MotionEvent.ACTION_UP -> {
                val endX = event.x
                val endY = event.y
                val diffX = endX - startX
                val diffY = endY - startY

                // Only detect horizontal swipes (not vertical scrolls)
                if (Math.abs(diffX) > Math.abs(diffY)) {
                    // Check if it's a significant horizontal swipe (min 100 pixels)
                    if (Math.abs(diffX) > 100 && !isSpeaking) {
                        if (diffX > 0) {
                            // Swipe right - previous batch
                            swipeToPreviousBatch()
                        } else {
                            // Swipe left - next batch
                            swipeToNextBatch()
                        }
                        return true
                    }
                }
                return false
            }
            else -> return false
        }
    }

    private fun updateBatchInfo(current: Int, total: Int) {
        binding.txtBatchInfo.text = "Batch ${current + 1}/$total"

        // Show/hide swipe hint based on available batches
        if (total > 1) {
            binding.txtSwipeHint.visibility = View.VISIBLE
        } else {
            binding.txtSwipeHint.visibility = View.GONE
        }
    }

    private fun setupCategoryButtons() {
        binding.btnAnimals.setOnClickListener {
            changeCategory(WordCategory.ANIMALS)
        }
        binding.btnFruits.setOnClickListener {
            changeCategory(WordCategory.FRUITS)
        }
        binding.btnColors.setOnClickListener {
            changeCategory(WordCategory.COLORS)
        }
        binding.btnToys.setOnClickListener {
            changeCategory(WordCategory.TOYS)
        }
        binding.btnBody.setOnClickListener {
            changeCategory(WordCategory.BODY)
        }

        binding.btnPlayAgain.setOnClickListener {
            // replay current category from beginning
            viewModel.setCategory(getCurrentCategoryDefault())
            stars = 0
            binding.txtStars.text = "⭐ 0"
        }
    }

    private fun changeCategory(category: WordCategory) {
        stars = 0
        binding.txtStars.text = "⭐ 0"
        viewModel.setCategory(category)
    }

    // fallback: if you want to track last category separately, you can extend VM or store manually
    private fun getCurrentCategoryDefault(): WordCategory = WordCategory.ANIMALS



    // Extension function to get letters from word
    private fun String.getLetters(): List<String> {
        return this.uppercase()
            .filter { it.isLetter() }
            .map { it.toString() }
    }

    private fun playDingSound() {
      //  soundPool?.play(dingSoundId, 1.0f, 1.0f, 1, 0, 1.0f)
    }
    // Swipe to change batches
    private fun swipeToNextBatch() {
        if (!isSpeaking) {
            viewModel.loadNextBatch()
        }
    }

    private fun swipeToPreviousBatch() {
        if (!isSpeaking) {
            viewModel.loadPreviousBatch()
        }
    }
    private fun playYaySound() {
      //  soundPool?.play(yaySoundId, 1.0f, 1.0f, 1, 0, 1.0f)
    }

    private fun showCelebration() {
        binding.celebrationOverlay.visibility = View.VISIBLE
        binding.txtYay.scaleX = 0f
        binding.txtYay.scaleY = 0f
        binding.txtYay.animate()
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(500)
            .start()

        playYaySound()
    }

    private fun hideCelebration() {
        binding.celebrationOverlay.visibility = View.GONE
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts?.language = Locale.ENGLISH

            // Slow speaking for kids
            tts?.setSpeechRate(0.7f)    // Slightly faster than 0.6 for better flow
            tts?.setPitch(1.2f)         // Slightly higher pitch for kid-friendly voice

            // High volume
            val params = Bundle()
            params.putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, 1.0f)
        }
    }

    override fun onPause() {
        super.onPause()
        // Stop TTS when activity is paused
        tts?.stop()
        // Pause SoundPool when activity is paused
        soundPool?.autoPause()
    }

    override fun onResume() {
        super.onResume()
        // Resume SoundPool when activity resumes
        soundPool?.autoResume()
    }

    override fun onDestroy() {
        super.onDestroy()
        tts?.stop()
        tts?.shutdown()

        // Properly release SoundPool resources
        soundPool?.release()
        soundPool = null
    }
    private fun onWordClicked(word: BilingualWord, view: View) {
        val wasCompleted = word.completed

        // Update adapter speaking position
        val adapter = binding.gridWords.adapter as? WordsAdapter
        val position = viewModel.currentBatch.value?.indexOf(word) ?: -1
        adapter?.setSpeakingPosition(position)

        // Store wasCompleted for use in callback
        val shouldAwardStar = !wasCompleted

        // Check if this is the last word in the current batch
        val currentBatch = viewModel.currentBatch.value
        val isLastWordInBatch = currentBatch?.let { batch ->
            val completedCount = batch.count { it.completed }
            // If this word completes the batch (all words except this one are already completed)
            completedCount == batch.size - 1 && !word.completed
        } ?: false

        // Speak with spelling and pass callback for star award and batch change
        speakWithSpelling(word.english, word.id, position, isLastWordInBatch) {
            // This callback runs AFTER all letters are completed
            if (shouldAwardStar) {
                stars += 1
                binding.txtStars.text = "⭐ $stars"
                playDingSound()
            }

            // Now notify VM for completion & paging (after speaking is done)
            viewModel.onWordClicked(word)

            // If there was a pending batch change, process it now
            if (pendingBatchChange) {
                pendingBatchChange = false
                // Force refresh to show new batch
                viewModel.forceBatchRefresh()
            }
        }

        // Bounce animation
        view.animate().scaleX(1.08f).scaleY(1.08f).setDuration(120)
            .withEndAction {
                view.animate().scaleX(1f).scaleY(1f).setDuration(120).start()
            }.start()

        // If this is NOT the last word, notify VM immediately
        // If it IS the last word, we'll notify in the callback after speaking
        if (!isLastWordInBatch) {
            viewModel.onWordClicked(word)
        } else {
            // Set flag to indicate we have a pending batch change after speaking
            pendingBatchChange = true
        }
    }


    private fun speakWithSpelling(word: String, id: Int, position: Int, isLastWord: Boolean = false, onComplete: (() -> Unit)? = null) {
        isSpeaking = true

        // Track the current word being spelled
        currentSpellingWord = word
        currentSpellingPosition = position

        val letters = word.getLetters()

        if (letters.isEmpty()) {
            // Handle empty word case
            runOnUiThread {
                isSpeaking = false
                currentSpellingWord = null
                currentSpellingPosition = -1
                (binding.gridWords.adapter as? WordsAdapter)?.resetSpeakingState()
                onComplete?.invoke()
            }
            return
        }

        // Slow speaking for kids
        tts?.setSpeechRate(0.7f)    // Slightly faster than 0.6 for better flow
        tts?.setPitch(1.2f)         // Slightly higher pitch for kid-friendly voice

        // Speak "a for apple"
        tts?.speak("${letters[0]} for $word", TextToSpeech.QUEUE_FLUSH, null, "${id}_letter_for_word")

        tts?.setOnUtteranceProgressListener(object : android.speech.tts.UtteranceProgressListener() {
            private var currentStep = 0 // 0=letter for word, 1=pause, 2=spell letters, 3=say word again
            private var lettersSpoken = 0
            private val totalLetters = letters.size

            override fun onStart(utteranceId: String?) {
                // Utterance started
            }

            override fun onDone(utteranceId: String?) {
                when {
                    utteranceId == "${id}_letter_for_word" -> {
                        // "a for apple" done, now add pause
                        currentStep = 1
                        tts?.playSilentUtterance(800L, TextToSpeech.QUEUE_ADD, "${id}_pause_after_for")
                    }
                    utteranceId == "${id}_pause_after_for" -> {
                        // Pause done, now spell letters
                        currentStep = 2
                        spellLetters(word, id, letters)
                    }
                    utteranceId?.startsWith("${id}_spell_") == true -> {
                        lettersSpoken++
                        if (lettersSpoken >= totalLetters) {
                            // All letters spelled, now say the full word again
                            currentStep = 3
                            tts?.speak(word, TextToSpeech.QUEUE_ADD, null, "${id}_final_word")
                        }
                    }
                    utteranceId == "${id}_final_word" -> {
                        // Final word spoken, complete
                        runOnUiThread {
                            isSpeaking = false
                            currentSpellingWord = null
                            currentSpellingPosition = -1
                            (binding.gridWords.adapter as? WordsAdapter)?.resetSpeakingState()
                            onComplete?.invoke()
                        }
                    }
                }
            }

            override fun onError(utteranceId: String?) {
                runOnUiThread {
                    isSpeaking = false
                    currentSpellingWord = null
                    currentSpellingPosition = -1
                    (binding.gridWords.adapter as? WordsAdapter)?.resetSpeakingState()
                    onComplete?.invoke()
                }
            }
        })
    }

    private fun spellLetters(word: String, id: Int, letters: List<String>) {
        letters.forEachIndexed { index, letter ->
            // Add delay between letters
            if (index > 0) {
                tts?.playSilentUtterance(500L, TextToSpeech.QUEUE_ADD, "${id}_silent_$index")
            }

            // Speak the letter
            tts?.speak(
                letter,
                TextToSpeech.QUEUE_ADD,
                null,
                "${id}_spell_$index"
            )
        }

        // Handle empty or single letter words
        if (letters.isEmpty() || letters.size == 1) {
            Handler(Looper.getMainLooper()).postDelayed({
                runOnUiThread {
                    isSpeaking = false
                    currentSpellingWord = null
                    currentSpellingPosition = -1
                    (binding.gridWords.adapter as? WordsAdapter)?.resetSpeakingState()
                }
            }, 1000L)
        }
    }
}