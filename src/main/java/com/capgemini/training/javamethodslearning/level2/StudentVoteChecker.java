package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Checks whether each of 10 students can vote.
 *
 * @since 28-12-2026
 */
public class StudentVoteChecker {
    public boolean canStudentVote(int age) {
        if (age < 0) {
            return false;
        }
        return age >= 18;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentVoteChecker checker = new StudentVoteChecker();
        int[] ages = new int[10];
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
            System.out.println(checker.canStudentVote(ages[i]) ? "Can vote" : "Cannot vote");
        }
        input.close();
    }
}
