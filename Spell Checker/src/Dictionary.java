import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
/**
 * This class creates the hashset for the dictionary and contains the methods used for spell checking a word
 * @author Josh Banaszak
 *
 */
public class Dictionary {
	
	HashSet<String> wordDictionary = new HashSet<String>();
	HashSet<String> corrections = new HashSet<String>();
	File wordFile = new File("Words.txt");

	private static char[] alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();
	private String testWord;
	/**
	 * reads the dictionary file and adds all the words to the hashset
	 * @throws FileNotFoundException
	 */
	public void wordRead() throws FileNotFoundException{
		Scanner wordScan = new Scanner(wordFile);
		while(wordScan.hasNext()) {
			wordDictionary.add(wordScan.next());
		}
		wordScan.close();
	}
	/**
	 * Debug method to print the dictionary, checking if it is built
	 */
	public void returnWords() {
		for(String temp : wordDictionary) {
			System.out.println(temp);
		}
	}
	/**
	 * Checks to see if the checkWord has an extra character appended to it
	 * Removes that character and checks to see if it is in the Dictionary 
	 * @param checkWord
	 */
	public void ExtraCharCheck(String checkWord) {
			testWord = checkWord;
			checkWord = checkWord.toLowerCase();
			if(wordDictionary.contains(checkWord.substring(1))) {
					corrections.add(checkWord.substring(1));			
				}
			for(int i = 1; i < checkWord.length() - 1; i++) {
					String temp = checkWord.substring(0,i);
					temp = temp.concat(checkWord.substring((i+1), checkWord.length()));
					if(wordDictionary.contains(temp)) {
						corrections.add(temp);
					}
				}
			if(wordDictionary.contains(checkWord.substring(0,checkWord.length()-1))) {
					corrections.add(checkWord.substring(0,checkWord.length()-1));
				}
	}
	
	/**
	 * Swaps two characters in checkWord to see if it makes a new word and adds it to the corrections list
	 * Checks for EACH character
	 * @param checkWord
	 */
	public void swapCheck(String checkWord) {
		testWord = checkWord;
		checkWord = checkWord.toLowerCase();
		for(int i = 0; i < checkWord.length() - 1; i++) {
			String temp = checkWord.substring(0, i);
			temp = temp + checkWord.charAt(i + 1);
			temp = temp + checkWord.charAt(i);
			temp = temp.concat(checkWord.substring((i + 2)));
			if(wordDictionary.contains(temp)) {
				corrections.add(temp);
			}
		}
	}
	/**
	 * Checks to see if the character within the word is incorrect, and runs through all possible characters
	 * Adds potential words into corrections
	 * @param checkWord
	 */
	public void wrongLetterCheck(String checkWord) {
		testWord = checkWord;
		for(int i = 0; i < checkWord.length(); i++) {
			String temp = checkWord;
			char[] tempChar = temp.toCharArray();

			for(char j = 'a'; j < '{'; j++) {
				tempChar[i] = j;
				String potentialWord = "";
				for(int k = 0; k < tempChar.length; k++) {
					potentialWord = potentialWord + tempChar[k];
				}
				String potentialCapital = potentialWord.substring(0,1).toUpperCase() + potentialWord.substring(1);
				potentialWord = potentialWord.toLowerCase();
				if(wordDictionary.contains(potentialWord) || wordDictionary.contains(potentialCapital)) {
					corrections.add(potentialWord);
				}
			}
		}
	}
	/**
	 * Simply returns the value of testWord
	 * @return testWord
	 */
	public String getTestWord() {
		return testWord;
	}
	/**
	 * checks to see if a word is misspelled by comparing it to the dictionary
	 * @return true if it's NOT in the dictionary, false if it is.
	 */
	public boolean isMispelled() {
		String testCapital = testWord.substring(0,1).toUpperCase() + testWord.substring(1);
		testWord = testWord.toLowerCase();
		if(!wordDictionary.contains(testWord) && !wordDictionary.contains(testCapital)) {
			return true;
		}
		else {
			return false;
		}
	}
	/**
	 * Checks to see if the word is missing a character by adding characters to every index of the checkWord
	 * if a word is found, it adds it to the dictionary
	 * @param checkWord
	 */
	public void missingCharCheck(String checkWord) {
			testWord = checkWord;
			for(char m : alphabet) {
				String front = m + checkWord;
				String back = checkWord + m;
				if(wordDictionary.contains(front)) {
					corrections.add(front);
				}
				if(wordDictionary.contains(back)) {
					corrections.add(back);
				}
				for(int i = 1; i < checkWord.length(); i++) {
					String temp = checkWord.substring(0,i);
					temp+= m;
					temp+= checkWord.substring(i, checkWord.length());
					temp = temp.toLowerCase();
					if(wordDictionary.contains(temp)) {
						corrections.add(temp);
					}
				}
			}
		}
	/**
	 * Prints the corrections list
	 * Mainly used for debugging
	 */
	public void printCorrections() {
		for(String s : corrections) {
			System.out.println(s);
		}
	}
	
	/**
	 * Empties out the corrections list.
	 */
	public void clearCorrections() {
		corrections.clear();
	}
	/**
	 * Converts corrections into a string
	 * @return corrections.toString(), which makes all the words in the list into one string
	 */
	public String correctionsToString() {
		return corrections.toString();
		}
	}
	

