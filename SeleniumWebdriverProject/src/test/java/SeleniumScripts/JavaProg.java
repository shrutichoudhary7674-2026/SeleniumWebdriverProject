package SeleniumScripts;
import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class JavaProg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//---------------------------------------------------first non repeating character--------------------------------------------------------
//		String s = "abbcddaee";
//		int count = 0;
//		for(int i =0 ; i<s.length();i++) {
//			char ch = s.charAt(i);
//			count = 0;
//		for(int j =0 ; j<s.length() ; j++) {
//			if(ch == s.charAt(j)) {
//				count++;
//			}
//		}
//		if(count==1) {
//			System.out.println(ch);
//			break;
//		}
//		
//		}
//-------------------------------------------------Frequency Of each character in a string ------------------------------------------------------
//		String s = "swiss";
//		
//		Map<Character , Integer> freq = new HashMap();
//		for (int i=0 ; i <s.length() ;i++) {
//			char ch = s.charAt(i);
//			if(freq.containsKey(ch)) {
//				freq.put(ch, freq.getOrDefault(ch, 0)+1);
//				System.out.println("freq before result" + freq);
//				
//			}
//			else {
//				freq.put(ch, 1);
//			}
//			
//		}
//		System.out.println(freq);
//------------------------------------------------------Remove duplicate from a string -----------------------------------------------------------
//		String s = "qwwertty";
//		String res = "";
//		Map<Character , Integer> freq = new HashMap();
//		for(int i=0 ; i<s.length() ;i++) {
//			char ch = s.charAt(i);
//		if(!freq.containsKey(ch)) {
//			freq.put(ch, freq.get(ch));
//			res = res+ ch;
//		}
//		
//		}
//		System.out.println(res);
//----------------------------------------check Anagram-----------------------------------------
//		String s1 = "listen";
//		 String s2 = "silent";
//		 char[] arr1 = s1.toCharArray();
//		 System.out.println(arr1);
//		 char[] arr2 = s2.toCharArray();
//		 Arrays.sort(arr1);
//		 System.out.println(arr1);
//		 Arrays.sort(arr2);
//		 System.out.println(arr2);
//		 System.out.println("Are anagrams: " + Arrays.equals(arr1, arr2));
//-----------------------------------Reverse a string -----------------------------------------
//		String s= "SHruti";
//		for(int i=s.length()-1 ; i>=0;i--) {
//			char ch = s.charAt(i);
//			System.out.println(ch);
//		}
//------------------------------------check pallindrome-----------------------------------------
//		String a = "madam";
//		String rev ="";
//		for(int j =a.length()-1 ; j>=0;j--) {
//			rev = rev + a.charAt(j);
//		}
//		if(rev.equals(a)) {
//			System.out.println("pall");
//		}
//		else {
//			System.out.println("notpall");
//		}
//-----------------------------------check prime -----------------------------------------------
//        	int num =12;
//        	for(int i=2 ; i<num ; i++) {
//        		if(num%i==0) {
//        			System.out.println("not prime ");
//        			break;
//        		}
//        		else {
//        			System.out.println("prime ");
//        			break;
//        		}
//        	}
        	
//-------------------------------------print prime from 1 to 100 -----------------------------
//        	int num = 20;  
//            int count;  
//
//            
//            for (int i = 1; i <= num; i++) {
//              count = 0;  // Reset counter for each 'i'
//
//              
//              for (int j = 2; j <= i/2; j++) {
//                if (i % j == 0) {
//                  count++;  
//                  break;  
//                }
//              }
//
//              
//              if (count == 0) {
//                System.out.println(i);  
//              }
//            } 
//       
		
       

}
}
