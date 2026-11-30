package com.smartretail.service;

import com.smartretail.dao.SalesDAO;
import com.smartretail.interfaces.SalesOperations;
import com.smartretail.model.Sale;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReportService {
    private final SalesDAO reports;
    private final SalesOperations sales;
    private final Map<Integer, Sale> salesInInsertionOrder = new LinkedHashMap<>();

    public ReportService() { this(new SalesDAO()); }
    public ReportService(SalesDAO reports) {
        this.reports = reports;
        this.sales = reports;
    }

    public List<Sale> getSales() throws SQLException {
        List<Sale> result = sales.getSales();
        salesInInsertionOrder.clear();
        for (Sale sale : result) salesInInsertionOrder.put(sale.getSaleId(), sale);
        return result;
    }

    public double getTotalRevenue() throws SQLException { return reports.getTotalRevenue(); }
    public double getAverageSale() throws SQLException { return reports.getAverageSale(); }
    public Map<String, Integer> getBestSellers() throws SQLException { return reports.getBestSellers(); }
    public Map<String, Double> getPaymentBreakdown() throws SQLException { return reports.getPaymentBreakdown(); }
}
