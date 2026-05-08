package org.example.constants;

import java.util.List;

// Common interface for master values
interface IWinGameColumn {
    String name();
    int getOrdinal();
}

// Master enum implements the interface
enum WinGameColumns implements IWinGameColumn {
    M1(0), M2(1);
    
    private final int ordinal;
    
    WinGameColumns(int ordinal) {
        this.ordinal = ordinal;
    }
    
    @Override
    public int getOrdinal() {
        return ordinal;
    }
}

// BAU enum with consistent ordinals for M1, M2
enum BauGameColumns implements IWinGameColumn {
    M1(0), M2(1), B1(2), B2(3), B3(4);
    
    private final int ordinal;
    
    BauGameColumns(int ordinal) {
        this.ordinal = ordinal;
    }
    
    @Override
    public int getOrdinal() {
        return ordinal;
    }
}

// FFF enum with consistent ordinals for M1, M2
enum FFFGameColumns implements IWinGameColumn {
    M1(0), M2(1), F1(2), F2(3), F3(4);
    
    private final int ordinal;
    
    FFFGameColumns(int ordinal) {
        this.ordinal = ordinal;
    }
    
    @Override
    public int getOrdinal() {
        return ordinal;
    }
}

class FarmCardContext extends BaseContext {
    private final Integer displayPriority;

    private final Integer displayPosition;

    public FarmCardContext(String[] csvRecord, List<IWinGameColumn> columns) {
        super(csvRecord);
        this.displayPosition = getOptionalInt(WinGameColumns.M1);
        this.displayPriority = getOptionalInt(WinGameColumns.M2);
    }
}

class FFFCardContext extends BaseContext {
    private final Integer fffPriority;

    private final Integer fffPosition;

    public FFFCardContext(String[] csvRecord) {
        super(csvRecord);
        this.fffPosition = getOptionalInt(FFFGameColumns.F1);
        this.fffPriority = getOptionalInt(FFFGameColumns.F2);
    }
}

// Generic processor that works with ordinals
class Processor {
    public void processCommon(IWinGameColumn value) {
        System.out.println("Processing: " + value.name() + 
                         " with ordinal: " + value.getOrdinal());
    }
    
    public void processByOrdinal(IWinGameColumn value) {
        int ordinal = value.getOrdinal();
        
        // Common processing based on ordinal
        if (ordinal < 2) {
            System.out.println("Master value with ordinal " + ordinal);
        } else {
            System.out.println("Specific value with ordinal " + ordinal);
        }
    }
    
    // Compare values across different enums by ordinal
    public boolean isSameLogicalValue(IWinGameColumn v1, IWinGameColumn v2) {
        return v1.getOrdinal() == v2.getOrdinal() && 
               v1.name().equals(v2.name());
    }
}

public class TestEnum {
    public static void main(String[] args) {

    }
}