/*
	Author: Justin Pyo
	Date: 12/10/26
*/
import java.util.*;

class starter {
	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter a sentence: ");
		String sentence = sc.nextLine();
		

		System.out.println("Here's your sentence in sPoNgEcAsE:");
		System.out.println(spongeCase(sentence));
			
	}
	
	public static String spongeCase(String w) {
		
		String ans = "";
		while(w.indexOf(" ") != -1){
			int space = w.indexOf(" ");
			String word = w.substring(0, space);
			w = w.substring(space + 1);
			ans = ans + getSpongeWord(word) + " ";
		}
		ans = ans + getSpongeWord(w);
		return ans;

	}

	public static String getSpongeWord(String word){
		String ans = "";
		for(int i = 0; i < word.length(); i++){
			String letter = word.substring(i, i+1);
			if(i % 2 == 0){
				letter = letter.toLowerCase();
			}
			else{ 
				letter = letter.toUpperCase();
			}
			ans = ans + letter;
		}
		return ans;
	}
	
	
	
}
