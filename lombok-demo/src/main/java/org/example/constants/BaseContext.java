package org.example.constants;

import java.util.Optional;

public abstract class BaseContext {
    protected final String[] csvRecord;

    public BaseContext(String[] csvRecord) {
        this.csvRecord = csvRecord;
    }

    private boolean isColumnAvailable(IWinGameColumn column) {
        return column.getOrdinal() < csvRecord.length;
    }

    protected String getString(IWinGameColumn column) {
        return isColumnAvailable(column) ? csvRecord[column.getOrdinal()] : null;
    }

    protected boolean getBoolean(IWinGameColumn column) {
        return isColumnAvailable(column) ? Boolean.parseBoolean(csvRecord[column.getOrdinal()]) : false;
    }

    protected int getInt(IWinGameColumn column) {
        return isColumnAvailable(column) ? Integer.parseInt(csvRecord[column.getOrdinal()]) : 0;
    }

    protected Integer getOptionalIntorZero(IWinGameColumn column) {
        return isColumnAvailable(column) ? 
            Optional.ofNullable(csvRecord[column.getOrdinal()]).filter(s -> !s.isEmpty()).map(Integer::valueOf).orElse(0) : 0;
    }

    protected Integer getOptionalInt(IWinGameColumn column) {
        return isColumnAvailable(column) ? 
            Optional.ofNullable(csvRecord[column.getOrdinal()]).filter(s -> !s.isEmpty()).map(Integer::valueOf).orElse(null) : null;
    }   

    protected String getOptionalString(IWinGameColumn column) {
        return isColumnAvailable(column) ? 
            Optional.ofNullable(csvRecord[column.getOrdinal()]).filter(s -> !s.isEmpty()).orElse(null) : null;
    }
}