import java.io.*;
import java.util.*;

public class ArrayProcessor {
    
    public static int[][] readFile(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        List<String> lines = new ArrayList<>();
        String line;
        
        while ((line = reader.readLine()) != null) {
            lines.add(line);
        }
        reader.close();
        
        if (lines.isEmpty()) {
            return new int[0][0];
        }
        
        int rows = lines.size();
        String[] first = lines.get(0).trim().split(" ");
        int cols = first.length;
        
        int[][] arr = new int[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            String[] parts = lines.get(i).trim().split(" ");
            for (int j = 0; j < cols; j++) {
                arr[i][j] = Integer.parseInt(parts[j]);
            }
        }
        
        return arr;
    }
    
    public static void writeFile(int[][] arr, String filename) throws IOException {
        PrintWriter writer = new PrintWriter(filename);
        
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                writer.print(arr[i][j]);
                if (j < arr[i].length - 1) {
                    writer.print(" ");
                }
            }
            writer.println();
        }
        
        writer.close();
    }
    
    public static boolean sameColumns(int[][] arr, int col1, int col2) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i][col1] != arr[i][col2]) {
                return false;
            }
        }
        return true;
    }
    
    public static int[][] removeSameColumns(int[][] arr) {
        if (arr.length == 0) {
            return new int[0][0];
        }
        
        int rows = arr.length;
        int cols = arr[0].length;
        
        boolean[] keep = new boolean[cols];
        for (int i = 0; i < cols; i++) {
            keep[i] = true;
        }
        
        for (int i = 0; i < cols; i++) {
            if (keep[i]) {
                for (int j = i + 1; j < cols; j++) {
                    if (keep[j] && sameColumns(arr, i, j)) {
                        keep[j] = false;
                    }
                }
            }
        }
        
        int newCols = 0;
        for (int i = 0; i < cols; i++) {
            if (keep[i]) {
                newCols++;
            }
        }
        
        int[][] result = new int[rows][newCols];
        
        for (int i = 0; i < rows; i++) {
            int k = 0;
            for (int j = 0; j < cols; j++) {
                if (keep[j]) {
                    result[i][k] = arr[i][j];
                    k++;
                }
            }
        }
        
        return result;
    }
}