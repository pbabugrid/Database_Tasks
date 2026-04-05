package com.ecovolt.model;

import java.time.LocalDate;


public class CsvRow {
    private final int customerId;
    private final int meterId;
    private final LocalDate readingDate;
    private final double offPeakUnits;
    private final double standardUnits;
    private final double peakUnits;

    public CsvRow(int customerId, int meterId, LocalDate readingDate,
                  double offPeakUnits, double standardUnits, double peakUnits) {
        this.customerId = customerId;
        this.meterId = meterId;
        this.readingDate = readingDate;
        this.offPeakUnits = offPeakUnits;
        this.standardUnits = standardUnits;
        this.peakUnits = peakUnits;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getMeterId() {
        return meterId;
    }

    public LocalDate getReadingDate() {
        return readingDate;
    }

    public double getOffPeakUnits() {
        return offPeakUnits;
    }

    public double getStandardUnits() {
        return standardUnits;
    }

    public double getPeakUnits() {
        return peakUnits;
    }
}
