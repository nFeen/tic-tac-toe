package edu.nfeen.tictactoe.datasource;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class IntMatrixConverter implements AttributeConverter<int[][], String> {

    @Override
    public String convertToDatabaseColumn(int[][] attribute) {
        if (attribute == null) return null;
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < attribute.length; r++) {
            if (r > 0) sb.append(";");
            for (int c = 0; c < attribute[r].length; c++) {
                if (c > 0) sb.append(",");
                sb.append(attribute[r][c]);
            }
        }
        return sb.toString();
    }

    @Override
    public int[][] convertToEntityAttribute(String dbData) {
        int[][] matrix = new int[3][3];
        if (dbData == null || dbData.isEmpty()) return matrix;
        String[] rows = dbData.split(";");
        for (int r = 0; r < 3; r++) {
            String[] vals = rows[r].split(",");
            for (int c = 0; c < 3; c++) {
                try {
                    matrix[r][c] = Integer.parseInt(vals[c]);
                } catch (NumberFormatException e) {
                    matrix[r][c] = 0;
                }
            }
        }
        return matrix;
    }
}
