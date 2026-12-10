package codeadvent2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        List<Character> seq = new ArrayList<>(List.of('r', 'o', 'y', 'g', 'b', 'v'));
        String program = "rgoobbvvbgrgbgvgbgbgrvvvbborbooorvgobgvvvrrbvrbgoogvrggoggboogvroggvbvvgbgrbgvoovgvvrbogvbbobgovbbgbvbgovgbobbgbvgobgbgggbbbgvggbrrvboggggrrrrbvvrrgbbovgvobogboggggbogvvoovbrvbbgvoovobogovbrbrbovggrgrrvgvvbgrvrvrgrrvbrogvbrggoovobrgbvbbgbbvogbbrvvbgbbbgvggbogvobgovgorogovvgorvgbrogbrbbvoobgrovboogovbbgoggrogovgbgrbgvbgrbgovbbvvovbborboogbrvorgoogvogbbvogbvvbbbbggggbbobgvrvoorbrgvgbgbbvogrbogbovrvobvvvvbbgbvbbvogobgrobvvbgbbrbbvvbggogbbbbrrrbbvgrgbgvrbrbrorvogggogvbboggrbrovbgrbrroobooogbvgvggbovgogbggrvovrggrgogbgbovbbgbogvgbrbbvvorgboobgbvorrbvvgbobbggbgovgboogorbobogorbobovgobgbovvbobbbbvvoovvgoogbbroggvgbobbogggvgvggogrgboobvgggborvbbgvgbgoobbgborvbgvogvoobovovogbvovvoobbvvbbvvobgooobvgggovgogggvvgbbvgrrobrboovrbggobooovrogbbrvbbrbvrovgvvrggogrbbbbrbrobvovovvrovvgrgggvrogovbgggovboobgvbgvbvrvovrbgbobbvrgbvggvrvggvgvbbogoroogbvvbbgbborvgrgbbroboobobobbggvvobrggbvvorggbrbgrrgbbbrrbbgrbbvvgrvvrbbgrbrgbrbrbrbvgro";

        int[][] matrix = {
                {6, 1, 2, 3, 4, 5},
                {5, 6, 1, 2, 3, 4},
                {4, 5, 6, 1, 2, 3},
                {3, 4, 5, 6, 1, 2},
                {2, 3, 4, 5, 6, 1},
                {1, 2, 3, 4, 5, 6}};

        int sum = countSteps(program, matrix, seq);
        System.out.println(sum);
    }

    public static int countSteps(String program, int[][] matrix, List<Character> seq) {
        int sum = 0;
        for (int i = 0; i < program.length() - 1; i++) {
            sum += matrix[seq.indexOf(program.charAt(i))][seq.indexOf(program.charAt(i + 1))];
        }
        return sum;
    }
}
