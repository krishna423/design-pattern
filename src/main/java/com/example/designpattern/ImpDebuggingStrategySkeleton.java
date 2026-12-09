package com.example.designpattern;

import java.util.Stack;

public class ImpDebuggingStrategySkeleton {

//input: 2[a 3[b] 2[c] ]
//Stack: 2 [  a  3 [ b
// 2[ a3[b]
//2 [  a , bbb 2 [ c ]
//2 [a bbb cccc]

    static String  calculate(String input){

        Stack<String> st = new Stack<>();

        for( int i=0;i<input.length();i++){

            Character ch = input.charAt(i);

            if(ch >= '1' && ch <='9'){
                st.push(ch.toString());
            }

            if(ch >= 'a' && ch <='z'){
                st.push(ch.toString());
            }
            if(ch=='['){
                st.push(ch.toString());
            }

            if(ch==']'){
                System.out.println(i +  " " + "st size " + st.size() + "  stackValue " + st.peek());


                String word = "";

                while(true){
                    word = word + st.pop();

                    if( st.peek().equals("[") )
                        break;
                }
                System.out.println(i +  " word: " + word + " stack:  " + st.size());


                //pop [
                st.pop();

                //pop integer
                String key = st.pop();

                System.out.println(i + " key " + key + " word: " + word );
                int value = Integer.parseInt(key);

                String finalWord = "";
                for(int j=0; j<value; j++){
                    finalWord = finalWord + word;
                }
                System.out.println(i + " Final word: " + finalWord);
                st.push(finalWord);

            }
        }
        return st.pop();
    }





    public static void main(String[] args) {
        String input = "2[a3[b]2[c]]";

        String ans = calculate(input);
        System.out.print(ans);
    }

}
