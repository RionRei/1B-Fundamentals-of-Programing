public class QuizGrader { // Pangalan ng class
    public static void main (String[]args) { // Main method kung saan magsisimula ang program


        // Nag initialize ng char array para sa tamang sagot o answer key
        char[] answerKey = {'A', 'C', 'B', 'D', 'A', 'C', 'C', 'B', 'A', 'D'};

        // Nag initialize ng second char array para sa mga sagot ng studyante
        char[] studentAnswers = {'A', 'B', 'B', 'D', 'C', 'C', 'C', 'B', 'A', 'A'};

        int correctCount = 0; // Nag initialize ng variable na correct count para mabilang ang mga tamang sagot

        // For loop para isa-isang i-check sagot ng student
        for (int i = 0; i < answerKey.length; i++) { // Gumamit ng for loop para ma-check lahat ng questions

            // If statement para ikumpara ang sagot ng student sa answer key
            // Ginamit naman ang toUpperCase para maging uppercase mga answers para kahit lowercase sagot ng studyante mache-check parin nang tama
            if (Character.toUpperCase(studentAnswers[i]) == answerKey[i]) {
                correctCount++; // Dinadagdagan ng 1 kapag tama ang sagot
            } else { // ginagamit kapag hindi tumugma yung sagot ni student sa answer key

                // Ipinapakita kung anong question yung mali, sagot ng student, at tamang sagot
                System.out.println("Question " + (i + 1) + ": Incorrect. You answered '" + studentAnswers[i] + "', correct answer is '" + answerKey[i] + "'.");
            }
        }

        // Kinukuha ang percentage ng score gamit yung correct answers na hinati sa total questions at minultiply sa 100
        double scorePercentage = ((double) correctCount / answerKey.length) * 100;

        System.out.println("Correct Answers: " + correctCount + "/" + answerKey.length); // Ipinapakita ang total number ng tamang sagot
        System.out.println("Final Percentage: " + scorePercentage + "%"); // pinapakita ang final score ng student in percentage

        // If-else statement para malaman kung pasado ba o bagsak ang studyante
        if (scorePercentage >= 70.0) { // Chine-check kung ang score ay 70 percent pataas
            System.out.println("Result: PASS"); // pinapakita na pasado ang student

        } else { // ginagamit kapag mas mababa sa 70 percent ang score
            System.out.println("Result: FAIL"); // pinapakita na bagsak ang student

        } // End ng if-else statement para sa pass or fail result
    } // End ng main method
    } // End ng QuizGrader class
    

