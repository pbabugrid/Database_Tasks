package com.ecovolt.app;

import com.ecovolt.model.CsvRow;
import com.ecovolt.model.CustomerBill;
import com.ecovolt.strategy.PricingStrategyFactory;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BillingProcessor {

    private final PricingStrategyFactory strategies;

    public BillingProcessor(PricingStrategyFactory strategies) {
        this.strategies = strategies;
    }


    public Collection<CustomerBill> process(List<CsvRow> rows) {
        Map<Integer, CustomerBill> bills = new LinkedHashMap<>();

        for (CsvRow row : rows) {

            double cost = strategies.offPeak().calculateCost(row.getOffPeakUnits())
                    + strategies.standard().calculateCost(row.getStandardUnits())
                    + strategies.peak().calculateCost(row.getPeakUnits());

            bills.computeIfAbsent(row.getCustomerId(), CustomerBill::new)
                    .add(row.getReadingDate(),
                            row.getOffPeakUnits(),
                            row.getStandardUnits(),
                            row.getPeakUnits(),
                            cost);
        }

        return bills.values();
    }
}
