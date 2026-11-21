package com.problems.array;

/*
 * Problem link:
 * https://leetcode.com/problems/vowels-game-in-a-string/description/
 *
 * Solution link :
 *
 *
 * Topics: Greedy, String
 *
 * Problem Statement:
 * Alice and Bob are playing a game on a string.
 * You are given a string s, Alice and Bob will take turns playing the following game where Alice starts first:
 *
 * In Alice's turn, she has to remove any non-empty substring from s that contains an odd number of vowels.
 * In Bob's turn, he has to remove any non-empty substring from s that contains an even number of vowels.
 * The first player who cannot make a move on their turn loses the game. We assume that both Alice and Bob play optimally.
 *
 * Return true if Alice wins the game, and false otherwise.
 *
 * The English vowels are: a, e, i, o, and u.
 */
public class VowelsGameInAString {
    public static void main(String[] args) {
        type1();
    }

    // the problem looks like a recursive problem, but we think about the testcases
    // then for 1 alice will choose the whole string
    // for 2 alice will first choose 1 vowel, bob will choose empty substring, alice will again choose the remaining
    // for 3 alice choose the entire string
    // for 4 there could be 2 configurations => 1 + 2 + 1 or 3 + 0 + 1
    // similarly for all other numbers alice will always win, no matter what bob does
    // as they are both playing optimally for winning and alice is starting at first position,
    // so she has the advantage
    // so if there is at least one vowel then alice will win, no matter what bob does
    // if and only if there are no vowels then alice will lose
    private static void type1() {
        String s = "leetcoder";
        boolean ans = doesAliceWin(s);
        System.out.println(ans);
    }

    public static boolean doesAliceWin(String s) {
        for (char ch : s.toCharArray()) {
            // if there is at least one vowel, then alice will win always
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                return true;
        }
        // if there are no vowels, then we will return false
        return false;
    }
}
