package com.example.gameaplication;

import android.util.Log;
import android.view.View;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class GameManager {

    private String lettersUsed = "";// האותיות שאותם המשתמש השתמש עד כו
    private String underscoreWord;//המילה שאותה המשתמש בונה(המילה שאותה הוא צריך לגלות)
    private String wordToGuess;//המילה שאותה המשתמש צריך לגלות
    private final int maxTries = 7;// מספר הניסיונות המקסימלי שיש למשתמש עד שיפסיד
    private int currentTries = 0;// מספר הניסיונות העדכני של המשתמש עד כו
    private int drawable = R.drawable.f1;// תמונה הנוכחית של איש תלוי
    private List<Character> remainingCorrectLetters = new ArrayList<>();// רשימה של של האותיות הנכונות(הנמצאות במילה שאותה המשתמש צריך לגלות) שנישארו
    private List<Character> NotcorrectLetters = new ArrayList<>();// אותיות הלא נכונות (אותיות שלא נמצאות במילה הנתונה)
    private List<Character> NotcorrectLetters1 = new ArrayList<>();// אותיות הלא נכונות (אותיות שלא נמצאות במילה הנתונה)
    private List<Character> lettersUsed1 = new ArrayList<>();// אותיות שהמשתמש השתמש עד כו
     private List<Character> distinctLetters = new ArrayList<>();// אותיות הלא נכונות שהמשתמש השתמש עד כו

    // פונקציה שבונה את המשחק מהתחלה
    // כלומר מאפסת את כל הנתונים הנדרשים
    // ומעדכנת את המכניזם לפי המילה החדשה שקיבלה רנדומלית(כולל הרשימות של האותיות)
    public GameState startNewGame(String selectedCategory) {
        List<String> wordsForCategory = GameConstants.categories.get(selectedCategory);
        lettersUsed = "";
        currentTries = 0;
        drawable = R.drawable.f8;
        Random random = new Random();
        int randomIndex = random.nextInt(wordsForCategory.size());
        wordToGuess = wordsForCategory.get(randomIndex);
        remainingCorrectLetters = getDistinctCorrectLetters();
        NotcorrectLetters=getDistinctNotCorrectLetters();
        generateUnderscores(wordToGuess);
        return getGameState();
    }

    // פונקציה שמשיגה כרשימה את כל האותיות הנכונות שנימצאות במילה הנתונה ללא כפילויות
    private List<Character> getDistinctCorrectLetters() {
        List<Character> distinctLetters = new ArrayList<>();
        for (char letter : wordToGuess.toCharArray()) {
            if (Character.isLetter(letter) && !distinctLetters.contains(Character.toLowerCase(letter))) {
                distinctLetters.add(Character.toLowerCase(letter));
            }
        }
        return distinctLetters;
    }

    // פונקציה שמשיגה כרשימה את כל האותיות הלא נכונות שלא נמצאות במילה הנתונה ללא כפילויות
    private List<Character> getDistinctNotCorrectLetters() {
        List<Character> distinctLetters = new ArrayList<>();
        for (char letter = 'a'; letter <= 'z'; letter++) {
            if (!wordToGuess.toLowerCase().contains(String.valueOf(letter))) {
                distinctLetters.add(letter);
            }
        }
        return distinctLetters;
    }


    //  פונקציה שלוקחת את המילה שנבחרה (ברנדומליות)
    // ובונה לפי הכמות האותיות שלה את התת פסים(שזה מחליף את האותיות)
    public void generateUnderscores(String word) {
        StringBuilder sb = new StringBuilder();
        for (char aChar : word.toCharArray()) {
            if (aChar == '-') {
                sb.append('-');
            } else {
                sb.append("_");
            }
        }
        underscoreWord = sb.toString();
    }

    // פונקציה שבעצם אחראית למהלך המרכזי של המשחק וזה האינטרקציה של המשתמש עם המשחק ועדכונו לפי זה
    // כגון לפי פעילותיו של המשתמש(לחיצת אות מסוימת) פונקציה זו מעדכנת את המשחק
    // כגון: אם האות שאותה המשתמש לחץ נמצאת במילה הנתונה אם כן אז הוא מעדכן את המילה שאותה המשתמש בונה(underscoreWord) לפי המיקום המקורי של האות במילה(ולפי מספר הפעמים שהיא מופיעה)
    // אם לא הוא מעלה את מספר הניסיונות הנוכחי של המשתמש
    // בכל אחד מהמקרים האלו הוא מוסיף את האות הנתונה לשאר האותיות שאותם המשתמש השתמש כבר
    public GameState play(char letter) {
        if (lettersUsed.contains(String.valueOf(letter))) {
            return new GameState.Running(lettersUsed, underscoreWord, drawable);
        }

        lettersUsed += letter;

        List<Integer> indexes = new ArrayList<>();

        for (int i = 0; i < wordToGuess.length(); i++) {
            if (Character.toLowerCase(wordToGuess.charAt(i)) == Character.toLowerCase(letter)) {
                indexes.add(i);
            }
        }

        StringBuilder finalUnderscoreWord = new StringBuilder(underscoreWord);
        for (int index : indexes) {
            finalUnderscoreWord.setCharAt(index, letter);
        }

        if (indexes.isEmpty()) {
            currentTries++;
        }

        underscoreWord = finalUnderscoreWord.toString();

        if (remainingCorrectLetters != null) {
            boolean removed = remainingCorrectLetters.remove(Character.valueOf(Character.toLowerCase(letter)));
            if (!removed) {
                Log.e("GameManager", "Failed to remove correctLetter in play. Remaining: " + remainingCorrectLetters);
            }
        } else {
            Log.e("GameManager", "remainingCorrectLetters is null in the play method");
        }

        return getGameState();
    }

    // פונקציה זו אחראית למכניזם של אחד מהכפתורים העוזרים למשתמש בגילוי המילה
    // פונקציה זו אחראית למכניזם של הכפתור שמוסיף את האות הנכונה(הנמצאת במילה המקורית) באופן רנודמלי למילה שאותה המשתמש בונה במיקום הנכון שלה
    // כאשר הוא מוסיף את האות הוא מוחק אותה מהרשימה של האותיות הנמצאות במילה כדי שלא יהיו כפוליות
    //  כמו כן הוא מוסיף את האות הנתונה לשאר האותיות שאותם המשתמש השתמש כבר
    public char addCorrectLetter() {
        if (remainingCorrectLetters == null || remainingCorrectLetters.isEmpty()) {
            // Handle the case where there are no correct letters remaining
            Log.d("Hangman", "No correct letters remaining");

        }

        Character correctLetter = getRandomCorrectLetter();

        if (correctLetter == '\0') {
            // Handle the case where getRandomCorrectLetter returns '\0'
            Log.e("Hangman", "getRandomCorrectLetter returned '\0'");

        }

        char charCorrectLetter = Character.toUpperCase(correctLetter);

        boolean removed = remainingCorrectLetters.remove(Character.valueOf(Character.toLowerCase(correctLetter)));
        if (!removed) {
            Log.w("Hangman", "Failed to remove correct letter: " + correctLetter);
        }

        lettersUsed += charCorrectLetter;

        List<Integer> indexes = new ArrayList<>();

        for (int i = 0; i < wordToGuess.length(); i++) {
            if (Character.toLowerCase(wordToGuess.charAt(i)) == Character.toLowerCase(charCorrectLetter)) {
                indexes.add(i);
            }
        }

        StringBuilder finalUnderscoreWord = new StringBuilder(underscoreWord);
        for (int index : indexes) {
            finalUnderscoreWord.setCharAt(index, charCorrectLetter);
        }

        underscoreWord = finalUnderscoreWord.toString();

        Log.d("Hangman", "Correct letter added: " + charCorrectLetter);

        return charCorrectLetter;
    }

    // פונקציה זו אחראית למכניזם של אחד מהכפתורים העוזרים למשתמש בגילוי המילה
    // פונקציה זו אחראית למכניזם של הכפתור שמגלה את האות הלא הנכונה למשתמש(הלא נמצאת במילה המקורית) באופן רנודמלי
    // בעת גילוי הוא מוחק את האות מהרשימה של האותיות הלא נכונות כך שלא יהיו כפוליות
    // ומוסיף אותה לשאר האותיות שאותם המשתמש השתמש עד כו
    public char SeeWrong(){
        if (NotcorrectLetters == null || NotcorrectLetters.isEmpty()) {
            // Handle the case where there are no correct letters remaining
            Log.d("Hangman", "No correct letters remaining");

        }
        Character NotCorrectLetter = getRandomNotCorrectLetter();
        char charNotCorrectLetter = Character.toUpperCase(NotCorrectLetter);

        NotcorrectLetters.remove(Character.valueOf(Character.toLowerCase(NotCorrectLetter)));
        lettersUsed += charNotCorrectLetter;
        return charNotCorrectLetter;
    }

    //פונקציה זו אחראית למכניזם של אחד מהכפתורים העוזרים למשתמש בגילוי המילה
    // פונקציה זו אחראית למכניזם של הכפתור שמוריד את הטעות שאותה עשה המשתמש
    //ובעצם מעלה את מספר הניסיונות שנשאר למשתמש
    // ומוריד אותה(האות) משאר האותיות שאותם המשתמש השתמש
    // חשוב לציין שהוא משחזר רק את הטעות כלומר רק אם יש אות לא נכונה שאותה המשתמש כבר בחר
    //אם יש אז הוא מוריד אותה משאר האותיות  שהמשתמש השתמש עד כו ובעצם מעלה למשתמש את כמות הטעויות שנישאר לו לטעות עד שיפסיד
    // אם אין אז אז הוא לא משנה דבר
    public void UndoLetter() {
        if (lettersUsed.isEmpty()) {
            // No letters to undo
            Log.d("Hangman", "No letters to undo");
        }

        NotcorrectLetters1 = getDistinctNotCorrectLetters();
        lettersUsed1 = getDistinctLetters1ThatAreUsed();

        Log.d("Hangman", "Letters used in lettersUsed1: " + lettersUsed1);

        if (lettersUsed1.isEmpty()) {
            Log.d("Hangman", "No letters to undo");
        }
        distinctLetters.clear();

        for (char letter : lettersUsed.toCharArray()) {
            if (Character.isLetter(letter) && NotcorrectLetters1.contains(Character.toLowerCase(letter)) && !distinctLetters.contains(Character.toLowerCase(letter))) {
                distinctLetters.add(Character.toLowerCase(letter));
                Log.d("Hangman", "Letters used in distinctLetters: " + distinctLetters);
            }
        }
        Character letter1 = getRandomDistinctLetter();

        Log.d("Hangman", "Random distinct letter to undo: " + letter1);

        if (lettersUsed1.contains(Character.toUpperCase(letter1))) {
            char lastLetter = letter1.charValue();

            char upperCaseLetter = Character.toUpperCase(letter1);
            boolean removed = lettersUsed1.remove(Character.valueOf(upperCaseLetter));
            Log.d("Hangman", removed ? "This letter has been removed: " + letter1 : "Failed to remove letter: " + letter1);

            String lettersUsed1AsString = convertListToString(lettersUsed1);
            lettersUsed = lettersUsed1AsString;

            currentTries--;

            Log.d("Hangman", "Letter undone: " + lastLetter);

            updateGameState();
        } else {
            Log.d("Hangman", "Letter not found in lettersUsed1: " + letter1);
        }
    }

    //  זוהי פונקציה שמשיגה כרשימה את האותיות שאותם המשתמש השתמש עד כו
    private List<Character> getDistinctLetters1ThatAreUsed() {
        List<Character> distinctLetters = new ArrayList<>();
        for (char letter : lettersUsed.toCharArray()) {
            if (Character.isLetter(letter) && !distinctLetters.contains(Character.toUpperCase(letter))) {
                distinctLetters.add(Character.toUpperCase(letter));
            }
        }
        return distinctLetters;
    }

    // זוהי פונקציה שהופכת את הרשימה בחזרה לסטרינג
    private String convertListToString(List<Character> list) {
        StringBuilder sb = new StringBuilder();
        for (Character c : list) {
            sb.append(c);
        }
        return sb.toString();
    }

    // זוהי פונקציה שמעדכנת את המצב המשחק(תמונה של איש תלוי) לפי מספר הניסיונות הנתון של המשתמש עד כו
    private void updateGameState() {
        if (currentTries <= 0) {
            currentTries = 0;
        }

        drawable = getHangmanDrawable();

        // Handle other game state updates if needed
    }


    // זוהי פונקציה שמחזירה רנודמלית את האות הנכונה מתוך הרשימה(של האותיות הנכונות) ומוחקת אותה
    private char getRandomCorrectLetter() {
        if (remainingCorrectLetters == null || remainingCorrectLetters.isEmpty()) {
            return '\0'; // No correct letters remaining
        }

        Random random = new Random();
        int randomIndex = random.nextInt(remainingCorrectLetters.size());
        return remainingCorrectLetters.remove(randomIndex); // Remove and return the random letter
    }
    // זוהי פונקציה שמחזירה רנדומלית את האות הלא נכונה מתוך הרשימה(של האותיות הלא נכונות) ומוחקת אותה
    private char getRandomNotCorrectLetter() {
        if (NotcorrectLetters == null || NotcorrectLetters.isEmpty()) {
            return '\0'; // No correct letters remaining
        }

        Random random = new Random();
        int randomIndex = random.nextInt(NotcorrectLetters.size());
        return NotcorrectLetters.remove(randomIndex); // Remove and return the random letter
    }
    // זוהי פונקציה שמחזירה רנדומלית את האות הלא נכונה מתוך הרשימה של האותיות הלא נכונות שאותם המשתמש השתמש עד כו
    private char getRandomDistinctLetter() {

        if (distinctLetters == null || distinctLetters.isEmpty()) {
            return '\0'; // No correct letters remaining
        }

        Random random = new Random();
        int randomIndex = random.nextInt(distinctLetters.size());
        return distinctLetters.remove(randomIndex); // Remove and return the random letter
    }

    // זוהי פונקציה שמחזירה את התמונה הנתונה של האיש תלוי(מצב שלו) לפי מספר הניסיונות(הטעויות) שהמשתמש כבר עשה
    public int getHangmanDrawable() {
        switch (currentTries) {
            case 0:
                return R.drawable.f1;
            case 1:
                return R.drawable.f2;
            case 2:
                return R.drawable.f3;
            case 3:
                return R.drawable.f4;
            case 4:
                return R.drawable.f5;
            case 5:
                return R.drawable.f6;
            case 6:
                return R.drawable.f7;
            case 7:
            default:
                return R.drawable.f8;
        }
    }

    // פונקציה שמעדכנת את המצב של המשחק לפי בדיקת המילה שאותה המשתמש בונה ולפי מספר הניסיונות(הטעיות) שאותו המשתמש עשה
    public GameState getGameState() {
        if (underscoreWord.equalsIgnoreCase(wordToGuess)) {
            return new GameState.Won(wordToGuess);
        }

        if (currentTries == maxTries) {
            return new GameState.Lost(wordToGuess);
        }

        drawable = getHangmanDrawable();
        return new GameState.Running(lettersUsed, underscoreWord, drawable);
    }
}

