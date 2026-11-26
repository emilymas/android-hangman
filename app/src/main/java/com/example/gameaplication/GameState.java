package com.example.gameaplication;

public class GameState {// הקלאס הזה בעצם מעביר כל פעם את המצב של המשחק

    public static class Running extends GameState { // קלאס שבעצם משתמשים בו כשהמשחק עדיין לא נגמר והוא רץ
        private final String lettersUsed;// האותיות שהשתמשנו
        private final String underscoreWord;// המילה שאותה המשתמש בונה(המילה שאותה הוא צריך לגלות)
        private final int drawable;//התמונה הנתונה

        //   בנאי שבעצם כל הזמן מעדכן את המשחק באמצעות בנייה
        public Running(String lettersUsed, String underscoreWord, int drawable) {
            this.lettersUsed = lettersUsed;
            this.underscoreWord = underscoreWord;
            this.drawable = drawable;
        }

        public String getLettersUsed() {
            return lettersUsed;
        }

        public String getUnderscoreWord() {
            return underscoreWord;
        }

        public int getDrawable() {
            return drawable;
        }
    }

    public static class Lost extends GameState { // קלאס שמחזיר אם המשתמש הפסיד את המילה שהיה צריך לנחש
        private final String wordToGuess;// המילה שאותה המשתמש צריך לגלות

        public Lost(String wordToGuess) {
            this.wordToGuess = wordToGuess;
        }

        public String getWordToGuess() {
            return wordToGuess;
        }
    }

    public static class Won extends GameState { // קלאס שמחזיר אם המשתמש ניצח את המילה שהיה צריך לנחש
        private final String wordToGuess;// המילה שאותה המשתמש צריך לגלות

        public Won(String wordToGuess) {
            this.wordToGuess = wordToGuess;
        }

        public String getWordToGuess() {
            return wordToGuess;
        }
    }
}
